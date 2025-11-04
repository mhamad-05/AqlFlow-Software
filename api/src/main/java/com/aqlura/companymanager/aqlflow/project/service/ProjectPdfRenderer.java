// Builds PDF summaries for exported projects.
package com.aqlura.companymanager.aqlflow.project.service;

import com.aqlura.companymanager.aqlflow.project.Project;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.stream.Collectors;

@Component
// Converts project details into a styled PDF document.
public class ProjectPdfRenderer {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("MMM d, yyyy");

    // Renders the supplied project as a PDF byte array.
    public byte[] render(Project project) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);
            document.open();

            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20);
            document.add(new Paragraph(project.getName(), titleFont));
            document.add(new Paragraph("\n"));

            PdfPTable metaTable = new PdfPTable(2);
            metaTable.setWidthPercentage(100);
            addMetaRow(metaTable, "Project Code", project.getProjectCode());
            addMetaRow(metaTable, "Owner", project.getOwner());
            addMetaRow(metaTable, "Status", project.getStatus().name().replace('_', ' '));
            addMetaRow(metaTable, "Category", project.getCategory());
            addMetaRow(metaTable, "Start Date", project.getStartDate() != null ? project.getStartDate().format(DATE_FORMAT) : "—");
            addMetaRow(metaTable, "Due Date", project.getDueDate() != null ? project.getDueDate().format(DATE_FORMAT) : "—");
            addMetaRow(metaTable, "Progress", project.getProgress() != null ? project.getProgress() + "%" : "—");
            addMetaRow(metaTable, "Priority", project.getPriority() != null ? String.valueOf(project.getPriority()) : "—");
            addMetaRow(metaTable, "Client", project.getClient());
            addMetaRow(metaTable, "Budget", project.getBudget() != null ? "$" + project.getBudget() : "—");
            document.add(metaTable);
            document.add(new Paragraph("\n"));

            if (project.getHeadline() != null) {
                Font headlineFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
                document.add(new Paragraph(project.getHeadline(), headlineFont));
                document.add(new Paragraph("\n"));
            }

            if (project.getDescription() != null) {
                Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
                document.add(new Paragraph(project.getDescription(), bodyFont));
                document.add(new Paragraph("\n"));
            }

            if (project.getTags() != null && !project.getTags().isEmpty()) {
                String tags = project.getTags().stream().collect(Collectors.joining(", "));
                document.add(new Paragraph("Tags: " + tags));
            }

            document.close();
            return outputStream.toByteArray();
        } catch (DocumentException e) {
            throw new IllegalStateException("Unable to generate project PDF", e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Adds a single metadata row to the summary table.
    private void addMetaRow(PdfPTable table, String label, String value) {
        Font labelFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
        Font valueFont = FontFactory.getFont(FontFactory.HELVETICA, 11);
        PdfPCell labelCell = new PdfPCell(new Phrase(label, labelFont));
        PdfPCell valueCell = new PdfPCell(new Phrase(value != null ? value : "—", valueFont));
        labelCell.setBorderWidth(0.2f);
        valueCell.setBorderWidth(0.2f);
        table.addCell(labelCell);
        table.addCell(valueCell);
    }
}
