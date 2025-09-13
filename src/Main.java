public class Main {
    public static void main(String[] args) {
        //task 1
        System.out.println("Task 1");
        for (int i = 0; i < 10; i++) {
            System.out.println("i = " + (i + 1));
        }

        //task 2
        System.out.println("Task 2");
        for (int i = 10; i > 0; i--) {
            System.out.println("i = " + i);
        }

        //task 3
        System.out.println("Task 3");
        for (int i = 0; i < 17; i = i + 2) {
            if (i != 0) {
                System.out.println("четная i = " + i);
            }
        }

        //task 4
        System.out.println("Task 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println("i = " + i);
        }

        //task 5
        System.out.println("Task 5");
        for (int i = 1904; i <= 2096; i = i + 4) {
            System.out.println(i + " год является високосным");
        }

        //task 6
        System.out.println("Task 6");
        for (int i = 7; i <= 98; i = i + 7) {
            System.out.println("i = " + i);
        }

        //task 7
        System.out.println("Task 7");
        for (int i = 1; i <= 512; i = i * 2) {
            System.out.println("i = " + i);
        }

        //task 8
        System.out.println("Task 8");
        int capital = 0;
        for (int i = 0; i < 12; i++) {
            capital = capital + 29000;
            System.out.println("Месяц " + (i + 1) + " сумма накоплений равна " + capital + " рублей");
        }

        //task 9
        System.out.println("Task 9");
        double dCapital = 0.0;
        for (int i = 0; i < 12; i++) {
            dCapital = dCapital + 29000;
            dCapital = dCapital * 1.01;
            System.out.println("Месяц " + (i + 1) + " сумма накоплений равна " + String.format("%.2f", dCapital) + " рублей");
        }

        //task 10
        System.out.println("Task 10");
        int res;
        for (int i = 0; i < 10; i++) {
            res = 2 * (i + 1);
            System.out.println("2*" + (i + 1) + " = " + res);
        }
    }
}