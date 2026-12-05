package Lesson_2;

public class Circle {
// задание 1
    void main() {
        int count = 5;
        int exp = 0;

        switch (count % 2) {
            case 0:
                exp = 10;
                break;

            case 1:
                exp = 3;
                break;
        }

        long result = 1;
        for (int i = 0; i < exp; i++) {
            result *= count;

                switch (count % 2) {
                    case 0:
                        exp = 10;
                        break;

                    case 1:
                        exp = 3;
                        break;
                }
        }

        System.out.println(result);


// Задание 2

        int n = 11;
        int count2 = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0) {
                count2++;
            }

        }
        System.out.println(count);


    // Задание 3



        String str = " привет,   в этой     строке лишние   пробелы.  ";

        System.out.println(str.trim().replaceAll(" +", " "));

        // метод trim () удаляет все пробелы по краям строки
        // метод replaceAll( ) заменяет в строке символы их первого аргумента символами второго аргумента
        // запись " +" означает 2 и более пробелов подряд


    // Задание 4


        int number = 285;

        // Метод .length() работает только со строками
        int lengs = Integer.toString(number).length(); // (number с типом строка).length()
        int sum = 0;
        String str4 = String.valueOf(number); // получение значения number в символах

        for (int i = 0; i < lengs; i++) {
            sum += Character.getNumericValue(str4.charAt(i));
        }

        System.out.println(sum);



    // Задние 5


        String str5 = "сегодня мы купили 1 яблоко, 1 грушу и 2 апельсина и 3";
        int lngs = str5.length();
        int count15 = 0;
        int count25 = 0;
        int count35 = 0;

        for (int i = 0; i < lngs; i++) {
            if (str5.charAt(i) == '1') {
                count15++;
            } else if (str5.charAt(i) == '2') {
                count25++;
            } else if (str5.charAt(i) == '3') {
                count35++;
            }
        }
        System.out.println("Кол-во 1: " + count15 + "\r\n" + "Кол-во 2: " + count25 + "\r\n" + "Кол-во 3: " + count35);
    }


}
