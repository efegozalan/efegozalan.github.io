public class MyProgram
{
    private String city;
    private int[] temps;
    private static final int NO_DATA = -999;
    
    public WeatherStation(String city, int[] temps)
    {
        this.city = city;
        this.temps = new int[temps.length];

        for (int i = 0; i < temps.length; i++)
        {
            this.temps[i] = temps[i];
        }
    }

 public WeatherStation(String city, int days)
    {
        this.city = city;
        this.temps = new int[days];
    }
     public String getCity()
    {
        return city;
    }

    public int getDays()
    {
        return temps.length;
    }
    public int getTemp(int day)
    {
        if (day < 0 || day >= temps.length)
        {
            return NO_DATA;
        }

        return temps[day];
    }


    public void setTemp(int day, int temp)
    {
        if (day >= 0 && day < temps.length)
        {
            temps[day] = temp;
        }
    }

    public int[] getTemps()
    {
        int[] copy = new int[temps.length];

        for (int i = 0; i < temps.length; i++)
        {
            copy[i] = temps[i];
        }

        return copy;
    }
    public double average()
    {
        if (temps.length == 0)
        {
            return 0.0;
        }

        int total = 0;

        for (int i = 0; i < temps.length; i++)
        {
            total += temps[i];
        }

        return (double) total / temps.length;
    }

    public int highest()
    {
        if (temps.length == 0)
        {
            return NO_DATA;
        }

        int highest = temps[0];

        for (int i = 1; i < temps.length; i++)
        {
            if (temps[i] > highest)
            {
                highest = temps[i];
            }
        }

        return highest;
    }

    public int lowest()
    {
        if (temps.length == 0)
        {
            return NO_DATA;
        }

        int lowest = temps[0];

        for (int i = 1; i < temps.length; i++)
        {
            if (temps[i] < lowest)
            {
                lowest = temps[i];
            }
        }

        return lowest;
    }

    public int hottestDay()
    {
        if (temps.length == 0)
        {
            return -1;
        }

        int hottest = 0;

        for (int i = 1; i < temps.length; i++)
        {
            if (temps[i] > temps[hottest])
            {
                hottest = i;
            }
        }

        return hottest;
    }
    public int countAbove(int limit)
    {
        int count = 0;

        for (int i = 0; i < temps.length; i++)
        {
            if (temps[i] > limit)
            {
                count++;
            }
        }

        return count;
    }

    public boolean allAbove(int limit)
    {
        for (int i = 0; i < temps.length; i++)
        {
            if (temps[i] <= limit)
            {
                return false;
            }
        }

        return true;
    }
    
    public boolean isWarming()
    {
        for (int i = 1; i < temps.length; i++)
        {
            if (temps[i] <= temps[i - 1])
            {
                return false;
            }
        }

        return true;
    }

    public void reverse()
    {
        for (int i = 0; i < temps.length / 2; i++)
        {
            int temp = temps[i];
            temps[i] = temps[temps.length - 1 - i];
            temps[temps.length - 1 - i] = temp;
        }
    }

    
    public String toString()
    {
        String result = city + ": [";

        for (int i = 0; i < temps.length; i++)
        {
            result += temps[i];

            if (i < temps.length - 1)
            {
                result += ", ";
            }
        }

        result += "]";
        return result;
    }
}
    
    public static void main(String[] args)
    {
    
    }
}
