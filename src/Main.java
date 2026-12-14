import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Scanner;
import dao.*;
import model.*;
import service.UQuestService;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static StudentDAO studentDAO = new StudentDAO();
    private static QuestDAO questDAO = new QuestDAO();
    private static RewardDAO rewardDAO = new RewardDAO();
    private static ProgressDAO progressDAO = new ProgressDAO();
    private static UQuestService service = new UQuestService();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== UQUEST ==========");
            System.out.println("1. Register Student\n2. View Student\n3. Update Student\n4. View Quests\n" +
                    "5. Complete Quest\n6. View Rewards\n7. Redeem Reward\n8. Leaderboard\n9. Student Progress\n0. Exit");
            choice = readInt("Enter choice: ");
            try {
                switch (choice) {
                    case 1: registerStudent(); break;
                    case 2: viewStudent(); break;
                    case 3: updateStudent(); break;
                    case 4: viewQuests(); break;
                    case 5: completeQuest(); break;
                    case 6: viewRewards(); break;
                    case 7: redeemReward(); break;
                    case 8: leaderboard(); break;
                    case 9: studentProgress(); break;
                    case 0: System.out.println("Thank you for using UQuest!"); break;
                    default: System.out.println("Invalid choice.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        } while (choice != 0);
    }

    private static void registerStudent() throws SQLException {
        String roll = readText("Enter roll number: ").trim();
        String name = readText("Enter name: ").trim();
        String course = readText("Enter course: ").trim();
        String email = readText("Enter email: ").trim();
        int sem = readInt("Enter semester: ");
        if (roll.isEmpty() || name.isEmpty() || course.isEmpty() || !email.contains("@") || sem < 1 || sem > 12) {
            System.out.println("Please enter valid details.");
            return;
        }
        studentDAO.addStudent(new Student(roll, name, course, email, sem, 0));
        System.out.println("Student registered successfully.");
    }

    private static Student askStudent() throws SQLException {
        String roll = readText("Enter roll number: ").trim();
        Student student = studentDAO.getStudent(roll);
        if (student == null) System.out.println("Student not found. Register first.");
        return student;
    }

    private static void viewStudent() throws SQLException {
        Student student = askStudent();
        if (student != null) student.display();
    }

    private static void updateStudent() throws SQLException {
        Student student = askStudent();
        if (student == null) return;
        String name = readText("Enter new name: ").trim();
        String course = readText("Enter new course: ").trim();
        int semester = readInt("Enter new semester: ");
        if (name.isEmpty() || course.isEmpty() || semester < 1 || semester > 12) {
            System.out.println("Invalid details.");
            return;
        }
        studentDAO.updateStudent(student.getRollNo(), name, course, semester);
        System.out.println("Profile updated successfully.");
    }

    private static void viewQuests() throws SQLException {
        System.out.println("\n------ AVAILABLE QUESTS ------");
        ArrayList<Quest> quests = questDAO.getAllQuests();
        if (quests.isEmpty()) System.out.println("No active quests available.");
        for (Quest quest : quests) quest.display();
    }

    private static void completeQuest() throws SQLException {
        Student student = askStudent();
        if (student == null) return;
        viewQuests();
        int id = readInt("Enter quest ID: ");
        service.completeQuest(student.getRollNo(), id);
    }

    private static void viewRewards() throws SQLException {
        System.out.println("\n------ REWARD STORE ------");
        ArrayList<Reward> rewards = rewardDAO.getAllRewards();
        if (rewards.isEmpty()) System.out.println("No active rewards available.");
        for (Reward reward : rewards) reward.display();
    }

    private static void redeemReward() throws SQLException {
        Student student = askStudent();
        if (student == null) return;
        viewRewards();
        int id = readInt("Enter reward ID: ");
        service.redeemReward(student.getRollNo(), id);
    }

    private static void leaderboard() throws SQLException {
        System.out.println("\n------ UQUEST LEADERBOARD ------");
        ArrayList<Student> students = studentDAO.getLeaderboard();
        int rank = 1;
        for (Student student : students) {
            System.out.println(rank++ + ". " + student.getRollNo() + " | " + student.getName() + " | " + student.getXp() + " XP");
        }
    }

    private static void studentProgress() throws SQLException {
        Student student = askStudent();
        if (student == null) return;
        student.display();
        System.out.println("\n------ COMPLETED QUESTS ------");
        progressDAO.showCompletedQuests(student.getRollNo());
    }

    private static String readText(String message) {
        System.out.print(message);
        return sc.nextLine();
    }

    private static int readInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
