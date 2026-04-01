# 8x8 Release Status Checker

A Spring Boot web application that checks the release status of Jira tickets (IS-*, IN-*, VCC-*) by querying Jira and Confluence APIs.

## Features

- OAuth2 authentication with Jira
- Fetch Jira ticket details (summary, status, fix versions)
- Search Confluence for release notes
- Determine if tickets have been released to production
- Clean, responsive web interface

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- Jira OAuth2 credentials
- Access to 8x8 Jira and Confluence instances

## Configuration

Create a `.env` file or set environment variables:

```bash
JIRA_CLIENT_ID=your-jira-client-id
JIRA_CLIENT_SECRET=your-jira-client-secret
JIRA_BASE_URL=https://agile.8x8.com
CONFLUENCE_BASE_URL=https://confluence.8x8.com
```

## Running the Application

1. Build the project:
```bash
mvn clean install
```

2. Run the application:
```bash
mvn spring-boot:run
```

Or with environment variables:
```bash
JIRA_CLIENT_ID=xxx JIRA_CLIENT_SECRET=yyy mvn spring-boot:run
```

3. Access the application at: `http://localhost:8080`

## Usage

1. Navigate to `http://localhost:8080`
2. Authenticate with your Jira credentials (OAuth2)
3. Enter one or more Jira ticket keys (comma or space separated)
   - Example: `IS-12345, IN-67890, VCC-11111`
4. Click "Check Release Status"
5. View the results showing:
   - Ticket summary and status
   - Fix versions
   - Whether released to production
   - Related Confluence pages
   - Release version and date (if found)

## Architecture

- **Controller**: `ReleaseController` - Handles web requests
- **Services**:
  - `JiraService` - Fetches Jira ticket data
  - `ConfluenceService` - Searches Confluence pages
  - `ReleaseStatusService` - Orchestrates release status checking
- **Models**: JiraIssue, ConfluencePage, ReleaseResult
- **Security**: OAuth2 authentication with Jira
- **Views**: Thymeleaf templates (index.html, result.html)

## API Endpoints

- `GET /` - Home page (login required)
- `GET /check` - Check page (after OAuth2 login)
- `POST /check` - Process ticket checking

## Technologies

- Spring Boot 3.2.5
- Spring Security with OAuth2 Client
- Spring WebFlux (for WebClient)
- Thymeleaf template engine
- Lombok
- Maven