import java.util.*;

public class Main {

    public static void main(String[] args) {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        Driver d1 = new Driver("Sébastien Ogier", "France",
                new GravelCar("Toyota", "Yaris", 385));

        Driver d2 = new Driver("Kalle Rovanperä", "Finland",
                new AsphaltCar("Toyota", "Yaris", 393));

        Driver d3 = new Driver("Ott Tänak", "Estonia",
                new GravelCar("Hyundai", "i20", 380));

        Driver d4 = new Driver("Thierry Neuville", "Belgium",
                new AsphaltCar("Hyundai", "i20", 393));

        manager.registerDriver(d1);
        manager.registerDriver(d2);
        manager.registerDriver(d3);
        manager.registerDriver(d4);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyväskylä)");
        race1.recordResult(d1,1);
        race1.recordResult(d3,2);
        race1.recordResult(d2,3);
        race1.recordResult(d4,4);

        manager.addRace(race1);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        race2.recordResult(d2,1);
        race2.recordResult(d4,2);
        race2.recordResult(d1,3);
        race2.recordResult(d3,4);

        manager.addRace(race2);

        List<Driver> drivers = manager.getDrivers();

        drivers.sort((a,b) -> b.getTotalPoints() - a.getTotalPoints());

        int rank = 1;
        for (Driver d : drivers) {

            System.out.println(rank + ". " +
                    d.getName() + " (" +
                    d.getCountry() + "): " +
                    d.getTotalPoints() + " points");

            rank++;
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");

        Driver leader = manager.getLeader();

        System.out.println(
                leader.getName() + " with " +
                leader.getTotalPoints() + " points"
        );

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");

        System.out.println("Total Drivers: " + drivers.size());
        System.out.println("Total Races: " + ChampionshipStatistics.totalRaces());

        System.out.printf("Average Points Per Driver: %.2f\n",
                ChampionshipStatistics.averagePointsPerDriver());

        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry());

        System.out.println("Total Championship Points: " +
                manager.getTotalPoints());

        System.out.println("\n===== RACE RESULTS =====");

        for (RallyRaceResult race : manager.getRaces()) {

            System.out.println("Race: " + race.getRaceName());

            Map<Driver,Integer> results = race.getResults();

            int position = 1;

            for (Driver d : results.keySet()) {

                System.out.println("  Position " + position + ": "
                        + d.getName() + " - "
                        + results.get(d) + " points");

                position++;
            }

            System.out.println();
        }

        System.out.println("===== CAR PERFORMANCE RATINGS =====");

        System.out.println("Gravel Car Performance: " +
                d1.getCar().calculatePerformance());

        System.out.println("Asphalt Car Performance: " +
                d2.getCar().calculatePerformance());
    }
}
