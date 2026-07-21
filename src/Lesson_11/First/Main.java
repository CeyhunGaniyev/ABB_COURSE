package Lesson_11.First;

public class Main {
        public static void main(String[] args) {

            Calc calc=new Calc() {
                @Override
                public void calculator(int a, double b, int c) {
                    System.out.println(a+b+c);
                    System.out.println(a*b/c);
                }
            };

            calc.calculator(5,6,3);

            Calc calc1=(a,b,c)->{
                System.out.println(a+b+c);
                System.out.println(a*b/c);
            };

            calc.calculator(8,4,2);
        }
}
