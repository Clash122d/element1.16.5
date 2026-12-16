// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.features;

import eu.decentsoftware.holograms.api.DecentHologramsAPI;
import org.bukkit.Material;
import org.bukkit.potion.PotionEffectType;
import lombok.NonNull;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import eu.decentsoftware.holograms.api.utils.location.LocationUtils;
import org.bukkit.entity.Player;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;
import eu.decentsoftware.holograms.api.Settings;
import eu.decentsoftware.holograms.api.DecentHolograms;
import org.bukkit.event.Listener;
import eu.decentsoftware.holograms.api.features.AbstractFeature;

public class DamageDisplayFeature extends AbstractFeature implements Listener
{
    private static final DecentHolograms PLUGIN;
    private int duration;
    private String appearance;
    private String criticalAppearance;
    private boolean displayForPlayers;
    private boolean displayForMobs;
    private boolean zeroDamage;
    private double heightOffset;
    
    public DamageDisplayFeature() {
        super("damage_display");
        this.duration = 40;
        this.appearance = "&c{damage}";
        this.criticalAppearance = "&4&lCrit!&4 {damage}";
        this.displayForPlayers = true;
        this.displayForMobs = true;
        this.zeroDamage = false;
        this.heightOffset = 0.0;
        this.reload();
    }
    
    @Override
    public void reload() {
        this.disable();
        final FileConfig config = Settings.getConfig();
        this.enabled = config.getBoolean("damage-display.enabled", this.enabled);
        this.duration = config.getInt("damage-display.duration", this.duration);
        this.appearance = config.getString("damage-display.appearance", this.appearance);
        this.criticalAppearance = config.getString("damage-display.critical-appearance", this.criticalAppearance);
        this.heightOffset = config.getDouble("healing-display.height", this.heightOffset);
        this.displayForPlayers = config.getBoolean("damage-display.players", this.displayForPlayers);
        this.displayForMobs = config.getBoolean("damage-display.mobs", this.displayForMobs);
        this.zeroDamage = config.getBoolean("damage-display.zero-damage", this.zeroDamage);
        if (this.enabled) {
            this.enable();
        }
    }
    
    @Override
    public void enable() {
        final JavaPlugin javaPlugin = DamageDisplayFeature.PLUGIN.getPlugin();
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
        return "Spawn a temporary hologram displaying damage.";
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public void onDamage(final EntityDamageEvent e) {
        if (e.isCancelled()) {
            return;
        }
        final double damage = e.getFinalDamage();
        if (damage <= 0.0 && !this.zeroDamage) {
            return;
        }
        final Entity entity = e.getEntity();
        if (!(entity instanceof LivingEntity) || entity instanceof ArmorStand) {
            return;
        }
        if (entity instanceof Player && !this.displayForPlayers) {
            return;
        }
        if (!(entity instanceof Player) && !this.displayForMobs) {
            return;
        }
        final Location location = LocationUtils.randomizeLocation(entity.getLocation().clone().add(0.0, 1.0 + this.heightOffset, 0.0));
        final Entity damager = (e instanceof EntityDamageByEntityEvent) ? ((EntityDamageByEntityEvent)e).getDamager() : null;
        String currentAppearance;
        if (damager instanceof Player && this.isCritical((Player)damager)) {
            currentAppearance = this.criticalAppearance;
        }
        else {
            currentAppearance = this.appearance;
        }
        final String text = currentAppearance.replace("{damage}", FeatureCommons.formatNumber(damage));
        DamageDisplayFeature.PLUGIN.getHologramManager().spawnTemporaryHologramLine(location, text, this.duration);
    }
    
    private boolean isCritical(@NonNull final Player player) {
        if (player == null) {
            throw new NullPointerException("player is marked non-null but is null");
        }
        if (player.getFallDistance() <= 0.0f || player.isOnGround() || player.isInsideVehicle() || player.hasPotionEffect(PotionEffectType.BLINDNESS) || player.getLocation().getBlock().getType() == Material.LADDER || player.getLocation().getBlock().getType() == Material.VINE) {
            return false;
        }
        try {
            if (player.hasPotionEffect(PotionEffectType.getByName("SLOW_FALLING"))) {
                return false;
            }
        }
        catch (final Exception ex) {}
        return true;
    }
    
    static {
        PLUGIN = DecentHologramsAPI.get();
    }
}
