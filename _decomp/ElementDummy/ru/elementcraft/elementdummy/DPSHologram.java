// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy;

import ru.elementcraft.commons.java.JavaComponentReplacer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import java.util.List;
import eu.decentsoftware.holograms.api.DHAPI;
import java.util.UUID;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import ru.elementcraft.elementdummy.config.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.text.DecimalFormat;

public class DPSHologram
{
    private static final DecimalFormat DECIMAL_FORMAT;
    private static final LegacyComponentSerializer COMPONENT_SERIALIZER;
    private final ConfigurationProvider<Configuration> configurationProvider;
    private final WrappedNPC wrappedNPC;
    private final Hologram hologram;
    
    public DPSHologram(final ConfigurationProvider<Configuration> configurationProvider, final WrappedNPC wrappedNPC) {
        this.configurationProvider = configurationProvider;
        this.wrappedNPC = wrappedNPC;
        final Entity entity = this.wrappedNPC.getNpc().getEntity();
        final Location location = entity.getLocation().clone().add(0.0, entity.getHeight() + 1.0, 0.0);
        (this.hologram = DHAPI.createHologram(UUID.randomUUID().toString(), location, (List)this.createText())).setUpdateInterval(1);
    }
    
    private List<String> createText() {
        return List.of(DPSHologram.COMPONENT_SERIALIZER.serialize(new JavaComponentReplacer(((Configuration)this.configurationProvider.get()).getDpsInfo()).replace("{DPS}", DPSHologram.DECIMAL_FORMAT.format(this.wrappedNPC.getCurrentDPS())).get().asComponent()));
    }
    
    public void onUpdate() {
        DHAPI.setHologramLines(this.hologram, (List)this.createText());
    }
    
    public void destroy() {
        this.hologram.destroy();
    }
    
    static {
        DECIMAL_FORMAT = new DecimalFormat("#.##");
        COMPONENT_SERIALIZER = LegacyComponentSerializer.legacySection();
    }
}
