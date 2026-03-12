import java.util.HashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {

    private String raceName;
    private Map<Driver, Integer> results = new HashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    @Override
    public void recordResult(Driver driver, int position) {

        int points = 0;

        switch (position) {
            case 1: points = 25; break;
            case 2: points = 18; break;
            case 3: points = 15; break;
            case 4: points = 12; break;
        }

        driver.addPoints(points);
        results.put(driver, points);
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    public String getRaceName() {
        return raceName;
    }
}