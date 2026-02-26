import java.io.BufferedReader;
import java.io.FileReader;

public class sss {
    static double getSSS(double salary) {

    try (BufferedReader br = new BufferedReader(new FileReader("src/sss.csv"))) {

        br.readLine(); // skip header
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            double lower = Double.parseDouble(parts[0].trim());

            // If row is "Over"
            if (parts[1].trim().equalsIgnoreCase("Over")) {
                return Double.parseDouble(parts[2].trim());
            }

            double upper = Double.parseDouble(parts[1].trim());
            double contribution = Double.parseDouble(parts[2].trim());

            if (salary >= lower && salary < upper) {
                return contribution;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return 0;
}
}