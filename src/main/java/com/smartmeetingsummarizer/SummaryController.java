package com.smartmeetingsummarizer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.io.IOException;
import java.time.LocalDate;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/summaries")
public class SummaryController {

    private final TranscriptionService transcriptionService;
    private final NLPService nlpService;
    private final ExportService exportService;
    private final SummaryRepository summaryRepository;
    private final CacheManager cacheManager;

    @Autowired
    public SummaryController(TranscriptionService transcriptionService, NLPService nlpService, ExportService exportService, SummaryRepository summaryRepository, CacheManager cacheManager) {
        this.transcriptionService = transcriptionService;
        this.nlpService = nlpService;
        this.exportService = exportService;
        this.summaryRepository = summaryRepository;
        this.cacheManager = cacheManager;
    }

    // Implement endpoint for audio upload/transcription/summarization (task 8)
    @PostMapping("/upload")
    public ResponseEntity<Summary> uploadAudio(@RequestParam("file") MultipartFile audioFile, @RequestParam("title") String title) throws IOException {
        // Convert audio file to byte array
        byte[] audioData = audioFile.getBytes();

        // Transcribe audio to text
        String transcription = transcriptionService.transcribeAudio(audioData);

        // Summarize transcribed text
        String summaryContent = nlpService.summarizeText(transcription);

        // Create Summary entity (dummy key points/action items for now)
        Summary summary = new Summary(
            title,
            transcription,
            "Dummy key point 1; Dummy key point 2",
            "Dummy action item 1; Dummy action item 2",
            LocalDate.now().toString()
        );

        // Save summary to database
        Summary savedSummary = summaryRepository.save(summary);

        // Cache the saved summary
        cacheManager.put("summary_" + savedSummary.getId(), summaryContent);

        // Return created summary with 201 status
        return new ResponseEntity<>(savedSummary, HttpStatus.CREATED);
    }

    // Implement endpoints for saving/retrieving summaries (task 9)
    @PostMapping
    public ResponseEntity<Summary> createSummary(@RequestBody Summary summary) {
        Summary savedSummary = summaryRepository.save(summary);
        return new ResponseEntity<>(savedSummary, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Summary> getSummaryById(@PathVariable Long id) {
        return summaryRepository.findById(id)
                .map(summary -> new ResponseEntity<>(summary, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping
    public ResponseEntity<Iterable<Summary>> getAllSummaries() {
        Iterable<Summary> summaries = summaryRepository.findAll();
        return new ResponseEntity<>(summaries, HttpStatus.OK);
    }

    // Implement endpoints for exporting summaries (task 10)
    @GetMapping("/{id}/export/pdf")
    public ResponseEntity<byte[]> exportSummaryAsPdf(@PathVariable Long id) {
        return summaryRepository.findById(id)
                .map(summary -> {
                    byte[] pdfBytes = exportService.exportSummaryAsPdf(summary.getContent());
                    return ResponseEntity.ok()
                            .header("Content-Type", "application/pdf")
                            .header("Content-Disposition", "attachment; filename=\"summary-" + id + ".pdf\"")
                            .body(pdfBytes);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @GetMapping("/{id}/export/text")
    public ResponseEntity<byte[]> exportSummaryAsText(@PathVariable Long id) {
        return summaryRepository.findById(id)
                .map(summary -> {
                    byte[] textBytes = exportService.exportSummaryAsText(summary.getContent());
                    return ResponseEntity.ok()
                            .header("Content-Type", "text/plain")
                            .header("Content-Disposition", "attachment; filename=\"summary-" + id + ".txt\"")
                            .body(textBytes);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    // Test endpoint to verify controller setup
    @RequestMapping("/health")
    public String healthCheck() {
        return "SummaryController is running successfully!";
    }
}