import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {

    public static double averagePointsPerDriver() {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        int total = manager.getTotalPoints();
        int drivers = manager.getDrivers().size();

        return (double) total / drivers;
    }

    public static String mostSuccessfulCountry() {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : manager.getDrivers()) {

            countryPoints.put(
                    d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints()
            );
        }

        String bestCountry = "";
        int max = 0;

        for (String c : countryPoints.keySet()) {

            if (countryPoints.get(c) > max) {
                max = countryPoints.get(c);
                bestCountry = c;
            }

        }

        return bestCountry;
    }

    public static int totalRaces() {
        return ChampionshipManager.getInstance().getRaces().size();
    }
}