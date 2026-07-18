public class Cashier {
    public void calculatePayment(double amount) {
        System.out.println("Full payment received: " + amount + " AZN");
    }

    public void calculatePayment(double amount, int numberOfMonths) {
        if (numberOfMonths <= 0) {
            System.out.println("Number of months must be greater than 0!");
            return;
        }
        double monthlyPayment = amount / numberOfMonths;
        System.out.println("Installment payment: " + String.format("%.2f", monthlyPayment) + " AZN will be paid each month");
        System.out.println("Total of " + numberOfMonths + " months payment");
    }
}
