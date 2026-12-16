// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import java.util.ArrayList;
import com.jedk1.jedcore.JedCore;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.World;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.jedk1.jedcore.util.FireTick;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.Iterator;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.Server;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FirePunch extends FireAbility implements AddonAbility
{
    private static final List<UUID> RECENT;
    private static Boolean enabled;
    
    public FirePunch(final Player player) {
        super(player);
        if (!getRecent().contains(player.getUniqueId())) {
            getRecent().add(player.getUniqueId());
        }
    }
    
    public static void display(final Server server) {
        if (!getEnabled()) {
            return;
        }
        for (final Player player : server.getOnlinePlayers()) {
            final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
            if (bPlayer != null && bPlayer.canBend(getAbility("FirePunch"))) {
                display(player);
            }
        }
    }
    
    private static void display(final Player player) {
        final Location offset = GeneralMethods.getRightSide(player.getLocation(), 0.55).add(0.0, 1.2, 0.0);
        final Vector dir = player.getEyeLocation().getDirection();
        final Location rightHand = offset.toVector().add(dir.clone().multiply(0.8)).toLocation(player.getWorld());
        ParticleEffect.FLAME.display(0.0f, 0.0f, 0.0f, 0.0f, 3, rightHand, 257.0);
        ParticleEffect.SMOKE.display(0.0f, 0.0f, 0.0f, 0.0f, 3, rightHand, 257.0);
    }
    
    public static boolean punch(final Player player, final LivingEntity target) {
        if (!getEnabled()) {
            return false;
        }
        if (player == null || player.isDead() || !player.isOnline()) {
            return false;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer.canBend(getAbility("FirePunch")) && getRecent().contains(player.getUniqueId())) {
            bPlayer.addCooldown((Ability)getAbility("FirePunch"), getStaticCooldown(player.getWorld()));
            getRecent().remove(player.getUniqueId());
            playFirebendingParticles(target.getLocation().add(0.0, 1.0, 0.0), 1, 0.0f, 0.0f, 0.0f);
            final DamageAbility da = new DamageAbility(player);
            da.remove();
            DamageHandler.damageEntity((Entity)target, getDamage(target.getWorld()), (Ability)da);
            FireTick.set((Entity)target, getFireTicks(target.getWorld()) / 50);
            if (getStaticCooldown(target.getWorld()) > getFireTicks(target.getWorld())) {
                new FireDamageTimer((Entity)target, player);
            }
            return true;
        }
        return false;
    }
    
    public static boolean getEnabled() {
        if (FirePunch.enabled != null) {
            return FirePunch.enabled;
        }
        final ConfigurationSection config = JedCoreConfig.getConfig((World)null);
        final boolean value = config.getBoolean("Abilities.Fire.FirePunch.Enabled");
        FirePunch.enabled = value;
        return value;
    }
    
    public static double getDamage(final World world) {
        final ConfigurationSection config = JedCoreConfig.getConfig(world);
        return config.getDouble("Abilities.Fire.FirePunch.Damage");
    }
    
    public static int getFireTicks(final World world) {
        final ConfigurationSection config = JedCoreConfig.getConfig(world);
        return config.getInt("Abilities.Fire.FirePunch.FireTicks");
    }
    
    public static long getStaticCooldown(final World world) {
        final ConfigurationSection config = JedCoreConfig.getConfig(world);
        return config.getLong("Abilities.Fire.FirePunch.Cooldown");
    }
    
    public static List<UUID> getRecent() {
        return FirePunch.RECENT;
    }
    
    public void progress() {
    }
    
    public long getCooldown() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getLong("Abilities.Fire.FirePunch.Cooldown");
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "FirePunch";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.FirePunch.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.FirePunch.Enabled");
    }
    
    static {
        RECENT = new ArrayList<UUID>();
        FirePunch.enabled = null;
    }
    
    public static class DamageAbility extends FirePunch
    {
        public DamageAbility(final Player player) {
            super(player);
            this.start();
        }
        
        @Override
        public long getCooldown() {
            return 0L;
        }
        
        @Override
        public Location getLocation() {
            return null;
        }
        
        @Override
        public String getName() {
            return "FirePunch";
        }
        
        @Override
        public boolean isHarmlessAbility() {
            return false;
        }
        
        @Override
        public boolean isSneakAbility() {
            return false;
        }
        
        @Override
        public void progress() {
            this.remove();
        }
    }
}
