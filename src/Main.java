//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String[] names = {"Jessica", "Tom", "Althea", "Albert", "Sofia", "Jay", "Liam", "Mikee", "John", "Patrick"};
        for(int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
        int sum = 0;
        int[] numbers = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20};
        for(int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
            System.out.println(sum);
    }
}
