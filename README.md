# 🔢 Largest of Two Numbers

<p align="center">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/HTML5-E34F26?style=for-the-badge&logo=html5&logoColor=white" alt="HTML5" />
  <img src="https://img.shields.io/badge/CSS3-1572B6?style=for-the-badge&logo=css3&logoColor=white" alt="CSS3" />
  <img src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker" />
  <img src="https://img.shields.io/badge/Render-46E3B7?style=for-the-badge&logo=render&logoColor=black" alt="Render" />
</p>

## 🌐 Live Demo
The application is currently live and deployed on Render. You can check it out here:
**👉 [https://largest-of-two-number.onrender.com](https://largest-of-two-number.onrender.com)**

---

## 📖 About The Project

This is a Java Servlet-based web application that takes two numbers as input from the user and determines which one is the largest. The user interface is cleanly designed with HTML and CSS, providing an intuitive experience. 

### Features & Architecture
- **Backend:** Java Servlets running on a Tomcat 9 web server.
- **Frontend:** Modern HTML5 and CSS3 styling with glassmorphism effects.
- **Build System:** Apache Maven is used to compile the Java code and package it into a `.war` file.
- **Deployment:** The project is fully containerized using a multi-stage **Docker** build. It compiles the app using the `maven:3.9-eclipse-temurin-17` image and hosts it on the `tomcat:9.0-jdk17` runtime image.

## 💻 Local Setup

If you wish to run this application locally using Docker, follow these steps:

1. Clone the repository:
   ```bash
   git clone https://github.com/ARYAN-SINGH-10/Largest-of-two-number.git
   ```
2. Navigate to the project directory:
   ```bash
   cd Largest-of-two-number
   ```
3. Build the Docker image:
   ```bash
   docker build -t largest-of-two-app .
   ```
4. Run the Docker container:
   ```bash
   docker run -d -p 8080:8080 largest-of-two-app
   ```
5. Open your browser and navigate to:
   ```
   http://localhost:8080
   ```
