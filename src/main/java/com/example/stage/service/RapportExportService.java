package com.example.stage.service;

import com.example.stage.entities.Article;
import com.example.stage.entities.RapportType;
import com.example.stage.repository.ArticleRepository;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.UnitValue;
import lombok.AllArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@AllArgsConstructor
public class RapportExportService {
    private final ArticleRepository articleRepository;

    @Autowired
    public RapportExportService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    public byte[] exportEtatStock(RapportType type) throws Exception {
        List<Article> articles = articleRepository.findAll();

        byte[] data = (type == RapportType.PDF)
                ? generatePdf(articles)
                : generateExcel(articles);

        // 🧪 Log pour déboguer la taille du fichier
        System.out.println("✅ Fichier généré : " + type + " (" + data.length + " octets)");

        return data;
    }

    private byte[] generatePdf(List<Article> articles) throws Exception {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document doc = new Document(pdf);

            doc.add(new Paragraph("État du Stock").setBold().setFontSize(18));

            Table table = new Table(UnitValue.createPercentArray(new float[]{3, 3, 2, 2, 2}))
                    .useAllAvailableWidth();

            table.addHeaderCell("Nom Article");
            table.addHeaderCell("Référence");
            table.addHeaderCell("Quantité");
            table.addHeaderCell("Prix");
            table.addHeaderCell("Seuil Alerte");

            for (Article a : articles) {
                table.addCell(a.getNomArticle());
                table.addCell(a.getReference());
                table.addCell(String.valueOf(a.getQuantite()));
                table.addCell(String.valueOf(a.getPrix()));
                table.addCell(String.valueOf(a.getSeuilAlerte()));
            }

            doc.add(table);
            doc.close();
            return out.toByteArray();
        }
    }
    private byte[] generateExcel(List<Article> articles) throws Exception {
        // Créer le workbook et le flux séparément
        Workbook workbook = new XSSFWorkbook();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            Sheet sheet = workbook.createSheet("État du Stock");

            // ... [le code existant pour créer les en-têtes et remplir les données] ...
            String[] columns = {"Nom Article", "Référence", "Quantité", "Prix", "Seuil Alerte"};

            CellStyle headerStyle = workbook.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

            Font font = workbook.createFont();
            font.setBold(true);
            headerStyle.setFont(font);

            Row header = sheet.createRow(0);
            for (int i = 0; i < columns.length; i++) {
                Cell cell = header.createCell(i);
                cell.setCellValue(columns[i]);
                cell.setCellStyle(headerStyle);
            }

            int rowNum = 1;
            for (Article a : articles) {
                Row row = sheet.createRow(rowNum++);
                row.createCell(0).setCellValue(a.getNomArticle());
                row.createCell(1).setCellValue(a.getReference());
                row.createCell(2).setCellValue(a.getQuantite());
                row.createCell(3).setCellValue(a.getPrix());
                row.createCell(4).setCellValue(a.getSeuilAlerte());
            }

            for (int i = 0; i < columns.length; i++) {
                sheet.autoSizeColumn(i);
            }

            // Écrire dans le flux
            workbook.write(out);

            // Log de validation
            byte[] data = out.toByteArray();
            System.out.println("✅ Excel généré - Taille: " + data.length +
                    " | Signature: " + bytesToHex(data).substring(0, 8));

            return data;
        } finally {
            // Fermer les ressources dans l'ordre inverse
            try {
                workbook.close();
            } catch (Exception e) {
                System.err.println("⚠️ Erreur fermeture workbook: " + e.getMessage());
            }
            try {
                out.close();
            } catch (Exception e) {
                System.err.println("⚠️ Erreur fermeture stream: " + e.getMessage());
            }
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02X", b));
        }
        return sb.toString();
    }

}