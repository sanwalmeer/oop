package lib;

public interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing Credit Card payment of $" + amount + " using Card Number: " + cardNumber);
    }
}

class PayPalPayment implements Payment {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment of $" + amount + " using Email: " + email);
    }
}

class BankTransferPayment implements Payment {
    private String accountNumber;

    public BankTransferPayment(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Processing Bank Transfer payment of $" + amount + " from Account Number: " + accountNumber);
    }
}

class PaymentSystem {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment("82204-5678-9012-3456");
        Payment paypal = new PayPalPayment("sanwal@gmail.com");
        Payment bankTransfer = new BankTransferPayment("ACC123456789");

        creditCard.pay(100.50);
        paypal.pay(250.75);
        bankTransfer.pay(500.00);
    }
}
