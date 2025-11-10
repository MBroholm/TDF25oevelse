import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TDFFileReader implements AutoCloseable{
    private final Scanner scanner;

    public TDFFileReader(String filename) throws FileNotFoundException {
        File file = new File(filename);
        scanner = new Scanner(file);
    }

    public List<Cyclist> readFile() {
        List<Cyclist> result = new ArrayList<>();
        scanner.nextLine();
        while(scanner.hasNext()) {
            String line = scanner.nextLine();
            String[] values = line.split(",");
            Cyclist cyclist = new Cyclist(
                    values[1],
                    values[3],
                    Integer.parseInt(values[0])
            );
            result.add(cyclist);
        }
        return result;
    }

    @Override
    public void close() throws Exception {
        scanner.close();
    }
}
