
package ec.edu.espoch.bank.datasource;

public class ChekingAccounts {
    public class CheckingAccount extends Accounts {

    protected float overDraft = 0;

    public CheckingAccount(float balance, float annualInteresTrate) {
        super(balance, annualInteresTrate);
    }

    public float getOverDraft() {
        return overDraft;
    }

    public void setOverDraft(float overDraft) {
        this.overDraft = overDraft;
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
}
