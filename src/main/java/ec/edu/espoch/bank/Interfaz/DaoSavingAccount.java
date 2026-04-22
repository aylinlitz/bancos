
package ec.edu.espoch.bank.Interfaz;

public interface DaoSavingAccount {
    public boolean deposit(float value);

    public boolean withdraw(float value);

    public boolean monthlyAccountStatement();

    public void print();
}
