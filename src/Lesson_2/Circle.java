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
    }

// Задание 2
    void main() {

        int n = 11;
        int count = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0 && i % 3 != 0 && i % 5 != 0) {
                count++;
            }

        }
        System.out.println(count);
    }

    // Задание 3

    void main() {

        String str = " привет,   в этой     строке лишние   пробелы.  ";

        System.out.println(str.trim().replaceAll(" +", " "));

        // метод trim () удаляет все пробелы по краям строки
        // метод replaceAll( ) заменяет в строке символы их первого аргумента символами второго аргумента
        // запись " +" означает 2 и более пробелов подряд
    }

    // Задание 4
    void main() {

        int number = 285;

        // Метод .length() работает только со строками
        int lengs = Integer.toString(number).length(); // (number с типом строка).length()
        int sum = 0;
        String str = String.valueOf(number); // получение значения number в символах

        for (int i = 0; i < lengs; i++) {
            sum += Character.getNumericValue(str.charAt(i));
        }

        System.out.println(sum);

    }

    // Задние 5
    void main() {

        String str = "сегодня мы купили 1 яблоко, 1 грушу и 2 апельсина и 3";
        int lngs = str.length();
        int count1 = 0;
        int count2 = 0;
        int count3 = 0;

        for (int i = 0; i < lngs; i++) {
            if (str.charAt(i) == '1') {
                count1++;
            } else if (str.charAt(i) == '2') {
                count2++;
            } else if (str.charAt(i) == '3') {
                count3++;
            }
        }
        System.out.println("Кол-во 1: " + count1 + "\r\n" + "Кол-во 2: " + count2 + "\r\n" + "Кол-во 3: " + count3);
    }


}
