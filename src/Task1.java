import java.util.Random;

public class Task1 {
    public static void main(String[] args) {
        Random random = new Random();
        int number = 10000 + random.nextInt(90000);

        System.out.println("Початкове число: " + number);

        String s = Integer.toString(number);
        int firstDigit = Character.getNumericValue(s.charAt(0));
        int newSecond = (firstDigit + 3) % 10;

        String result = s.charAt(0) + String.valueOf(newSecond) + s.substring(2);

        System.out.println("Результат: " + result);
    }
}