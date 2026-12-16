// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.firebending;

import org.bukkit.block.Block;
import com.jedk1.jedcore.util.RegenTempBlock;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.jedk1.jedcore.util.FireTick;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.Set;
import com.projectkorra.projectkorra.ability.WaterAbility;
import org.bukkit.entity.Entity;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.FireAbility;
import com.projectkorra.projectkorra.ability.AirAbility;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.jedk1.jedcore.util.MaterialUtil;
import com.jedk1.jedcore.collision.Collider;
import com.jedk1.jedcore.collision.CollisionDetector;
import com.jedk1.jedcore.collision.Sphere;
import com.projectkorra.projectkorra.ability.Ability;
import lombok.Generated;
import java.util.Iterator;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import java.util.ArrayList;
import java.util.List;
import com.projectkorra.projectkorra.patch.PatchConfig;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.GeneralMethods;
import java.awt.Color;
import java.util.Random;
import com.jedk1.jedcore.JedCore;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.policies.removal.SwappedSlotsRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsDeadRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsOfflineRemovalPolicy;
import com.jedk1.jedcore.policies.removal.CannotBendRemovalPolicy;
import com.jedk1.jedcore.policies.removal.RemovalPolicy;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.jedk1.jedcore.policies.removal.CompositeRemovalPolicy;
import org.bukkit.Location;
import com.projectkorra.projectkorra.patch.MaterialSet;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.CombustionAbility;

public class Combustion extends CombustionAbility implements AddonAbility
{
    private static final MaterialSet BLACKLIST_BLOCKS;
    private State state;
    private Location location;
    private long cooldown;
    private int redParticlesChance;
    private boolean otherParticles;
    private CompositeRemovalPolicy removalPolicy;
    
    public Combustion(final Player player) {
        super(player);
        if (this.player == null || !this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canCombustionbend() || hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public static void combust(final Player player) {
        final Combustion combustion = (Combustion)getAbilitySuper(player, (Class)Combustion.class, (Class)CombustionAdm.class);
        if (combustion != null) {
            combustion.selfCombust();
        }
    }
    
    public void setFields() {
        final String name = this.getName();
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.cooldown = config.getLong("Abilities.Fire." + name + ".Cooldown");
        this.redParticlesChance = config.getInt("Abilities.Fire." + name + ".RedParticlesChance");
        this.otherParticles = config.getBoolean("Abilities.Fire." + name + ".OtherParticles");
        this.location = null;
        this.state = new ChargeState();
        (this.removalPolicy = new CompositeRemovalPolicy((CoreAbility)this, new RemovalPolicy[] { new CannotBendRemovalPolicy(this.bPlayer, (CoreAbility)this, true, true), new IsOfflineRemovalPolicy(this.player), new IsDeadRemovalPolicy(this.player), new SwappedSlotsRemovalPolicy<Object>(this.bPlayer, this.getClass()) })).load(config, "Abilities.Fire.Combustion");
    }
    
    public void progress() {
        if (this.removalPolicy.shouldRemove()) {
            this.remove();
            return;
        }
        this.state.update();
    }
    
    public void selfCombust() {
        if (this.state instanceof TravelState) {
            this.state = new CombustState(this.location);
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public double getCollisionRadius() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getDouble("Abilities.Fire." + this.getName() + ".AbilityCollisionRadius");
    }
    
    public String getName() {
        return "Combustion";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Fire." + this.getName() + ".Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Fire." + this.getName() + ".Enabled");
    }
    
    private void displayRedParticles(final Location loc) {
        if (new Random().nextInt(100) < this.redParticlesChance) {
            for (int i = 0; i < 3; ++i) {
                GeneralMethods.displayColoredParticle(loc.clone(), Color.RED, 0.5f, 0.5f, 0.5f);
            }
        }
    }
    
    static {
        BLACKLIST_BLOCKS = PatchConfig.extractMaterialTypes("blacklist.combustion.blocks");
    }
    
    private class ChargeState implements State
    {
        private final long startTime;
        private final List<EffectAnimation> effects;
        private final long warmup;
        private final double playerStartHealth;
        private final boolean instantExplodeIfHit;
        
        public ChargeState() {
            this.effects = new ArrayList<EffectAnimation>();
            this.startTime = System.currentTimeMillis();
            this.playerStartHealth = Combustion.this.player.getHealth();
            final ConfigurationSection config = JedCoreConfig.getConfig(Combustion.this.player);
            this.instantExplodeIfHit = config.getBoolean("Abilities.Fire." + Combustion.this.getName() + ".InstantExplodeIfHit");
            this.warmup = config.getLong("Abilities.Fire." + Combustion.this.getName() + ".Warmup");
            final Location tmp = new Location(Combustion.this.player.getWorld(), 0.0, 0.0, 0.0);
            this.effects.add(new EffectAnimation(VectorUtils.createCircle(tmp.clone(), 1.75, 6.0, new Vector(0, 1, 0), true)));
            if (Combustion.this.otherParticles) {
                this.effects.add(new EffectAnimation(VectorUtils.createCircle(tmp.clone(), 1.75, 6.0, new Vector(1, 1, 0), true)));
                this.effects.add(new EffectAnimation(VectorUtils.createCircle(tmp.clone(), 1.75, 6.0, new Vector(0, 1, 1), true)));
            }
        }
        
        @Override
        public void update() {
            final long time = System.currentTimeMillis();
            final boolean charged = time >= this.startTime + this.warmup;
            if (Combustion.this.player.isSneaking()) {
                if (!Combustion.this.bPlayer.canBendIgnoreBinds((CoreAbility)Combustion.this)) {
                    Combustion.this.remove();
                    return;
                }
                for (final EffectAnimation effectAnimation : this.effects) {
                    effectAnimation.play(Combustion.this.player.getLocation(), 2);
                }
                if (this.instantExplodeIfHit && Combustion.this.player.getHealth() < this.playerStartHealth) {
                    Combustion.this.state = new CombustState(Combustion.this.player.getLocation(), true);
                    return;
                }
                if (charged) {
                    ParticleEffect.LARGE_SMOKE.display(Combustion.this.player.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, 1);
                }
            }
            else if (charged) {
                Combustion.this.state = new TravelState();
            }
            else {
                Combustion.this.remove();
            }
        }
    }
    
    private class EffectAnimation
    {
        private final List<Vector> vectors;
        private Iterator<Vector> iterator;
        
        public void play(final Location location, final int speed) {
            for (int i = 0; i < speed; ++i) {
                if (this.iterator == null || !this.iterator.hasNext()) {
                    this.iterator = this.vectors.iterator();
                }
                final Vector vector = this.iterator.next();
                final Location loc = location.clone().add(0.0, 1.0, 0.0).add(vector);
                ParticleEffect.FLAME.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 3);
                ParticleEffect.SMOKE.display(loc, 0.0f, 0.0f, 0.0f, 0.01f, 4);
                Combustion.this.displayRedParticles(loc);
            }
        }
        
        @Generated
        public EffectAnimation(final List<Vector> vectors) {
            this.vectors = vectors;
        }
    }
    
    private class TravelState implements State
    {
        private Vector direction;
        private int ticks;
        private final int range;
        private final boolean explodeOnDeath;
        private final double entityCollisionRadius;
        
        public TravelState() {
            Combustion.this.removalPolicy.removePolicyType(SwappedSlotsRemovalPolicy.class);
            final Location origin = Combustion.this.player.getEyeLocation().clone();
            origin.setY(origin.getY() - 0.8);
            Combustion.this.location = origin.clone();
            final ConfigurationSection config = JedCoreConfig.getConfig(Combustion.this.player);
            this.range = config.getInt("Abilities.Fire." + Combustion.this.getName() + ".Range");
            this.explodeOnDeath = config.getBoolean("Abilities.Fire." + Combustion.this.getName() + ".ExplodeOnDeath");
            this.entityCollisionRadius = config.getDouble("Abilities.Fire." + Combustion.this.getName() + ".EntityCollisionRadius");
            if (this.explodeOnDeath) {
                Combustion.this.removalPolicy.removePolicyType(CannotBendRemovalPolicy.class);
                Combustion.this.removalPolicy.removePolicyType(IsDeadRemovalPolicy.class);
            }
        }
        
        @Override
        public void update() {
            if (this.explodeOnDeath && Combustion.this.player.isDead()) {
                Combustion.this.state = new CombustState(Combustion.this.location);
                return;
            }
            if (this.explodeOnDeath && GeneralMethods.isRegionProtectedFromBuild((Ability)Combustion.this, Combustion.this.player.getLocation())) {
                Combustion.this.remove();
                return;
            }
            this.direction = Combustion.this.player.getEyeLocation().getDirection().normalize();
            ++this.ticks;
            if (this.ticks <= this.range) {
                this.travel();
            }
            if (this.ticks >= this.range) {
                Combustion.this.bPlayer.addCooldown((Ability)Combustion.this);
                Combustion.this.remove();
            }
        }
        
        private void travel() {
            for (int r = (int)Math.sqrt(this.range), i = 0; i < r; ++i) {
                this.render();
                final Sphere collider = new Sphere(Combustion.this.location.toVector(), this.entityCollisionRadius);
                final boolean hit = CollisionDetector.checkEntityCollisions(Combustion.this.player, collider, entity -> {
                    Combustion.this.location = entity.getLocation();
                    Combustion.this.state = new CombustState(Combustion.this.location);
                    return true;
                });
                if (hit) {
                    return;
                }
                if (!MaterialUtil.isTransparent(Combustion.this.location.getBlock()) || ElementalAbility.isWater(Combustion.this.location.getBlock())) {
                    Combustion.this.state = new CombustState(Combustion.this.location);
                    return;
                }
                if (AirAbility.isWithinAirShield(Combustion.this.location) || FireAbility.isWithinFireShield(Combustion.this.location)) {
                    Combustion.this.state = new CombustState(Combustion.this.location);
                    return;
                }
                Combustion.this.location = Combustion.this.location.add(this.direction.clone().multiply(0.2));
            }
        }
        
        private void render() {
            ParticleEffect.FLAME.display(Combustion.this.location, 0.0f, 0.0f, 0.0f, 0.03f, 1);
            ParticleEffect.LARGE_SMOKE.display(Combustion.this.location, 0.0f, 0.0f, 0.0f, 0.06f, 1);
            ParticleEffect.FIREWORKS_SPARK.display(Combustion.this.location, 0.0f, 0.0f, 0.0f, 0.06f, 1);
            Combustion.this.displayRedParticles(Combustion.this.location);
            Combustion.this.location.getWorld().playSound(Combustion.this.location, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 1.0f, 0.01f);
        }
    }
    
    private class CombustState implements State
    {
        private final long startTime;
        private final long regenTime;
        private boolean waitForRegen;
        
        public CombustState(final Combustion this$0, final Location location) {
            this(location, false);
        }
        
        public CombustState(final Location location, final boolean misfire) {
            Combustion.this.removalPolicy.removePolicyType(SwappedSlotsRemovalPolicy.class);
            Combustion.this.removalPolicy.removePolicyType(CannotBendRemovalPolicy.class);
            final ConfigurationSection config = JedCoreConfig.getConfig(Combustion.this.player);
            final String name = Combustion.this.getName();
            this.startTime = System.currentTimeMillis();
            this.regenTime = config.getLong("Abilities.Fire." + name + ".RegenTime");
            this.waitForRegen = config.getBoolean("Abilities.Fire." + name + ".WaitForRegen");
            final double damage = config.getDouble("Abilities.Fire." + name + ".Damage");
            final int fireTick = config.getInt("Abilities.Fire." + name + ".FireTick");
            final int power = config.getInt("Abilities.Fire." + name + ".Power");
            final boolean damageBlocks = config.getBoolean("Abilities.Fire." + name + ".DamageBlocks");
            final boolean regenBlocks = config.getBoolean("Abilities.Fire." + name + ".RegenBlocks");
            ExplosionMethod explosionMethod;
            if (regenBlocks) {
                explosionMethod = new RegenExplosionMethod(damageBlocks, this.regenTime);
            }
            else {
                explosionMethod = new PermanentExplosionMethod(damageBlocks);
            }
            if (!damageBlocks) {
                this.waitForRegen = false;
            }
            double modifier = 0.0;
            if (misfire) {
                modifier = config.getInt("Abilities.Fire." + name + ".MisfireModifier");
            }
            final int destroyedCount = explosionMethod.explode(location, power + modifier, damage + modifier, fireTick);
            if (destroyedCount <= 0) {
                this.waitForRegen = false;
            }
            AirAbility.removeAirSpouts(location, (double)power, Combustion.this.player);
            WaterAbility.removeWaterSpouts(location, (double)power, Combustion.this.player);
            Combustion.this.bPlayer.addCooldown((Ability)Combustion.this);
        }
        
        @Override
        public void update() {
            if (!this.waitForRegen || System.currentTimeMillis() >= this.startTime + this.regenTime) {
                Combustion.this.remove();
            }
        }
    }
    
    private abstract class AbstractExplosionMethod implements ExplosionMethod
    {
        protected final Set<Material> blocks;
        private final boolean destroy;
        private final Random rand;
        
        public AbstractExplosionMethod(final boolean destroy) {
            this.blocks = new HashSet<Material>(Arrays.asList(Material.AIR, Material.BEDROCK, Material.CHEST, Material.TRAPPED_CHEST, Material.OBSIDIAN, Material.NETHER_PORTAL, Material.END_PORTAL, Material.END_PORTAL_FRAME, Material.FIRE, Material.OAK_SIGN, Material.WATER, Material.WATER, Material.LAVA, Material.LAVA, Material.BLACK_BANNER, Material.DROPPER, Material.FURNACE, Material.DISPENSER, Material.HOPPER, Material.BEACON, Material.BARRIER, Material.SPAWNER, Material.FURNACE));
            this.rand = new Random();
            this.destroy = destroy;
        }
        
        @Override
        public int explode(final Location location, final double size, final double damage, final int fireTick) {
            this.render(location);
            if (!this.destroy) {
                return 0;
            }
            location.getWorld().createExplosion(location, 0.0f);
            final int destroyCount = this.destroyBlocks(location, (int)size);
            this.damageEntities(location, size, damage, fireTick);
            return destroyCount;
        }
        
        private void render(final Location location) {
            ParticleEffect.FLAME.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, location, 257.0);
            ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, location, 257.0);
            ParticleEffect.FIREWORKS_SPARK.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, location, 257.0);
            ParticleEffect.LARGE_SMOKE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 20, location, 257.0);
            ParticleEffect.EXPLOSION_HUGE.display((float)Math.random(), (float)Math.random(), (float)Math.random(), 0.5f, 5, location, 257.0);
            Combustion.this.displayRedParticles(location);
            location.getWorld().playSound(location, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
        }
        
        private int destroyBlocks(final Location location, final int size) {
            int count = 0;
            for (final Location l : GeneralMethods.getCircle(location, size, size, false, true, 0)) {
                if (!GeneralMethods.isRegionProtectedFromBuild((Ability)Combustion.this, l) && this.destroyBlock(l)) {
                    ++count;
                }
            }
            return count;
        }
        
        private void damageEntities(final Location location, final double size, final double damage, final int fireTick) {
            for (final Entity e : GeneralMethods.getEntitiesAroundPoint(location, size)) {
                if (e instanceof LivingEntity && !GeneralMethods.isRegionProtectedFromBuild((Ability)Combustion.this, e.getLocation())) {
                    DamageHandler.damageEntity(e, damage, (Ability)Combustion.this);
                    FireTick.set(e, fireTick);
                }
            }
        }
        
        protected void placeRandomFire(final Location location) {
            final int chance = this.rand.nextInt(3);
            if (!location.getWorld().getBlockAt(location.getBlockX(), location.getBlockY() - 1, location.getBlockZ()).getType().isSolid() || chance != 0) {
                return;
            }
            location.getBlock().setType(Material.FIRE);
        }
        
        protected void placeRandomBlock(final Location location) {
            final int chance = this.rand.nextInt(3);
            if (!location.getWorld().getBlockAt(location.getBlockX(), location.getBlockY() - 1, location.getBlockZ()).getType().isSolid()) {
                return;
            }
            final Material block = location.getWorld().getBlockAt(location.getBlockX(), location.getBlockY() - 1, location.getBlockZ()).getType();
            if (chance == 0) {
                location.getBlock().setType(block);
            }
        }
        
        public abstract boolean destroyBlock(final Location location);
    }
    
    private class RegenExplosionMethod extends AbstractExplosionMethod
    {
        private final long regenTime;
        
        public RegenExplosionMethod(final boolean destroy, final long regenTime) {
            super(destroy);
            this.regenTime = regenTime;
        }
        
        @Override
        public boolean destroyBlock(final Location l) {
            final Block block = l.getBlock();
            if (TempBlockManager.isTempBlock(block)) {
                TempBlockManager.revertBlock(block, Material.AIR);
                TempBlockManager.removeBlock(block);
            }
            if (!MaterialUtil.isTransparent(block) && !this.blocks.contains(block.getType()) && !Combustion.BLACKLIST_BLOCKS.contains(block)) {
                RegenTempBlock.addTempRegen(block, Material.AIR, (byte)0, this.regenTime);
                this.placeRandomFire(l);
                return true;
            }
            return false;
        }
    }
    
    private class PermanentExplosionMethod extends AbstractExplosionMethod
    {
        public PermanentExplosionMethod(final boolean destroy) {
            super(destroy);
        }
        
        @Override
        public boolean destroyBlock(final Location l) {
            final Block block = l.getBlock();
            if (!MaterialUtil.isTransparent(block) && !this.blocks.contains(block.getType()) && !Combustion.BLACKLIST_BLOCKS.contains(block)) {
                final Block newBlock = l.getWorld().getBlockAt(l);
                newBlock.setType(Material.AIR);
                this.placeRandomBlock(l);
                this.placeRandomFire(l);
                return true;
            }
            return false;
        }
    }
    
    private interface State
    {
        void update();
    }
    
    private interface ExplosionMethod
    {
        int explode(final Location location, final double size, final double damage, final int fireTick);
    }
}
