public class CreditPaymentService{

        public int calculate (int years, int summ, double percentYear) {
            double percentMonth = percentYear / 100 / 12;
            int months = years * 12;
            double coefficient = (Math.pow( 1 + percentMonth, months) * percentMonth) / (Math.pow( 1 + percentMonth, months) - 1);
        return (int)(summ * coefficient );
    }
}
