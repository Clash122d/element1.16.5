// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.api.Position;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CollectionUtils;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologramLine;
import java.util.List;
import me.filoghost.holographicdisplays.plugin.internal.hologram.InternalHologram;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;

public class InternalHologramConfig
{
    private final String name;
    private final ConfigSection configSection;
    
    public InternalHologramConfig(final String name, final ConfigSection configSection) {
        this.name = name;
        this.configSection = configSection;
    }
    
    public InternalHologramConfig(final InternalHologram hologram) {
        this.name = hologram.getName();
        this.configSection = new ConfigSection();
        final List<String> serializedLines = this.serializeLines(hologram);
        final ConfigSection positionConfigSection = this.serializePosition(hologram.getPosition());
        this.configSection.setStringList("lines", serializedLines);
        this.configSection.setConfigSection("position", positionConfigSection);
    }
    
    public String getName() {
        return this.name;
    }
    
    public ConfigSection getSerializedConfigSection() {
        return this.configSection;
    }
    
    private List<String> serializeLines(final InternalHologram hologram) {
        return CollectionUtils.toArrayList(hologram.getLines(), InternalHologramLine::getSerializedString);
    }
    
    public List<InternalHologramLine> deserializeLines() throws InternalHologramLoadException {
        final List<String> serializedLines = this.configSection.getStringList("lines");
        if (serializedLines == null || serializedLines.size() == 0) {
            throw new InternalHologramLoadException("at least one line is required");
        }
        final List<InternalHologramLine> lines = new ArrayList<InternalHologramLine>();
        for (final String serializedLine : serializedLines) {
            try {
                lines.add(InternalHologramLineParser.parseLine(serializedLine));
            }
            catch (final InternalHologramLoadException e) {
                throw new InternalHologramLoadException("invalid line: " + e.getMessage(), e);
            }
        }
        return lines;
    }
    
    private ConfigSection serializePosition(final Position position) {
        final ConfigSection positionConfigSection = new ConfigSection();
        positionConfigSection.setString("world", position.getWorldName());
        positionConfigSection.setDouble("x", position.getX());
        positionConfigSection.setDouble("y", position.getY());
        positionConfigSection.setDouble("z", position.getZ());
        return positionConfigSection;
    }
    
    public Position deserializePosition() throws InternalHologramLoadException {
        final ConfigSection positionConfigSection = this.configSection.getConfigSection("position");
        if (positionConfigSection == null) {
            throw new InternalHologramLoadException("no position set");
        }
        try {
            final String worldName = positionConfigSection.getRequiredString("world");
            final double x = positionConfigSection.getRequiredDouble("x");
            final double y = positionConfigSection.getRequiredDouble("y");
            final double z = positionConfigSection.getRequiredDouble("z");
            return Position.of(worldName, x, y, z);
        }
        catch (final ConfigValueException e) {
            throw new InternalHologramLoadException("invalid position attribute \"" + e.getConfigPath() + "\"", e);
        }
    }
}
