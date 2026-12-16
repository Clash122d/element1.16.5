// 
// Decompiled by Procyon v0.6.0
// 

package de.jeter.chatex.utils;

import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Map;
import org.bukkit.Bukkit;
import de.jeter.chatex.ChatEx;
import java.util.HashMap;

public class RGBColors
{
    private static final HashMap<String, String> placeHolderColorMap;
    private static Boolean supported;
    
    public static void load() {
        ChatEx.getInstance().getLogger().info("Server version:" + Bukkit.getVersion());
        if (isNotSupported()) {
            ChatEx.getInstance().getLogger().info("This server version doesn't support custom color codes!");
            return;
        }
        ChatEx.getInstance().getLogger().info("Version is later than 1.16. Loading RGB ColorCodes!");
        final ConfigurationSection configurationSection = Config.RGB_COLORS.getConfigurationSection();
        if (configurationSection == null) {
            ChatEx.getInstance().getLogger().info("No ColorCodes Specified!");
            return;
        }
        for (Map.Entry<String, Object> stringObjectEntry : configurationSection.getValues(false).entrySet()) {
            final String key = stringObjectEntry.getKey();
            final String value = stringObjectEntry.getValue();
            LogHelper.debug("Loading custom color code " + key + " with value " + value + " from config!");
            final String clearedValue = value.replaceFirst("#", "");
            final char[] valueChars = clearedValue.toCharArray();
            final StringBuilder rgbColor = new StringBuilder();
            rgbColor.append("§x");
            for (int i = 0; i < clearedValue.length(); ++i) {
                rgbColor.append("§").append(valueChars[i]);
            }
            LogHelper.debug("Putting KEY: " + key + " value: " + String.valueOf(rgbColor));
            RGBColors.placeHolderColorMap.put(key, rgbColor.toString());
        }
    }
    
    public static String translateCustomColorCodes(String s) {
        if (isNotSupported()) {
            return s;
        }
        s = translateSingleMessageColorCodes(s);
        for (final Map.Entry<String, String> stringColorEntry : RGBColors.placeHolderColorMap.entrySet()) {
            s = s.replace(stringColorEntry.getKey(), stringColorEntry.getValue());
        }
        return s;
    }
    
    public static String translateSingleMessageColorCodes(String s) {
        for (int i = 0; i < s.length(); ++i) {
            if (s.length() - i > 8) {
                final String tempString = s.substring(i, i + 8);
                if (tempString.startsWith("&#")) {
                    final char[] tempChars = tempString.replaceFirst("&#", "").toCharArray();
                    final StringBuilder rgbColor = new StringBuilder();
                    rgbColor.append("§x");
                    for (final char tempChar : tempChars) {
                        rgbColor.append("§").append(tempChar);
                    }
                    s = s.replaceAll(tempString, rgbColor.toString());
                }
            }
        }
        return s;
    }
    
    private static boolean isNotSupported() {
        if (RGBColors.supported == null) {
            try {
                final String version = Bukkit.getVersion();
                String ver = version.split("\\(MC: ")[1];
                final String[] numbers = ver.replaceAll("\\)", "").split("\\.");
                ver = numbers[0] + numbers[1];
                final int toCheck = Integer.valueOf(ver);
                LogHelper.debug(ver + "  INT: " + toCheck);
                RGBColors.supported = (toCheck >= 116);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        return !RGBColors.supported;
    }
    
    static {
        placeHolderColorMap = new HashMap<String, String>();
        RGBColors.supported = null;
    }
}
