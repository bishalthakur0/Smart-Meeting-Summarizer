package com.smartmeetingsummarizer;

import org.springframework.stereotype.Service;

@Service
public class ExportService {

    public byte[] exportSummaryAsPdf(String summaryContent) {
        // TODO: Implement actual PDF export using Apache PDFBox or iText
        // For now, return a dummy byte array
        return summaryContent.getBytes();
    }

    public byte[] exportSummaryAsText(String summaryContent) {
        // For text export, simply return the content as bytes
        return summaryContent.getBytes();
    }
}