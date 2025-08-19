public class Main {
    public static void main(String[] args) {
        CreditPaymentService calcMonthPay = new CreditPaymentService();
        int summ = 1000000;
        double yearPercent = 9.99;
        System.out.println("Ежемесячный платёж за год: "+ calcMonthPay.calculate(1, summ, yearPercent));
        System.out.println("Ежемесячный платёж за два: "+ calcMonthPay.calculate(2, summ, yearPercent));
        System.out.println("Ежемесячный платёж за три: "+ calcMonthPay.calculate(3, summ, yearPercent));

    }
}
