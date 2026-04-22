
package ec.edu.espoch.bank.objects;

public class Account {
    public boolean deposit(ec.edu.espoch.bank.datasource.Accounts account, float value) {
        float balance = account.getBalance() + value;
        account.setBalance(balance);
        return true;
    }

    public boolean withdraw(float value) {
        return true;
    }

    private float calculateMonthlyInterest() {
        return 10.3F;
    }

    public boolean monthlyAccountStatement() {
        return true;
    }

    public void print(ec.edu.espoch.bank.datasource.Accounts account) {
        System.out.println("Saldo : " + account.getBalance());
        System.out.println("Numero de depositos :" + account.getDepositNumber());
        System.out.println("Numero de retiros :" + account.getWithdrawalNumber());
        System.out.println("Tasa de interes anual :" + account.getAnnualInteresTrate());
        System.out.println("Comision mensual :" + account.getMonthlyCommission());

    }

}
