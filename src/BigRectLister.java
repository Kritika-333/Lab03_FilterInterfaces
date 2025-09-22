import java.awt.Rectangle;
import java.util.ArrayList;

public class BigRectLister {
    public static void main(String[] args) {
        ArrayList<Rectangle> rects = new ArrayList<>();
        // width, height (x,y default to 0 in this constructor)
        rects.add(new Rectangle(1, 1));  // per 4
        rects.add(new Rectangle(2, 3));  // per 10
        rects.add(new Rectangle(3, 3));  // per 12 -> big
        rects.add(new Rectangle(4, 2));  // per 12 -> big
        rects.add(new Rectangle(5, 0));  // per 10
        rects.add(new Rectangle(6, 1));  // per 14 -> big
        rects.add(new Rectangle(2, 4));  // per 12 -> big
        rects.add(new Rectangle(1, 5));  // per 12 -> big
        rects.add(new Rectangle(0, 0));  // per 0
        rects.add(new Rectangle(2, 2));  // per 8

        Filter big = new BigRectangleFilter();

        System.out.println("All rectangles (w x h) and perimeters:");
        for (Rectangle r : rects) {
            int p = 2 * (r.width + r.height);
            System.out.printf("(%d x %d)  perimeter=%d%n", r.width, r.height, p);
        }

        System.out.println("\nRectangles with perimeter > 10:");
        System.out.println("--------------------------------");
        int count = 0;
        for (Rectangle r : rects) {
            if (big.accept(r)) {
                int p = 2 * (r.width + r.height);
                System.out.printf("(%d x %d)  perimeter=%d%n", r.width, r.height, p);
                count++;
            }
        }
        System.out.println("--------------------------------");
        System.out.println("Total big rectangles: " + count);
    }
}
