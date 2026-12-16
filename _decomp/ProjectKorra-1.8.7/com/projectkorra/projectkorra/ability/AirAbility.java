// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.airbending.AirSpout;
import org.bukkit.Sound;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.List;
import com.projectkorra.projectkorra.GeneralMethods;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.airbending.Suffocate;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public abstract class AirAbility extends ElementalAbility
{
    public AirAbility(final Player player) {
        super(player);
    }
    
    public static void breakBreathbendingHold(final Entity entity) {
        if (Suffocate.isBreathbent(entity)) {
            Suffocate.breakSuffocate(entity);
            return;
        }
        if (entity instanceof final Player player) {
            if (Suffocate.isChannelingSphere(player)) {
                Suffocate.remove(player);
            }
        }
    }
    
    public static ParticleEffect getAirbendingParticles() {
        final String particle = CoreAbility.getConfig().getString("Properties.Air.Particles");
        if (particle == null) {
            return ParticleEffect.CLOUD;
        }
        if (particle.equalsIgnoreCase("spell")) {
            return ParticleEffect.SPELL;
        }
        if (particle.equalsIgnoreCase("blacksmoke")) {
            return ParticleEffect.SMOKE;
        }
        if (particle.equalsIgnoreCase("smoke")) {
            return ParticleEffect.CLOUD;
        }
        if (particle.equalsIgnoreCase("smallsmoke")) {
            return ParticleEffect.SNOW_SHOVEL;
        }
        return ParticleEffect.CLOUD;
    }
    
    @Deprecated
    public static boolean isWithinAirShield(final Location loc) {
        final List<String> list = new ArrayList<String>();
        list.add("AirShield");
        return GeneralMethods.blockAbilities(null, list, loc, 0.0);
    }
    
    public static void playAirbendingParticles(final Location loc, final int amount) {
        new BukkitRunnable() {
            public void run() {
                AirAbility.playAirbendingParticles(loc, amount, (float)Math.random(), (float)Math.random(), (float)Math.random());
            }
        }.runTask((Plugin)ProjectKorra.plugin);
    }
    
    public static void playAirbendingParticles(final Location loc, final int amount, final float xOffset, final float yOffset, final float zOffset) {
        new BukkitRunnable() {
            public void run() {
                AirAbility.getAirbendingParticles().display(loc, xOffset, yOffset, zOffset, 0.0f, amount);
            }
        }.runTask((Plugin)ProjectKorra.plugin);
    }
    
    public static void playAirbendingSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Properties.Air.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Properties.Air.Sound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Properties.Air.Sound.Pitch");
            Sound sound = Sound.ENTITY_CREEPER_HURT;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Properties.Air.Sound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Properties.Air.Sound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    @Deprecated
    public static void removeAirSpouts(final Location loc, final double radius, final Player source) {
        AirSpout.removeSpouts(loc, radius, source);
    }
    
    @Deprecated
    public static void removeAirSpouts(final Location loc, final Player source) {
        removeAirSpouts(loc, 1.5, source);
    }
    
    @Override
    public boolean isIgniteAbility() {
        return false;
    }
    
    @Override
    public boolean isExplosiveAbility() {
        return false;
    }
    
    @Override
    public Element getElement() {
        return Element.AIR;
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        super.handleCollision(collision);
        if (collision.isRemovingFirst()) {
            new BukkitRunnable() {
                public void run() {
                    final ParticleEffect.ParticleData particleData = new ParticleEffect.BlockData(Material.WHITE_WOOL);
                    ParticleEffect.BLOCK_CRACK.display(particleData, 1.0f, 1.0f, 1.0f, 0.1f, 10, collision.getLocationFirst(), 50.0);
                }
            }.runTask((Plugin)ProjectKorra.plugin);
        }
    }
}
