package tech.vishal.random;

public class RandomPassword {

}
import java.security.SecureRandom;
import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class RandomPasswordAndEmailSender {

    private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL_CHARS = "!@#$%&*()-_=+";
    private static final String PASSWORD_ALLOW_BASE = CHAR_LOWER + CHAR_UPPER + DIGITS + SPECIAL_CHARS;
    private static final SecureRandom random = new SecureRandom();

    /**
     * Generate a secure random password.
     * @param length Length of password to generate.
     * @return random password string
     */
    public static String generateRandomPassword(int length) {
        if (length < 8) {
            throw new IllegalArgumentException("Password length should be at least 8 characters");
        }

        StringBuilder password = new StringBuilder(length);

        // Ensure password has at least one char from each category
        password.append(CHAR_LOWER.charAt(random.nextInt(CHAR_LOWER.length())));
        password.append(CHAR_UPPER.charAt(random.nextInt(CHAR_UPPER.length())));
        password.append(DIGITS.charAt(random.nextInt(DIGITS.length())));
        password.append(SPECIAL_CHARS.charAt(random.nextInt(SPECIAL_CHARS.length())));

        // Fill remaining with random chars from allowed base
        for (int i = 4; i < length; i++) {
            password.append(PASSWORD_ALLOW_BASE.charAt(random.nextInt(PASSWORD_ALLOW_BASE.length())));
        }

        // Shuffle the characters to avoid predictable sequences
        return shuffleString(password.toString());
    }

    private static String shuffleString(String input) {
        char[] array = input.toCharArray();
        for (int i = array.length - 1; i > 0; i--) {
            int index = random.nextInt(i + 1);
            // Simple swap
            char temp = array[index];
            array[index] = array[i];
            array[i] = temp;
        }
        return new String(array);
    }

    /**
     * Send email with the generated password to the user.
     * Configure SMTP settings accordingly.
     * 
     * @param recipientEmail recipient's email
     * @param password       the generated password to send
     * @throws MessagingException
     */
    public static void sendPasswordEmail(String recipientEmail, String password) throws MessagingException {
        // SMTP server info (CHANGE to your SMTP server config)
        final String username = "your_email@example.com";
        final String emailPassword = "your_email_password";
        final String host = "smtp.example.com";
        final int port = 587;

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true"); 
        props.put("mail.smtp.host", host);
        props.put("mail.smtp.port", String.valueOf(port));

        Session session = Session.getInstance(props,
          new javax.mail.Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, emailPassword);
            }
          });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(username));
        message.setRecipients(
          Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
        message.setSubject("Your Account Password");

        String emailContent = String.format(
            "Dear user,%n%nYour account has been created.%nYour temporary password is: %s%n%n" +
            "Please change your password after logging in.%n%nRegards,%nSupport Team",
            password);
        message.setText(emailContent);

        Transport.send(message);

        System.out.println("Email sent successfully to: " + recipientEmail);
    }

    // For demonstration: simulate user creation event
    public static void main(String[] args) {
        String userEmail = "user@example.com";

        String password = generateRandomPassword(12);
        System.out.println("Generated password: " + password);

        try {
            sendPasswordEmail(userEmail, password);
        } catch (MessagingException e) {
            System.err.println("Failed to send email: " + e.getMessage());
        }
    }
}

