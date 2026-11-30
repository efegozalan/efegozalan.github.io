public class WeatherTester
{
    public static void main(String[] args)
    {
        int[] data = {20, 22, 19, 25, 25, 18, 21};
        WeatherStation w = new WeatherStation("Izmir", data);

        System.out.println(w.getCity()); // Izmir
        System.out.println(w.getDays()); // 7
        System.out.println(w.getTemp(0)); // 20
        System.out.println(w.getTemp(-1)); // -999
        System.out.println(w.getTemp(w.getDays())); // -999

        w.setTemp(0, 23);
        System.out.println(w.getTemp(0)); // 23

        System.out.println(w.average()); 
        System.out.println(w.highest()); // 25
        System.out.println(w.lowest()); // 18
        System.out.println(w.hottestDay()); // 3
        System.out.println(w.countAbove(21)); // 4
        System.out.println(w.allAbove(17)); // true
        System.out.println(w.isWarming()); // false

        System.out.println(w.toString());

        w.reverse();
        System.out.println(w.toString()); 

        int[] copy = w.getTemps();
        copy[0] = 100;
        System.out.println(w.getTemp(0)); // 21

        data[1] = 100;
        System.out.println(w.getTemp(1)); // 18

        WeatherStation empty = new WeatherStation("Izmir", 0);
        System.out.println(empty.average()); // 0.0
        System.out.println(empty.highest()); // -999
        System.out.println(empty.lowest()); // -999
        System.out.println(empty.hottestDay()); // -1
        System.out.println(empty.allAbove(20)); // true
        System.out.println(empty.isWarming()); // true
        System.out.println(empty.toString()); // Izmir: []
    }
}
