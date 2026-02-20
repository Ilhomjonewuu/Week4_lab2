import java.util.Random;
public class SensorTest {
    public static void main(String[] args) {
        Random rand = new Random();
        Sensor[] sensors = new Sensor[5];
        double sum = 0;
        for (int i = 0; i < sensors.length; i++) {
            double randomTemp = -60 + rand.nextDouble() * 120;

            sensors[i] = new Sensor("Location" + (i + 1), randomTemp);
            sum += sensors[i].getReading();
        }
        double average = sum / sensors.length;
        System.out.println("Sensor Readings:");
        for (Sensor s : sensors) {
            System.out.println(s.getLocation() + " " + s.getReading());
        }
        System.out.println("\nAverage Temperature: " + average);
    }
}