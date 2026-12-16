// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.menu.scheme;

import me.lucko.helper.menu.Item;
import java.util.Arrays;
import me.lucko.helper.item.ItemStackBuilder;
import org.bukkit.Material;
import com.google.common.collect.Range;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class StandardSchemeMappings
{
    private static final Range<Integer> COLORED_MATERIAL_RANGE;
    private static final String[] BLOCK_COLORS;
    public static final SchemeMapping STAINED_GLASS;
    public static final SchemeMapping STAINED_GLASS_BLOCK;
    public static final SchemeMapping HARDENED_CLAY;
    public static final SchemeMapping WOOL;
    public static final SchemeMapping EMPTY;
    
    private static SchemeMapping forColoredMaterial(final String legacyName, final String modernSuffix) {
        final Material material = Material.getMaterial(legacyName);
        if (material != null) {
            return FunctionalSchemeMapping.of(data -> ItemStackBuilder.of(material).name("&f").data(data).build(null), StandardSchemeMappings.COLORED_MATERIAL_RANGE);
        }
        final Material[] materials = Arrays.stream(StandardSchemeMappings.BLOCK_COLORS).map(color -> Material.valueOf(color + modernSuffix)).toArray(Material[]::new);
        return FunctionalSchemeMapping.of(data -> ItemStackBuilder.of(materials[data]).name("&f").build(null), StandardSchemeMappings.COLORED_MATERIAL_RANGE);
    }
    
    private StandardSchemeMappings() {
        throw new UnsupportedOperationException("This class cannot be instantiated");
    }
    
    static {
        COLORED_MATERIAL_RANGE = Range.closed((Comparable)0, (Comparable)15);
        BLOCK_COLORS = new String[] { "WHITE", "ORANGE", "MAGENTA", "LIGHT_BLUE", "YELLOW", "LIME", "PINK", "GRAY", "LIGHT_GRAY", "CYAN", "PURPLE", "BLUE", "BROWN", "GREEN", "RED", "BLACK" };
        STAINED_GLASS = forColoredMaterial("STAINED_GLASS_PANE", "_STAINED_GLASS_PANE");
        STAINED_GLASS_BLOCK = forColoredMaterial("STAINED_GLASS", "_STAINED_GLASS");
        HARDENED_CLAY = forColoredMaterial("STAINED_CLAY", "_TERRACOTTA");
        WOOL = forColoredMaterial("WOOL", "_WOOL");
        EMPTY = new EmptySchemeMapping();
    }
}
