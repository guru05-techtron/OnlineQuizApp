# Quiz Backend

This is a Spring Boot REST API backend for quiz functionality.

## Endpoints
- `GET /api/quiz/questions` — Get quiz questions
- `POST /api/quiz/answer` — Check answer (payload: `{ "questionIndex": number, "answerIndex": number }`)

## How to Run
1. Make sure you have Java 17+ and Maven installed.
2. In the `backend` folder, run:
   ```powershell
   mvn spring-boot:run
   ```
3. The API will be available at `http://localhost:8080/api/quiz`.
