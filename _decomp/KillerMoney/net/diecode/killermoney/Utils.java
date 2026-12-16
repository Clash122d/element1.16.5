// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney;

import java.util.Iterator;
import java.util.ArrayList;
import net.diecode.killermoney.enums.RunMethod;
import net.diecode.killermoney.enums.DivisionMethod;
import org.bukkit.entity.EntityType;
import java.util.Random;

public class Utils
{
    public static boolean chanceGenerator(final double chance) {
        return Math.random() * 100.0 < chance;
    }
    
    public static double randomNumber(final double min, final double max) {
        if (min == max) {
            return min;
        }
        final double randomNumber = new Random().nextDouble();
        if (max > min) {
            return min + (max - min) * randomNumber;
        }
        if (min > max) {
            return max + (min - max) * randomNumber;
        }
        return 0.0;
    }
    
    public static int randomNumber(final int min, final int max) {
        if (min == max) {
            return min;
        }
        return new Random().nextInt(max - min) + min;
    }
    
    public static boolean inEntityEnum(final String entity) {
        for (final EntityType et : EntityType.values()) {
            if (et.name().equalsIgnoreCase(entity)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean inDivisionEnum(final String division) {
        for (final DivisionMethod div : DivisionMethod.values()) {
            if (div.name().equalsIgnoreCase(division)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean inRunMethodEnum(final String runMethod) {
        for (final RunMethod rm : RunMethod.values()) {
            if (rm.name().equalsIgnoreCase(runMethod)) {
                return true;
            }
        }
        return false;
    }
    
    public static double cleanChanceString(final String str) {
        double chance = Double.valueOf(str.replaceAll("%", ""));
        if (chance > 100.0) {
            chance = 100.0;
        }
        if (chance < 1.0) {
            chance = 1.0;
        }
        return chance;
    }
    
    public static String getRemainingTimeHumanFormat(final int remainingTime) {
        final int MINUTES_IN_DAY = 1440;
        final int MINUTES_IN_HOUR = 60;
        int minutes = remainingTime;
        final int days = minutes / 1440;
        minutes -= days * 1440;
        final int hours = minutes / 60;
        minutes -= hours * 60;
        final StringBuilder sb = new StringBuilder();
        if (days > 0) {
            if (days == 1) {
                sb.append(days + " day");
            }
            else {
                sb.append(days + " days");
            }
            if (hours > 0 || minutes > 0) {
                sb.append(", ");
            }
        }
        if (hours > 0) {
            if (hours == 1) {
                sb.append(hours + " hour");
            }
            else {
                sb.append(hours + " hours");
            }
            if (minutes > 0) {
                sb.append(", ");
            }
        }
        if (minutes > 0) {
            if (minutes == 1) {
                sb.append(minutes + " minute");
            }
            else {
                sb.append(minutes + " minutes");
            }
        }
        if (sb.length() == 0) {
            sb.append("< 1 minute");
        }
        return sb.toString();
    }
    
    public static boolean isValidInput(final ArrayList<String> list, final String value) {
        for (final String s : list) {
            if (s.equalsIgnoreCase(value)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean getBoolean(final String value) {
        return value.equalsIgnoreCase("on") || value.equalsIgnoreCase("true") || value.equalsIgnoreCase("enable") || value.equalsIgnoreCase("1");
    }
}
