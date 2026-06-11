//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Company comp = new Company();
        Producer p= new Producer(comp);
        Consumer c= new Consumer(comp);

        p.start();
        c.start();

    }
}