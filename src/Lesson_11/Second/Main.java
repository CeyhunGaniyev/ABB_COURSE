package Lesson_11.Second;

public class Main {
    public static void main(String[] args) {
        InformationCheck<String> check =( data)->{
            return !data.isEmpty();
        };
        System.out.println(check.Check("Check"));
        System.out.println(check.Check(""));

        InformationCheck<Integer> check1 =( data)->{
            return data > 0;
        };
        System.out.println(check1.Check(8));
        System.out.println(check1.Check(-6));
    }
}
