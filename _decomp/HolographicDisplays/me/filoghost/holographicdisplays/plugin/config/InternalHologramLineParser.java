// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import org.bukkit.Material;
import me.filoghost.holographicdisplays.plugin.lib.nbt.parser.MojangsonParseException;
import org.bukkit.Bukkit;
import me.filoghost.holographicdisplays.plugin.lib.nbt.parser.MojangsonParser;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.MaterialsHelper;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Strings;
import java.util.regex.Matcher;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Colors;
import me.filoghost.holographicdisplays.core.placeholder.parsing.StringWithPlaceholders;
import me.filoghost.holographicdisplays.plugin.format.DisplayFormat;
import org.bukkit.inventory.ItemStack;
import me.filoghost.holographicdisplays.plugin.internal.hologram.TextInternalHologramLine;
import me.filoghost.holographicdisplays.plugin.internal.hologram.ItemInternalHologramLine;
import java.util.Locale;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import java.util.regex.Pattern;

public class InternalHologramLineParser
{
    private static final String ICON_PREFIX = "icon:";
    private static final Pattern PLACEHOLDER_API_SHORT_FORMAT;
    
    public static InternalHologramLine parseLine(final String serializedLine) throws InternalHologramLoadException {
        if (serializedLine.toLowerCase(Locale.ROOT).startsWith("icon:")) {
            final String serializedIcon = serializedLine.substring("icon:".length());
            final ItemStack icon = parseItemStack(serializedIcon);
            return new ItemInternalHologramLine(serializedLine, icon);
        }
        final String displayText = parseText(serializedLine);
        return new TextInternalHologramLine(serializedLine, displayText);
    }
    
    protected static String parseText(final String serializedLine) {
        String displayText = DisplayFormat.apply(serializedLine, false);
        if (Settings.placeholderAPIExpandShortFormat) {
            displayText = expandPlaceholderAPIShortFormat(displayText);
        }
        displayText = StringWithPlaceholders.withEscapes(displayText).replaceOutsidePlaceholders(Colors::colorize);
        return displayText;
    }
    
    private static String expandPlaceholderAPIShortFormat(final String text) {
        final Matcher matcher = InternalHologramLineParser.PLACEHOLDER_API_SHORT_FORMAT.matcher(text);
        boolean foundMatch = matcher.find();
        if (!foundMatch) {
            return text;
        }
        final StringBuffer result = new StringBuffer();
        while (foundMatch) {
            final String placeholderContent = matcher.group(1);
            matcher.appendReplacement(result, "");
            result.append("{papi: ").append(StringWithPlaceholders.addEscapes(placeholderContent)).append("}");
            foundMatch = matcher.find();
        }
        matcher.appendTail(result);
        return result.toString();
    }
    
    private static ItemStack parseItemStack(String serializedItem) throws InternalHologramLoadException {
        serializedItem = serializedItem.trim();
        final int nbtStart = serializedItem.indexOf(123);
        final int nbtEnd = serializedItem.lastIndexOf(125);
        String nbtString = null;
        String basicItemData;
        if (nbtStart > 0 && nbtEnd > 0 && nbtEnd > nbtStart) {
            nbtString = serializedItem.substring(nbtStart, nbtEnd + 1);
            basicItemData = serializedItem.substring(0, nbtStart) + serializedItem.substring(nbtEnd + 1);
        }
        else {
            basicItemData = serializedItem;
        }
        basicItemData = Strings.stripChars(basicItemData, ' ');
        short dataValue = 0;
        String materialName;
        if (basicItemData.contains(":")) {
            final String[] materialAndDataValue = Strings.split(basicItemData, ":", 2);
            try {
                dataValue = (short)Integer.parseInt(materialAndDataValue[1]);
            }
            catch (final NumberFormatException e) {
                throw new InternalHologramLoadException("data value \"" + materialAndDataValue[1] + "\" is not a valid number");
            }
            materialName = materialAndDataValue[0];
        }
        else {
            materialName = basicItemData;
        }
        final Material material = MaterialsHelper.matchMaterial(materialName);
        if (material == null) {
            throw new InternalHologramLoadException("\"" + materialName + "\" is not a valid material");
        }
        final ItemStack itemStack = new ItemStack(material, 1, dataValue);
        if (nbtString != null) {
            try {
                MojangsonParser.parse(nbtString);
                Bukkit.getUnsafe().modifyItemStack(itemStack, nbtString);
            }
            catch (final MojangsonParseException e2) {
                throw new InternalHologramLoadException("invalid NBT data, " + e2.getMessage());
            }
            catch (final Exception e3) {
                throw new InternalHologramLoadException("unexpected exception while parsing NBT data", e3);
            }
        }
        return itemStack;
    }
    
    static {
        PLACEHOLDER_API_SHORT_FORMAT = Pattern.compile("%(.+?)%");
    }
}
