// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar.elementsphere;

import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import com.jedk1.jedcore.JedCore;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.block.Block;
import java.util.Iterator;
import org.bukkit.entity.FallingBlock;
import org.bukkit.block.BlockFace;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.Material;
import java.util.Set;
import java.util.Random;
import com.jedk1.jedcore.util.TempFallingBlock;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class ESEarth extends AvatarAbility implements AddonAbility
{
    private long revertDelay;
    private double damage;
    private int impactSize;
    private long cooldown;
    private TempFallingBlock tfb;
    private final long timeAdded;
    private static final Random RANDOM;
    private static final Set<Material> UNBREAKABLE;
    private static final int PROJECTILE_MAX_LIFE_TIME = 8000;
    private static final int PROJECTILE_MAX_DISTANCE = 64;
    
    public ESEarth(final Player player) {
        super(player);
        this.timeAdded = System.currentTimeMillis();
        if (!hasAbility(player, (Class)ElementSphere.class)) {
            return;
        }
        final ElementSphere currES = (ElementSphere)getAbility(player, (Class)ElementSphere.class);
        if (currES.getEarthUses() == 0) {
            return;
        }
        if (this.bPlayer.isOnCooldown("ESEarth")) {
            return;
        }
        this.setFields();
        this.bPlayer.addCooldown("ESEarth", this.getCooldown());
        currES.setEarthUses(currES.getEarthUses() - 1);
        final Location location = player.getEyeLocation().clone().add(player.getEyeLocation().getDirection().multiply(1));
        this.tfb = new TempFallingBlock(location, Material.DIRT, (byte)0, location.getDirection().multiply(3), (Ability)this);
        this.start();
    }
    
    public static void explodeEarth(final TempFallingBlock tempfallingblock) {
        final FallingBlock fb = tempfallingblock.getFallingBlock();
        final ESEarth es = (ESEarth)tempfallingblock.getAbility();
        final Player player = es.getPlayer();
        ParticleEffect.SMOKE_LARGE.display(fb.getLocation(), 0.0f, 0.0f, 0.0f, 0.3f, 25);
        fb.getWorld().playSound(fb.getLocation(), Sound.ENTITY_GENERIC_EXPLODE, 2.0f, 0.5f);
        for (final Location l : GeneralMethods.getCircle(fb.getLocation(), es.impactSize, 1, false, true, 0)) {
            if (!isUnbreakable(l.getBlock()) && !GeneralMethods.isRegionProtectedFromBuild(player, "ElementSphere", l) && EarthAbility.isEarthbendable(player, l.getBlock())) {
                ParticleEffect.SMOKE_LARGE.display(l, 0.0f, 0.0f, 0.0f, 0.1f, 2);
                RegenTempBlock.addTempRegen(l.getBlock(), Material.AIR, (byte)0, ESEarth.RANDOM.nextInt((int)es.revertDelay - (int)(es.revertDelay - 1000L)) + (es.revertDelay - 1000L));
            }
            if (GeneralMethods.isSolid(l.getBlock().getRelative(BlockFace.DOWN)) && !isUnbreakable(l.getBlock()) && l.getBlock().getType().equals((Object)Material.AIR) && ESEarth.RANDOM.nextInt(20) == 0 && EarthAbility.isEarthbendable(player, l.getBlock().getRelative(BlockFace.DOWN))) {
                RegenTempBlock.addTempRegen(l.getBlock(), l.getBlock().getRelative(BlockFace.DOWN).getType(), (byte)0, ESEarth.RANDOM.nextInt((int)es.revertDelay - (int)(es.revertDelay - 1000L)) + (es.revertDelay - 1000L));
            }
        }
        tempfallingblock.remove();
    }
    
    public static boolean isUnbreakable(final Block block) {
        return ESEarth.UNBREAKABLE.contains(block.getType());
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.revertDelay = config.getLong("Abilities.Avatar.ElementSphere.Earth.ImpactRevert");
        this.damage = config.getDouble("Abilities.Avatar.ElementSphere.Earth.Damage");
        this.impactSize = config.getInt("Abilities.Avatar.ElementSphere.Earth.ImpactCraterSize");
        this.cooldown = config.getLong("Abilities.Avatar.ElementSphere.Earth.Cooldown");
    }
    
    public void progress() {
        if (this.player == null || !this.player.isOnline()) {
            this.tfb.remove();
            this.remove();
            return;
        }
        if (System.currentTimeMillis() - this.timeAdded > 8000L) {
            this.tfb.remove();
            this.remove();
            return;
        }
        final FallingBlock fallingBlock = this.tfb.getFallingBlock();
        if (this.player.getLocation().distanceSquared(fallingBlock.getLocation()) > 4096.0) {
            this.tfb.remove();
            this.remove();
            return;
        }
        if (fallingBlock.isDead()) {
            this.remove();
            return;
        }
        final Vector vector = fallingBlock.getVelocity();
        final double strength = vector.getX() + vector.getY() + vector.getZ();
        if (GeneralMethods.isSolid(fallingBlock.getLocation().getBlock()) || strength == 0.0) {
            explodeEarth(this.tfb);
            this.remove();
            return;
        }
        EarthAbility.playEarthbendingSound(this.tfb.getLocation());
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.tfb.getLocation(), 2.5)) {
            if (entity instanceof LivingEntity && !(entity instanceof ArmorStand) && entity.getEntityId() != this.player.getEntityId()) {
                DamageHandler.damageEntity(entity, this.damage, (Ability)this);
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "ElementSphere Earth";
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
    
    static {
        RANDOM = new Random();
        UNBREAKABLE = new HashSet<Material>(Arrays.asList(Material.BEDROCK, Material.BARRIER, Material.NETHER_PORTAL, Material.END_PORTAL, Material.END_PORTAL_FRAME, Material.ENDER_CHEST));
    }
}
