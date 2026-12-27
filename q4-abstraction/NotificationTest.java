// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 4: Abstraction (Student Notification Service) - test program

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, the end of semester examination timetable has been published. "
                + "Please check your exam dates, times and venues on the student portal, "
                + "and report any clashes to the faculty office before Friday.";
        System.out.println("Long SMS length: " + longMessage.length() + " characters");

        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm"));
        service.add(new SmsNotification("0209876543", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment results are now available"));
        service.add(new PushNotification("tok_abc12345", "Library closes at 8pm today"));

        // These have invalid recipients
        service.add(new SmsNotification("12345", "This should fail"));
        service.add(new EmailNotification("ama.mensah@gmail", "This should fail"));
        service.add(new PushNotification("tok_123", "This should fail"));

        System.out.println("--- Send all ---");
        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);

        System.out.println("--- Schedule all ---");
        service.scheduleAll("2027-01-10 08:00");
    }
}
