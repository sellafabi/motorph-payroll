import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalTime;

public class Time {
    static double getSSS(double salary) {
    try (BufferedReader br = new BufferedReader(new FileReader("src/sss.csv"))) {

        br.readLine(); // skip header
        String line;

        while ((line = br.readLine()) != null) {

            String[] parts = line.trim().split("\\s+");

            double lower = Double.parseDouble(parts[0]);
            
            if (parts[2].equals("Over")) {
                return Double.parseDouble(parts[3]);
            }

            double upper = Double.parseDouble(parts[2]);
            double contribution = Double.parseDouble(parts[3]);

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