// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending.combo;

import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.projectkorra.projectkorra.earthbending.lava.LavaFlow;
import com.jedk1.jedcore.util.MaterialUtil;
import org.bukkit.block.BlockFace;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import org.bukkit.block.Block;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Predicate;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import java.util.Iterator;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.jedk1.jedcore.collision.AABB;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Sets;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import java.util.List;
import com.jedk1.jedcore.util.TempFallingBlock;
import java.util.Set;
import java.util.Random;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class MagmaBlast extends LavaAbility implements AddonAbility, ComboAbility
{
    private static final int PARTICLE_COUNT = 20;
    private static final int RAISE_HEIGHT = 3;
    private static Random rand;
    private final Set<TempFallingBlock> sources;
    private final List<TempBlock> blocks;
    private final List<TempFallingBlock> firedBlocks;
    private long cooldown;
    private long maxDuration;
    private long shotCooldown;
    private int maxSources;
    private int sourceRange;
    private double selectRange;
    private double damage;
    private double fireSpeed;
    private double maxDistanceFromSources;
    private float explosionRadius;
    private boolean requireLavaFlow;
    private boolean playerCollisions;
    private boolean entitySelection;
    private Location origin;
    private int counter;
    private long canLavaFlowTime;
    private long lastShot;
    private boolean stopFiring;
    
    public MagmaBlast(final Player player) {
        super(player);
        this.sources = Sets.newConcurrentHashSet();
        this.blocks = new ArrayList<TempBlock>();
        this.firedBlocks = new ArrayList<TempFallingBlock>();
        this.explosionRadius = 2.0f;
        this.setFields();
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.origin = player.getLocation().clone();
        if (this.raiseSources()) {
            this.start();
        }
    }
    
    public static void performAction(final Player player) {
        final MagmaBlast mb = (MagmaBlast)getAbility(player, (Class)MagmaBlast.class);
        if (mb != null) {
            mb.performAction();
        }
    }
    
    public static boolean blast(final TempFallingBlock tfb) {
        return blast(tfb, false);
    }
    
    public static boolean blast(final TempFallingBlock tfb, final boolean entityCollision) {
        final MagmaBlast mb = (MagmaBlast)tfb.getAbility();
        final Location location = tfb.getLocation().clone().add(0.5, 0.5, 0.5);
        final float radius = mb.explosionRadius;
        boolean didHit = false;
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(location, (double)radius)) {
            if (!(entity instanceof LivingEntity)) {
                continue;
            }
            if (entity instanceof Player) {
                final AABB entityBounds = AABB.PlayerBounds.at(entity.getLocation().toVector());
                final AABB blockBounds = AABB.BlockBounds.at(tfb.getLocation().toVector());
                if (!entityBounds.intersects(blockBounds)) {
                    continue;
                }
                DamageHandler.damageEntity(entity, mb.getDamage(), (Ability)mb);
                didHit = true;
            }
            else {
                DamageHandler.damageEntity(entity, mb.getDamage(), (Ability)mb);
                didHit = true;
            }
        }
        if (entityCollision && !didHit) {
            return false;
        }
        final float speed = 0.1f;
        ParticleEffect.FLAME.display(randomBinomial(radius), randomBinomial(radius), randomBinomial(radius), 0.1f, 20, location, 257.0);
        ParticleEffect.LARGE_SMOKE.display(randomBinomial(radius), randomBinomial(radius), randomBinomial(radius), 0.1f, 20, location, 257.0);
        ParticleEffect.FIREWORKS_SPARK.display(randomBinomial(radius), randomBinomial(radius), randomBinomial(radius), 0.1f, 20, location, 257.0);
        ParticleEffect.LARGE_SMOKE.display(randomBinomial(radius), randomBinomial(radius), randomBinomial(radius), 0.1f, 20, location, 257.0);
        location.getWorld().playSound(location, MagmaBlast.rand.nextBoolean() ? Sound.ENTITY_FIREWORK_ROCKET_BLAST : Sound.ENTITY_FIREWORK_ROCKET_BLAST_FAR, 1.0f, 1.0f);
        location.getWorld().playSound(location, MagmaBlast.rand.nextBoolean() ? Sound.ENTITY_FIREWORK_ROCKET_TWINKLE : Sound.ENTITY_FIREWORK_ROCKET_TWINKLE_FAR, 1.0f, 1.0f);
        if (!entityCollision) {
            mb.firedBlocks.remove(tfb);
        }
        return true;
    }
    
    private static float randomBinomial(final float max) {
        return MagmaBlast.rand.nextFloat() * max - MagmaBlast.rand.nextFloat() * max;
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.maxSources = config.getInt("Abilities.Earth.EarthCombo.MagmaBlast.MaxShots");
        this.sourceRange = config.getInt("Abilities.Earth.EarthCombo.MagmaBlast.SearchRange");
        this.damage = config.getDouble("Abilities.Earth.EarthCombo.MagmaBlast.ImpactDamage");
        this.cooldown = config.getInt("Abilities.Earth.EarthCombo.MagmaBlast.Cooldown");
        this.requireLavaFlow = config.getBoolean("Abilities.Earth.EarthCombo.MagmaBlast.RequireLavaFlow");
        this.playerCollisions = config.getBoolean("Abilities.Earth.EarthCombo.MagmaBlast.PlayerCollisions");
        this.entitySelection = config.getBoolean("Abilities.Earth.EarthCombo.MagmaBlast.EntitySelection");
        this.selectRange = config.getDouble("Abilities.Earth.EarthCombo.MagmaBlast.SelectRange");
        this.explosionRadius = (float)config.getDouble("Abilities.Earth.EarthCombo.MagmaBlast.ExplosionRadius");
        this.fireSpeed = config.getDouble("Abilities.Earth.EarthCombo.MagmaBlast.FireSpeed");
        this.maxDuration = config.getLong("Abilities.Earth.EarthCombo.MagmaBlast.MaxDuration");
        this.maxDistanceFromSources = (double)config.getLong("Abilities.Earth.EarthCombo.MagmaBlast.MaxDistanceFromSources");
        this.shotCooldown = config.getLong("Abilities.Earth.EarthCombo.MagmaBlast.ShotCooldown");
    }
    
    private boolean raiseSources() {
        final List<Block> potentialBlocks = (List<Block>)GeneralMethods.getBlocksAroundPoint(this.origin, (double)this.sourceRange).stream().filter(ElementalAbility::isEarth).collect(Collectors.toList());
        Collections.shuffle(potentialBlocks);
        for (final Block newSource : potentialBlocks) {
            if (!this.isValidSource(newSource)) {
                continue;
            }
            this.sources.add(new TempFallingBlock(newSource.getLocation().add(0.0, 1.0, 0.0), Material.NETHERRACK, (byte)0, new Vector(0.0, 0.9, 0.0), (Ability)this));
            if (this.sources.size() >= this.maxSources) {
                break;
            }
        }
        return !this.sources.isEmpty();
    }
    
    private boolean isValidSource(final Block block) {
        for (int i = 0; i <= 3; ++i) {
            if (!MaterialUtil.isTransparent(block.getRelative(BlockFace.UP, i + 1)) || block.isLiquid()) {
                return false;
            }
        }
        return true;
    }
    
    public boolean shouldBlockLavaFlow() {
        final long time = System.currentTimeMillis();
        return time < this.canLavaFlowTime;
    }
    
    public void progress() {
        this.stopFiring = false;
        if (this.player == null || !this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.getStartTime() + this.maxDuration) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this) || !(this.bPlayer.getBoundAbility() instanceof LavaFlow)) {
            this.remove();
            return;
        }
        if (this.requireLavaFlow && !this.bPlayer.canBend(getAbility("LavaFlow"))) {
            this.remove();
            return;
        }
        this.displayAnimation();
        this.handleSources();
        if (this.playerCollisions) {
            this.doPlayerCollisions();
        }
        if (this.sources.isEmpty() && this.firedBlocks.isEmpty() && this.blocks.isEmpty()) {
            this.remove();
            return;
        }
        if (this.hasBlocks() && this.player.getLocation().distanceSquared(this.origin) > this.maxDistanceFromSources * this.maxDistanceFromSources) {
            this.remove();
        }
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
        for (final TempFallingBlock ftb : this.sources) {
            ftb.remove();
        }
        for (final TempBlock tb : this.blocks) {
            tb.revertBlock();
        }
        for (final TempFallingBlock tfb : this.firedBlocks) {
            tfb.remove();
        }
    }
    
    private void handleSources() {
        if (this.sources.isEmpty()) {
            return;
        }
        for (final TempFallingBlock tfb : this.sources) {
            if (tfb.getLocation().getBlockY() >= this.origin.getBlockY() + 3) {
                this.blocks.add(TempBlockManager.createTempBlock(tfb.getLocation().getBlock(), Material.NETHERRACK));
                this.sources.remove(tfb);
                tfb.remove();
            }
        }
    }
    
    private void displayAnimation() {
        if (++this.counter == 3) {
            this.counter = 0;
            final Iterator<TempFallingBlock> iterator = this.firedBlocks.iterator();
            while (iterator.hasNext()) {
                final TempFallingBlock tfb = iterator.next();
                if (!tfb.getFallingBlock().isDead()) {
                    this.playParticles(tfb.getLocation());
                }
                else {
                    tfb.remove();
                    iterator.remove();
                }
            }
            for (final TempBlock tb : this.blocks) {
                this.playParticles(tb.getLocation());
            }
        }
    }
    
    private void doPlayerCollisions() {
        final Iterator<TempFallingBlock> iterator = this.firedBlocks.iterator();
        while (iterator.hasNext()) {
            final TempFallingBlock tfb = iterator.next();
            boolean didExplode = false;
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(tfb.getLocation(), (double)this.explosionRadius)) {
                if (!(e instanceof LivingEntity)) {
                    continue;
                }
                if (e == this.player) {
                    continue;
                }
                if (!blast(tfb, true)) {
                    continue;
                }
                didExplode = true;
            }
            if (didExplode) {
                tfb.remove();
                iterator.remove();
            }
        }
    }
    
    private void playParticles(final Location location) {
        location.add(0.5, 0.5, 0.5);
        ParticleEffect.LAVA.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 2, location, 257.0);
        ParticleEffect.SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.0f, 2, location, 257.0);
        for (int i = 0; i < 10; ++i) {
            GeneralMethods.displayColoredParticle(this.getOffsetLocation(location, 2.0), "FFA400");
            GeneralMethods.displayColoredParticle(this.getOffsetLocation(location, 2.0), "FF8C00");
        }
    }
    
    public boolean hasBlocks() {
        return !this.sources.isEmpty() || !this.blocks.isEmpty();
    }
    
    private Location getOffsetLocation(final Location loc, final double offset) {
        return loc.clone().add((double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset), (double)(float)((Math.random() - 0.5) * offset));
    }
    
    private void performAction() {
        final long time = System.currentTimeMillis();
        if (this.blocks.isEmpty() || this.stopFiring || time < this.lastShot + this.shotCooldown) {
            return;
        }
        Location target = null;
        if (this.entitySelection) {
            final Entity targetEntity = GeneralMethods.getTargetedEntity(this.player, this.selectRange);
            if (targetEntity instanceof final LivingEntity livingEntity) {
                target = livingEntity.getEyeLocation();
            }
        }
        if (target == null) {
            target = VersionUtil.getTargetedLocation(this.player, this.selectRange, Material.NETHERRACK);
        }
        final TempBlock tb = this.getClosestSource(target);
        if (tb == null) {
            return;
        }
        this.stopFiring = true;
        this.canLavaFlowTime = time + 1000L;
        this.blocks.remove(tb);
        final Vector direction = GeneralMethods.getDirection(tb.getLocation().clone().add(0.5, 0.5, 0.5), target).normalize();
        tb.revertBlock();
        this.firedBlocks.add(new TempFallingBlock(tb.getLocation(), Material.NETHERRACK, (byte)0, direction.multiply(this.fireSpeed), (Ability)this, true));
        this.lastShot = time;
    }
    
    private TempBlock getClosestSource(final Location target) {
        double distanceSq = Double.MAX_VALUE;
        TempBlock closest = null;
        for (final TempBlock tempBlock : this.blocks) {
            final double currentDistSq = tempBlock.getLocation().distanceSquared(target);
            if (currentDistSq < distanceSq) {
                distanceSq = currentDistSq;
                closest = tempBlock;
            }
        }
        return closest;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "MagmaBlast";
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
    
    public Object createNewComboInstance(final Player player) {
        return new MagmaBlast(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combination = new ArrayList<ComboManager.AbilityInformation>();
        combination.add(new ComboManager.AbilityInformation("EarthBlast", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("LavaFlow", ClickType.SHIFT_UP));
        combination.add(new ComboManager.AbilityInformation("LavaFlow", ClickType.SHIFT_DOWN));
        combination.add(new ComboManager.AbilityInformation("LavaFlow", ClickType.RIGHT_CLICK_BLOCK));
        return combination;
    }
    
    public String getInstructions() {
        return "EarthBlast (Hold Shift) > LavaFlow (Release Shift) > LavaFlow (Hold Shift) > LavaFlow (Right Click a block) > LavaFlow (Left Click Multiple times)";
    }
    
    public String getDescription() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.EarthCombo.MagmaBlast.Description");
    }
    
    public String getAuthor() {
        return JedCore.dev;
    }
    
    public String getVersion() {
        return JedCore.version;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.EarthCombo.MagmaBlast.Enabled");
    }
    
    static {
        MagmaBlast.rand = new Random();
    }
}
