package Lesson_12;

import java.time.LocalDate;
import java.util.Objects;

public class Marketing {
    private String name;
    private double price;
    private int rating;
    private int count;
    private LocalDate date;

    public Marketing(String name, double price, int rating, int count, LocalDate date) {
        this.name = name;
        this.price = price;
        this.rating = rating;
        this.count = count;
        this.date = date;
    }

    public Marketing() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Marketing marketing = (Marketing) o;
        return Double.compare(price, marketing.price) == 0 && rating == marketing.rating && count == marketing.count && Objects.equals(name, marketing.name) && Objects.equals(date, marketing.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price, rating, count, date);
    }

    @Override
    public String toString() {
        return "Marketing{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", rating=" + rating +
                ", count=" + count +
                ", date=" + date +
                '}';
    }
}
