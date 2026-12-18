package VarArgsPractice;

public class VarArgs {
    public static void main() {
        System.out.println("add(1,2,3,4,5) = " + add(1,2,3,4,5));
    }
    static int add(int... numbers){
        // if(numbers.length == 0){ return 0;}
        int sum = 0;
        for(int number: numbers){
            sum+=number;
        }
        return sum;
    }
}
