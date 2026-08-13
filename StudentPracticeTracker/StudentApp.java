package StudentPracticeTracker;

import java.util.*;

class Student {
    String name;
    String courseName;
    int completedTopics;
    int questionsSolved;

    void setDetails(String name, String courseName) {
        this.name = name;
        this.courseName = courseName;
    }

    void setProgress(int completedTopics, int questionsSolved) {
        this.completedTopics = completedTopics;
        this.questionsSolved = questionsSolved;
    }

    void displayDetails() {
        System.out.println("Student Name:" + name);
        System.out.println("Course:" + courseName);

    }

    void displayProgress() {
        System.out.println("Completed Topics:" + completedTopics);
        System.out.println("Questions Solved:" + questionsSolved);

    }

    void addTopics(int numTopics) {
        completedTopics += numTopics;
        System.out.println("topics updated successfully");
        System.out.println("Total Completed Topics: " + completedTopics);

    }

    void addQuestions(int newSolved) {
        questionsSolved += newSolved;
        System.out.println("questions solved updated successfully");
        System.out.println("Total Questions Solved: " + questionsSolved);
    }

}

class StudentApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        String courseName;
        int completedTopics;
        int questionsSolved;

        System.out.println("=========================================");
        System.out.println("STUDENT PRACTICE TRACKER");
        System.out.println("=========================================");

        System.out.println("enter name");
        name = sc.next();

        System.out.println("enter course name");
        courseName = sc.next();

        System.out.println("enter no. of topics completed");
        completedTopics = sc.nextInt();

        System.out.println("enter no. of questions solved");
        questionsSolved = sc.nextInt();

        Student s1 = new Student();
        s1.setDetails(name, courseName);
        s1.setProgress(completedTopics, questionsSolved);

        while (true) {

            System.out.println("=========================================");
            System.out.println("MENU");
            System.out.println("=========================================");
            int choice;
            System.out.println("1. Display Status");
            System.out.println("2. Display Progress");
            System.out.println("3. Add Topics");
            System.out.println("4. Add Questions");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    s1.displayDetails();
                    break;
                case 2:
                    s1.displayProgress();
                    break;
                case 3:
                    System.out.println("how many new topics did you complete?");
                    System.out.println("enter the new topic completed");
                    int numTopics = sc.nextInt();
                    s1.addTopics(numTopics);
                    break;
                case 4:
                    System.out.println("how many new question did you solved");
                    System.out.println("enter the new question solved");
                    int newSolved = sc.nextInt();
                    s1.addQuestions(newSolved);
                    break;
                case 5:
                    System.out.println("Thankyou for using Student pratice tracker" + "\n" + "Keep practicing");
                    return;
                default:
                    System.out.println("Invalid choice");
                    System.out.println("please enter a value between 1 and 5");
                    break;
            }
        }

    }
}
