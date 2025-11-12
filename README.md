# Smart Meeting Summarizer

## 1. Overview
Smart Meeting Summarizer is an AI-powered Java-based application that automatically transcribes and summarizes meeting audio into structured, actionable notes. It eliminates manual note-taking, providing quick meeting insights such as key points, decisions, and action items. The system combines speech-to-text and text summarization APIs, packaged into a Dockerized microservice for portability and scalability.

## 2. Objective
* Automate meeting transcription and summary generation.
* Demonstrate strong skills in Java, API integration, OOP, and containerization.
* Deliver a simple, real-world productivity solution aligned with Microsoft’s focus on AI + collaboration tools.

## 3. Target Users
| User Type     | Description                                      |
|---------------|--------------------------------------------------|
| Professionals | Automate note-taking for online/offline meetings.|
| Students      | Summarize lectures or discussions for study use. |
| Teams         | Generate action-item reports after team standups or sprint reviews. |

## 4. Core Features
| Feature             | Description                                      | Implementation                 |
|---------------------|--------------------------------------------------|--------------------------------|
| Audio Upload/Record | Record or upload meeting audio                   | Java Sound API                 |
| Speech-to-Text      | Convert audio to text                            | Whisper / OpenAI Speech API    |
| Summarization       | Generate concise summaries (key points, actions) | NLP Summarization API          |
| Storage & Retrieval | Save and search summaries by date/topic          | SQLite                         |
| Export              | Download summary as PDF/Text                     | Apache PDFBox / iText          |
| Dockerization       | Containerize app for cross-platform use          | Dockerfile + Compose           |

## 5. System Architecture
```
+------------------------------------------------------+
|                Smart Meeting Summarizer              |
+------------------------------------------------------+
|   UI Layer (JavaFX / Console)                        |
|     ↳ Record/Upload, View , Export                    |
+------------------------------------------------------+
|   Service Layer (Spring Boot)                        |
|     ↳ TranscriptionService.java                      |
|     ↳ NLPService.java                                |
|     ↳ ExportService.java                             |
+------------------------------------------------------+
|   Data Layer (SQLite)                                |
|     ↳ SummaryRepository.java                         |
|     ↳ CacheManager.java                              |
+------------------------------------------------------+
```

## 6. Workflow
1. User records or uploads a meeting audio file.
2. Audio is sent to the transcription API → text generated.
3. NLP API summarizes text into key points & action items.
4. Summary is saved in SQLite and displayed to the user.
5. User can export or search past summaries easily.

## 7. Test Plan
| Test Case           | Expected Result                          |
|---------------------|------------------------------------------|
| Valid audio upload  | Accurate transcription & summary generated |
| Invalid file type   | Error message shown                      |
| API unavailable     | Graceful retry with log entry            |
| Export summary      | Valid PDF/text generated                 |
| Search summary      | Correct records retrieved                |

## 8. Non-Functional Requirements
| Aspect        | Requirement                        |
|---------------|------------------------------------|
| Performance   | Process 5-min meeting < 20 sec     |
| Usability     | Minimal user input, clear UI       |
| Reliability   | Retry on API failure               |
| Scalability   | Modular design + Docker            |
| Portability   | Runs on any OS via container       |

## 9. Future Enhancements
* Integrate with Microsoft Teams / Outlook APIs.
* Add multi-language support.
* Enable real-time summarization during live meetings.
* Cloud sync using Azure Blob Storage.

## 10. Success Metrics
| Metric            | Target         |
|-------------------|----------------|
| Summary accuracy  | ≥ 90% relevance|
| Response time     | < 20 seconds   |
| User satisfaction | ≥ 4.5 / 5 rating |

## 11. Deliverables
* Source code (Java + Spring Boot)
* Dockerfile + setup guide
* README with API usage & architecture
* Unit tests (JUnit)
* Demo video (optional)

## 12. Outcome
A production-ready, AI-powered meeting summarization system built using Java, Spring Boot, and Docker, showcasing real-world problem-solving, clean design, and intelligent automation — a strong, Microsoft-ready portfolio project demonstrating both technical depth and product thinking.