// SRP Practice Exercise — starter code. Refactor this so each responsibility
// (data, calculation, printing, saving, emailing) lives in its own class.
// See README.md in this folder for the full task and requirements.

class Calculator {
    public double calculateTotal(double[] itemPrices) {
        double total = 0;
        for (double price : itemPrices) {
            total += price;
        }
        return total;
    }
}

class Printer {

    public void printInvoice(String customerName, double[] itemPrices, double total) {
        System.out.println("Invoice for: " + customerName);
        for (double price : itemPrices) {
            System.out.println(" - $" + price);
        }
        System.out.println("Total: $" + total);
    }
}

class Storage {
    public void saveToFile(String filename) {
        System.out.println("Saving invoice to " + filename);
    }
}

class Mailer {
    public void emailInvoice(String emailAddress) {
        System.out.println("Emailing invoice to " + emailAddress);
    }
}

class Invoice {
    private String customerName;
    private double[] itemPrices;


    public Invoice(String customerName, double[] itemPrices) {
        this.customerName = customerName;
        this.itemPrices = itemPrices;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double[] getItemPrices() {
        return itemPrices;
    }

}

public class Starter {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Jane Doe", new double[] { 19.99, 42.50, 5.00 });
        Calculator calculator = new Calculator();
        Printer printer = new Printer();
        Storage storage = new Storage();
        Mailer mailer = new Mailer();

        double total = calculator.calculateTotal(invoice.getItemPrices());

        printer.printInvoice(invoice.getCustomerName(), invoice.getItemPrices(), total);

        storage.saveToFile("invoices.db");

        mailer.emailInvoice("user123@gmail.com");

    }
}
