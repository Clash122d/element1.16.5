// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar.elementsphere;

import com.jedk1.jedcore.JedCore;
import java.util.List;
import java.util.Iterator;
import com.jedk1.jedcore.util.TempFallingBlock;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.Material;
import com.jedk1.jedcore.JCMethods;
import org.bukkit.block.BlockState;
import java.util.ArrayList;
import java.util.Set;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import java.util.Random;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class ESStream extends AvatarAbility implements AddonAbility
{
    Random rand;
    private long cooldown;
    private double knockback;
    private double range;
    private double damage;
    private boolean cancelAbility;
    private int requiredUses;
    private double radius;
    private long regen;
    private Location stream;
    private Location origin;
    private Vector dir;
    private int an;
    
    public ESStream(final Player player) {
        super(player);
        this.rand = new Random();
        if (!hasAbility(player, (Class)ElementSphere.class)) {
            return;
        }
        final ElementSphere currES = (ElementSphere)getAbility(player, (Class)ElementSphere.class);
        if (this.bPlayer.isOnCooldown("ESStream")) {
            return;
        }
        this.setFields();
        if (currES.getAirUses() < this.requiredUses || currES.getEarthUses() < this.requiredUses || currES.getFireUses() < this.requiredUses || currES.getWaterUses() < this.requiredUses) {
            return;
        }
        if (this.cancelAbility) {
            currES.remove();
        }
        else {
            currES.setAirUses(currES.getAirUses() - this.requiredUses);
            currES.setEarthUses(currES.getEarthUses() - this.requiredUses);
            currES.setFireUses(currES.getFireUses() - this.requiredUses);
            currES.setWaterUses(currES.getWaterUses() - this.requiredUses);
        }
        this.bPlayer.addCooldown("ESStream", this.getCooldown());
        this.stream = player.getEyeLocation();
        this.origin = player.getEyeLocation();
        this.dir = player.getEyeLocation().getDirection();
        this.an = 0;
        this.start();
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Avatar.ElementSphere.Stream.Cooldown");
        this.range = config.getDouble("Abilities.Avatar.ElementSphere.Stream.Range");
        this.damage = config.getDouble("Abilities.Avatar.ElementSphere.Stream.Damage");
        this.knockback = config.getDouble("Abilities.Avatar.ElementSphere.Stream.Knockback");
        this.requiredUses = config.getInt("Abilities.Avatar.ElementSphere.Stream.RequiredUses");
        this.cancelAbility = config.getBoolean("Abilities.Avatar.ElementSphere.Stream.EndAbility");
        this.radius = config.getInt("Abilities.Avatar.ElementSphere.Stream.ImpactCraterSize");
        this.regen = config.getLong("Abilities.Avatar.ElementSphere.Stream.ImpactRevert");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.origin.distance(this.stream) >= this.range) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "ElementSphere", this.stream)) {
            this.remove();
            return;
        }
        for (final Entity e : GeneralMethods.getEntitiesAroundPoint(this.stream, 1.5)) {
            if (e instanceof Player && (Player)e == this.player) {
                continue;
            }
            e.setVelocity(this.dir.normalize().multiply(this.knockback));
            if (!(e instanceof LivingEntity)) {
                continue;
            }
            DamageHandler.damageEntity(e, this.damage, (Ability)this);
        }
        if (!this.player.isDead() && hasAbility(this.player, (Class)ElementSphere.class)) {
            final Location loc = this.stream.clone();
            this.dir = GeneralMethods.getDirection(loc, this.player.getTargetBlock((Set)null, (int)this.range).getLocation()).normalize().multiply(1.2);
        }
        this.stream.add(this.dir);
        if (!this.isTransparent(this.stream.getBlock())) {
            final List<BlockState> blocks = new ArrayList<BlockState>();
            for (final Location loc2 : GeneralMethods.getCircle(this.stream, (int)this.radius, 0, false, true, 0)) {
                if (JCMethods.isUnbreakable(loc2.getBlock())) {
                    continue;
                }
                if (GeneralMethods.isRegionProtectedFromBuild((Ability)this, loc2)) {
                    continue;
                }
                blocks.add(loc2.getBlock().getState());
                RegenTempBlock.addTempRegen(loc2.getBlock(), Material.AIR, (byte)0, this.regen);
            }
            for (final Entity e2 : GeneralMethods.getEntitiesAroundPoint(this.stream, this.radius)) {
                if (e2 instanceof Player && (Player)e2 == this.player) {
                    continue;
                }
                e2.setVelocity(this.dir.normalize().multiply(this.knockback));
                if (!(e2 instanceof LivingEntity)) {
                    continue;
                }
                DamageHandler.damageEntity(e2, this.damage, (Ability)this);
            }
            ParticleEffect.FLAME.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.stream, 257.0);
            ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.stream, 257.0);
            ParticleEffect.FIREWORKS_SPARK.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.stream, 257.0);
            ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, this.stream, 257.0);
            ParticleEffect.EXPLOSION_HUGE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 5, this.stream, 257.0);
            this.stream.getWorld().playSound(this.stream, this.rand.nextBoolean() ? Sound.ENTITY_FIREWORK_ROCKET_BLAST : Sound.ENTITY_FIREWORK_ROCKET_BLAST_FAR, 1.0f, 1.0f);
            this.stream.getWorld().playSound(this.stream, this.rand.nextBoolean() ? Sound.ENTITY_FIREWORK_ROCKET_TWINKLE : Sound.ENTITY_FIREWORK_ROCKET_TWINKLE_FAR, 1.0f, 1.0f);
            for (final BlockState block : blocks) {
                double x = this.rand.nextDouble() / 3.0;
                double z = this.rand.nextDouble() / 3.0;
                x = (this.rand.nextBoolean() ? (-x) : x);
                z = (this.rand.nextBoolean() ? (-z) : z);
                new TempFallingBlock(block.getLocation().add(0.0, 1.0, 0.0), block.getType(), block.getData().getData(), this.dir.clone().add(new Vector(x, 0.0, z)).normalize().multiply(-1), (Ability)this);
            }
            this.remove();
            return;
        }
        this.an += 20;
        if (this.an > 360) {
            this.an = 0;
        }
        for (int i = 0; i < 4; ++i) {
            for (double d = -4.0; d <= 0.0; d += 0.1) {
                if (this.origin.distance(this.stream) >= d) {
                    final Location l = this.stream.clone().add(this.dir.clone().normalize().multiply(d));
                    double r = d * -1.0 / 5.0;
                    if (r > 0.75) {
                        r = 0.75;
                    }
                    final Vector ov = GeneralMethods.getOrthogonalVector(this.dir, this.an + 90 * i + d, r);
                    final Location pl = l.clone().add(ov.clone());
                    switch (i) {
                        case 0: {
                            ParticleEffect.FLAME.display(pl, 0.05f, 0.05f, 0.05f, 0.005f, 1);
                            break;
                        }
                        case 1: {
                            if (this.rand.nextInt(30) == 0) {
                                ParticleEffect.MOB_SPELL.display(255.0f, 255.0f, 255.0f, 0.003f, 0, pl, 257.0);
                                break;
                            }
                            ParticleEffect.MOB_SPELL_AMBIENT.display(pl, 0.05f, 0.05f, 0.05f, 0.005f, 1);
                            break;
                        }
                        case 2: {
                            GeneralMethods.displayColoredParticle(pl, "06C1FF");
                            break;
                        }
                        case 3: {
                            GeneralMethods.displayColoredParticle(pl, "754719");
                            break;
                        }
                    }
                }
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.stream;
    }
    
    public String getName() {
        return "ElementSphere Stream";
    }
    
    public boolean isHiddenAbility() {
        return true;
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
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Avatar.ElementSphere.Enabled");
    }
}
