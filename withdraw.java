public class withdraw implements Runnable {
    BankAccount tmp; //บัญชีไหน
    long value; //ฝากเท่าไหร่
    int rounds;//ฝากกี่รอบ

    public withdraw(BankAccount tmp, long value, int rounds) {
        this.tmp = tmp;
        this.value = value;
        this.rounds = rounds;
    }

    @Override
    public void run() {
        for (int i = 0; i < rounds; i++) {
            tmp.withdraw(value);
        }
}
}
