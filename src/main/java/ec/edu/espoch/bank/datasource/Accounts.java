
package ec.edu.espoch.bank.datasource;

public class Accounts {
protected float balance;
    protected int depositNumber = 0;
    protected int withdrawalNumber = 0;
    protected float annualInteresTrate;
    protected float monthlyCommission = 0;

    public Accounts(float balance, float annualInteresTrate) {
        this.balance = balance;
        this.annualInteresTrate = annualInteresTrate;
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
