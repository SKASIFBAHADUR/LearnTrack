    package com.airtribe.learntrack;

    import com.airtribe.learntrack.repository.CourseRepositoryImpl;
    import com.airtribe.learntrack.repository.EnrollmentRepositoryImpl;
    import com.airtribe.learntrack.repository.StudentRepositoryImpl;
    import com.airtribe.learntrack.service.CourseService;
    import com.airtribe.learntrack.service.EnrollmentService;
    import com.airtribe.learntrack.service.StudentService;
    import com.airtribe.learntrack.ui.CourseUI;
    import com.airtribe.learntrack.ui.EnrollmentUI;
    import com.airtribe.learntrack.ui.Students;

    import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Repositories
            StudentRepositoryImpl studentRepository = new StudentRepositoryImpl();
            CourseRepositoryImpl courseRepository = new CourseRepositoryImpl();
            EnrollmentRepositoryImpl enrollmentRepository = new EnrollmentRepositoryImpl();

            // Services
            StudentService studentService = new StudentService(studentRepository);
            CourseService courseService = new CourseService(courseRepository);
            EnrollmentService enrollmentService = new EnrollmentService(enrollmentRepository, studentRepository, courseRepository);

            // UI
            Students studentsUI = new Students(sc, studentService);
            CourseUI courseUI = new CourseUI(sc, courseService);
            EnrollmentUI enrollmentUI = new EnrollmentUI(sc, enrollmentService);

            while (true) {
                System.out.println("\n=== LearnTrack Menu ===");
                System.out.println("1) Student Management");
                System.out.println("2) Course Management");
                System.out.println("3) Enrollment Management");
                System.out.println("4) Exit");
                System.out.print("Choice: ");

                try {
                    String input = sc.nextLine();
                    if (input.trim().isEmpty()) continue;

                    int choice = Integer.parseInt(input);

                    switch (choice) {
                        case 1:
                            handleStudentMenu(sc, studentsUI);
                            break;
                        case 2:
                            handleCourseMenu(sc, courseUI);
                            break;
                        case 3:
                            handleEnrollmentMenu(sc, enrollmentUI);
                            break;
                        case 4:
                            System.out.println("Stopping server...");
                            return;
                        default:
                            System.out.println("Invalid choice. Try again.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                } catch (Exception e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }

        private static void handleStudentMenu(Scanner sc, Students studentsUI) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1) Add Student");
            System.out.println("2) View All Students");
            System.out.println("3) Find Student by ID");
            System.out.println("4) Deactivate Student");
            System.out.println("5) Update Student");
            System.out.print("Choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: studentsUI.takingInput(); break;
                    case 2: studentsUI.viewAllStudents(); break;
                    case 3: studentsUI.getStudentById(); break;
                    case 4: studentsUI.deActivateStudent(); break;
                    case 5: studentsUI.updateDetails(); break;
                    default: System.out.println("Invalid input");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }

        private static void handleCourseMenu(Scanner sc, CourseUI courseUI) {
            System.out.println("\n--- Course Menu ---");
            System.out.println("1) Add Course");
            System.out.println("2) View All Courses");
            System.out.println("3) Find Course by ID");
            System.out.println("4) Deactivate Course");
            System.out.println("5) Update Course");
            System.out.print("Choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: courseUI.addCourse(); break;
                    case 2: courseUI.viewAllCourses(); break;
                    case 3: courseUI.findCoursebyId(); break;
                    case 4: courseUI.deActivateCourse(); break;
                    case 5: courseUI.updateCourse(); break;
                    default: System.out.println("Invalid input");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }

        private static void handleEnrollmentMenu(Scanner sc, EnrollmentUI enrollmentUI) {
            System.out.println("\n--- Enrollment Menu ---");
            System.out.println("1) Enroll Student in Course");
            System.out.println("2) View All Enrollments");
            System.out.println("3) View Enrollment by Student ID");
            System.out.println("4) Update Enrollment Status");
            System.out.println("5) Update Enrollment Details");
            System.out.print("Choice: ");
            try {
                int choice = Integer.parseInt(sc.nextLine());
                switch (choice) {
                    case 1: enrollmentUI.enrollStudentInCourse(); break;
                    case 2: enrollmentUI.viewAllEnrollments(); break;
                    case 3: enrollmentUI.viewStudentEnrollById(); break;
                    case 4: enrollmentUI.updateStatus(); break;
                    case 5: enrollmentUI.updateEnrollmentDetails(); break;
                    default: System.out.println("Invalid input");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number.");
            }
        }
    }
