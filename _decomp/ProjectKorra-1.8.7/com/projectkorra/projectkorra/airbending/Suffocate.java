// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending;

import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.Location;
import java.util.List;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.ArrayList;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Suffocate extends AirAbility
{
    private final Suffocate ability;
    private boolean started;
    private boolean requireConstantAim;
    private boolean canSuffocateUndead;
    private int particleCount;
    @Attribute("ChargeTime")
    private long chargeTime;
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Range")
    private double range;
    @Attribute("Radius")
    private double radius;
    @Attribute("Damage")
    private double damage;
    private double damageDelay;
    private double damageRepeat;
    private double slow;
    private double slowRepeat;
    private double slowDelay;
    private double constantAimRadius;
    private double blind;
    private double blindDelay;
    private double blindRepeat;
    private double animationSpeed;
    private ArrayList<BukkitRunnable> tasks;
    private ArrayList<LivingEntity> targets;
    
    public Suffocate(final Player player) {
        super(player);
        this.ability = this;
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        if (CoreAbility.hasAbility(player, Suffocate.class)) {
            return;
        }
        this.started = false;
        this.requireConstantAim = CoreAbility.getConfig().getBoolean("Abilities.Air.Suffocate.RequireConstantAim");
        this.canSuffocateUndead = CoreAbility.getConfig().getBoolean("Abilities.Air.Suffocate.CanBeUsedOnUndeadMobs");
        this.particleCount = CoreAbility.getConfig().getInt("Abilities.Air.Suffocate.AnimationParticleAmount");
        this.animationSpeed = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.AnimationSpeed");
        this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Air.Suffocate.ChargeTime");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.Suffocate.Cooldown");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.Range");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.AnimationRadius");
        this.constantAimRadius = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.RequireConstantAimRadius");
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.Damage");
        this.damageDelay = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.DamageInitialDelay");
        this.damageRepeat = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.DamageInterval");
        this.slow = CoreAbility.getConfig().getInt("Abilities.Air.Suffocate.SlowPotency");
        this.slowRepeat = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.SlowInterval");
        this.slowDelay = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.SlowDelay");
        this.blind = CoreAbility.getConfig().getInt("Abilities.Air.Suffocate.BlindPotentcy");
        this.blindDelay = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.BlindDelay");
        this.blindRepeat = CoreAbility.getConfig().getDouble("Abilities.Air.Suffocate.BlindInterval");
        this.targets = new ArrayList<LivingEntity>();
        this.tasks = new ArrayList<BukkitRunnable>();
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Air.Suffocate.Cooldown");
            this.chargeTime = CoreAbility.getConfig().getLong("Abilities.Avatar.AvatarState.Air.Suffocate.ChargeTime");
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.Suffocate.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.Suffocate.Range");
        }
        if (this.particleCount < 1) {
            this.particleCount = 1;
        }
        else if (this.particleCount > 2) {
            this.particleCount = 2;
        }
        if (this.bPlayer.isAvatarState()) {
            for (final Entity ent : GeneralMethods.getEntitiesAroundPoint(player.getLocation(), this.range)) {
                if (ent instanceof LivingEntity && !ent.equals(player)) {
                    this.targets.add((LivingEntity)ent);
                }
            }
        }
        else {
            List<Entity> entities = new ArrayList<Entity>();
            for (int i = 0; i < 6; ++i) {
                final Location location = GeneralMethods.getTargetedLocation(player, i, ElementalAbility.getTransparentMaterials());
                entities = GeneralMethods.getEntitiesAroundPoint(location, 1.7);
                entities.remove(player);
                if (entities != null && !entities.isEmpty() && !entities.contains(player)) {
                    break;
                }
            }
            if (entities == null || entities.isEmpty()) {
                return;
            }
            final Entity target = entities.get(0);
            if (target != null && target instanceof LivingEntity) {
                this.targets.add((LivingEntity)target);
            }
        }
        if (!this.canSuffocateUndead) {
            for (int j = 0; j < this.targets.size(); ++j) {
                final LivingEntity target2 = this.targets.get(j);
                if (GeneralMethods.isUndead((Entity)target2)) {
                    this.targets.remove(j);
                    --j;
                }
            }
        }
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    public static void breakSuffocate(final Entity entity) {
        for (final Suffocate suffocate : CoreAbility.getAbilities(Suffocate.class)) {
            if (suffocate.targets.contains(entity)) {
                suffocate.breakSuffocateLocal(entity);
            }
        }
    }
    
    public static boolean isBreathbent(final Entity entity) {
        for (final Suffocate suffocate : CoreAbility.getAbilities(Suffocate.class)) {
            if (suffocate.targets.contains(entity)) {
                return suffocate.started;
            }
        }
        return false;
    }
    
    public static boolean isChannelingSphere(final Player player) {
        return CoreAbility.hasAbility(player, Suffocate.class);
    }
    
    public static void remove(final Player player) {
        final Suffocate suff = CoreAbility.getAbility(player, Suffocate.class);
        if (suff != null) {
            suff.remove();
        }
    }
    
    public static boolean removeAtLocation(final Player causer, final Location loc, final double radius) {
        if (causer == null) {
            return false;
        }
        for (final Suffocate suff : CoreAbility.getAbilities(Suffocate.class)) {
            if (!suff.player.equals(causer)) {
                final Location playerLoc = suff.getPlayer().getLocation();
                if (playerLoc.getWorld().equals(loc.getWorld()) && playerLoc.distanceSquared(loc) <= radius * radius) {
                    suff.remove();
                    return true;
                }
                continue;
            }
        }
        return false;
    }
    
    @Override
    public void progress() {
        for (int i = 0; i < this.targets.size(); ++i) {
            final LivingEntity target = this.targets.get(i);
            if (target.isDead() || !target.getWorld().equals(this.player.getWorld()) || target.getLocation().distanceSquared(this.player.getEyeLocation()) > this.range * this.range || GeneralMethods.isRegionProtectedFromBuild(this, target.getLocation())) {
                this.breakSuffocateLocal((Entity)target);
                --i;
            }
            else if (target instanceof final Player targPlayer) {
                if (!targPlayer.isOnline()) {
                    this.breakSuffocateLocal((Entity)target);
                    --i;
                }
            }
        }
        if (this.targets.size() == 0 || !this.bPlayer.canBendIgnoreCooldowns(this)) {
            this.remove();
            return;
        }
        if (this.requireConstantAim) {
            double dist = 0.0;
            if (this.player.getWorld().equals(this.targets.get(0).getWorld())) {
                dist = this.player.getEyeLocation().distance(this.targets.get(0).getEyeLocation());
            }
            final Location targetLoc = this.player.getEyeLocation().clone().add(this.player.getEyeLocation().getDirection().normalize().multiply(dist));
            final List<Entity> ents = GeneralMethods.getEntitiesAroundPoint(targetLoc, this.constantAimRadius);
            for (int j = 0; j < this.targets.size(); ++j) {
                final LivingEntity target2 = this.targets.get(j);
                if (!ents.contains(target2)) {
                    this.breakSuffocateLocal((Entity)target2);
                    --j;
                }
            }
            if (this.targets.size() == 0) {
                this.remove();
                return;
            }
        }
        if (System.currentTimeMillis() - this.getStartTime() < this.chargeTime) {
            return;
        }
        if (!this.started) {
            this.started = true;
            for (final LivingEntity target3 : this.targets) {
                final LivingEntity targ = target3;
                final BukkitRunnable br1 = new BukkitRunnable() {
                    public void run() {
                        DamageHandler.damageEntity((Entity)target3, Suffocate.this.damage, Suffocate.this.ability);
                    }
                };
                final BukkitRunnable br2 = new BukkitRunnable() {
                    public void run() {
                        target3.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, (int)(Suffocate.this.slowRepeat * 20.0), (int)Suffocate.this.slow));
                    }
                };
                final BukkitRunnable br3 = new BukkitRunnable() {
                    public void run() {
                        target3.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, (int)(Suffocate.this.blindRepeat * 20.0), (int)Suffocate.this.blind));
                    }
                };
                this.tasks.add(br1);
                this.tasks.add(br2);
                this.tasks.add(br3);
                br1.runTaskTimer((Plugin)ProjectKorra.plugin, (long)(this.damageDelay * 20.0), (long)(this.damageRepeat * 20.0));
                br2.runTaskTimer((Plugin)ProjectKorra.plugin, (long)(this.slowDelay * 20.0), (long)(this.slowRepeat * 20.0 / 0.25));
                br3.runTaskTimer((Plugin)ProjectKorra.plugin, (long)(this.blindDelay * 20.0), (long)(this.blindRepeat * 20.0));
            }
        }
        this.animate();
        if (!this.player.isSneaking()) {
            this.remove();
        }
    }
    
    public void animate() {
        final int steps = 8 * this.particleCount;
        final long curTime = System.currentTimeMillis();
        final long dt = curTime - this.getStartTime() - this.chargeTime;
        final long delay = 2 / this.particleCount;
        final long t1 = (long)(1500.0 * this.animationSpeed);
        final long t2 = (long)(2500.0 * this.animationSpeed);
        final long t3 = (long)(5000.0 * this.animationSpeed);
        final long t4 = (long)(6000.0 * this.animationSpeed);
        for (final LivingEntity target : this.targets) {
            final LivingEntity lent = target;
            if (dt < t1) {
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.25 - 0.25 * dt / t1, 0.0, SpiralType.HORIZONTAL1);
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.25 - 0.25 * dt / t1, 0.0, SpiralType.HORIZONTAL2);
            }
            else if (dt < t2) {
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.HORIZONTAL1);
                new SuffocateSpiral(target, steps * 2, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL1);
                new SuffocateSpiral(target, steps * 2, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL2);
            }
            else if (dt < t3) {
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.HORIZONTAL1);
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL1);
                new SuffocateSpiral(target, steps, this.radius, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL2);
            }
            else if (dt < t4) {
                new SuffocateSpiral(target, steps, this.radius - Math.min(this.radius * 3.0 / 4.0, this.radius * 3.0 / 4.0 * ((dt - t3) / (double)(t4 - t3))), delay, 0.0, 0.0, 0.0, SpiralType.HORIZONTAL1);
                new SuffocateSpiral(target, steps, this.radius - Math.min(this.radius * 3.0 / 4.0, this.radius * 3.0 / 4.0 * ((dt - t3) / (double)(t4 - t3))), delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL1);
                new SuffocateSpiral(target, steps, this.radius - Math.min(this.radius * 3.0 / 4.0, this.radius * 3.0 / 4.0 * ((dt - t3) / (double)(t4 - t3))), delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL2);
            }
            else {
                new SuffocateSpiral(target, steps, this.radius - this.radius * 3.0 / 4.0, delay, 0.0, 0.0, 0.0, SpiralType.HORIZONTAL1);
                new SuffocateSpiral(target, steps, this.radius - this.radius * 3.0 / 4.0, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL1);
                new SuffocateSpiral(target, steps, this.radius - this.radius * 3.0 / 4.0, delay, 0.0, 0.0, 0.0, SpiralType.VERTICAL2);
            }
        }
    }
    
    public void breakSuffocateLocal(final Entity entity) {
        this.targets.remove(entity);
    }
    
    @Override
    public void remove() {
        super.remove();
        for (int i = 0; i < this.tasks.size(); --i, ++i) {
            this.tasks.get(i).cancel();
            this.tasks.remove(i);
        }
    }
    
    @Override
    public String getName() {
        return "Suffocate";
    }
    
    @Override
    public Location getLocation() {
        if (this.targets.size() > 0) {
            return this.targets.get(0).getLocation();
        }
        if (this.player != null) {
            return this.player.getLocation();
        }
        return null;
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
    public List<Location> getLocations() {
        final ArrayList<Location> locations = new ArrayList<Location>();
        locations.add(this.player.getLocation());
        return locations;
    }
    
    @Override
    public boolean isStarted() {
        return this.started;
    }
    
    public void setStarted(final boolean started) {
        this.started = started;
    }
    
    public boolean isRequireConstantAim() {
        return this.requireConstantAim;
    }
    
    public void setRequireConstantAim(final boolean requireConstantAim) {
        this.requireConstantAim = requireConstantAim;
    }
    
    public boolean isCanSuffocateUndead() {
        return this.canSuffocateUndead;
    }
    
    public void setCanSuffocateUndead(final boolean canSuffocateUndead) {
        this.canSuffocateUndead = canSuffocateUndead;
    }
    
    public int getParticleCount() {
        return this.particleCount;
    }
    
    public void setParticleCount(final int particleCount) {
        this.particleCount = particleCount;
    }
    
    public long getChargeTime() {
        return this.chargeTime;
    }
    
    public void setChargeTime(final long chargeTime) {
        this.chargeTime = chargeTime;
    }
    
    public double getRange() {
        return this.range;
    }
    
    public void setRange(final double range) {
        this.range = range;
    }
    
    public double getRadius() {
        return this.radius;
    }
    
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    public double getDamageDelay() {
        return this.damageDelay;
    }
    
    public void setDamageDelay(final double damageDelay) {
        this.damageDelay = damageDelay;
    }
    
    public double getDamageRepeat() {
        return this.damageRepeat;
    }
    
    public void setDamageRepeat(final double damageRepeat) {
        this.damageRepeat = damageRepeat;
    }
    
    public double getSlow() {
        return this.slow;
    }
    
    public void setSlow(final double slow) {
        this.slow = slow;
    }
    
    public double getSlowRepeat() {
        return this.slowRepeat;
    }
    
    public void setSlowRepeat(final double slowRepeat) {
        this.slowRepeat = slowRepeat;
    }
    
    public double getSlowDelay() {
        return this.slowDelay;
    }
    
    public void setSlowDelay(final double slowDelay) {
        this.slowDelay = slowDelay;
    }
    
    public double getConstantAimRadius() {
        return this.constantAimRadius;
    }
    
    public void setConstantAimRadius(final double constantAimRadius) {
        this.constantAimRadius = constantAimRadius;
    }
    
    public double getBlind() {
        return this.blind;
    }
    
    public void setBlind(final double blind) {
        this.blind = blind;
    }
    
    public double getBlindDelay() {
        return this.blindDelay;
    }
    
    public void setBlindDelay(final double blindDelay) {
        this.blindDelay = blindDelay;
    }
    
    public double getBlindRepeat() {
        return this.blindRepeat;
    }
    
    public void setBlindRepeat(final double blindRepeat) {
        this.blindRepeat = blindRepeat;
    }
    
    public double getAnimationSpeed() {
        return this.animationSpeed;
    }
    
    public void setAnimationSpeed(final double animationSpeed) {
        this.animationSpeed = animationSpeed;
    }
    
    public ArrayList<BukkitRunnable> getTasks() {
        return this.tasks;
    }
    
    public ArrayList<LivingEntity> getTargets() {
        return this.targets;
    }
    
    public enum SpiralType
    {
        HORIZONTAL1, 
        HORIZONTAL2, 
        VERTICAL1, 
        VERTICAL2, 
        DIAGONAL1, 
        DIAGONAL2;
    }
    
    public class SuffocateSpiral extends BukkitRunnable
    {
        private final Location loc;
        private final int totalSteps;
        private final double radius;
        private final double dx;
        private final double dy;
        private final double dz;
        private final SpiralType type;
        private Location startLoc;
        private LivingEntity target;
        private int i;
        
        public SuffocateSpiral(final LivingEntity lent, final int totalSteps, final double radius, final long interval, final double dx, final double dy, final double dz, final SpiralType type) {
            this.target = lent;
            this.totalSteps = totalSteps;
            this.radius = radius;
            this.dx = dx;
            this.dy = dy;
            this.dz = dz;
            this.type = type;
            this.loc = this.target.getEyeLocation();
            this.i = 0;
            this.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, interval);
            Suffocate.this.tasks.add(this);
        }
        
        public SuffocateSpiral(final Location startLoc, final int totalSteps, final double radius, final long interval, final double dx, final double dy, final double dz, final SpiralType type) {
            this.startLoc = startLoc;
            this.totalSteps = totalSteps;
            this.radius = radius;
            this.dx = dx;
            this.dy = dy;
            this.dz = dz;
            this.type = type;
            this.loc = startLoc.clone();
            this.i = 0;
            this.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, interval);
            Suffocate.this.tasks.add(this);
        }
        
        public void run() {
            Location tempLoc;
            if (this.target != null) {
                tempLoc = this.target.getEyeLocation();
                tempLoc.setY(tempLoc.getY() - 0.5);
            }
            else {
                tempLoc = this.startLoc.clone();
            }
            if (this.type == SpiralType.HORIZONTAL1) {
                this.loc.setX(tempLoc.getX() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setY(tempLoc.getY() + this.dy * this.i);
                this.loc.setZ(tempLoc.getZ() + this.radius * Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
            }
            else if (this.type == SpiralType.HORIZONTAL2) {
                this.loc.setX(tempLoc.getX() + this.radius * -Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setY(tempLoc.getY() + this.dy * this.i);
                this.loc.setZ(tempLoc.getZ() + this.radius * -Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
            }
            else if (this.type == SpiralType.VERTICAL1) {
                this.loc.setX(tempLoc.getX() + this.radius * Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setY(tempLoc.getY() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setZ(tempLoc.getZ() + this.dz * this.i);
            }
            else if (this.type == SpiralType.VERTICAL2) {
                this.loc.setX(tempLoc.getX() + this.dx * this.i);
                this.loc.setY(tempLoc.getY() + this.radius * Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setZ(tempLoc.getZ() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
            }
            else if (this.type == SpiralType.DIAGONAL1) {
                this.loc.setX(tempLoc.getX() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setY(tempLoc.getY() + this.radius * Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setZ(tempLoc.getZ() + this.radius * -Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
            }
            else if (this.type == SpiralType.DIAGONAL2) {
                this.loc.setX(tempLoc.getX() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setY(tempLoc.getY() + this.radius * Math.sin(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
                this.loc.setZ(tempLoc.getZ() + this.radius * Math.cos(Math.toRadians(this.i / (double)this.totalSteps * 360.0)));
            }
            AirAbility.getAirbendingParticles().display(this.loc, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            if (this.i == this.totalSteps + 1) {
                this.cancel();
            }
            ++this.i;
        }
    }
}
