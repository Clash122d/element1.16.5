// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Objects;
import org.bukkit.plugin.Plugin;
import dev.norska.uar.UltimateAutoRestart;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;

public class NorskaUtils
{
    public List<String> aliases;
    
    public NorskaUtils() {
        this.aliases = new ArrayList<String>();
    }
    
    public Boolean isAbove1_16() {
        if (!Bukkit.getVersion().contains("1.16") && !Bukkit.getVersion().contains("1.17") && !Bukkit.getVersion().contains("1.18") && !Bukkit.getVersion().contains("1.19") && !Bukkit.getVersion().contains("1.20")) {
            return false;
        }
        return true;
    }
    
    public int getSecondsFromString(final String s) {
        int returnSeconds = 0;
        try {
            returnSeconds = Integer.parseInt(s);
        }
        catch (final NumberFormatException nfe) {
            try {
                final String[] splitString = s.split(":");
                if (splitString.length > 1) {
                    final int hours = Integer.parseInt(splitString[0]);
                    final int minutes = Integer.parseInt(splitString[1]);
                    return hours * 3600 + minutes * 60;
                }
                return returnSeconds;
            }
            catch (final Exception ex) {}
        }
        return returnSeconds;
    }
    
    public void fetchAliases(final UltimateAutoRestart main) {
        try {
            final String pluginString = Objects.requireNonNull(main.getServer().getPluginManager().getPlugin("UltimateAutoRestart")).getDescription().getCommands().toString();
            final Pattern p = Pattern.compile("\\[(.*?)\\]");
            final Matcher m = p.matcher(pluginString);
            String extracted = null;
            while (m.find()) {
                extracted = m.group(1);
            }
            final String[] splitExtracted = Objects.requireNonNull(extracted).split(",");
            String[] array;
            for (int length = (array = splitExtracted).length, i = 0; i < length; ++i) {
                final String s = array[i];
                this.aliases.add(s.toLowerCase());
            }
        }
        catch (final Exception ex) {}
    }
    
    public String convertSecondsToFormattedString(final UltimateAutoRestart main, final int seconds) {
        final long daysParsed = seconds / 86400;
        final long hoursParsed = seconds % 86400 / 3600;
        final long minutesParsed = seconds % 86400 % 3600 / 60;
        final long secondsParsed = seconds % 86400 % 3600 % 60;
        final StringBuilder stringBuilder = new StringBuilder();
        if (daysParsed > 0L && (!main.getNHandler().getCacheHandler().getDays().isEmpty() || !main.getNHandler().getCacheHandler().getDay().isEmpty())) {
            stringBuilder.append(daysParsed);
            if (daysParsed > 1L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getDays());
            }
            else {
                stringBuilder.append(main.getNHandler().getCacheHandler().getDay());
            }
        }
        if (hoursParsed > 0L && (!main.getNHandler().getCacheHandler().getHours().isEmpty() || !main.getNHandler().getCacheHandler().getHour().isEmpty())) {
            stringBuilder.append(hoursParsed);
            if (hoursParsed > 1L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getHours());
            }
            else {
                stringBuilder.append(main.getNHandler().getCacheHandler().getHour());
            }
        }
        if (minutesParsed > 0L && (!main.getNHandler().getCacheHandler().getMinutes().isEmpty() || !main.getNHandler().getCacheHandler().getMinute().isEmpty())) {
            if (hoursParsed > 1L && secondsParsed == 0L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getSplitter());
            }
            stringBuilder.append(minutesParsed);
            if (minutesParsed > 1L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getMinutes());
            }
            else {
                stringBuilder.append(main.getNHandler().getCacheHandler().getMinute());
            }
        }
        if (secondsParsed > 0L && (!main.getNHandler().getCacheHandler().getSeconds().isEmpty() || !main.getNHandler().getCacheHandler().getSecond().isEmpty())) {
            if (minutesParsed > 0L || hoursParsed > 0L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getSplitter());
            }
            stringBuilder.append(secondsParsed);
            if (secondsParsed > 1L) {
                stringBuilder.append(main.getNHandler().getCacheHandler().getSeconds());
            }
            else {
                stringBuilder.append(main.getNHandler().getCacheHandler().getSecond());
            }
        }
        String conversion = stringBuilder.toString();
        conversion = conversion.trim();
        if (conversion.endsWith(",")) {
            conversion = conversion.substring(0, conversion.length() - 1);
        }
        return trimEnd(stringBuilder.toString());
    }
    
    private static String trimEnd(final String s) {
        if (s == null || s.length() == 0) {
            return s;
        }
        int i;
        for (i = s.length(); i > 0 && Character.isWhitespace(s.charAt(i - 1)); --i) {}
        if (i == s.length()) {
            return s;
        }
        return s.substring(0, i);
    }
    
    public List<String> getAliases() {
        return this.aliases;
    }
}
