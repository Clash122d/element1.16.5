// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import java.util.ArrayList;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.Iterator;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.firebending.BlazeArc;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.util.FireTick;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.waterbending.ice.PhaseChange;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.Random;
import java.util.UUID;
import java.util.List;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireBreath extends FireAbility implements AddonAbility
{
    public static List<UUID> rainbowPlayer;
    private static boolean easterEgg;
    private static String bindMsg;
    private static String unbindMsg;
    private static String deniedMsg;
    Random rand;
    private long time;
    private int ticks;
    private long cooldown;
    private long duration;
    private int particles;
    private double playerDamage;
    private double mobDamage;
    private int fireDuration;
    private int range;
    private boolean spawnFire;
    private boolean meltEnabled;
    private int meltChance;
    
    public FireBreath(final Player player) {
        super(player);
        this.rand = new Random();
        if (!this.bPlayer.canBend((CoreAbility)this) || hasAbility(player, (Class)FireBreath.class)) {
            return;
        }
        this.setFields();
        if (this.bPlayer.isAvatarState()) {
            this.range *= 2;
            this.playerDamage *= 1.5;
            this.mobDamage *= 2.0;
            this.duration *= 3L;
        }
        else if (isSozinsComet(player.getWorld())) {
            this.range *= 2;
            this.playerDamage *= 1.5;
            this.mobDamage *= 2.0;
        }
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    public static void toggleRainbowBreath(final Player player, final boolean activate) {
        if (FireBreath.easterEgg && (player.hasPermission("bending.ability.FireBreath.RainbowBreath") || player.getUniqueId().equals(UUID.fromString("4eb6315e-9dd1-49f7-b582-c1170e497ab0")) || player.getUniqueId().equals(UUID.fromString("d57565a5-e6b0-44e3-a026-979d5de10c4d")))) {
            if (activate) {
                if (!FireBreath.rainbowPlayer.contains(player.getUniqueId())) {
                    FireBreath.rainbowPlayer.add(player.getUniqueId());
                    player.sendMessage(String.valueOf(Element.FIRE.getColor()) + FireBreath.bindMsg);
                }
            }
            else if (FireBreath.rainbowPlayer.contains(player.getUniqueId())) {
                FireBreath.rainbowPlayer.remove(player.getUniqueId());
                player.sendMessage(String.valueOf(Element.FIRE.getColor()) + FireBreath.unbindMsg);
            }
        }
        else {
            player.sendMessage(String.valueOf(Element.FIRE.getColor()) + FireBreath.deniedMsg);
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Fire.FireBreath.Cooldown");
        this.duration = config.getLong("Abilities.Fire.FireBreath.Duration");
        this.particles = config.getInt("Abilities.Fire.FireBreath.Particles");
        this.playerDamage = config.getDouble("Abilities.Fire.FireBreath.Damage.Player");
        this.mobDamage = config.getDouble("Abilities.Fire.FireBreath.Damage.Mob");
        this.fireDuration = config.getInt("Abilities.Fire.FireBreath.FireDuration");
        this.range = config.getInt("Abilities.Fire.FireBreath.Range");
        this.spawnFire = config.getBoolean("Abilities.Fire.FireBreath.Avatar.FireEnabled");
        this.meltEnabled = config.getBoolean("Abilities.Fire.FireBreath.Melt.Enabled");
        this.meltChance = config.getInt("Abilities.Fire.FireBreath.Melt.Chance");
        FireBreath.easterEgg = config.getBoolean("Abilities.Fire.FireBreath.RainbowBreath.Enabled");
        FireBreath.bindMsg = config.getString("Abilities.Fire.FireBreath.RainbowBreath.EnabledMessage");
        FireBreath.unbindMsg = config.getString("Abilities.Fire.FireBreath.RainbowBreath.DisabledMessage");
        FireBreath.deniedMsg = config.getString("Abilities.Fire.FireBreath.RainbowBreath.NoAccess");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown((Ability)this);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() < this.time + this.duration) {
            this.createBeam();
            return;
        }
        this.bPlayer.addCooldown((Ability)this);
        this.remove();
    }
    
    private boolean isLocationSafe(final Location loc) {
        final Block block = loc.getBlock();
        return !GeneralMethods.isRegionProtectedFromBuild(this.player, "FireBreath", loc) && this.isTransparent(block) && !isWater(block);
    }
    
    private void createBeam() {
        Location loc = this.player.getEyeLocation();
        final Vector dir = this.player.getLocation().getDirection();
        final double step = 1.0;
        double size = 0.0;
        double offset = 0.0;
        double damageregion = 1.5;
        for (double k = 0.0; k < this.range; ++k) {
            loc = loc.add(dir.clone().multiply(1.0));
            size += 0.005;
            offset += 0.3;
            damageregion += 0.01;
            if (this.meltEnabled) {
                for (final Block b : GeneralMethods.getBlocksAroundPoint(loc, damageregion)) {
                    if (isIce(b) && this.rand.nextInt(this.meltChance) == 0 && TempBlockManager.isTempBlock(b)) {
                        final TempBlock temp = TempBlockManager.getTempBlock(b);
                        if (!PhaseChange.isFrozenTempBlock(temp)) {
                            continue;
                        }
                        temp.revertBlock();
                        PhaseChange.removeFrozenTempBlock(temp);
                    }
                }
            }
            if (!this.isLocationSafe(loc)) {
                return;
            }
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, damageregion)) {
                if (entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId()) {
                    if (entity instanceof Player) {
                        FireTick.set(entity, this.fireDuration / 50);
                        DamageHandler.damageEntity(entity, this.playerDamage, (Ability)this);
                    }
                    else {
                        FireTick.set(entity, this.fireDuration / 50);
                        DamageHandler.damageEntity(entity, this.mobDamage, (Ability)this);
                    }
                }
            }
            playFirebendingSound(loc);
            if (this.bPlayer.isAvatarState() && this.spawnFire) {
                new BlazeArc(this.player, loc, dir, 2.0);
            }
            if (FireBreath.rainbowPlayer.contains(this.player.getUniqueId())) {
                ++this.ticks;
                if (this.ticks >= 301) {
                    this.ticks = 0;
                }
                if (this.isInRange(this.ticks, 0, 50)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(140.0f, 32.0f, 32.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
                else if (this.isInRange(this.ticks, 51, 100)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(196.0f, 93.0f, 0.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
                else if (this.isInRange(this.ticks, 101, 150)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(186.0f, 166.0f, 37.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
                else if (this.isInRange(this.ticks, 151, 200)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(36.0f, 171.0f, 47.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
                else if (this.isInRange(this.ticks, 201, 250)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(36.0f, 142.0f, 171.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
                else if (this.isInRange(this.ticks, 251, 300)) {
                    for (int i = 0; i < 6; ++i) {
                        ParticleEffect.RED_DUST.display(128.0f, 36.0f, 171.0f, 0.005f, 0, this.getOffsetLocation(loc, offset), 257.0);
                    }
                }
            }
            else {
                ParticleEffect.SMOKE.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
                ParticleEffect.FLAME.display(loc, (float)Math.random(), (float)Math.random(), (float)Math.random(), (float)size, this.particles);
            }
        }
    }
    
    private boolean isInRange(final int x, final int min, final int max) {
        return min <= x && x <= max;
    }
    
    private Location getOffsetLocation(final Location loc, final double offset) {
        return loc.clone().add((double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset));
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "FireBreath";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire.FireBreath.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire.FireBreath.Enabled");
    }
    
    static {
        FireBreath.rainbowPlayer = new ArrayList<UUID>();
    }
}
