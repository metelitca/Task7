import java.util.Scanner;

public class Main {

    private static final int var1 = 7;
    private static final int var2 = 3;
    private static final int var3 = 12;

    public static void main(String[] args) {

        Scanner inputStream = new Scanner(System.in);

        System.out.println("Введите размерность массива.");
        int arraySize = inputStream.nextInt();

        if(arraySize < 1) {
            System.out.println("Размер массива должен быть больше 0.");
        }

        int[] array = new int[arraySize];

        System.out.println("Наполните массив значениями.");
        for(int idx = 0; idx < arraySize; idx++){
            array[idx] = inputStream.nextInt();
        }

        for(int element : array){
            if(element == var1 | element == var2 | element == var3){
                System.out.println("Данное значение имеется в константах.");
            }
        }

    }
}