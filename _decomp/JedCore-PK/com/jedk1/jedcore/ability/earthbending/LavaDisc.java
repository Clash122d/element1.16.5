// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.earthbending;

import com.jedk1.jedcore.util.VersionUtil;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.EarthAbility;
import com.jedk1.jedcore.JCMethods;
import java.util.List;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.BendingPlayer;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.TempBlock;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.TempBlockManager;
import com.jedk1.jedcore.util.RegenTempBlock;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.policies.removal.SwappedSlotsRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsDeadRemovalPolicy;
import com.jedk1.jedcore.policies.removal.IsOfflineRemovalPolicy;
import com.jedk1.jedcore.policies.removal.CannotBendRemovalPolicy;
import com.jedk1.jedcore.policies.removal.RemovalPolicy;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.Material;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashSet;
import org.bukkit.entity.Player;
import org.bukkit.block.Block;
import java.util.Set;
import com.jedk1.jedcore.policies.removal.CompositeRemovalPolicy;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.LavaAbility;

public class LavaDisc extends LavaAbility implements AddonAbility
{
    private Location location;
    private int recallCount;
    private long time;
    private double damage;
    private long cooldown;
    private long duration;
    private int recallLimit;
    private boolean trailFlow;
    private CompositeRemovalPolicy removalPolicy;
    private DiscRenderer discRenderer;
    private State state;
    private Set<Block> trailBlocks;
    
    public LavaDisc(final Player player) {
        super(player);
        this.trailBlocks = new HashSet<Block>();
        if (!this.bPlayer.canBend((CoreAbility)this) || !this.bPlayer.canLavabend()) {
            return;
        }
        for (final LavaDisc disc : CoreAbility.getAbilities(player, (Class)LavaDisc.class)) {
            if (!(disc.state instanceof CleanupState)) {
                return;
            }
        }
        this.state = new HoldState();
        this.time = System.currentTimeMillis();
        this.discRenderer = new DiscRenderer(this.player);
        this.setFields();
        if (this.prepare()) {
            this.start();
        }
    }
    
    public static boolean canFlowFrom(final Block from) {
        final Material type = from.getType();
        if (type != Material.LAVA && type != Material.AIR) {
            return true;
        }
        for (final LavaDisc disc : CoreAbility.getAbilities((Class)LavaDisc.class)) {
            if (disc.trailFlow) {
                continue;
            }
            if (disc.trailBlocks.contains(from)) {
                return false;
            }
        }
        return true;
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.damage = config.getDouble("Abilities.Earth.LavaDisc.Damage");
        this.cooldown = config.getLong("Abilities.Earth.LavaDisc.Cooldown");
        this.duration = config.getLong("Abilities.Earth.LavaDisc.Duration");
        this.recallLimit = config.getInt("Abilities.Earth.LavaDisc.RecallLimit") - 1;
        this.trailFlow = config.getBoolean("Abilities.Earth.LavaDisc.Destroy.TrailFlow");
        this.removalPolicy = new CompositeRemovalPolicy((CoreAbility)this, new RemovalPolicy[] { new CannotBendRemovalPolicy(this.bPlayer, (CoreAbility)this, false, true), new IsOfflineRemovalPolicy(this.player), new IsDeadRemovalPolicy(this.player), new SwappedSlotsRemovalPolicy<Object>(this.bPlayer, LavaDisc.class) });
    }
    
    private boolean prepare() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        final long sourceRegen = config.getLong("Abilities.Earth.LavaDisc.Source.RegenTime");
        final boolean lavaOnly = config.getBoolean("Abilities.Earth.LavaDisc.Source.LavaOnly");
        final double sourceRange = config.getDouble("Abilities.Earth.LavaDisc.Source.Range");
        if (getLavaSourceBlock(this.player, sourceRange) != null) {
            final Block block = getLavaSourceBlock(this.player, sourceRange);
            RegenTempBlock.addTempRegenLiquid(block, Material.LAVA, 0, sourceRegen);
            return true;
        }
        if (this.getEarthSourceBlock(sourceRange) == null) {
            return false;
        }
        if (lavaOnly) {
            return false;
        }
        final Block block = this.getEarthSourceBlock(sourceRange);
        RegenTempBlock.addTempRegenLiquid(block, Material.LAVA, 0, sourceRegen);
        return true;
    }
    
    public void progress() {
        if (this.removalPolicy.shouldRemove()) {
            if (!this.player.isOnline()) {
                for (final Block block : this.trailBlocks) {
                    final TempBlock tempBlock = TempBlockManager.getTempBlock(block);
                    if (tempBlock != null) {
                        tempBlock.revertBlock();
                    }
                }
                this.bPlayer.addCooldown((Ability)this);
                this.remove();
                return;
            }
            if (!(this.state instanceof CleanupState)) {
                this.state = new CleanupState();
            }
        }
        if (!hasAbility(this.player, (Class)LavaDisc.class)) {
            return;
        }
        this.state.update();
    }
    
    private boolean isLocationSafe() {
        if (!this.isLocationSafe(this.location)) {
            return false;
        }
        final Block block = this.location.getBlock();
        return block != null && this.isTransparent(block);
    }
    
    private boolean isLocationSafe(final Location location) {
        return location != null && location.getY() >= 2.0 && location.getY() <= location.getWorld().getMaxHeight() - 1;
    }
    
    private void doDamage(final Entity entity) {
        DamageHandler.damageEntity(entity, this.damage, (Ability)this);
        entity.setFireTicks(20);
        new FireDamageTimer(entity, this.player);
        ParticleEffect.LAVA.display(entity.getLocation(), (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, 15);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "LavaDisc";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Earth.LavaDisc.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Earth.LavaDisc.Enabled");
    }
    
    private class HoldState implements State
    {
        @Override
        public void update() {
            LavaDisc.this.location = LavaDisc.this.player.getEyeLocation();
            Vector dV = LavaDisc.this.location.getDirection().normalize();
            LavaDisc.this.location.add(new Vector(dV.getX() * 3.0, dV.getY() * 3.0, dV.getZ() * 3.0));
            dV = dV.multiply(0.1);
            while (!LavaDisc.this.isLocationSafe() && LavaDisc.this.isLocationSafe(LavaDisc.this.player.getLocation())) {
                LavaDisc.this.location.subtract(dV);
                if (LavaDisc.this.location.distanceSquared(LavaDisc.this.player.getEyeLocation()) > 9.0) {
                    break;
                }
            }
            LavaDisc.this.discRenderer.render(LavaDisc.this.location, false);
            LavaDisc.this.location.setPitch(0.0f);
            if (!LavaDisc.this.player.isSneaking()) {
                LavaDisc.this.time = System.currentTimeMillis();
                LavaDisc.this.state = new ForwardTravelState(LavaDisc.this.location.getDirection().normalize());
            }
        }
    }
    
    private abstract class TravelState implements State
    {
        protected Vector direction;
        protected boolean hasHit;
        private boolean passHit;
        
        public TravelState(final LavaDisc this$0) {
            this(this$0.player.getEyeLocation().getDirection());
        }
        
        public TravelState(final Vector direction) {
            this.direction = direction;
            final ConfigurationSection config = JedCoreConfig.getConfig(LavaDisc.this.player);
            this.passHit = config.getBoolean("Abilities.Earth.LavaDisc.ContinueAfterEntityHit");
        }
        
        protected void move() {
            for (int i = 0; i < 5; ++i) {
                LavaDisc.this.location = LavaDisc.this.location.add(this.direction.clone().multiply(0.15));
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(LavaDisc.this.location, 2.0)) {
                    if (entity instanceof LivingEntity && entity.getEntityId() != LavaDisc.this.player.getEntityId()) {
                        LavaDisc.this.doDamage(entity);
                        if (!this.passHit) {
                            this.hasHit = true;
                            return;
                        }
                        continue;
                    }
                }
            }
        }
    }
    
    private class ForwardTravelState extends TravelState
    {
        public ForwardTravelState(final LavaDisc this$0) {
            this(this$0.player.getEyeLocation().getDirection());
        }
        
        public ForwardTravelState(final Vector direction) {
            super(direction);
        }
        
        @Override
        public void update() {
            if (!LavaDisc.this.isLocationSafe() || System.currentTimeMillis() > LavaDisc.this.time + LavaDisc.this.duration) {
                LavaDisc.this.state = new CleanupState();
                return;
            }
            if (LavaDisc.this.player.isSneaking() && LavaDisc.this.recallCount <= LavaDisc.this.recallLimit) {
                LavaDisc.this.state = new ReverseTravelState();
                return;
            }
            this.alterPitch();
            this.move();
            LavaDisc.this.discRenderer.render(LavaDisc.this.location, true);
            if (this.hasHit) {
                LavaDisc.this.state = new CleanupState();
            }
        }
        
        private void alterPitch() {
            final Location loc = LavaDisc.this.player.getLocation().clone();
            if (loc.getPitch() < -20.0f) {
                loc.setPitch(-20.0f);
            }
            if (loc.getPitch() > 20.0f) {
                loc.setPitch(20.0f);
            }
            this.direction = loc.getDirection().normalize();
        }
    }
    
    private class ReverseTravelState extends TravelState
    {
        @Override
        public void update() {
            if (!LavaDisc.this.player.isSneaking()) {
                LavaDisc.this.state = new ForwardTravelState();
                return;
            }
            final Location loc = LavaDisc.this.player.getEyeLocation();
            final Vector dV = loc.getDirection().normalize();
            loc.add(new Vector(dV.getX() * 3.0, dV.getY() * 3.0, dV.getZ() * 3.0));
            final Vector vector = loc.toVector().subtract(LavaDisc.this.location.toVector());
            this.direction = loc.setDirection(vector).getDirection().normalize();
            this.move();
            LavaDisc.this.discRenderer.render(LavaDisc.this.location, true);
            final double distanceAway = LavaDisc.this.location.distance(loc);
            if (distanceAway < 0.5) {
                final LavaDisc this$0 = LavaDisc.this;
                ++this$0.recallCount;
                LavaDisc.this.state = new HoldState();
            }
        }
    }
    
    private class CleanupState implements State
    {
        private long startTime;
        private long regenTime;
        
        public CleanupState() {
            this.startTime = System.currentTimeMillis();
            final ConfigurationSection config = JedCoreConfig.getConfig(LavaDisc.this.player);
            this.regenTime = config.getLong("Abilities.Earth.LavaDisc.Destroy.RegenTime");
            LavaDisc.this.bPlayer.addCooldown((Ability)LavaDisc.this);
        }
        
        @Override
        public void update() {
            if (System.currentTimeMillis() >= this.startTime + this.regenTime || LavaDisc.this.trailBlocks.isEmpty()) {
                LavaDisc.this.remove();
            }
        }
    }
    
    private class DiscRenderer
    {
        private Player player;
        private int angle;
        private boolean damageBlocks;
        private List<String> meltable;
        private long regenTime;
        private boolean lavaTrail;
        private int particles;
        
        public DiscRenderer(final Player player) {
            this.player = player;
            this.angle = 0;
            final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
            this.damageBlocks = config.getBoolean("Abilities.Earth.LavaDisc.Destroy.BlockDamage");
            this.meltable = config.getStringList("Abilities.Earth.LavaDisc.Destroy.AdditionalMeltableBlocks");
            this.regenTime = config.getLong("Abilities.Earth.LavaDisc.Destroy.RegenTime");
            this.lavaTrail = config.getBoolean("Abilities.Earth.LavaDisc.Destroy.LavaTrail");
            this.particles = config.getInt("Abilities.Earth.LavaDisc.Particles");
        }
        
        void render(final Location location, final boolean largeLava) {
            if (largeLava) {
                ParticleEffect.LAVA.display(location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, this.particles * 2);
            }
            else {
                ParticleEffect.LAVA.display(location, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.1f, 1);
            }
            ++this.angle;
            if (this.angle > 360) {
                this.angle = 0;
            }
            for (final Location l : JCMethods.getCirclePoints(location, 20, 1.0, this.angle)) {
                ParticleEffect.RED_DUST.display(196.0f, 93.0f, 0.0f, 0.005f, 0, l, 257.0);
                if (largeLava && this.damageBlocks) {
                    this.damageBlocks(l);
                }
            }
            for (final Location l : JCMethods.getCirclePoints(location, 10, 0.5, this.angle)) {
                ParticleEffect.FLAME.display(l, 0.0f, 0.0f, 0.0f, 0.01f, 1);
                ParticleEffect.SMOKE.display(l, 0.0f, 0.0f, 0.0f, 0.05f, 1);
                if (largeLava && this.damageBlocks) {
                    this.damageBlocks(l);
                }
            }
        }
        
        private void damageBlocks(final Location l) {
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "LavaDisc", l) && !TempBlockManager.isTempBlock(l.getBlock()) && (EarthAbility.isEarthbendable(this.player, l.getBlock()) || ElementalAbility.isMetal(l.getBlock()) || this.meltable.contains(l.getBlock().getType().name()))) {
                if (VersionUtil.isPassiveSand(l.getBlock())) {
                    VersionUtil.revertSand(l.getBlock());
                }
                if (this.lavaTrail) {
                    RegenTempBlock.addTempRegen(l.getBlock(), Material.LAVA, (byte)4, this.regenTime);
                    LavaDisc.this.trailBlocks.add(l.getBlock());
                }
                else {
                    RegenTempBlock.addTempRegen(l.getBlock(), Material.AIR, (byte)0, this.regenTime);
                }
                ParticleEffect.LAVA.display(l, (float)Math.random(), (float)Math.random(), (float)Math.random(), 0.2f, this.particles * 2);
            }
        }
    }
    
    private interface State
    {
        void update();
    }
}
