# Network Lab 3 - Email Client

This Java Maven project demonstrates sending and reading email using Jakarta Mail. It uses the `smtp.dev` test email service.

## Important Security Note

The GitHub version does **not** include real email credentials. In `NetLab3.java`, set these variables before running locally:

```java
String email = "";
String pass = "";
```

Do not commit real email addresses or passwords to GitHub.

## Email Service Used

The code is configured for `smtp.dev`:

- SMTP host: `send.smtp.dev`
- SMTP port: `587`
- IMAP host: `imap.smtp.dev`
- IMAP port: `993`

## Features

- Send an email to a receiver address.
- Read the latest email from the inbox.
- Validate receiver email format before sending.

## Code Review Fixes

- Removed the hardcoded test email and password from the source code.
- Removed commented sample email variables that contained sensitive-style information.
- Added a clear comment explaining that `smtp.dev` is the web/service used.
- Added checks that stop sending/reading until credentials are filled locally.
- Improved resource handling using `try-with-resources`.
- Improved error messages and input validation.
- Removed generated Maven `target/` files from the GitHub version.

## Run

```bash
mvn clean compile
mvn exec:java
```

## Screenshots

Screenshots are included in `docs/screenshots/`.
