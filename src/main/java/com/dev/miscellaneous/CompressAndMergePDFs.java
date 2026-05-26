package com.dev.miscellaneous;

import org.apache.pdfbox.multipdf.PDFMergerUtility;
import org.apache.pdfbox.io.MemoryUsageSetting;
import org.apache.pdfbox.pdmodel.PDDocument;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public class CompressAndMergePDFs {

    public static void main(String[] args) {

        String inputFolder = "E:\\CIT\\OVERALL CERTIFICATES-EDUSKILLS";
        String tempFolder  = "E:/CIT/temp";
        String outputPdf   = "E:\\CIT\\OVERALL_CERTIFICATES-EDUSKILLS.pdf";
        new File(tempFolder).mkdirs();

        File[] pdfFiles = new File(inputFolder)
                .listFiles((dir, name) -> name.toLowerCase().endsWith(".pdf"));

        if (pdfFiles == null || pdfFiles.length == 0) {
            System.out.println("No PDFs found");
            return;
        }

        Arrays.sort(pdfFiles);

        PDFMergerUtility merger = new PDFMergerUtility();
        merger.setDestinationFileName(outputPdf);

        for (File pdf : pdfFiles) {
            File compressedPdf = new File(tempFolder, pdf.getName());

            try (PDDocument document = PDDocument.load(pdf)) {
                document.setAllSecurityToBeRemoved(true);
                document.save(compressedPdf);

                merger.addSource(compressedPdf);
                System.out.println("Compressed & added: " + pdf.getName());

            } catch (IOException e) {
                System.out.println("Skipped corrupted PDF: " + pdf.getName());
            }
        }

        try {
            merger.mergeDocuments(MemoryUsageSetting.setupTempFileOnly());
            System.out.println("Compression + Merge completed successfully!");
            java.nio.file.Files.walk(java.nio.file.Path.of(tempFolder)).
                    sorted(java.util.Comparator.reverseOrder()).forEach(p -> p.toFile().delete());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}