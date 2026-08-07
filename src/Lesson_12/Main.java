package Lesson_12;
import java.util.Arrays;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Marketing[] product = new Marketing[4];
        product[0]=new Marketing(
                "Alma",
                12.5,
                8,
                100,
                LocalDate.of(2025, 11, 13));
        product[1]=new Marketing(
                "Heyva",
                13.5,
                7,
                150,
                LocalDate.of(2025, 12, 23));
        product[2]=new Marketing(
                "Nar",
                17,
                9,
                85,
                LocalDate.of(2026, 2, 13));
        product[3]=new Marketing(
                "Alma",
                20.3,
                9,
                85,
                LocalDate.of(2026, 4, 4));


        test2(product);

    }


    static void test1 (Marketing product[]){
        Arrays.sort(product, MarketingComparator.byPriceDesc());
        for (Marketing products : product) {
            System.out.println(products);

        }


    }

    static void test2 (Marketing product[]) {
        Arrays.sort(product, MarketingComparator.byNameAsc().thenComparing(MarketingComparator.byCountDesc()));
        for (Marketing products : product) {
            System.out.println(products);

        }
    }
}
