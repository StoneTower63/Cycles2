public class Main {
    public static void main(String[] args) {
        //Ниже первое задание
        System.out.println("Задание 1");
        {
            int balance = 0;
            int monthlyContribution = 15000;
            int target = 2_459_000;
            int month = 0;

            while (balance < target) {
                month++;
                balance += monthlyContribution;
                System.out.println("Месяц " + month + ", сумма накоплений равна " + balance + " рублей");
            }
        }
        //Ниже второе задание
        System.out.println("Задание 2");
        {
            int one = 1;

            while (one <= 10) {
                System.out.print(one + " ");
                one++;
            }
            System.out.println();
            for (int j = 10; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        //Ниже третье задание
        System.out.println("Задание 3");
        {
            long population = 12_000_000L;
            int birthRatePer1000 = 17;
            int deathRatePer1000 = 8;

            for (int year = 1; year <= 10; year++) {
                long births = population * birthRatePer1000 / 1000;
                long deaths = population * deathRatePer1000 / 1000;
                population = population + births - deaths;

                System.out.println("Год " + year + ", численность населения составляет " + population);
            }
        }
        //Ниже четвертое задание
        System.out.println("Задание 4");
        {
            double contribution = 15_000;
            double rate = 0.07;
            int month = 0;

            while (contribution < 12_000_000) {
                month++;
                contribution = contribution + contribution * rate;
                System.out.println(month + " месяц сумма накопления равна " + (long) contribution);
            }
        }
        //Ниже пятое задание
        System.out.println("Задание 5");
        {
            double contribution = 15_000;
            double rate = 0.07;
            int month = 0;

            while (contribution < 12_000_000) {
                month++;
                contribution = contribution + contribution * rate;

                if (month % 6 == 0) {
                    System.out.println(month + " месяц сумма накопления равна " + (long) contribution);
                }
            }
        }

        //Ниже шестое задание
        System.out.println("Задание 6");
        {
            double contribution = 15_000.0;
            double interest = 0.07;
            int nineYears = 12 * 9;
            int month = 1;

            while (month <= nineYears) {
                month++;
                contribution = contribution + contribution * interest;
                if (month % 6 == 0) {
                    System.out.println(month + " месяц количество накоплений равно " + (long) contribution);
                }
            }
        }
        //Ниже седьмое задание
        System.out.println("Задание 7");
        {
            int firstFridayOfTheMonth = 4;
            int month = 31;
            int day = firstFridayOfTheMonth;

            while (day <= month) {
                System.out.println("Сегодня пятница " + day + "-е число. Необходимо подготовить отчет.");
                day += 7;
            }
        }
        //Ниже восьмое задание
        System.out.println("Задание 8");
        {
            int currentYear = 2026;
            int startYear = currentYear - 200;
            int endYear = currentYear + 100;
            int year = startYear;

            while (year <= endYear) {
                if (year % 79 == 0) {
                    System.out.println(year);
                }
                year++;
            }
        }
        //Конец домашки на тему (циклы 2).
    }
}