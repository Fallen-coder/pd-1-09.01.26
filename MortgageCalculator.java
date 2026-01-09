public class MortgageCalculator {
    private int credit;
    private float yearlyPercentageRate;
    private int years;

    public final static byte MONTH_IN_YEAR = 12;
    public final static byte PERCENT = 100;

    public MortgageCalculator(int credit, float yearlyPercentageRate, int years) {
        this.credit = credit;
        this.yearlyPercentageRate = yearlyPercentageRate;
        this.years = years;
    }

    private int getMonths() {
        int fun =this.years * MONTH_IN_YEAR;
        return fun;
    }

    private float getMonthlyRate() {
        float fun = this.yearlyPercentageRate / PERCENT / MONTH_IN_YEAR;
        return fun;
    }

    private double getFutureValueInterestFactor() {
        double fun = Math.pow((1 + getMonthlyRate()), getMonths());
        return fun;

    }

    // https://www.luminor.lv/lv/privatpersonam/hipotekara-kredita-kalkulators
    public double calculate() {
        double monthlyMortgagePayment = this.credit * (getMonthlyRate() * getFutureValueInterestFactor()) / (getFutureValueInterestFactor() - 1);
        monthlyMortgagePayment = Math.round(monthlyMortgagePayment * 100d) / 100d; // two digits after the decimal point
        return monthlyMortgagePayment;
    }
}
