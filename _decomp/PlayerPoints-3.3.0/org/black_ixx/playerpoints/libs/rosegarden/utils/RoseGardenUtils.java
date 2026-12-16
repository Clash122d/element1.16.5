// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.utils;

import java.util.concurrent.TimeUnit;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.util.function.ToIntFunction;
import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import java.util.logging.Logger;

public final class RoseGardenUtils
{
    public static final String GRADIENT = "<g:#8A2387:#E94057:#F27121>";
    public static final String PREFIX = "&7[<g:#8A2387:#E94057:#F27121>RoseGarden&7] ";
    private static Logger logger;
    
    private RoseGardenUtils() {
    }
    
    public static Logger getLogger() {
        if (RoseGardenUtils.logger == null) {
            (RoseGardenUtils.logger = new Logger("RoseGarden", null) {}).setParent(Bukkit.getLogger());
            RoseGardenUtils.logger.setLevel(Level.ALL);
        }
        return RoseGardenUtils.logger;
    }
    
    public static boolean containsConfigSpecialCharacters(final String string) {
        for (final char c : string.toCharArray()) {
            if (c != '\n' && (' ' > c || c > '~') && (c == '\u0085' || (c >= ' ' && c <= '\ud7ff') || (c >= '\ue000' && c <= '\ufffd') || (c >= 65536 && c <= 1114111))) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isUpdateAvailable(final String latest, final String current) {
        if (latest == null || current == null) {
            return false;
        }
        int[] latestSplit = Arrays.stream(latest.replaceAll("[^0-9.]", "").split(Pattern.quote("."))).mapToInt(Integer::parseInt).toArray();
        int[] currentSplit = Arrays.stream(current.replaceAll("[^0-9.]", "").split(Pattern.quote("."))).mapToInt(Integer::parseInt).toArray();
        if (latestSplit.length > currentSplit.length) {
            currentSplit = Arrays.copyOf(currentSplit, latestSplit.length);
        }
        else if (currentSplit.length > latestSplit.length) {
            latestSplit = Arrays.copyOf(latestSplit, currentSplit.length);
        }
        for (int i = 0; i < latestSplit.length; ++i) {
            if (latestSplit[i] > currentSplit[i]) {
                return true;
            }
            if (currentSplit[i] > latestSplit[i]) {
                break;
            }
        }
        return false;
    }
    
    public static boolean isRelocated() {
        final String defaultPackage = "dev,rosewood,rosegarden".replace(",", ".");
        return !RosePlugin.class.getPackage().getName().startsWith(defaultPackage);
    }
    
    public static void sendMessage(final CommandSender recipient, final String message) {
        recipient.sendMessage(HexUtils.colorify("&7[<g:#8A2387:#E94057:#F27121>RoseGarden&7] " + message));
    }
    
    public static void sendMessage(final CommandSender recipient, final String message, final StringPlaceholders placeholders) {
        sendMessage(recipient, placeholders.apply(message));
    }
    
    public static long timeUnitToTicks(final long value, final TimeUnit timeUnit) {
        return Math.round(timeUnit.toMillis(value) / 50.0);
    }
}
