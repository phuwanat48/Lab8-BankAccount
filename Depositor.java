public class Depositor implements Runnable {
    BankAccount tmp;
    long value;
    int rounds;
    public Depositor(BankAccount tmp, long value, int rounds) {
        this.tmp = tmp;
        this.value = value;
        this.rounds = rounds;
    }
    @Override
    public void run() {
        for (int i = 0; i < rounds; i++) {
            tmp.deposit(value);
        }
    }
}