# spring-ai-sarcastic-poet
Spring AI practice project using Ollama/OpenAI to generate sarcastic poems with structured JSON output.

# Spring AI - Sarcastic Poet

A beginner-friendly Spring AI project that generates sarcastic poems using Ollama or OpenAI with structured JSON responses.

---

## Features

- Spring AI ChatClient
- Structured AI Output using Java Records
- Ollama Integration
- OpenAI Profile Switching
- REST API Endpoint
- Prompt Engineering Basics

---

## Tech Stack

- Java 21
- Spring Boot
- Spring AI
- Ollama
- OpenAI
- Maven

---

## API Endpoint

### Request

```http
GET /poem?topic=office work&lang=en
```

### Sample Response

```json
{
  "title": "Meetings That Could've Been Emails",
  "poem_text": "In rooms where endless voices drone,\nWe discuss things already known...",
  "rhyme_scheme": "AABB"
}
```

---

## Project Architecture

```text
Client
   ↓
Spring Controller
   ↓
Service Layer
   ↓
Spring AI ChatClient
   ↓
Ollama / OpenAI
```

---

## Concepts Learned

- Prompt Engineering
- Structured Output
- ChatClient Fluent API
- Provider Abstraction
- Spring Profiles
- AI Integration in REST APIs

---

## Run Locally

### 1. Start Ollama

Install Ollama:

https://ollama.com

Pull model:

```bash
ollama pull llama3
```

Run model:

```bash
ollama run llama3
```

---

### 2. Start Spring Boot App

```bash
mvn spring-boot:run
```

---

## OpenAI Profile

Create:

```text
application-openai.yml
```

Add:

```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}

      chat:
        options:
          model: gpt-4o-mini
```

Run:

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=openai
```

---

## Future Improvements

- Streaming Responses
- Chat Memory
- Tool Calling
- Embeddings
- Vector Database Integration
- RAG Pipeline

---

## Author

Kannan
