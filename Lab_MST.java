import java.util.*;

class EmptyStudentListException extends Exception {
    public EmptyStudentListException(String message) {
        super(message);
    }
}

class StudentList {
    private List<String> students = new ArrayList<>();

    // Add a student
    public void addStudent(String name) {
        students.add(name);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public void displayStudents() throws EmptyStudentListException {
        if (students.isEmpty()) {
            throw new EmptyStudentListException("Student list is empty!");
        }
        Collections.sort(students);
        System.out.println("Sorted names: " + students);
    }
}

class AverageCalculator {
    public void calculateAverage() {
        ArrayList<Integer> numbers = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers (type 'done' to finish):");

        while (true) {
            String input = sc.next();
            if (input.equalsIgnoreCase("done")) {
                break;
            }
            try {
                int num = Integer.parseInt(input);
                numbers.add(num);
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input, please enter a valid integer.");
            }
        }

        try {
            if (numbers.size() == 0) {
                throw new ArithmeticException("List is empty, cannot calculate average.");
            }
            int sum = 0;
            for (int num : numbers) {
                sum += num;
            }
            double avg = (double) sum / numbers.size();
            System.out.println("Average: " + avg);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentList sl = new StudentList();
        AverageCalculator ac = new AverageCalculator();

        while (true) {
            System.out.println("\n==== MENU ====");
            System.out.println("1. Manage Student List");
            System.out.println("2. Calculate Average of Numbers");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Student List Menu ---");
                    System.out.println("1. Add Student");
                    System.out.println("2. Remove Student");
                    System.out.println("3. Display Students");
                    System.out.print("Enter your choice: ");
                    int ch = sc.nextInt();
                    sc.nextLine(); 

                    if (ch == 1) {
                        System.out.print("Enter name to add: ");
                        String name = sc.nextLine();
                        sl.addStudent(name);
                    } else if (ch == 2) {
                        System.out.print("Enter name to remove: ");
                        String name = sc.nextLine();
                        sl.removeStudent(name);
                    } else if (ch == 3) {
                        try {
                            sl.displayStudents();
                        } catch (EmptyStudentListException e) {
                            System.out.println("Error: " + e.getMessage());
                        }
                    } else {
                        System.out.println("Invalid choice!");
                    }
                    break;

                case 2:
                    ac.calculateAverage();
                    break;

                case 3:
                    System.out.println("Exiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
