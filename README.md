# Resume Analyzer and Viewer

A Java Swing-based desktop application that allows users to upload PDF resumes, extract key information, and analyze candidate details using Apache PDFBox.

---

## Features

✅ Upload and read PDF resumes

✅ Extract candidate name

✅ Extract email address

✅ Extract phone number

✅ Detect technical skills

✅ Identify education details

✅ Detect internship information

✅ Detect projects from resume content

✅ Calculate a simple resume score

✅ Search extracted information using keywords

✅ User-friendly Swing GUI

---

## Technologies Used

- Java
- Java Swing
- Apache PDFBox 3.0.7

---

## Project Structure

```text
ResumeViewer/
│
├── ResumeViewer.java
├── pdfbox-app-3.0.7.jar
├── SampleResume.pdf
└── README.md
```

---

## Prerequisites

- Java JDK 8 or above
- Apache PDFBox Library

---

## Installation

### Clone Repository

```bash
git clone https://github.com/Ananya-G-C-Kundur/Resume-Analyzer-Viewer-Java-project
cd ResumeViewer
```

### Compile

#### Windows

```bash
javac -cp ".;pdfbox-app-3.0.7.jar" ResumeViewer.java
```

#### Linux / Mac

```bash
javac -cp ".:pdfbox-app-3.0.7.jar" ResumeViewer.java
```

---

## Run the Application

### Windows

```bash
java -cp ".;pdfbox-app-3.0.7.jar" ResumeViewer
```

### Linux / Mac

```bash
java -cp ".:pdfbox-app-3.0.7.jar" ResumeViewer
```

---

## How It Works

1. Launch the application.
2. Click **Upload Resume**.
3. Select a PDF resume.
4. The application extracts:
   - Candidate Name
   - Email Address
   - Phone Number
   - Skills
   - Education
   - Internship Details
   - Projects
   - Resume Score
5. View the extracted details in the application.

---

## Skills Supported

The application can identify skills such as:

- Java
- Python
- SQL
- HTML
- CSS
- JavaScript
- React
- Spring Boot
- MySQL
- MongoDB
- C
- C++

---

## Resume Score Calculation

```text
Resume Score = Number of Skills × 10
```

Example:

```text
Java + SQL + React + Python

4 Skills × 10 = 40%
```

---

## Sample Output

| Field | Value |
|---------|---------|
| Name | John Doe |
| Email | johndoe@gmail.com |
| Phone | 9876543210 |
| Skills | Java, SQL, React |
| Education | B.E Computer Science |
| Resume Score | 40% |

---

## Future Enhancements

- ATS Score Calculation
- AI-based Resume Ranking
- Resume Comparison
- Export Analysis Report to PDF
- Experience Detection
- Skill Recommendation System

---

## Author

### Ananya G C Kundur

Computer Science Engineering Student

Java Full Stack Developer | Data Science Enthusiast

LinkedIn:
https://linkedin.com/in/ananya-g-c-kundur-0959622a2

---

## License

This project is developed for educational and learning purposes.
