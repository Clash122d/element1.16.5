// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.lightning;

import java.util.Iterator;
import org.bukkit.util.Vector;
import java.util.List;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.Collection;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.util.MovementHandler;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.ability.FireAbility;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class Lightning extends LightningAbility
{
    private static final int POINT_GENERATION = 5;
    private boolean charged;
    private boolean hitWater;
    private boolean hitIce;
    private boolean selfHitWater;
    private boolean selfHitClose;
    private boolean arcOnIce;
    private int waterArcs;
    private double range;
    private double chargeTime;
    private double subArcChance;
    private double damage;
    private double maxChainArcs;
    private double chainRange;
    private double waterArcRange;
    private double chainArcChance;
    private double stunChance;
    private double stunDuration;
    private double maxArcAngle;
    private double particleRotation;
    private long time;
    private long cooldown;
    private State state;
    private Location origin;
    private Location destination;
    private ArrayList<Entity> affectedEntities;
    private ArrayList<Arc> arcs;
    private ArrayList<BukkitRunnable> tasks;
    private ArrayList<Location> locations;
    
    public Lightning(final Player player) {
        super(player);
        if (!this.bPlayer.canBend(this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, Lightning.class) && !CoreAbility.getAbility(player, Lightning.class).isCharged()) {
            return;
        }
        this.charged = false;
        this.hitWater = false;
        this.hitIce = false;
        this.time = System.currentTimeMillis();
        this.state = State.START;
        this.affectedEntities = new ArrayList<Entity>();
        this.arcs = new ArrayList<Arc>();
        this.tasks = new ArrayList<BukkitRunnable>();
        this.locations = new ArrayList<Location>();
        this.selfHitWater = CoreAbility.getConfig().getBoolean("Abilities.Fire.Lightning.SelfHitWater");
        this.selfHitClose = CoreAbility.getConfig().getBoolean("Abilities.Fire.Lightning.SelfHitClose");
        this.arcOnIce = CoreAbility.getConfig().getBoolean("Abilities.Fire.Lightning.ArcOnIce");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.Range");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.Damage");
        this.maxArcAngle = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.MaxArcAngle");
        this.subArcChance = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.SubArcChance");
        this.chainRange = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.ChainArcRange");
        this.chainArcChance = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.ChainArcChance");
        this.waterArcRange = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.WaterArcRange");
        this.stunChance = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.StunChance");
        this.stunDuration = CoreAbility.getConfig().getDouble("Abilities.Fire.Lightning.StunDuration");
        this.maxChainArcs = CoreAbility.getConfig().getInt("Abilities.Fire.Lightning.MaxChainArcs");
        this.waterArcs = CoreAbility.getConfig().getInt("Abilities.Fire.Lightning.WaterArcs");
        this.chargeTime = (double)CoreAbility.getConfig().getLong("Abilities.Fire.Lightning.ChargeTime");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.Lightning.Cooldown");
        this.range = this.getDayFactor(this.range);
        this.subArcChance = this.getDayFactor(this.subArcChance);
        this.damage = this.getDayFactor(this.damage);
        this.maxChainArcs = this.getDayFactor(this.maxChainArcs);
        this.chainArcChance = this.getDayFactor(this.chainArcChance);
        this.chainRange = this.getDayFactor(this.chainRange);
        this.waterArcRange = this.getDayFactor(this.waterArcRange);
        this.stunChance = this.getDayFactor(this.stunChance);
        this.stunDuration = this.getDayFactor(this.stunDuration);
        if (this.bPlayer.isAvatarState()) {
            this.chargeTime = (double)CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Fire.Lightning.ChargeTime");
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Fire.Lightning.Cooldown");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.Lightning.Damage");
        }
        else if (ElementalAbility.isSozinsComet(player.getWorld())) {
            this.chargeTime = 0.0;
            this.cooldown = 0L;
        }
        this.start();
    }
    
    public static int getPointGeneration() {
        return 5;
    }
    
    public void electrocute(final LivingEntity lent) {
        FireAbility.playLightningbendingSound(lent.getLocation());
        FireAbility.playLightningbendingSound(this.player.getLocation());
        DamageHandler.damageEntity((Entity)lent, this.damage, this);
        if (Math.random() <= this.stunChance) {
            final MovementHandler mh = new MovementHandler(lent, this);
            mh.stopWithDuration((long)this.stunDuration, String.valueOf(Element.LIGHTNING.getColor()) + "* Electrocuted *");
        }
    }
    
    private boolean isTransparentForLightning(final Player player, final Block block) {
        return this.isTransparent(block) && !GeneralMethods.isRegionProtectedFromBuild(this, block.getLocation()) && (!ElementalAbility.isIce(block) || this.arcOnIce);
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.removeWithTasks();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        this.locations.clear();
        if (this.state == State.START) {
            if (this.bPlayer.isOnCooldown(this)) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() - this.time > this.chargeTime) {
                this.charged = true;
            }
            if (this.charged) {
                if (this.player.isSneaking()) {
                    final Location loc = this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize().multiply(1.2));
                    loc.add(0.0, 0.3, 0.0);
                    FireAbility.playLightningbendingParticle(loc, 0.2f, 0.2f, 0.2f);
                }
                else {
                    this.state = State.MAINBOLT;
                    this.bPlayer.addCooldown(this);
                    final Entity target = GeneralMethods.getTargetedEntity(this.player, this.range);
                    this.origin = this.player.getEyeLocation();
                    if (target != null) {
                        this.destination = target.getLocation();
                    }
                    else {
                        this.destination = this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize().multiply(this.range));
                    }
                }
            }
            else {
                if (!this.player.isSneaking()) {
                    this.remove();
                    return;
                }
                final Location localLocation1 = this.player.getLocation();
                final double d1 = 0.1570796326794897;
                final double d2 = 0.06283185307179587;
                final double d3 = 1.0;
                final double d4 = 1.0;
                final double d5 = 0.1570796326794897 * this.particleRotation;
                final double d6 = 0.06283185307179587 * this.particleRotation;
                final double d7 = localLocation1.getX() + 1.0 * Math.cos(d5);
                final double d8 = localLocation1.getZ() + 1.0 * Math.sin(d5);
                final double newY = localLocation1.getY() + 1.0 + 1.0 * Math.cos(d6);
                final Location localLocation2 = new Location(this.player.getWorld(), d7, newY, d8);
                FireAbility.playLightningbendingParticle(localLocation2);
                ++this.particleRotation;
            }
        }
        else if (this.state == State.MAINBOLT) {
            final Arc mainArc = new Arc(this.origin, this.destination);
            mainArc.generatePoints(5);
            this.arcs.add(mainArc);
            final ArrayList<Arc> subArcs = mainArc.generateArcs(this.subArcChance, this.range / 2.0, this.maxArcAngle);
            this.arcs.addAll(subArcs);
            this.state = State.STRIKE;
        }
        else if (this.state == State.STRIKE) {
            for (int i = 0; i < this.arcs.size(); --i, ++i) {
                final Arc arc = this.arcs.get(i);
                for (int j = 0; j < arc.getAnimationLocations().size() - 1; ++j) {
                    final Location iterLoc = arc.getAnimationLocations().get(j).getLocation().clone();
                    final Location dest = arc.getAnimationLocations().get(j + 1).getLocation().clone();
                    if (this.selfHitClose && this.player.getLocation().distanceSquared(iterLoc) < 9.0 && !this.isTransparentForLightning(this.player, iterLoc.getBlock()) && !this.affectedEntities.contains(this.player)) {
                        this.affectedEntities.add((Entity)this.player);
                        this.electrocute((LivingEntity)this.player);
                    }
                    while (iterLoc.distanceSquared(dest) > 0.0225) {
                        final BukkitRunnable task = new LightningParticle(arc, iterLoc.clone(), this.selfHitWater, this.waterArcs);
                        final double timer = arc.getAnimationLocations().get(j).getAnimCounter() / 2;
                        task.runTaskTimer((Plugin)ProjectKorra.plugin, (long)timer, 1L);
                        this.tasks.add(task);
                        iterLoc.add(GeneralMethods.getDirection(iterLoc, dest).normalize().multiply(0.15));
                    }
                }
                this.arcs.remove(i);
            }
            if (this.tasks.size() == 0) {
                this.remove();
            }
        }
    }
    
    public void removeWithTasks() {
        for (int i = 0; i < this.tasks.size(); --i, ++i) {
            this.tasks.get(i).cancel();
        }
        this.remove();
    }
    
    @Override
    public String getName() {
        return "Lightning";
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    @Override
    public boolean isCollidable() {
        return this.arcs.size() > 0;
    }
    
    @Override
    public List<Location> getLocations() {
        return this.locations;
    }
    
    public boolean isCharged() {
        return this.charged;
    }
    
    public void setCharged(final boolean charged) {
        this.charged = charged;
    }
    
    public boolean isHitWater() {
        return this.hitWater;
    }
    
    public void setHitWater(final boolean hitWater) {
        this.hitWater = hitWater;
    }
    
    public boolean isHitIce() {
        return this.hitIce;
    }
    
    public void setHitIce(final boolean hitIce) {
        this.hitIce = hitIce;
    }
    
    public boolean isSelfHitWater() {
        return this.selfHitWater;
    }
    
    public void setSelfHitWater(final boolean selfHitWater) {
        this.selfHitWater = selfHitWater;
    }
    
    public boolean isSelfHitClose() {
        return this.selfHitClose;
    }
    
    public void setSelfHitClose(final boolean selfHitClose) {
        this.selfHitClose = selfHitClose;
    }
    
    public boolean isArcOnIce() {
        return this.arcOnIce;
    }
    
    public void setArcOnIce(final boolean arcOnIce) {
        this.arcOnIce = arcOnIce;
    }
    
    public int getWaterArcs() {
        return this.waterArcs;
    }
    
    public void setWaterArcs(final int waterArcs) {
        this.waterArcs = waterArcs;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getChargeTime() {
        return this.chargeTime;
    }
    
    public void setChargeTime(final double chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    public double getSubArcChance() {
        return this.subArcChance;
    }
    
    public void setSubArcChance(final double subArcChance) {
        this.subArcChance = subArcChance;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getMaxChainArcs() {
        return this.maxChainArcs;
    }
    
    public void setMaxChainArcs(final double maxChainArcs) {
        this.maxChainArcs = maxChainArcs;
    }
    
    public double getChainRange() {
        return this.chainRange;
    }
    
    public void setChainRange(final double chainRange) {
        this.chainRange = chainRange;
    }
    
    public double getWaterArcRange() {
        return this.waterArcRange;
    }
    
    public void setWaterArcRange(final double waterArcRange) {
        this.waterArcRange = waterArcRange;
    }
    
    public double getChainArcChance() {
        return this.chainArcChance;
    }
    
    public void setChainArcChance(final double chainArcChance) {
        this.chainArcChance = chainArcChance;
    }
    
    public double getStunChance() {
        return this.stunChance;
    }
    
    public void setStunChance(final double stunChance) {
        this.stunChance = stunChance;
    }
    
    public double getStunDuration() {
        return this.stunDuration;
    }
    
    public void setStunDuration(final double stunDuration) {
        this.stunDuration = stunDuration;
    }
    
    public double getMaxArcAngle() {
        return this.maxArcAngle;
    }
    
    public void setMaxArcAngle(final double maxArcAngle) {
        this.maxArcAngle = maxArcAngle;
    }
    
    public double getParticleRotation() {
        return this.particleRotation;
    }
    
    public void setParticleRotation(final double particleRotation) {
        this.particleRotation = particleRotation;
    }
    
    public long getTime() {
        return this.time;
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    public State getState() {
        return this.state;
    }
    
    public void setState(final State state) {
        this.state = state;
    }
    
    public Location getOrigin() {
        return this.origin;
    }
    
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    public Location getDestination() {
        return this.destination;
    }
    
    public void setDestination(final Location destination) {
        this.destination = destination;
    }
    
    public ArrayList<Entity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    public ArrayList<Arc> getArcs() {
        return this.arcs;
    }
    
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    public enum State
    {
        START, 
        STRIKE, 
        MAINBOLT;
    }
    
    public class AnimationLocation
    {
        private Location location;
        private int animationCounter;
        
        public AnimationLocation(final Location loc, final int animationCounter) {
            this.location = loc;
            this.animationCounter = animationCounter;
        }
        
        public int getAnimCounter() {
            return this.animationCounter;
        }
        
        public Location getLocation() {
            return this.location;
        }
        
        public void setLocation(final Location location) {
            this.location = location;
        }
        
        public void setAnimationCounter(final int animationCounter) {
            this.animationCounter = animationCounter;
        }
    }
    
    public class Arc
    {
        private final ArrayList<Location> points;
        private final ArrayList<AnimationLocation> animationLocations;
        private final ArrayList<LightningParticle> particles;
        private final ArrayList<Arc> subArcs;
        private int animationCounter;
        private Vector direction;
        
        public Arc(final Location startPoint, final Location endPoint) {
            (this.points = new ArrayList<Location>()).add(startPoint.clone());
            this.points.add(endPoint.clone());
            this.direction = GeneralMethods.getDirection(startPoint, endPoint);
            this.particles = new ArrayList<LightningParticle>();
            this.subArcs = new ArrayList<Arc>();
            this.animationLocations = new ArrayList<AnimationLocation>();
            this.animationCounter = 0;
        }
        
        public void cancel() {
            for (int i = 0; i < this.particles.size(); ++i) {
                this.particles.get(i).cancel();
            }
            for (final Arc subArc : this.subArcs) {
                subArc.cancel();
            }
        }
        
        public ArrayList<Arc> generateArcs(final double chance, final double range, final double maxArcAngle) {
            final ArrayList<Arc> arcs = new ArrayList<Arc>();
            for (int i = 0; i < this.animationLocations.size(); ++i) {
                if (Math.random() < chance) {
                    final Location loc = this.animationLocations.get(i).getLocation();
                    final double angle = (Math.random() - 0.5) * maxArcAngle * 2.0;
                    final Vector dir = GeneralMethods.rotateXZ(this.direction.clone(), angle);
                    final double randRange = Math.random() * range + range / 3.0;
                    final Location loc2 = loc.clone().add(dir.normalize().multiply(randRange));
                    final Arc arc = new Arc(loc, loc2);
                    this.subArcs.add(arc);
                    arc.setAnimationCounter(this.animationLocations.get(i).getAnimCounter());
                    arc.generatePoints(5);
                    arcs.add(arc);
                    arcs.addAll(arc.generateArcs(chance / 2.0, range / 2.0, maxArcAngle));
                }
            }
            return arcs;
        }
        
        public void generatePoints(final int times) {
            for (int i = 0; i < times; ++i) {
                for (int j = 0; j < this.points.size() - 1; j += 2) {
                    final Location loc1 = this.points.get(j);
                    final Location loc2 = this.points.get(j + 1);
                    double adjac = 0.0;
                    if (loc1.getWorld().equals(loc2.getWorld())) {
                        adjac = loc1.distance(loc2) / 2.0;
                    }
                    double angle = (Math.random() - 0.5) * Lightning.this.maxArcAngle;
                    angle += ((angle >= 0.0) ? 10.0 : -10.0);
                    final double radians = Math.toRadians(angle);
                    final double hypot = adjac / Math.cos(radians);
                    final Vector dir = GeneralMethods.rotateXZ(this.direction.clone(), angle);
                    final Location newLoc = loc1.clone().add(dir.normalize().multiply(hypot));
                    newLoc.add(0.0, (Math.random() - 0.5) / 2.0, 0.0);
                    this.points.add(j + 1, newLoc);
                }
            }
            for (int i = 0; i < this.points.size(); ++i) {
                this.animationLocations.add(new AnimationLocation(this.points.get(i), this.animationCounter));
                ++this.animationCounter;
            }
        }
        
        public int getAnimationCounter() {
            return this.animationCounter;
        }
        
        public void setAnimationCounter(final int animationCounter) {
            this.animationCounter = animationCounter;
        }
        
        public Vector getDirection() {
            return this.direction;
        }
        
        public void setDirection(final Vector direction) {
            this.direction = direction;
        }
        
        public ArrayList<Location> getPoints() {
            return this.points;
        }
        
        public ArrayList<AnimationLocation> getAnimationLocations() {
            return this.animationLocations;
        }
        
        public ArrayList<LightningParticle> getParticles() {
            return this.particles;
        }
        
        public ArrayList<Arc> getSubArcs() {
            return this.subArcs;
        }
    }
    
    public class LightningParticle extends BukkitRunnable
    {
        private boolean selfHitWater;
        private int count;
        private int waterArcs;
        private Arc arc;
        private Location location;
        
        public LightningParticle(final Arc arc, final Location location, final boolean selfHitWater, final int waterArcs) {
            this.count = 0;
            this.arc = arc;
            this.location = location;
            this.selfHitWater = selfHitWater;
            this.waterArcs = waterArcs;
            arc.particles.add(this);
        }
        
        public void cancel() {
            super.cancel();
            Lightning.this.tasks.remove(this);
        }
        
        public void run() {
            FireAbility.playLightningbendingParticle(this.location, 0.0f, 0.0f, 0.0f);
            ++this.count;
            if (this.count > 5) {
                this.cancel();
            }
            else if (this.count == 1) {
                if (!Lightning.this.isTransparentForLightning(Lightning.this.player, this.location.getBlock())) {
                    this.arc.cancel();
                    return;
                }
                final Block block = this.location.getBlock();
                Lightning.this.locations.add(block.getLocation());
                if (!Lightning.this.hitWater && (ElementalAbility.isWater(block) || (Lightning.this.arcOnIce && ElementalAbility.isIce(block)))) {
                    Lightning.this.hitWater = true;
                    if (ElementalAbility.isIce(block)) {
                        Lightning.this.hitIce = true;
                    }
                    for (int i = 0; i < this.waterArcs; ++i) {
                        final Location origin = this.location.clone();
                        origin.add(new Vector((Math.random() - 0.5) * 2.0, 0.0, (Math.random() - 0.5) * 2.0));
                        Lightning.this.destination = origin.clone().add(new Vector((Math.random() - 0.5) * Lightning.this.waterArcRange, Math.random() - 0.7, (Math.random() - 0.5) * Lightning.this.waterArcRange));
                        final Arc newArc = new Arc(origin, Lightning.this.destination);
                        newArc.generatePoints(5);
                        Lightning.this.arcs.add(newArc);
                    }
                }
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
                    if (entity.equals(Lightning.this.player) && (!this.selfHitWater || !Lightning.this.hitWater || !ElementalAbility.isWater(Lightning.this.player.getLocation().getBlock()))) {
                        if (!this.selfHitWater) {
                            continue;
                        }
                        if (!Lightning.this.hitIce) {
                            continue;
                        }
                    }
                    if (entity instanceof LivingEntity && !Lightning.this.affectedEntities.contains(entity)) {
                        Lightning.this.affectedEntities.add(entity);
                        final LivingEntity lent = (LivingEntity)entity;
                        if (lent instanceof Player) {
                            FireAbility.playLightningbendingSound(lent.getLocation());
                            FireAbility.playLightningbendingSound(Lightning.this.player.getLocation());
                            final Player p = (Player)lent;
                            final Lightning light = CoreAbility.getAbility(p, Lightning.class);
                            if (light != null && light.state == State.START) {
                                light.charged = true;
                                Lightning.this.remove();
                                return;
                            }
                        }
                        Lightning.this.electrocute(lent);
                        if (Lightning.this.maxChainArcs < 1.0 || Math.random() > Lightning.this.chainArcChance) {
                            continue;
                        }
                        final Lightning this$0 = Lightning.this;
                        --this$0.maxChainArcs;
                        for (final Entity ent : GeneralMethods.getEntitiesAroundPoint(lent.getLocation(), Lightning.this.chainRange)) {
                            if (!ent.equals(Lightning.this.player) && !ent.equals(lent) && ent instanceof LivingEntity && !Lightning.this.affectedEntities.contains(ent)) {
                                Lightning.this.origin = lent.getLocation().add(0.0, 1.0, 0.0);
                                Lightning.this.destination = ent.getLocation().add(0.0, 1.0, 0.0);
                                final Arc newArc2 = new Arc(Lightning.this.origin, Lightning.this.destination);
                                newArc2.generatePoints(5);
                                Lightning.this.arcs.add(newArc2);
                                this.cancel();
                            }
                        }
                    }
                }
            }
        }
        
        public boolean isSelfHitWater() {
            return this.selfHitWater;
        }
        
        public void setSelfHitWater(final boolean selfHitWater) {
            this.selfHitWater = selfHitWater;
        }
        
        public int getCount() {
            return this.count;
        }
        
        public void setCount(final int count) {
            this.count = count;
        }
        
        public int getWaterArcs() {
            return this.waterArcs;
        }
        
        public void setWaterArcs(final int waterArcs) {
            this.waterArcs = waterArcs;
        }
        
        public Arc getArc() {
            return this.arc;
        }
        
        public void setArc(final Arc arc) {
            this.arc = arc;
        }
        
        public Location getLocation() {
            return this.location;
        }
        
        public void setLocation(final Location location) {
            this.location = location;
        }
    }
}
