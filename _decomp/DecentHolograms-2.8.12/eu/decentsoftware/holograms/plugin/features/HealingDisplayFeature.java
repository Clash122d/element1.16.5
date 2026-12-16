// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.features;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import org.bukkit.entity.Player;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityRegainHealthEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.api.DecentHolograms;
import org.bukkit.event.Listener;
import eu.decentsoftware.holograms.api.features.AbstractFeature;

public class HealingDisplayFeature extends AbstractFeature implements Listener
{
    private static final DecentHolograms PLUGIN;
    private int duration;
    private String appearance;
    private boolean displayForPlayers;
    private boolean displayForMobs;
    private double heightOffset;
    
    public HealingDisplayFeature() {
        super("healing_display");
        this.duration = 40;
        this.appearance = "&a+ {heal}";
        this.displayForPlayers = true;
        this.displayForMobs = true;
        this.heightOffset = 0.0;
        this.reload();
    }
    
    @Override
    public void reload() {
        this.disable();
        final FileConfig config = Settings.getConfig();
        this.enabled = config.getBoolean("healing-display.enabled", this.enabled);
        this.duration = config.getInt("healing-display.duration", this.duration);
        this.appearance = config.getString("healing-display.appearance", this.appearance);
        this.heightOffset = config.getDouble("healing-display.height", this.heightOffset);
        this.displayForPlayers = config.getBoolean("damage-display.players", this.displayForPlayers);
        this.displayForMobs = config.getBoolean("damage-display.mobs", this.displayForMobs);
        if (this.enabled) {
            this.enable();
        }
    }
    
    @Override
    public void enable() {
        final JavaPlugin javaPlugin = HealingDisplayFeature.PLUGIN.getPlugin();
        javaPlugin.getServer().getPluginManager().registerEvents((Listener)this, (Plugin)javaPlugin);
        this.enabled = true;
    }
    
    @Override
    public void disable() {
        HandlerList.unregisterAll((Listener)this);
        this.enabled = false;
    }
    
    @Override
    public void destroy() {
        this.disable();
    }
    
    @Override
    public String getDescription() {
        return "Spawn a temporary hologram displaying heals.";
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onRegain(final EntityRegainHealthEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final double heal = e.getAmount();
        if (heal <= 0.0) {
            return;
        }
        final Entity entity = e.getEntity();
        if (!(entity instanceof LivingEntity) || entity instanceof ArmorStand) {
            return;
        }
        final LivingEntity livingEntity = (LivingEntity)entity;
        if (livingEntity.getHealth() == livingEntity.getMaxHealth()) {
            return;
        }
        if (entity instanceof Player && !this.displayForPlayers) {
            return;
        }
        if (!(entity instanceof Player) && !this.displayForMobs) {
            return;
        }
        final Location location = LocationUtils.randomizeLocation(entity.getLocation().clone().add(0.0, 1.0 + this.heightOffset, 0.0));
        final String text = this.appearance.replace("{heal}", FeatureCommons.formatNumber(heal));
        HealingDisplayFeature.PLUGIN.getHologramManager().spawnTemporaryHologramLine(location, text, this.duration);
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}
