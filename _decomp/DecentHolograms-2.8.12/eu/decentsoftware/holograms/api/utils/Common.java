// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils;

import lombok.Generated;
import org.bukkit.command.CommandSender;
import net.md_5.bungee.api.ChatColor;
import java.util.List;
import eu.decentsoftware.holograms.api.utils.color.IridiumColorAPI;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

public final class Common
{
    public static final String NAME_REGEX = "[a-zA-Z0-9_-]+";
    private static final Pattern SPACING_CHARS_REGEX;
    public static String PREFIX;
    
    public static int randomInt(final int min, final int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
    
    public static float randomFloat() {
        return ThreadLocalRandom.current().nextFloat();
    }
    
    public static String colorize(final String string) {
        return IridiumColorAPI.process(string);
    }
    
    public static List<String> colorize(final List<String> list) {
        list.replaceAll(Common::colorize);
        return list;
    }
    
    public static String stripColors(final String string) {
        return ChatColor.stripColor(IridiumColorAPI.stripColorFormatting(string));
    }
    
    public static void tell(final CommandSender player, final String message) {
        player.sendMessage(colorize(message));
    }
    
    public static void tell(final CommandSender player, final String message, final Object... args) {
        tell(player, String.format(message, args));
    }
    
    public static String removeSpacingChars(final String string) {
        if (string == null) {
            return null;
        }
        return Common.SPACING_CHARS_REGEX.matcher(string).replaceAll("");
    }
    
    public static boolean isVersionHigher(final String currentVersion, final String newVersion) {
        if (isVersionInvalid(currentVersion) || isVersionInvalid(newVersion)) {
            return false;
        }
        final String[] currentVersionParts = currentVersion.split("\\.");
        final String[] newVersionParts = newVersion.split("\\.");
        for (int i = 0; i < 3; ++i) {
            final int currentVersionPart = Integer.parseInt(currentVersionParts[i]);
            final int newVersionPart = Integer.parseInt(newVersionParts[i]);
            if (newVersionPart > currentVersionPart) {
                return true;
            }
            if (newVersionPart < currentVersionPart) {
                return false;
            }
        }
        return false;
    }
    
    private static boolean isVersionInvalid(final String version2) {
        return version2 == null || !version2.matches("\\d+\\.\\d+\\.\\d+(\\.\\d+)?");
    }
    
    @Generated
    private Common() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        SPACING_CHARS_REGEX = Pattern.compile("[_ \\-]+");
        Common.PREFIX = "&8[&3DecentHolograms&8] &7";
    }
}
