# Portfolio

A personal developer portfolio built with Java 21, Spring Boot 3, Thymeleaf, HTML, CSS and JavaScript.

## Requirements

- Java 21 (JDK)
- No Maven installation needed — the Maven Wrapper downloads Maven 3.9.9 on first use

## Run the application

In PowerShell, from the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080/ in your browser. Stop the server with `Ctrl+C`.

## Run the tests

```powershell
.\mvnw.cmd test
```

The suite contains unit tests (controller, services) and an integration test that boots the full Spring context.

## Build a jar

```powershell
.\mvnw.cmd clean package
java -jar target\portfolio-0.0.1-SNAPSHOT.jar
```

## Project structure

```
src/main/java/com/portfolio/
  PortfolioApplication.java          Application entry point
  controller/HomeController.java     Handles / and populates the page model
  model/                             Project and Skill classes
  service/                           ProjectService and SkillService (placeholder data)
  util/LinkSafety.java               Allows only safe http(s)/relative/# links in templates
src/main/resources/
  templates/index.html               Home page
  templates/fragments/               Reusable header and footer
  static/css/style.css               Styles
  static/js/main.js                  Client-side script
  static/resume.pdf                  Resume served at /resume.pdf (optional)
  application.properties             Server, profile and contact settings
src/test/java/com/portfolio/         Unit and integration tests
```

## Configure your content

Edit `src/main/resources/application.properties`:

- `app.profile.name`, `app.profile.tagline`, `app.profile.about`, `app.profile.about-detail`
- `app.profile.email`, `app.profile.phone`, `app.profile.github`, `app.profile.linkedin`
- `app.profile.resume-url` (`/resume.pdf` for a local file in `src/main/resources/static/`, or a full `https://...` URL)
- `app.profile.photo` (e.g. `/images/profile.png` from `src/main/resources/static/images/`, or a full `https://...` URL; leave blank to hide the portrait)

Project entries (title/description/tech/demo/GitHub links) live in `src/main/java/com/portfolio/service/ProjectService.java`. Skills live in `src/main/java/com/portfolio/service/SkillService.java`.

## Notes

- The contact section shows direct contact details (email/phone/social links) only.
- External links are rendered only when they use a safe `http(s)`/relative URL.