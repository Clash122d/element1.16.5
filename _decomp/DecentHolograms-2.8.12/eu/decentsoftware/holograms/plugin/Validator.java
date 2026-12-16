// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import eu.decentsoftware.holograms.api.utils.Common;
import eu.decentsoftware.holograms.api.Lang;
import org.bukkit.command.CommandSender;
import org.bukkit.inventory.ItemStack;
import eu.decentsoftware.holograms.api.utils.items.HologramItem;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.Settings;
import lombok.NonNull;
import java.util.Arrays;
import eu.decentsoftware.holograms.api.holograms.enums.EnumFlag;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.commands.DecentCommandException;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.api.DecentHolograms;

public final class Validator
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    
    public static Hologram getHologram(final String name) throws DecentCommandException {
        final Hologram hologram = Validator.DECENT_HOLOGRAMS.getHologramManager().getHologram(name);
        if (hologram == null) {
            throw new DecentCommandException("Hologram with that name couldn't be found.");
        }
        return hologram;
    }
    
    public static HologramPage getHologramPage(final Hologram hologram, int index) throws DecentCommandException {
        index = getIntegerInRange(index, 1, hologram.size(), "Page index must be in bounds of given hologram.");
        return hologram.getPage(index);
    }
    
    public static HologramLine getHologramLine(final HologramPage page, final int index, final String message) throws DecentCommandException {
        final HologramLine line = page.getLine(getHologramLineIndex(page, index) - 1);
        if (line == null) {
            throw new DecentCommandException(message);
        }
        return line;
    }
    
    public static HologramLine getHologramLine(final HologramPage page, final int index) throws DecentCommandException {
        return getHologramLine(page, index, "Hologram line couldn't be found.");
    }
    
    public static Hologram getHologram(final String name, final String message) throws DecentCommandException {
        final Hologram hologram = Validator.DECENT_HOLOGRAMS.getHologramManager().getHologram(name);
        if (hologram == null) {
            throw new DecentCommandException(message);
        }
        return hologram;
    }
    
    public static HologramPage getHologramPage(final Hologram hologram, int index, final String message) throws DecentCommandException {
        index = getIntegerInRange(index, 1, hologram.size(), message);
        return hologram.getPage(index - 1);
    }
    
    public static HologramPage getHologramPage(final Hologram hologram, final String indexString, final String message) throws DecentCommandException {
        final int index = getInteger(indexString, 1, hologram.size(), message);
        return hologram.getPage(index - 1);
    }
    
    public static int getHologramLineIndex(final HologramPage page, final int index) throws DecentCommandException {
        return getIntegerInRange(index, 1, page.size(), "Line index must be in bounds of given hologram page.");
    }
    
    public static int getHologramLineIndex(final HologramPage page, final String index) throws DecentCommandException {
        return getInteger(index, 1, page.size(), "Line index must be in bounds of given hologram page.");
    }
    
    public static EnumFlag getFlag(final String string, final String message) throws DecentCommandException {
        try {
            return EnumFlag.valueOf(string);
        }
        catch (final Exception e) {
            throw new DecentCommandException(message);
        }
    }
    
    @NonNull
    public static String getString(final String[] arr, final int beginIndex, final int endIndex) {
        return String.join(" ", (CharSequence[])Arrays.copyOfRange(arr, beginIndex, endIndex));
    }
    
    @NonNull
    public static String getLineContent(final String[] args, final int beginIndex) {
        if (args == null) {
            throw new NullPointerException("args is marked non-null but is null");
        }
        String text = Settings.DEFAULT_TEXT;
        if (args.length > beginIndex) {
            final String[] textArray = Arrays.copyOfRange(args, beginIndex, args.length);
            text = ((textArray.length == 1) ? textArray[0] : String.join(" ", (CharSequence[])textArray));
        }
        return text;
    }
    
    @NonNull
    public static String getLineContent(final Player player, final String[] args, final int beginIndex) {
        if (args == null) {
            throw new NullPointerException("args is marked non-null but is null");
        }
        String text = Settings.DEFAULT_TEXT;
        if (args.length > beginIndex) {
            final String[] textArray = Arrays.copyOfRange(args, beginIndex, args.length);
            text = ((textArray.length == 1) ? textArray[0] : String.join(" ", (CharSequence[])textArray));
            if (text.contains("<HAND>")) {
                final ItemStack itemStack = player.getInventory().getItemInMainHand();
                if (itemStack != null && !itemStack.getType().equals((Object)Material.AIR)) {
                    text = text.replace("<HAND>", HologramItem.fromItemStack(itemStack).getContent());
                }
                else {
                    text = text.replace("<HAND>", "STONE");
                }
            }
        }
        return text;
    }
    
    public static Player getPlayer(final CommandSender sender) throws DecentCommandException {
        if (sender instanceof Player) {
            return (Player)sender;
        }
        throw new DecentCommandException(Lang.ONLY_PLAYER.getValue());
    }
    
    public static boolean isPlayer(final CommandSender sender) {
        return sender instanceof Player;
    }
    
    public static int getIntegerInRange(final int i, final int min, final int max, final String message) throws DecentCommandException {
        if (i < min || i > max) {
            throw new DecentCommandException(Common.PREFIX + "&c" + message);
        }
        return i;
    }
    
    public static int getInteger(final String string, final String message) throws DecentCommandException {
        try {
            return Integer.parseInt(string);
        }
        catch (final NumberFormatException ex) {
            throw new DecentCommandException(message);
        }
    }
    
    public static int getInteger(final String string) {
        try {
            return Integer.parseInt(string);
        }
        catch (final NumberFormatException ex) {
            return -1;
        }
    }
    
    public static int getInteger(final String string, final int min, final int max, final String message) throws DecentCommandException {
        try {
            return getIntegerInRange(Integer.parseInt(string), min, max, message);
        }
        catch (final NumberFormatException ex) {
            throw new DecentCommandException(message);
        }
    }
    
    public static boolean isInteger(final String string) {
        try {
            Integer.parseInt(string);
            return true;
        }
        catch (final NumberFormatException ex) {
            return false;
        }
    }
    
    public static float getFloat(final String string, final double min, final double max, final String message) throws DecentCommandException {
        final float d = getFloat(string, message);
        if (d < min || d > max) {
            throw new DecentCommandException(message);
        }
        return d;
    }
    
    public static float getFloat(final String string, final String message) throws DecentCommandException {
        try {
            return Float.parseFloat(string);
        }
        catch (final NumberFormatException ex) {
            throw new DecentCommandException(message);
        }
    }
    
    public static boolean isFloat(final String string) {
        try {
            Float.parseFloat(string);
            return true;
        }
        catch (final NumberFormatException ex) {
            return false;
        }
    }
    
    public static double getDouble(final String string, final double min, final double max, final String message) throws DecentCommandException {
        final double d = getDouble(string, message);
        if (d < min || d > max) {
            throw new DecentCommandException(message);
        }
        return d;
    }
    
    public static double getDouble(final String string, final String message) throws DecentCommandException {
        try {
            return Double.parseDouble(string);
        }
        catch (final NumberFormatException ex) {
            throw new DecentCommandException(message);
        }
    }
    
    public static boolean isDouble(final String string) {
        try {
            Double.parseDouble(string);
            return true;
        }
        catch (final NumberFormatException ex) {
            return false;
        }
    }
    
    public static double getByte(final String string, final byte min, final byte max, final String message) throws DecentCommandException {
        final double d = getByte(string, message);
        if (d < min || d > max) {
            throw new DecentCommandException(message);
        }
        return d;
    }
    
    public static double getByte(final String string, final String message) throws DecentCommandException {
        try {
            return Double.parseDouble(string);
        }
        catch (final NumberFormatException ex) {
            throw new DecentCommandException(message);
        }
    }
    
    public static boolean isByte(final String string) {
        try {
            Double.parseDouble(string);
            return true;
        }
        catch (final NumberFormatException ex) {
            return false;
        }
    }
    
    public static boolean getBoolean(final String string, final String message) throws DecentCommandException {
        try {
            return Boolean.parseBoolean(string);
        }
        catch (final Exception e) {
            throw new DecentCommandException(message);
        }
    }
    
    public static boolean isBoolean(final String string) {
        try {
            Boolean.parseBoolean(string);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static double getDouble(final String string) {
        try {
            return Double.parseDouble(string);
        }
        catch (final Exception ignored) {
            return 0.0;
        }
    }
    
    public static double getLocationValue(@NotNull String string, final double initialValue) {
        boolean isDiff = false;
        if (string.startsWith("~")) {
            isDiff = true;
            string = string.substring(1);
        }
        final double number = getDouble(string);
        if (isDiff) {
            return initialValue + number;
        }
        return number;
    }
    
    @Generated
    private Validator() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
    }
}
