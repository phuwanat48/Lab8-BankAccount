
import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int NUM_DOPESITS =3;
        int NUM_WITHDRAWER = 3;
        int VALUE = 100;  //100สตางค์
        int ROUND = 10000;
        //คนฝาก
        for (int i = 0; i < NUM_DOPESITS; i++) {
            Thread t1 = new Thread(new Depositor(account,VALUE,ROUND));
            t.add(t1);  
    }
        //คนถอน
        for (int i = 0; i < NUM_WITHDRAWER; i++) {
            Thread t2 = new Thread(new withdraw(account, VALUE, ROUND));
            t.add(t2);
        }

        for (Thread thread : t) {
            thread.start();
        }
        try {
            for (Thread thread : t) {
                thread.join();
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Expected deposit value: " + ((NUM_DOPESITS * VALUE * ROUND)-(NUM_WITHDRAWER * VALUE * ROUND)));
        System.out.println("Real value:"+account.getBalance());
}
}