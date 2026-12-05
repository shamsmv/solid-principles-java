// SRP Practice Exercise — starter code. Refactor this so each responsibility
// (data, calculation, printing, saving, emailing) lives in its own class.
// See README.md in this folder for the full task and requirements.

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
class InvoiceCalculator {
    public double calculateTotal(Invoice invoice) {
        double total = 0;
        for (double price : invoice.getItemPrices()) {
            total += price;
        }
        return total;
    }
}
class InvoicePrinter {
    public void printInvoice(Invoice invoice) {
        System.out.println("Invoice for: " + invoice.getCustomerName());
        for (double price : invoice.getItemPrices()) {
            System.out.println(" - $" + price);
        }
        InvoiceCalculator total = new InvoiceCalculator();
        System.out.println("Total: $" + total.calculateTotal(invoice));
    }
}
class InvoiceRepository {
    public void saveToFile(Invoice invoice, String filename) {
        System.out.println("Saving invoice to " + filename);
    }
}
class InvoiceEmailService{
    public void emailInvoice(Invoice invoice, String emailAddress) {
        System.out.println("Emailing invoice to " + emailAddress);
    }
}

public class Starter {
    public static void main(String[] args) {
        Invoice invoice = new Invoice("Jane Doe", new double[] { 19.99, 42.50, 5.00 });
        InvoicePrinter print = new InvoicePrinter();
        InvoiceRepository repo = new InvoiceRepository();
        InvoiceEmailService email = new InvoiceEmailService();

        print.printInvoice(invoice);
        repo.saveToFile(invoice,"invoice-001.txt");
        email.emailInvoice(invoice,"jane@example.com");

    }
}
