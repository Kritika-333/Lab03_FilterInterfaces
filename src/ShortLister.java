import javax.swing.JFileChooser;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ShortLister {
    public static void main(String[] args) throws FileNotFoundException {
        // 1) Pick a .txt file
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) != JFileChooser.APPROVE_OPTION) {
            System.out.println("No file chosen. Exiting.");
            return;
        }
        File file = chooser.getSelectedFile();

        // 2) Prepare filter
        Filter filter = new ShortWordFilter();

        // 3) Read words and display only “short” ones
        // Using Scanner with a non-word delimiter: split on punctuation/space
        try (Scanner in = new Scanner(file)) {
            in.useDelimiter("\\W+"); // split on anything that's not a letter/number/underscore
            System.out.println("Short words (len < 5) from: " + file.getName());
            System.out.println("-------------------------------------");

            int shown = 0;
            while (in.hasNext()) {
                String word = in.next();
                if (word.isEmpty()) continue;
                if (filter.accept(word)) {
                    System.out.println(word);
                    shown++;
                }
            }
            System.out.println("-------------------------------------");
            System.out.println("Total short words: " + shown);
        }
    }
}
