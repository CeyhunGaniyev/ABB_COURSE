package Lesson_12;
import java.util.Comparator;
public class MarketingComparator {

    public static Comparator<Marketing> byPriceAsc() {
        return Comparator.comparing(Marketing::getPrice);
    }

    public static Comparator<Marketing> byPriceDesc() {
        return Comparator.comparing(Marketing::getPrice).reversed();
    }

    public static Comparator<Marketing> byRatingAsc() {
        return Comparator.comparing(Marketing::getRating);
    }

    public static Comparator<Marketing> byRatingDesc() {
        return Comparator.comparing(Marketing::getRating).reversed();
    }

    public static Comparator<Marketing> byNameAsc() {
        return Comparator.comparing(Marketing::getName);
    }

    public static Comparator<Marketing> byNameDesc() {
        return Comparator.comparing(Marketing::getName).reversed();
    }


    public static Comparator<Marketing> byCountAsc() {
        return Comparator.comparing(Marketing::getCount);
    }

    public static Comparator<Marketing> byCountDesc() {
        return Comparator.comparing(Marketing::getCount).reversed();
    }


    public static Comparator<Marketing> byDateAsc() {
        return Comparator.comparing(Marketing::getDate);
    }

    public static Comparator<Marketing> byDateDesc() {
        return Comparator.comparing(Marketing::getDate).reversed();
    }
}

