import java.util.ArrayList;
import java.util.Scanner;

public class BankApp {

    static class User {
        private String username;
        private String password;
        private String fullName;
        private String phoneNumber;
        private String email;
        private String cardNumber;
        private double balance;

        public User(String username, String password, String fullName, String phoneNumber, String email, String cardNumber) {
            this.username = username;
            this.password = password;
            this.fullName = fullName;
            this.phoneNumber = phoneNumber;
            this.email = email;
            this.cardNumber = cardNumber;
            this.balance = 0;
        }

        public String getUsername() { return username; }
        public String getPassword() { return password; }
        public String getCardNumber() { return cardNumber; }
        public double getBalance() { return balance; }
        public void deposit(double amount) { balance += amount; }
        public boolean withdraw(double amount) {
            if (balance>=amount) {
                balance-=amount;
                return true;
            }
            else return false;
        }
    }

    static ArrayList<User> users = new ArrayList<>();
    static User loggedInUser = null;

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        while(true) {
            String line = scn.nextLine().trim();
            if(line.equals("")) continue;
            String[] parts = line.split(" ");
            String cmd = parts[0];

            switch(cmd) {
                case "register":
                    handleRegister(parts);
                    break;
                case "login":
                    handleLogin(parts);
                    break;
                case "show":
                    if(parts.length>1 && parts[1].equals("balance")) handleShowBalance();
                    else System.out.println("Error: Unknown command.");
                    break;
                case "deposit":
                    handleDeposit(parts);
                    break;
                case "withdraw":
                    handleWithdraw(parts);
                    break;
                case "transfer":
                    handleTransfer(parts);
                    break;
                case "logout":
                    handleLogout();
                    break;
                case "exit":
                    System.out.println("Goodbye!");
                    scn.close();
                    return;
                default:
                    System.out.println("Error: Unknown command.");
            }
        }
    }

    static void handleRegister(String[] parts) {
        if(parts.length < 6) {
            System.out.println("Error: Invalid register command.");
            return;
        }
        String username = parts[1];
        String password = parts[2];
        String fullName = parts[3];
        String phone = parts[4];
        String email = parts[5];

        for(User u : users) {
            if(u.getUsername().equals(username)) {
                System.out.println("Error: username already exists.");
                return;
            }
        }
        if(!isValidPhone(phone)) {
            System.out.println("Error: Invalid phone number.");
            return;
        }
        if(!isValidEmail(email)) {
            System.out.println("Error: Invalid email.");
            return;
        }
        if(!isValidPassword(password)) {
            System.out.println("Error: Invalid password.");
            return;
        }
        String card = generateCardNumber();

        User u = new User(username, password, fullName, phone, email, card);
        users.add(u);
        System.out.println("Registered successfully.");
        System.out.println("Assigned card number: " + card);
    }

    static void handleLogin(String[] parts) {
        if(parts.length<3) {
            System.out.println("Error: Invalid login command.");
            return;
        }
        if(loggedInUser != null) {
            System.out.println("Error: Another user already logged in.");
            return;
        }
        String username = parts[1];
        String password = parts[2];
        for(User u : users) {
            if(u.getUsername().equals(username) && u.getPassword().equals(password)) {
                loggedInUser = u;
                System.out.println("Login successful.");
                return;
            }
        }
        System.out.println("Error: Invalid username or password.");
    }

    static void handleShowBalance() {
        if(loggedInUser==null) {
            System.out.println("Error: You should login first.");
            return;
        }
        System.out.println("Current balance: " + loggedInUser.getBalance());
    }

    static void handleDeposit(String[] parts) {
        if(loggedInUser==null) {
            System.out.println("Error: You should login first.");
            return;
        }
        if(parts.length<2) {
            System.out.println("Error: Invalid deposit command.");
            return;
        }
        double amount = Double.parseDouble(parts[1]);
        loggedInUser.deposit(amount);
        System.out.println("Deposit successful. Current balance: " + loggedInUser.getBalance());
    }

    static void handleWithdraw(String[] parts) {
        if(loggedInUser==null) {
            System.out.println("Error: You should login first.");
            return;
        }
        if(parts.length<2) {
            System.out.println("Error: Invalid withdraw command.");
            return;
        }
        double amount = Double.parseDouble(parts[1]);
        if(loggedInUser.withdraw(amount)) {
            System.out.println("Withdrawal successful. Current balance: " + loggedInUser.getBalance());
        }
        else {
            System.out.println("Error: insufficient balance.");
        }
    }

    static void handleTransfer(String[] parts) {
        if(loggedInUser==null) {
            System.out.println("Error: You should login first.");
            return;
        }
        if(parts.length<3) {
            System.out.println("Error: Invalid transfer command.");
            return;
        }
        String destCard = parts[1];
        double amount = Double.parseDouble(parts[2]);
        User target = null;
        for(User u : users) {
            if(u.getCardNumber().equals(destCard)) {
                target = u;
                break;
            }
        }
        if(target==null) {
            System.out.println("Error: Invalid card number.");
            return;
        }
        if(loggedInUser.withdraw(amount)) {
            target.deposit(amount);
            System.out.println("Transferred successfully.");
        }else {
            System.out.println("Error: insufficient balance.");
        }
    }

    static void handleLogout() {
        if(loggedInUser==null) {
            System.out.println("Error: No user is currently logged in.");
            return;
        }
        loggedInUser = null;
        System.out.println("Logout successful.");
    }

    static boolean isValidPhone(String phone) {
        if(phone.length()!=11 || !phone.startsWith("09")) return false;
        for(int i=0;i<phone.length();i++) {
            if(!Character.isDigit(phone.charAt(i))) return false;
        }
        return true;
    }

    static boolean isValidEmail(String email) {
        int at = email.indexOf("@");
        if(at<=0) return false;
        if(!email.endsWith("aut.com")) return false;
        return true;
    }

    static boolean isValidPassword(String pw) {
        if(pw.length()<8) return false;
        boolean hasUpper=false, hasLower=false, hasDigit=false, hasSpecial=false;
        for(int i=0;i<pw.length();i++) {
            char c=pw.charAt(i);
            if(Character.isUpperCase(c)) hasUpper=true;
            else if(Character.isLowerCase(c)) hasLower=true;
            else if(Character.isDigit(c)) hasDigit=true;
            else if(c=='@'||c=='!'||c=='&'||c=='$'||c=='؟') hasSpecial=true;
        }
        return hasUpper && hasLower && hasDigit && hasSpecial;
    }

    static String generateCardNumber() {
        String card;
        while(true) {
            long rand = (long)(Math.random()*1_0000_0000_0000L);
            card = "6037" + String.format("%012d", rand);
            boolean exists=false;
            for(User u : users) {
                if(u.getCardNumber().equals(card)) {
                    exists=true;
                    break;
                }
            }
            if(!exists) {
                break;
            }
        }
        return card;
    }
}
