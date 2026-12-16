// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.schematic;

import lombok.Generated;
import java.util.Iterator;
import java.util.HashMap;
import java.util.List;
import org.bukkit.Material;
import java.util.Map;
import splug.slib.schematic.Schematic;
import java.util.logging.Logger;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class SchematicParser
{
    public static Schematic parseSchematic(@NonNull final ConfigurationSection schemSection, final Logger logger) {
        if (schemSection == null) {
            throw new NullPointerException("schemSection is marked non-null but is null");
        }
        final Map<Integer, Material> structure = parseStructure(schemSection, logger);
        if (structure.isEmpty()) {
            return null;
        }
        final List<Integer> blocksList = schemSection.getIntegerList("blocks");
        if (blocksList.isEmpty()) {
            logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§cSchematicParser§f] §c\u0421\u043f\u0438\u0441\u043e\u043a \u0431\u043b\u043e\u043a\u043e\u0432 §6blocks §c\u043f\u0443\u0441\u0442 §f| \u043f\u0443\u0442\u044c: %s".formatted(schemSection.getCurrentPath()));
            return null;
        }
        final int[] blocks = new int[blocksList.size()];
        for (int i = 0; i < blocksList.size(); ++i) {
            blocks[i] = blocksList.get(i);
        }
        final int xSize = schemSection.getInt("size.x");
        final int zSize = schemSection.getInt("size.z");
        if (xSize == 0 || zSize == 0) {
            logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§cSchematicParser§f] §c\u0420\u0430\u0437\u043c\u0435\u0440\u044b §6xz §c\u043d\u0435 \u043c\u043e\u0433\u0443\u0442 \u0440\u0430\u0432\u043d\u044f\u0442\u0441\u044f §60§f| \u043f\u0443\u0442\u044c: %s".formatted(schemSection.getCurrentPath()));
            return null;
        }
        final int xOffset = schemSection.getInt("offset.x");
        final int yOffset = schemSection.getInt("offset.y");
        final int zOffset = schemSection.getInt("offset.z");
        return new Schematic(structure, blocks, xSize, zSize, xOffset, yOffset, zOffset);
    }
    
    private static Map<Integer, Material> parseStructure(@NonNull final ConfigurationSection schemSection, final Logger logger) {
        if (schemSection == null) {
            throw new NullPointerException("schemSection is marked non-null but is null");
        }
        final Map<Integer, Material> out = new HashMap<Integer, Material>();
        final ConfigurationSection structureSection = schemSection.getConfigurationSection("structure");
        if (structureSection == null) {
            logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§cSchematicParser§f] §c\u041d\u0435\u0443\u0434\u0430\u0447\u043d\u0430\u044f \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0430 \u0441\u0435\u043a\u0446\u0438\u0438 §6structure §f|" + " \u0421\u0435\u043a\u0446\u0438\u044f \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 §f| \u043f\u0443\u0442\u044c: %s".formatted(schemSection.getCurrentPath()));
            return out;
        }
        for (final String key : structureSection.getKeys(false)) {
            final Material material = Material.getMaterial(key.toUpperCase());
            if (material == null) {
                logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§cSchematicParser§f] §c\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u044b\u0439 material §6%s §f| \u043f\u0443\u0442\u044c: %s".formatted(key, schemSection.getCurrentPath()));
            }
            else {
                out.put(structureSection.getInt(key), material);
            }
        }
        return out;
    }
    
    @Generated
    private SchematicParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "SchematicParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof SchematicParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
