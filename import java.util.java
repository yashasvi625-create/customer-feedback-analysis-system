import java.util.Scanner;

// Feedback Class
class Feedback {
    private int score;
    private String comment;

    // Constructor
    public Feedback(int score, String comment) {
        this.score = score;
        this.comment = comment;
    }

    // Getter Methods
    public int getScore() {
        return score;
    }

    public String getComment() {
        return comment;
    }
}

// Analyzer Class
class Analyzer {

    // Calculate Average Rating
    public double calculateAverage(Feedback[] feedbacks) {
        int sum = 0;

        for (Feedback f : feedbacks) {
            sum += f.getScore();
        }

        return (double) sum / feedbacks.length;
    }

    // Display Sentiment using Switch-Case
    public void displaySentiment(double average) {

        int rating = (int) Math.round(average);

        System.out.printf("\nAverage Rating: %.2f\n", average);
        System.out.print("Customer Sentiment: ");

        switch (rating) {
            case 5:
                System.out.println("Excellent");
                break;

            case 4:
                System.out.println("Good");
                break;

            case 3:
                System.out.println("Average");
                break;

            case 2:
            case 1:
                System.out.println("Poor");
                break;

            default:
                System.out.println("Invalid Rating");
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== Customer Feedback Analysis System =====");

        System.out.print("Enter number of feedbacks: ");
        int n = sc.nextInt();
        sc.nextLine();

        Feedback[] feedbacks = new Feedback[n];

        // Input Feedback
        for (int i = 0; i < n; i++) {

            System.out.println("\nFeedback " + (i + 1));

            System.out.print("Enter Rating (1-5): ");
            int score = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Comment: ");
            String comment = sc.nextLine();

            feedbacks[i] = new Feedback(score, comment);
        }

        // Display Entered Feedback
        System.out.println("\n----- Customer Feedback -----");
        for (int i = 0; i < n; i++) {
            System.out.println("Feedback " + (i + 1));
            System.out.println("Rating : " + feedbacks[i].getScore());
            System.out.println("Comment: " + feedbacks[i].getComment());
            System.out.println();
        }

        // Analyze Feedback
        Analyzer analyzer = new Analyzer();

        double average = analyzer.calculateAverage(feedbacks);

        System.out.println("===== Analysis Result =====");
        analyzer.displaySentiment(average);

        sc.close();
    }
}