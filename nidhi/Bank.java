import java.util.Scanner;

public class Bank {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    String Firstname = "", Lastname = "", Gender = "";
    String Email = "", password = "", confirm_password = "";
    int Age = 0;
    long Mobileno = 0;
    double balance = 0;
    int mainexit = 1, exit = 1;

    while (mainexit == 1) {
      System.out.println("\nBANK ACCOUNT\n1. Create Account\n2. Login\n3. Exit");
      System.out.print("Enter the choice: ");
      int mainchoice = sc.nextInt();
      sc.nextLine(); // ✅ clear buffer

      switch (mainchoice) {

        case 1:
          System.out.print("Enter the firstname: ");
          Firstname = sc.nextLine();

          System.out.print("Enter the lastname: ");
          Lastname = sc.nextLine();

          System.out.print("Enter the age: ");
          Age = sc.nextInt();
          sc.nextLine(); // ✅ clear buffer

          System.out.print("Enter the gender: ");
          Gender = sc.nextLine();

          System.out.print("Enter the mobile number: ");
          Mobileno = sc.nextLong();
          sc.nextLine(); // ✅ clear buffer

          System.out.print("Enter the email: ");
          Email = sc.nextLine(); // ✅ FIXED

          System.out.print("Enter the password: ");
          password = sc.nextLine();

          System.out.print("Enter the confirm password: ");
          confirm_password = sc.nextLine();

          if (confirm_password.equals(password)) {
            System.out.println("Password matched successfully");
            System.out.println("Account created successfully");
          } else {
            System.out.println("Password does not match");
          }
          break;

        case 2:
          System.out.print("Enter your Email: ");
          String loginemail = sc.nextLine();

          if (loginemail.equals(Email)) {
            for (int chance = 3; chance > 0; chance--) {
              System.out.print("Enter your Password: ");
              String loginpassword = sc.nextLine();

              if (loginpassword.equals(password)) {
                System.out.println("Login successful");
                System.out.println("welcome " + Firstname + " " + Lastname);

                while (exit == 1) {
                  System.out.println("1. Deposit\n2. Withdrawl\n3. check balance\n4. Holder Details\n5. Logout");
                  System.out.print("Enter the choice: ");
                  int choice = sc.nextInt();
                  switch (choice) {
                    case 1:
                      System.out.print("Enter the amount to be deposited:- ");
                      double deposit = sc.nextDouble();
                      balance = balance + deposit;
                      System.out
                          .println("Deposit of " + deposit + " is sucessfull\nyour current balance is " + balance);
                      break;
                    case 2:
                      System.out.print("Enter the amount to be withdrawed:- ");
                      double withdrawl = sc.nextDouble();
                      if (balance > 0 && withdrawl < balance ) {
                        balance = balance - withdrawl;
                        System.out.println(
                            "Withdrawl of " + withdrawl + " is sucessfull\nyour current balance is " + balance);
                      } else {
                        System.out.println("Insufficient Balance");
                      }
                      break;
                    case 3:
                      System.out.println("your current balance is:- " + balance);
                      break;
                    case 4:
                      System.out.println("Holder details\nFirst Name - " + Firstname + "\nlast name - " + Lastname
                          + "\nage - " + Age + "\nmobile no. - " + Mobileno + "\ngender - " + Gender + "\nemail - "
                          + Email
                          + "\ncurrent balance - " + balance);
                      break;
                    case 5:
                      exit = 0;
                      System.out.println("You have been logged out");
                      break;
                    default:
                      System.out.println("Invalid choice");
                  }
                }
                break;
              } else {
                System.out.println(
                    "Password does not match. Attempts left: " + (chance - 1));
              }
            }
          } else {
            System.out.println("Account does not exist");
          }

          break;

        case 3:
          mainexit = 0;
          System.out.println("Exiting the bank");
          break;

        default:
       System.out.println("Invalid choice");
        }
    }
  
}
}