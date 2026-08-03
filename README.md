#  AI Job Agent

> An AI-powered job automation platform that fetches jobs from multiple platforms, analyzes resume-job compatibility using AI, generates personalized cover letters, identifies skill gaps, and assists users in applying through a Chrome Extension.

---

##  Overview

AI Job Agent is a full-stack application built to automate the job application workflow.

Instead of manually searching hundreds of jobs and writing cover letters for each application, the platform uses Artificial Intelligence to:

- Fetch jobs from multiple platforms
- Parse and analyze resumes
- Match jobs based on skills
- Generate personalized cover letters
- Detect missing skills
- Track job applications
- Autofill job application forms using a Chrome Extension

---

#  Features

###  Multi-Platform Job Aggregation

Fetches jobs from:

- LinkedIn
- Indeed
- Naukri
- Wellfound
- Bayt
- Remotive
- RemoteOK
- Arbeitnow
- JSearch API
- Adzuna API

---

###  Resume Upload & AI Parsing

- Upload PDF Resume
- Extract text using Apache PDFBox
- AI-powered resume parsing
- Detect:
  - Skills
  - Role
  - Projects
  - Education
  - Experience

---

###  AI Job Matching

Every fetched job is analyzed against the uploaded resume.

The AI generates:

- Match Score
- Matching Reason
- Missing Skills
- Apply Recommendation

---

###  AI Cover Letter Generation

Automatically generates personalized cover letters for every job using an LLM.

Each cover letter is:

- Job specific
- Resume aware
- ATS friendly
- Human sounding

---

###  Skill Gap Analysis

Identify missing skills required for each job.

Example:

```
Missing Skills

• Docker
• Kubernetes
• AWS
```

---

###  Dashboard

Interactive dashboard showing:

- Total Jobs
- AI Matches
- Applications Ready
- AI Pipeline Status
- Recent AI Matches

---

###  Chrome Extension

The included Chrome Extension allows users to:

- Load AI matched jobs
- Open job pages
- Autofill application forms
- Insert AI generated cover letters
- Assist with job applications across multiple platforms

Supported platforms:

- LinkedIn
- Indeed
- Naukri
- Wellfound
- Bayt
- RemoteOK
- Remotive
- Arbeitnow

---

#  System Architecture

```
                Resume Upload
                      │
                      ▼
             Resume Parser (PDFBox)
                      │
                      ▼
          AI Resume Extraction (LLM)
                      │
                      ▼
     PostgreSQL User Resume Database
                      │
                      ▼
             Job Fetching Services
       (Remotive, JSearch, Adzuna...)
                      │
                      ▼
             Job Normalization
                      │
                      ▼
            AI Matching Engine
      ├── Match Score
      ├── Missing Skills
      ├── Cover Letter
      └── Apply Decision
                      │
                      ▼
            React Dashboard
                      │
                      ▼
            Chrome Extension
                      │
                      ▼
             Smart Job Autofill
```

---

# 🛠 Tech Stack

## Backend

- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- REST APIs
- Maven

---

## Frontend

- React.js
- Tailwind CSS
- React Router
- Vite

---

## Database

- PostgreSQL
- Supabase

---

## AI

- Ollama
- Phi Model
- Prompt Engineering
- JSON Structured Outputs

---

## Resume Processing

- Apache PDFBox

---

## Browser Automation

- Chrome Extension
- Manifest V3
- Content Scripts
- Background Service Worker

---

## APIs

- Arbeitnow
- Remotive
- JSearch
- Adzuna

---

#  Project Structure

```
AI-JOB-AGENT

backend/
│
├── controller
├── service
├── repository
├── entity
├── dto
├── config
├── utils

frontend/
│
├── components
├── pages
├── routes
├── services

chrome-extension/
│
├── popup.html
├── popup.js
├── content.js
├── background.js
├── manifest.json
```

---

#  How It Works

## Step 1

Upload Resume

↓

## Step 2

Resume text is extracted

↓

## Step 3

AI extracts

- Skills
- Role
- Experience

↓

## Step 4

Jobs are fetched from multiple APIs

↓

## Step 5

AI compares every job with the resume

↓

## Step 6

Generates

- Match Score
- Cover Letter
- Skill Gap

↓

## Step 7

Chrome Extension helps complete job applications

---


## Dashboard

> Add dashboard screenshot here

---

## Jobs Page

> Add jobs page screenshot here

---

## AI Matches

> Add AI matches screenshot here

---

## Chrome Extension

> Add extension screenshot here

---

#  Future Improvements

- JWT Authentication
- Multi-user Support
- ATS Resume Optimization
- Interview Preparation using AI
- AI Resume Builder
- AI Mock Interview
- Vector Embedding Job Search
- Semantic Resume Matching
- Email Notifications
- Scheduled Job Fetching
- Analytics Dashboard
- One-click Resume Tailoring

---

#  Challenges Solved

- Parsing inconsistent AI JSON responses
- Resume extraction from PDF documents
- Multi-source job normalization
- Duplicate job detection
- AI prompt engineering
- Chrome Extension autofill automation
- Cross-platform job matching

---

#  Learning Outcomes

This project helped strengthen understanding of:

- Spring Boot
- REST APIs
- React.js
- PostgreSQL
- Chrome Extensions
- AI Integration
- Prompt Engineering
- Asynchronous Processing
- Resume Parsing
- Full Stack Development

---

#  Author

**Shoaib Akhtar**

 shoaibakht34@gmail.com

 LinkedIn

https://www.linkedin.com/in/shoaib-akhtar-90b286297

 GitHub

https://github.com/shoaibakht34-wq

 Portfolio

https://shoaib-akhtar-portfolio.netlify.app

---

# ⭐ If you found this project interesting, consider giving it a star!
