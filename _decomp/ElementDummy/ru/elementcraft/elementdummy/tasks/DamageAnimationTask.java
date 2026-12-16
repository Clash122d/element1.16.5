// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementdummy.tasks;

import java.util.logging.Level;
import eu.decentsoftware.holograms.api.DHAPI;
import java.util.List;
import ru.elementcraft.commons.java.JavaComponentReplacer;
import java.util.UUID;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.Location;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import java.util.logging.Logger;
import java.util.Random;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.text.DecimalFormat;
import org.bukkit.scheduler.BukkitRunnable;

public class DamageAnimationTask extends BukkitRunnable
{
    private static final DecimalFormat DECIMAL_FORMAT;
    private static final LegacyComponentSerializer COMPONENT_SERIALIZER;
    private static final Random RANDOM;
    private final Logger logger;
    private final Hologram hologram;
    private final Location location;
    private int maxTicks;
    
    public DamageAnimationTask(final Logger logger, final double damage, final Location location, final ComponentLike componentLike) {
        this.maxTicks = 40;
        this.logger = logger;
        final Location newLocation = location.clone().add(getRandomOffset(), 0.1, getRandomOffset());
        (this.hologram = DHAPI.createHologram(UUID.randomUUID().toString(), newLocation, (List)List.of(DamageAnimationTask.COMPONENT_SERIALIZER.serialize(new JavaComponentReplacer(componentLike).replace("{DAMAGE}", DamageAnimationTask.DECIMAL_FORMAT.format(damage)).get().asComponent())))).setUpdateInterval(1);
        this.location = newLocation;
    }
    
    public void run() {
        try {
            --this.maxTicks;
            this.location.add(0.0, 0.1, 0.0);
            DHAPI.moveHologram(this.hologram, this.location);
            if (this.maxTicks <= 0) {
                this.cancel();
                this.hologram.destroy();
            }
        }
        catch (final Exception e) {
            this.cancel();
            this.hologram.destroy();
            this.logger.log(Level.SEVERE, "Failed to handle animation task", e);
        }
    }
    
    private static double getRandomOffset() {
        return DamageAnimationTask.RANDOM.nextBoolean() ? DamageAnimationTask.RANDOM.nextDouble() : (-DamageAnimationTask.RANDOM.nextDouble());
    }
    
    static {
        DECIMAL_FORMAT = new DecimalFormat("#.##");
        COMPONENT_SERIALIZER = LegacyComponentSerializer.legacySection();
        RANDOM = new Random();
    }
}
