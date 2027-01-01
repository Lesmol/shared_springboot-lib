# Shared Spring Boot Library 📦

A collection of Spring Boot starters shared across my applications. Each starter is published separately to GitHub Packages, so an application only pulls in the ones it uses.

## 🚀 Features

* **Opt-In Starters**: Add the dependency and set `shared.<starter>.enabled=true`. Spring Boot auto-configuration sets up the beans.
* **Overridable**: An application can replace any bean by declaring its own.
* **Single Version**: `shared-bom` keeps every starter on the same version.
* **Templated Emails**: The mail starter renders HTML emails with Thymeleaf and sends them through Amazon SES.
* **CI/CD Pipeline**: GitHub Actions workflows test against Spring Boot 4.1 and 4.2, and publish snapshots or tagged releases, with a changelog, to GitHub Packages on a manual trigger.

## 🛠️ Tech Stack

* **Java:** 25
* **Framework:** Spring Boot 4.1 or later
* **Templates:** Thymeleaf
* **AWS SDK:** v2 (SES)
* **Build Tool:** Maven
* **Package Registry:** GitHub Packages
* **CI/CD:** GitHub Actions

## 🧩 Starters

| Starter | What it does |
|---|---|
| `shared-mail-spring-boot-starter` | Sends templated HTML emails through Amazon SES |

## 🏁 Getting Started

### 1. Authenticate with GitHub Packages 🔑

Create a **classic** personal access token with the `read:packages` scope, export it as `GITHUB_PACKAGES_TOKEN`, and add the server to `~/.m2/settings.xml`:

```xml
<settings>
  <servers>
    <server>
      <id>github</id>
      <username>Lesmol</username>
      <password>${env.GITHUB_PACKAGES_TOKEN}</password>
    </server>
  </servers>
</settings>
```

CI and Docker builds that use the library need a token too.

### 2. Add the library to your `pom.xml`

```xml
<repositories>
  <repository>
    <id>github</id>
    <url>https://maven.pkg.github.com/lesmol/shared_springboot-lib</url>
  </repository>
</repositories>

<dependencyManagement>
  <dependencies>
    <dependency>
      <groupId>io.github.lesmol</groupId>
      <artifactId>shared-bom</artifactId>
      <version>0.1.0</version>
      <type>pom</type>
      <scope>import</scope>
    </dependency>
  </dependencies>
</dependencyManagement>

<dependencies>
  <dependency>
    <groupId>io.github.lesmol</groupId>
    <artifactId>shared-mail-spring-boot-starter</artifactId>
  </dependency>
</dependencies>
```

## 📧 Mail Starter

### Configuration ⚙️

| Property | Required | Description |
|---|---|---|
| `shared.mail.enabled` | Yes | Set to `true` to switch the starter on. It is off by default |
| `shared.mail.from-address` | Yes, when enabled | The address emails are sent from. It must be verified in SES |

```yaml
shared:
  mail:
    enabled: true
    from-address: updates@your-domain.com
```

The AWS SDK reads its region and credentials from the environment, and needs the `ses:SendEmail` permission:

| Variable | Description |
|---|---|
| `AWS_REGION` | The region SES is set up in, such as `af-south-1` |
| `AWS_ACCESS_KEY_ID` | Your AWS access key (for local testing) |
| `AWS_SECRET_ACCESS_KEY` | Your AWS secret key (for local testing) |

### Sending an Email 📊

Inject `MailService` and build a request. Each call sends to one recipient, and throws a `SendEmailException` if it fails.

```java
mailService.sendTemplateEmail(MailRequest.builder()
        .to("someone@example.com")
        .subject("Market update")
        .template(MailTemplate.MARKET_REPORT)
        .variables(Map.of("title", "Weekly Market Insights", "stocks", stocks, "forex", forex))
        .build());
```

### Templates 🎨

| Template | Variables |
|---|---|
| `MARKET_REPORT` | `title` (text), `stocks` (list of `Stock`), `forex` (`Forex`) |

## 📂 Repository Structure

* **`shared-bom`**: The list of starters and versions that applications import.
* **`starters`**: One module per starter, with their common setup in `starters/pom.xml`.
* **`.github/workflows`**: The CI and release workflows.

## 💻 Local Development

| Command | What it does |
|---|---|
| `./mvnw verify` | Build and run the tests |
| `./mvnw verify -Dspring-boot.version=4.2.1` | Test against another Spring Boot version |
| `./mvnw install` | Install a snapshot locally, to try in another application |

## 🔨 Tools Used

[![My Skills](https://skillicons.dev/icons?i=aws,java,spring,maven,git,githubactions,html,css&perline=4)](https://skillicons.dev)
