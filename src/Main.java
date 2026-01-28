//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("Задание 1");
        int firstFriday = 3; // Выбор пятницы
        for (int i = 1; i <= 31; i++) {
            if ((i - firstFriday) % 7 == 0)
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчет");
        }

        System.out.println("Задача 2.1");
        int dFull = 42195; // Дистанция на марафоне
        int d = 0; // Пройденая дистанция
        do {
            System.out.println("Держитесь! Осталось " + d + " метров");
            d = d + 500;
        } while (d <= dFull);

        System.out.println("Задача 2.2");
        for (int i = 0; i <= dFull; i = i + 500) {
            if (i % 500 == 0)
                System.out.println("Держитесь! Осталось " + i + " метров");
        }

        System.out.println("Задача 3.1");
        int day = 0;
        int moneySumm = 2900; // Бюджет
        while (moneySumm > 0) {
            day++;
            if (day % 5 == 0) {
                continue;
            }
            moneySumm -= 100;
        }
        System.out.println("Бюджета хватит на " + day + " дней парковки.");

        System.out.println("Задача 3.2");
        day = 0;
        moneySumm = 3000;
        for (; moneySumm > 0; ) {
            day++;
            if (day % 5 == 0) continue;
            moneySumm -= 100;
        }
        System.out.println("Бюджета хватит на " + day + " дней парковки.");

        System.out.println("Задача 4");
        int month = 0; // Кол-во месяцев
        double total = 0; // Сумма накоплений
        while (true) {
            month = month + 1;
            total += 15000;
            if (month % 6 == 0) {
                total += total * 0.07;
            }
            System.out.println("Месяц " + month + " на балансе " + (int) total + " рублей.");
            if (total >= 12_000_000) {
                break;
            }
        }

        System.out.println("Задача 5");
        int charge = 20; // Уровень заряда 20%
        int minute = 0; // Счётчик в минутах
        int overheats = 0; // Перегревы
        while (charge < 100) {
            if (overheats == 3) {
                System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
                break;
            }
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                minute += 2;
                System.out.println("Телефон перегрелся, кол-во перегревов " + overheats);
                continue;
            } else {
                charge += 2;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут.");
    }
}




