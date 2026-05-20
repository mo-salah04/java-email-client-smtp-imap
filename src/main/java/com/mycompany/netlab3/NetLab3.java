package com.mycompany.netlab3;

import jakarta.mail.Authenticator;
import jakarta.mail.Folder;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Store;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;
import java.util.Scanner;

public class NetLab3 {

    public static void main(String[] args) {
        // This lab uses smtp.dev as a test email service:
        // SMTP host: send.smtp.dev, IMAP host: imap.smtp.dev.
        // Add your own test email and password before running the program.
        String email = "";
        String pass = "";

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Choose one of the following options:");
            System.out.println("1 Sending an Email");
            System.out.println("2 Read the last Email");
            System.out.println("3 Quit");
            System.out.print("Enter The Choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                if (email.isBlank() || pass.isBlank()) {
                    System.out.println("Please set the email and password variables first.");
                    continue;
                }

                String to;
                do {
                    System.out.print("Enter the receiver email: ");
                    to = scanner.nextLine();
                } while (!isValidEmail(to));

                System.out.print("Enter the email subject: ");
                String subject = scanner.nextLine();
                System.out.print("Enter the email text: ");
                String text = scanner.nextLine();

                sendEmail(email, pass, to, subject, text);
            } else if (choice == 2) {
                if (email.isBlank() || pass.isBlank()) {
                    System.out.println("Please set the email and password variables first.");
                    continue;
                }

                readEmail(email, pass);
            } else if (choice == 3) {
                break;
            } else {
                System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        }
    }

    public static void sendEmail(String from, String pass, String to, String subject, String text) {
        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "send.smtp.dev");
        properties.put("mail.smtp.port", "587");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, pass);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setSubject(subject);
            message.setText(text);
            Transport.send(message);
            System.out.println("Message sent successfully.");
        } catch (Exception ex) {
            System.out.println("An error occurred while sending the message.");
            ex.printStackTrace();
        }
    }

    public static void readEmail(String from, String pass) {
        Properties properties = new Properties();
        properties.put("mail.imap.auth", "true");
        properties.put("mail.imap.ssl.enable", "true");
        properties.put("mail.imap.host", "imap.smtp.dev");
        properties.put("mail.imap.port", "993");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(from, pass);
            }
        });

        try (Store store = session.getStore("imaps")) {
            store.connect("imap.smtp.dev", from, pass);

            try (Folder emailFolder = store.getFolder("INBOX")) {
                emailFolder.open(Folder.READ_ONLY);
                Message[] messages = emailFolder.getMessages();

                if (messages.length == 0) {
                    System.out.println("Inbox is empty.");
                    return;
                }

                Message lastMessage = messages[messages.length - 1];
                System.out.println("Subject: " + lastMessage.getSubject());
                System.out.println("Body: " + lastMessage.getContent());
            }
        } catch (Exception ex) {
            System.out.println("An error occurred while reading the message.");
            ex.printStackTrace();
        }
    }

    public static boolean isValidEmail(String email) {
        boolean valid = email != null
                && email.contains("@")
                && email.contains(".")
                && email.indexOf("@") < email.lastIndexOf(".");

        if (!valid) {
            System.out.println("Invalid email format. Please try again.");
        }

        return valid;
    }
}
