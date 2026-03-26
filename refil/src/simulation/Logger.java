package simulation;

import config.Config;

public class Logger {

    public static void log(double time, String message) {

        int day = (int) (time / Config.MINUTES_IN_DAY) + 1;

        double timeInDay = time % Config.MINUTES_IN_DAY;

        timeInDay = Math.round(timeInDay * 10.0) / 10.0;

        System.out.println("<" + day + ", " + timeInDay + "> " + message);

    }

}