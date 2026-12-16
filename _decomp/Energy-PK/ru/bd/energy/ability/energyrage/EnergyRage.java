// 
// Decompiled by Procyon v0.6.0
// 

package ru.bd.energy.ability.energyrage;

import org.bukkit.metadata.MetadataValue;
import org.bukkit.metadata.FixedMetadataValue;
import org.bukkit.event.EventHandler;
import org.bukkit.event.world.ChunkUnloadEvent;
import org.bukkit.event.HandlerList;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import java.util.Iterator;
import org.bukkit.util.Vector;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Location;
import ru.bd.energy.HeadsContainer;
import java.util.concurrent.CopyOnWriteArrayList;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Bukkit;
import ru.bd.energy.Methods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.ArmorStand;
import java.util.List;
import org.bukkit.util.EulerAngle;
import org.bukkit.event.Listener;
import ru.bd.energy.EnergyAbility;

public class EnergyRage extends EnergyAbility implements Listener
{
    public static final double MAX_DISTANCE = 64.0;
    private double speed;
    private long cooldown;
    private double range;
    private double hitBoxRadius;
    private double damage;
    private double explosionRadius;
    private long revertTime;
    private EulerAngle rotation;
    private List<ArmorStand> heads;
    
    public EnergyRage(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass()) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        Methods.playSound(Sound.ENTITY_PARROT_IMITATE_WITHER, player.getLocation());
        Bukkit.getPluginManager().registerEvents((Listener)this, (Plugin)ProjectKorra.plugin);
        this.start();
    }
    
    private void setFields() {
        this.speed = this.config.getDouble("Speed");
        this.range = this.config.getDouble("Range");
        this.cooldown = this.config.getLong("Cooldown");
        final int headsCount = this.config.getInt("Heads");
        this.hitBoxRadius = this.config.getDouble("HitboxRadius");
        this.damage = this.config.getDouble("Damage");
        this.explosionRadius = this.config.getDouble("ExplosionRadius");
        this.revertTime = this.config.getLong("RevertTime");
        this.rotation = new EulerAngle(0.0, 0.0, 0.0);
        final Location origin = this.player.getEyeLocation();
        this.heads = new CopyOnWriteArrayList<ArmorStand>();
        for (int i = 0; i < headsCount; ++i) {
            final ArmorStand head = (ArmorStand)origin.getWorld().spawn(origin.clone().add(Math.random() * 2.0 - 1.0, -1.5, Math.random() * 2.0 - 1.0), (Class)ArmorStand.class, entity -> {
                entity.setInvulnerable(true);
                entity.getEquipment().setHelmet(this.getArmorstandHead());
                entity.setGravity(false);
                entity.setSmall(true);
                entity.setVisible(false);
                entity.setMetadata("ArmorStand", (MetadataValue)new FixedMetadataValue((Plugin)ProjectKorra.plugin, (Object)this));
            });
            this.heads.add(head);
            HeadsContainer.add(head);
        }
    }
    
    private ItemStack getArmorstandHead() {
        return Methods.getSkullByUrl("http://textures.minecraft.net/texture/3c0dae47a7675ba073d7ef55741f0fa5cce8b634e00ace65451c5576c27acc78");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked()) {
            this.remove();
            return;
        }
        if (this.checkDistance()) {
            this.remove();
            return;
        }
        final Location loc = this.player.getEyeLocation();
        final Vector dir = loc.getDirection().multiply(this.speed);
        for (final ArmorStand head : this.heads) {
            head.teleport(head.getLocation().add(dir.normalize()));
            head.setHeadPose(this.rotation);
            this.spawnParticles(head.getLocation());
            if (head.getEyeLocation().distance(loc) > this.range) {
                head.remove();
                this.heads.remove(head);
                return;
            }
            if (!head.isDead() && GeneralMethods.isObstructed(head.getLocation(), head.getLocation().add(dir.clone().multiply(2)))) {
                this.explode(head);
            }
            if (Methods.getAffected(head.getLocation(), this.hitBoxRadius, this.player) == null) {
                continue;
            }
            this.explode(head);
        }
        if (this.heads.isEmpty()) {
            this.remove();
            this.bPlayer.addCooldown((Ability)this);
        }
        this.rotation = this.rotation.add(0.0, Math.toRadians(30.0), 0.0);
    }
    
    public boolean checkDistance() {
        for (final ArmorStand armorStand : this.heads) {
            final Location current = this.player.getLocation();
            final Location location = armorStand.getLocation();
            if (location.getWorld() != current.getWorld()) {
                return true;
            }
            if (location.distanceSquared(current) >= 4096.0) {
                return true;
            }
        }
        return false;
    }
    
    private void explode(final ArmorStand head) {
        Methods.explodeWithTempBlocks((Ability)this, head.getLocation(), this.explosionRadius, this.revertTime);
        head.remove();
        this.heads.remove(head);
        if (Methods.getAffected(head.getLocation(), this.hitBoxRadius, this.player) != null) {
            DamageHandler.damageEntity((Entity)Methods.getAffected(head.getLocation(), this.hitBoxRadius, this.player), this.damage, (Ability)this);
        }
        head.getWorld().createExplosion(head.getLocation(), 0.0f);
    }
    
    private void spawnParticles(final Location location) {
        Methods.spawnDarkPurpleParticles(Methods.getRandomLocation(location, 3.0));
        Methods.displayParticle(Methods.getRandomLocation(location, 3.0), 0.0, 0.0, 0.6);
    }
    
    public void remove() {
        super.remove();
        for (final ArmorStand head : this.heads) {
            head.remove();
            HeadsContainer.remove(head);
        }
        HandlerList.unregisterAll((Listener)this);
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onChunkUnload(final ChunkUnloadEvent event) {
        final String chunk = event.getChunk().toString();
        if (this.heads.stream().anyMatch(head -> head.getLocation().getChunk().toString().equals(chunk))) {}
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "EnergyRage";
    }
    
    public String getInstructions() {
        return "\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0435: \u043d\u0430\u0436\u0430\u0442\u044c \u041b\u041a\u041c";
    }
    
    public String getDescription() {
        return "EnergyRage";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
}
