import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        // Rectangles
        rectangles.add(new Rectangle(1, 1));
        rectangles.add(new Rectangle(2, 2));
        rectangles.add(new Rectangle(3, 3));
        rectangles.add(new Rectangle(4, 3));
        rectangles.add(new Rectangle(5, 5));
        rectangles.add(new Rectangle(7, 4));
        rectangles.add(new Rectangle(6, 8));
        rectangles.add(new Rectangle(9, 3));
        rectangles.add(new Rectangle(4, 6));
        rectangles.add(new Rectangle(10, 11));

        Filter filter = new BigRectangleFilter();

        System.out.println("Rectangles with perimeter > 10:");
        for (Rectangle r : rectangles) {
            if (filter.accept(r)) {
                System.out.println("Rectangle[w=" + r.width + ", h=" + r.height +
                        ", perimeter=" + (2 * (r.width + r.height)) + "]");
            }
        }
    }
}