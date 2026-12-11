# Raju Azure – Java Spring Boot Website

A starter website built with **Java 17, Spring Boot, Thymeleaf and Maven**.

## Included pages
- Home page with brand logo and training overview
- About
- Services
- Courses / Products
- Payment information page (demo only; no payment processing)
- Videos and document links
- Student success / testimonials
- Contact page with a demo enquiry form

## Prerequisites
- JDK 17 or later
- Maven 3.6+ (or use your IDE's Maven support)

## Run locally
From the project root:

```bash
mvn spring-boot:run
```

Open: http://localhost:8080

Build an executable JAR:

```bash
mvn clean package
java -jar target/raju-azure-website-1.0.0.jar
```

## Before publishing
Search the project for the following sample values and replace them:
- `+91-XXXXXXXXXX` – your official phone / WhatsApp number
- `your-email@example.com` – your official email
- `Add your complete training centre address...` – your full address
- YouTube, Google Drive, Instagram, Facebook and LinkedIn links – your official URLs
- Payment page UPI placeholder – your verified business UPI ID and payment instructions
- Course fees, duration, syllabus and batch dates
- Student testimonial placeholders – use genuine testimonials only after obtaining permission

The home page currently displays **258+ learners supported into job opportunities** as an editable statistic. Verify/update this number before publishing.

## Important production notes
- The contact form currently displays a demo confirmation only. It does not send email or persist messages. Connect it to an email service, CRM or database before production.
- The payment page is informational only. Do not collect card numbers, UPI PINs or banking credentials in this application. If you add online payments, use a reputable payment gateway and verify payment status server-side using signed webhooks.
- Add HTTPS, input validation, spam protection, privacy policy, terms and secure hosting before going live.
- Update the sample social/resource links and verify every external URL.

## Docker (optional)
Build the app JAR first, then create a Dockerfile such as:

```dockerfile
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/raju-azure-website-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Then:

```bash
docker build -t rajuazure/website:v1 .
docker run --rm -p 8080:8080 rajuazure/website:v1
```
