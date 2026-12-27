// Letsukuma Michael Seyram, 22494047, Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lecture moved to 2pm"));
        service.add(new SmsNotification("0209876543", "Exam reminder. ".repeat(12)));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your results are now available on the portal"));
        service.add(new EmailNotification("kofi.ug.edu.gh", "Fees reminder"));
        service.add(new PushNotification("tok_abc12345", "Assignment due tonight"));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-05 09:00");
    }
}