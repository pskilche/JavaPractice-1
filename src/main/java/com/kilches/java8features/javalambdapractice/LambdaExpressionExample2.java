package main.java.com.kilches.java8features.javalambdapractice;

interface Drawable2 {
    void draw();
}
public class LambdaExpressionExample2 {
    public static void main(String[] args) {

        int width = 18;
        Drawable2 drawable2 = () -> System.out.println("drawing " + width);
        drawable2.draw();
    }
}
