/**
 * Calculates Earth’s volume in cubic kilometers and cubic miles.
 *
 * @author Sanjay A
 * @since 22-12-2026
 */
public class EarthVolume {
    public static void main(String[] args) {
        double radiusInKm = 6378;
        final double KM_PER_MILE = 1.6;
        double radiusInMiles = radiusInKm / KM_PER_MILE;
        double volumeInKm = (4.0 / 3) * Math.PI * Math.pow(radiusInKm, 3);
        double volumeInMiles = (4.0 / 3) * Math.PI * Math.pow(radiusInMiles, 3);
        System.out.printf("The volume of earth in cubic kilometers is %.2f and cubic miles is %.2f%n", volumeInKm, volumeInMiles);
    }
}
