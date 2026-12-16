// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.utils;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InnerAPI
{
    private static final List<String> daysOfTheWeek;
    
    static {
        daysOfTheWeek = new ArrayList<String>(Arrays.asList("[MONDAY]", "[TUESDAY]", "[WEDNESDAY]", "[THURSDAY]", "[FRIDAY]", "[SATURDAY]", "[SUNDAY]"));
    }
    
    public static Boolean isDaySpecific(final String command) {
        final String[] splitCommand = command.split("\\s+");
        return InnerAPI.daysOfTheWeek.contains(splitCommand[0].toUpperCase());
    }
    
    public static String getDaySpecificDay(final String command) {
        final String[] splitCommand = command.split("\\s+");
        return splitCommand[0].toUpperCase().replace("[", "").replace("]", "");
    }
    
    public static String stripDay(final String command, final String day) {
        return command.replace("[" + day + "] ", "");
    }
}
