
package ec.edu.espoch.bank.Interfaz;

public interface DaoCheckingAccounts {
    public boolean deposit(float value);

    public boolean withdraw(float value);

    public boolean monthlyAccountStatement();

    public void print();
}
