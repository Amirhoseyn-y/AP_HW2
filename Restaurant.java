public class Restaurant {

    abstract static class Person {
        private String name;
        private String phoneNumber;

        public Person(String name, String phoneNumber) {
            this.name = name;
            this.phoneNumber = phoneNumber;
        }

        public String getName() { return name; }
        public String getPhoneNumber() { return phoneNumber; }

        public void setName(String name) { this.name = name; }
        public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

        public abstract String getInfo();
    }

    static class Customer extends Person {
        private static int counter = 1;
        private String customerId;
        private int loyaltyPoints;

        public Customer(String name, String phone) {
            super(name, phone);
            customerId = "C" + format(counter);
            counter++;
            loyaltyPoints = 0;
        }

        private String format(int n) {
            if(n<10) return "00" + n;
            if(n<100) return "0" + n;
            return "" + n;
        }

        public void addLoyaltyPoints(double total) {
            if(total > 1000000) loyaltyPoints += 2;
            else if(total > 500000) loyaltyPoints += 1;
        }

        public double getDiscount() {
            if(loyaltyPoints > 5) return 0.10;
            if(loyaltyPoints > 3) return 0.05;
            return 0;
        }

        public int getLoyaltyPoints() { return loyaltyPoints; }
        public String getCustomerId() { return customerId; }

        @Override
        public String getInfo() {
            return "ID: " + customerId + ", Name: " + getName() + ", Phone: " + getPhoneNumber() + ", Loyalty Points: " + loyaltyPoints;
        }
    }

    static class Employee extends Person {
        private static int counter = 1;
        private String employeeId;
        private String position;
        private double salary;
        private int hoursWorked;

        public Employee(String name, String phone, String position, double salary) {
            super(name, phone);
            this.position = position;
            this.salary = salary;
            this.hoursWorked = 0;
            this.employeeId = "E" + format(counter);
            counter++;
        }

        private String format(int n) {
            if(n<10) return "00" + n;
            if(n<100) return "0" + n;
            return "" + n;
        }

        public void addHoursWorked(int h) {
            hoursWorked += h;
        }

        public double calculateSalary() {
            if(hoursWorked <= 160) return salary;
            int overtime = hoursWorked - 160;
            double extra = ((salary * 1.5) / 160) * overtime;
            return salary + extra;
        }

        @Override
        public String getInfo() {
            return "ID: " + employeeId + ", Name: " + getName() + ", Phone: " + getPhoneNumber() + ", Position: " + position + ", HoursWorked: " + hoursWorked;
        }
    }

    abstract static class MenuItem {
        private static int counter = 1;
        private int itemId;
        private String name;
        private double price;
        private String category;

        public MenuItem(String name, double price, String category) {
            this.itemId = counter;
            counter++;
            this.name = name;
            this.price = price;
            this.category = category;
        }

        public int getItemId() { return itemId; }
        public String getName() { return name; }
        public double getPrice() { return price; }
        public String getCategory() { return category; }

        public abstract String getDetails();
    }

    static class Food extends MenuItem {
        private String spiceLevel;
        private int preparationTime;

        public Food(String name, double price, String spiceLevel, int prep) {
            super(name, price, "food");
            this.spiceLevel = spiceLevel;
            this.preparationTime = prep;
        }

        public String getDetails() {
            return "ID: " + getItemId() + ", Name: " + getName() + ", Price: " + getPrice() + ", Category: food" + ", Spice: " + spiceLevel + ", Preparation Time: " + preparationTime + "min";





        }
    }

    static class Beverage extends MenuItem {
        private String size;
        private String temperature;

        public Beverage(String name, double price, String size, String temperature) {
            super(name, price, "beverage");
            this.size = size;
            this.temperature = temperature;
        }

        public String getDetails() {
            return "ID: " + getItemId() + ", Name: " + getName() + ", Price: " + getPrice() + ", Category: Beverage" + ", Size: " + size + ", Temperature: " + temperature;
        }
    }


    static class Order {
        private static int counter = 1;
        private int orderId;
        private Customer customer;
        private MenuItem[] items;
        private int itemCount;
        private double totalAmount;

        public Order(Customer customer, int max) {
            this.customer = customer;
            items = new MenuItem[max];
            itemCount = 0;
            orderId = counter;
            counter++;
        }

        public void addItem(MenuItem m) {
            if(itemCount < items.length) {
                items[itemCount] = m;
                itemCount++;
            }
        }

        public void calculateTotal() {
            double sum=0;
            int i=0;
            while(i<itemCount) {
                sum += items[i].getPrice();
                i++;
            }

            customer.addLoyaltyPoints(sum);
            double dis = customer.getDiscount();
            totalAmount = sum-(sum*dis);
        }

        public String getOrderSummary() {
            String s = "Order ID: " + orderId + ", Customer: " + customer.getName()
                    + ", Total Amount: " + (long)totalAmount + "\nItems: ";

            for(int i=0; i< itemCount; i++) {
                s += items[i].getName();
                if(i < itemCount-1) s += " - ";
            }
            return s;
        }
    }


    public static void main(String[] args) {

        Employee[] employees = new Employee[3];
        employees[0] = new Employee("Ali", "09111111111", "chef", 12000000);
        employees[1] = new Employee("Sara", "09122222222", "accountant", 10000000);
        employees[2] = new Employee("Reza", "09133333333", "waiter", 8000000);

        employees[0].addHoursWorked(178);
        employees[1].addHoursWorked(165);
        employees[2].addHoursWorked(200);

        Customer[] customers = new Customer[5];
        customers[0] = new Customer("Ahmad", "09011111111");
        customers[1] = new Customer("Mahdi", "09022222222");
        customers[2] = new Customer("Sina", "09033333333");
        customers[3] = new Customer("Maryam", "09044444444");
        customers[4] = new Customer("Parsa", "09055555555");

        MenuItem[] menu = new MenuItem[6];
        menu[0] = new Food("Pizza", 400000, "Medium", 25);
        menu[1] = new Food("Burger", 350000, "Mild", 15);
        menu[2] = new Beverage("Tea", 60000, "Large", "hot");
        menu[3] = new Beverage("Soda", 50000, "Medium", "cold");
        menu[4] = new Food("Kebab", 500000, "Spicy", 30);
        menu[5] = new Beverage("Coffee", 120000, "Small", "hot");

        int ci = 0;
        while(ci < customers.length) {
            int count=0;
            while(count< 3) {
                Order o = new Order(customers[ci], 3);
                o.addItem(menu[(int)(Math.random()*6)]);
                o.addItem(menu[(int)(Math.random()*6)]);
                o.addItem(menu[(int)(Math.random()*6)]);
                o.calculateTotal();
                System.out.println(o.getOrderSummary());
                System.out.println("------------------");
                count++;
            }
            ci++;
        }

        Customer best = customers[0];
        for(int i= 1; i< customers.length; i++) {
            if(customers[i].getLoyaltyPoints() > best.getLoyaltyPoints())
                best = customers[i];
        }
        System.out.println("MOST LOYAL CUSTOMER:");
        System.out.println(best.getInfo());

        System.out.println("EMPLOYEES:");
        for(int i= 0; i< employees.length; i++) {
            System.out.println(employees[i].getInfo()
                    + ", Final Salary: " + (long)employees[i].calculateSalary());
        }

        System.out.println("CUSTOMERS:");
        for(int i= 0; i< customers.length; i++) {
            System.out.println(customers[i].getInfo());
        }

        System.out.println("MENU ITEMS:");
        for(int i= 0; i< menu.length; i++) {
            System.out.println(menu[i].getDetails());
        }
    }
}