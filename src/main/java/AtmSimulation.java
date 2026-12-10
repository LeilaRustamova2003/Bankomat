import java.util.Scanner;

public class AtmSimulation {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        double balans = 500;
        String[] history = new String[10]; //10 emeliyat saxlamaq ucun yer

        int say = 0;
        int secim;
        double mebleg;

        do {
            System.out.println("\n=== ATM ===");
            System.out.println("1. Balansı göstər");
            System.out.println("2. Pul yatır");
            System.out.println("3. Pul çıx");
            System.out.println("4. Əməliyyat tarixçəsi");
            System.out.println("0. Çıxış");
            System.out.print("Secim: ");
            secim = scanner.nextInt();

            switch (secim) {
                case 1 -> System.out.printf("Balans: %.2f AZN%n", balans);
                case 2 -> {
                    // tarixçə dolubsa (10 əməliyyat)
                    if (say == 10) {
                        System.out.println("Emeliyyat sayi: " + say + "/10");
                        System.out.println("Limit doldu");
                        break;
                    }
                    System.out.print("Yatirlacaq mebleg: ");
                    mebleg = scanner.nextDouble();

                    //məbləğ 0-dan böyük olmalıdır.
                    if (mebleg > 0) {
                        balans += mebleg;

                        //pul yatirma emeliyyatini tarixceye elave edir (+ ile)
                        history[say] = String.format("+%.2f", mebleg);
                        say++;
                        System.out.println(say + ". emeliyyat! ");

                        System.out.println("Emeliyyat uguldur");
                    } else {
                        System.out.println("Yanlis mebleg");
                    }
                }
                case 3 -> {
                    // tarixçə dolubsa (10 əməliyyat)
                    if (say == 10) {
                        System.out.println("Emeliyyat sayi: " + say + "/10");
                        System.out.println("Limit doldu");
                        break;
                    }

                    System.out.print("Cixarilacaq mebleg: ");
                    mebleg = scanner.nextDouble();

                    //məbləğ 0-dan böyük olmalı və balansı keçməməlidir
                    //məbləğ 10-a bölünməlidir
                    if (mebleg > 0 && mebleg <= balans && mebleg % 10 == 0) {
                        balans -= mebleg;
                        //pul cixarma tarixceye elave edir (- la)
                        history[say] = String.format("-%.2f", mebleg);
                        say++;
                        System.out.println("Emeliyyat sayi: " + say + "/10");
                        System.out.println("Emeliyyat ugurludur");

                    } else if (mebleg <= 0) { //0 dan kicik ve ya sifir olsa
                        System.out.println("Yanlis mebleg");

                    } else if (mebleg > balans) { // mebleg balansdan cox olsa
                        System.out.println("Balans kifayet deyil");

                    } else {
                        System.out.println("Mebleg 10a bolunmelidir");
                    }
                }

                case 4 -> {
                    System.out.println("=== Tarixce ===");

                    if (say == 0) {
                        System.out.println("Emaliyet yoxdur");
                    }

                    for (int i = 0; i < say; i++) {
                        System.out.println(history[i]);
                    }
                }

                case 0 -> System.out.println("ATM den cixis edildi");

                default -> System.out.println("Yanlis secim");
            }
        } while (secim != 0);

        scanner.close();
    }
}
