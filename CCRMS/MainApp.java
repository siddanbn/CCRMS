package Project1;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        UserDAO userDAO = new UserDAO();
        OfficerDAO officerDAO = new OfficerDAO();
        CategoryDAO categoryDAO = new CategoryDAO();
        ComplaintDAO complaintDAO = new ComplaintDAO();

        User loggedUser = null;
        int ch;

        do {

            System.out.println("\n===== CYBER CRIME RECORD MANAGEMENT SYSTEM =====");
            System.out.println("-----------------------------------------------");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Add Officer (Admin)");
            System.out.println("4. Add Category (Admin)");
            System.out.println("5. File Complaint (User)");
            System.out.println("6. View Complaints");
            System.out.println("7. Exit");
            System.out.println("-----------------------------------------------");
            System.out.print("Enter your choice: ");

            ch = Integer.parseInt(sc.nextLine());

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String n = sc.nextLine();

                    System.out.print("Password: ");
                    String p = sc.nextLine();

                    System.out.print("Role (ADMIN/USER): ");
                    String r = sc.nextLine();

                    System.out.print("Email: ");
                    String e = sc.nextLine();

                    userDAO.register(new User(n, p, r, e));
                    break;

                case 2:
                    System.out.print("Username: ");
                    String un = sc.nextLine();

                    System.out.print("Password: ");
                    String pw = sc.nextLine();

                    loggedUser = userDAO.login(un, pw);

                    if (loggedUser != null)
                        System.out.println("✅ Login Successful");
                    else
                        System.out.println("❌ Login Failed");

                    break;

                case 3:
                    System.out.print("Officer Name: ");
                    String on = sc.nextLine();

                    System.out.print("Department: ");
                    String d = sc.nextLine();

                    officerDAO.addOfficer(new Officer(on, d));
                    break;

                case 4:
                    System.out.print("Category Name: ");
                    String cn = sc.nextLine();

                    categoryDAO.addCategory(new Category(cn));
                    break;

                case 5:
                    System.out.print("Category ID: ");
                    int cid = Integer.parseInt(sc.nextLine());

                    System.out.print("Officer ID: ");
                    int oid = Integer.parseInt(sc.nextLine());

                    System.out.print("Complaint Description: ");
                    String desc = sc.nextLine();

                    complaintDAO.addComplaint(
                            new Complaint(loggedUser.getId(), cid, oid, desc));

                    break;

                case 6:
                    complaintDAO.viewComplaints();
                    break;

                case 7:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (ch != 7);

        sc.close();
    }
}