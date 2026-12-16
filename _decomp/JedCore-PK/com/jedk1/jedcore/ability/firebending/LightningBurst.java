// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.FireAbility;
import java.util.HashMap;
import com.jedk1.jedcore.JedCore;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class LightningBurst extends LightningAbility implements AddonAbility
{
    private static final Map<Integer, Bolt> BOLTS;
    private static int ID;
    private final Random rand;
    private long cooldown;
    private long chargeUp;
    private double damage;
    private double radius;
    private long time;
    private boolean charged;
    
    public LightningBurst(final Player player) {
        super(player);
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)LightningBurst.class)) {
            return;
        }
        this.setFields();
        if (this.bPlayer.isAvatarState() || isSozinsComet(player.getWorld())) {
            this.chargeUp = 0L;
            this.cooldown = 0L;
        }
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public static void progressAll() {
        final Iterator<Bolt> iterator = LightningBurst.BOLTS.values().iterator();
        while (iterator.hasNext()) {
            final Bolt bolt = iterator.next();
            bolt.progress(iterator);
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Fire.LightningBurst.Cooldown");
        this.chargeUp = config.getLong("Abilities.Fire.LightningBurst.ChargeUp");
        this.damage = config.getDouble("Abilities.Fire.LightningBurst.Damage");
        this.radius = config.getDouble("Abilities.Fire.LightningBurst.Radius");
    }
    
    private void spawnBolt(final Player player, final Location location, final double max, final double gap, final int arc, final boolean dodamage) {
        final int id = LightningBurst.ID;
        LightningBurst.BOLTS.put(id, new Bolt(this, location, id, max, gap, arc, dodamage));
        if (LightningBurst.ID == Integer.MAX_VALUE) {
            LightningBurst.ID = Integer.MIN_VALUE;
        }
        ++LightningBurst.ID;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (GeneralMethods.isRegionProtectedFromBuild(this.player, "LightningBurst", this.player.getLocation())) {
            this.remove();
            return;
        }
        if (this.player.isSneaking()) {
            if (System.currentTimeMillis() > this.time + this.chargeUp) {
                this.setCharging(false);
                this.displayCharging();
            }
            return;
        }
        if (!this.isCharging()) {
            final Location fake = this.player.getLocation().add(0.0, -2.0, 0.0);
            fake.setPitch(0.0f);
            for (int i = -180; i < 180; i += 55) {
                fake.setYaw((float)i);
                for (double j = -180.0; j <= 180.0; j += 55.0) {
                    final Location temp = fake.clone();
                    Vector dir = fake.getDirection().clone().multiply(2.0 * Math.cos(Math.toRadians(j)));
                    temp.add(dir);
                    temp.setY(temp.getY() + 2.0 + 2.0 * Math.sin(Math.toRadians(j)));
                    dir = GeneralMethods.getDirection(this.player.getLocation().add(0.0, 0.0, 0.0), temp);
                    this.spawnBolt(this.player, this.player.getLocation().clone().add(0.0, 1.0, 0.0).setDirection(dir), this.radius, 1.0, 20, true);
                }
            }
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        this.remove();
    }
    
    private void displayCharging() {
        final Location fake = this.player.getLocation().add(0.0, 0.0, 0.0);
        fake.setPitch(0.0f);
        for (int i = -180; i < 180; i += 55) {
            fake.setYaw((float)i);
            for (double j = -180.0; j <= 180.0; j += 55.0) {
                if (this.rand.nextInt(100) == 0) {
                    final Location temp = fake.clone();
                    Vector dir = fake.getDirection().clone().multiply(1.2 * Math.cos(Math.toRadians(j)));
                    temp.add(dir);
                    temp.setY(temp.getY() + 1.2 + 1.2 * Math.sin(Math.toRadians(j)));
                    dir = GeneralMethods.getDirection(temp, this.player.getLocation().add(0.0, 1.0, 0.0));
                    this.spawnBolt(this.player, temp.setDirection(dir), 1.0, 0.2, 20, false);
                }
            }
        }
    }
    
    public boolean isCharging() {
        return !this.charged;
    }
    
    public void setCharging(final boolean charging) {
        this.charged = !charging;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "LightningBurst";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.LightningBurst.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.LightningBurst.Enabled");
    }
    
    static {
        BOLTS = new HashMap<Integer, Bolt>();
        LightningBurst.ID = Integer.MIN_VALUE;
    }
    
    public class Bolt
    {
        private final LightningBurst ability;
        private Location location;
        private final float initYaw;
        private final float initPitch;
        private double step;
        private final double max;
        private final double gap;
        private final int id;
        private final int arc;
        private final boolean doDamage;
        
        public Bolt(final LightningBurst ability, final Location location, final int id, final double max, final double gap, final int arc, final boolean doDamage) {
            this.ability = ability;
            this.location = location;
            this.id = id;
            this.max = max;
            this.arc = arc;
            this.gap = gap;
            this.doDamage = doDamage;
            this.initYaw = location.getYaw();
            this.initPitch = location.getPitch();
        }
        
        private void progress(final Iterator<Bolt> iterator) {
            if (this.step >= this.max) {
                iterator.remove();
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(LightningBurst.this.player, "LightningBurst", this.location) || !LightningBurst.this.isTransparent(this.location.getBlock())) {
                iterator.remove();
                return;
            }
            for (double step = 0.2, i = 0.0; i < this.gap; i += step) {
                this.step += step;
                FireAbility.playLightningbendingParticle(this.location = this.location.add(this.location.getDirection().clone().multiply(step)), 0.0f, 0.0f, 0.0f);
            }
            switch (LightningBurst.this.rand.nextInt(3)) {
                case 0: {
                    this.location.setYaw(this.initYaw - this.arc);
                    break;
                }
                case 1: {
                    this.location.setYaw(this.initYaw + this.arc);
                    break;
                }
                default: {
                    this.location.setYaw(this.initYaw);
                    break;
                }
            }
            switch (LightningBurst.this.rand.nextInt(3)) {
                case 0: {
                    this.location.setPitch(this.initPitch - this.arc);
                    break;
                }
                case 1: {
                    this.location.setPitch(this.initPitch + this.arc);
                    break;
                }
                default: {
                    this.location.setPitch(this.initPitch);
                    break;
                }
            }
            if (LightningBurst.this.rand.nextInt(3) == 0) {
                this.location.getWorld().playSound(this.location, Sound.ENTITY_CREEPER_PRIMED, 1.0f, 0.0f);
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.0)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != LightningBurst.this.player.getEntityId() && this.doDamage) {
                    DamageHandler.damageEntity(entity, LightningBurst.this.damage, (Ability)this.ability);
                }
            }
        }
    }
}
