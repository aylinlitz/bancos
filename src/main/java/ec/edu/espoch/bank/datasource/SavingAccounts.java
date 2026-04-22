
package ec.edu.espoch.bank.datasource;

import ec.edu.espoch.bank.objects.Account;

public class SavingAccounts extends Account{
    protected boolean state;

    public SavingAccounts(float balance, float annualInteresTrate) {
        super(balance, annualInteresTrate);
    }

    public boolean isState() {
        return state;
    }

    public void setState(boolean state) {
        this.state = state;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public int getDepositNumber() {
        return depositNumber;
    }

    public void setDepositNumber(int depositNumber) {
        this.depositNumber = depositNumber;
    }

    public int getWithdrawalNumber() {
        return withdrawalNumber;
    }

    public void setWithdrawalNumber(int withdrawalNumber) {
        this.withdrawalNumber = withdrawalNumber;
    }

    public float getAnnualInteresTrate() {
        return annualInteresTrate;
    }

    public void setAnnualInteresTrate(float annualInteresTrate) {
        this.annualInteresTrate = annualInteresTrate;
    }

    public float getMonthlyCommission() {
        return monthlyCommission;
    }

    public void setMonthlyCommission(float monthlyCommission) {
        this.monthlyCommission = monthlyCommission;
    }
}
