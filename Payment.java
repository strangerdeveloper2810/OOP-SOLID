public class Payment {

    // --- Interface: Payable ---
    interface Payable {
        void pay();
    }

    // --- Interface: Refundable ---
    interface Refundable {
        void refund(double amount);
    }

    // --- Abstract class for logging ---
    abstract static class AbstractPayment {
        protected void log(String message) {
            System.out.println("[LOG] " + message);
        }
    }

    // --- Credit Card ---
    static class CreditCardPayment extends AbstractPayment implements Payable, Refundable {
        @Override
        public void pay() {
            log("Credit card payment completed.");
        }

        @Override
        public void refund(double amount) {
            log("Refund of $" + amount + " to credit card processed.");
        }
    }

    // --- Paypal ---
    static class PaypalPayment extends AbstractPayment implements Payable, Refundable {
        @Override
        public void pay() {
            log("Paypal payment completed.");
        }

        @Override
        public void refund(double amount) {
            log("Refund of $" + amount + " to Paypal processed.");
        }
    }

    // --- Bank Transfer ---
    static class BankTransfer extends AbstractPayment implements Payable {
        @Override
        public void pay() {
            log("Bank transfer completed.");
        }
    }

    // --- Cash Payment ---
    static class CashPayment extends AbstractPayment implements Payable {
        @Override
        public void pay() {
            log("Cash payment completed.");
        }
    }

    // --- Main demo ---
    public static void main(String[] args) {
        Payable credit = new CreditCardPayment();
        credit.pay();

        Refundable refundCredit = (Refundable) credit;
        refundCredit.refund(50);

        Payable paypal = new PaypalPayment();
        paypal.pay();

        Payable bank = new BankTransfer();
        bank.pay();

        Payable cash = new CashPayment();
        cash.pay();  // No refund for cash
    }
}
