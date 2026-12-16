// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.waterbending.combo;

import lombok.Generated;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.Collection;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.util.BlockSource;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.util.TempBlockManager;
import org.bukkit.Material;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import java.util.Iterator;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.avatar.AvatarState;
import com.projectkorra.projectkorra.ability.WaterAbility;
import com.projectkorra.projectkorra.ability.CoreAbility;
import java.util.HashMap;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.firebending.combo.FireComboStream;
import java.util.List;
import com.projectkorra.projectkorra.waterbending.util.WaterSourceGrabber;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.util.TempBlock;
import org.bukkit.block.Block;
import java.util.Map;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.IceAbility;

public class IceBullet extends IceAbility implements ComboAbility
{
    private final Map<Block, TempBlock> affectedBlocks;
    private int leftClicks;
    private int rightClicks;
    private double damage;
    private double speed;
    private double range;
    private double radius;
    private double shootTime;
    private double shots;
    private double maxShots;
    private double animationSpeed;
    private long cooldown;
    private long time;
    private AbilityState state;
    private Location origin;
    private Location location;
    private Vector direction;
    private WaterSourceGrabber waterGrabber;
    private List<FireComboStream> tasks;
    
    public IceBullet(final Player player) {
        super(player);
        this.time = System.currentTimeMillis();
        this.tasks = new ArrayList<FireComboStream>();
        this.affectedBlocks = new HashMap<Block, TempBlock>();
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Water.IceBullet.Damage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Water.IceBullet.Range");
        this.radius = CoreAbility.getConfig().getDouble("Abilities.Water.IceBullet.Radius");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Water.IceBullet.Cooldown");
        this.shootTime = (double)CoreAbility.getConfig().getLong("Abilities.Water.IceBullet.ShootTime");
        this.maxShots = CoreAbility.getConfig().getInt("Abilities.Water.IceBullet.MaxShots");
        this.animationSpeed = CoreAbility.getConfig().getDouble("Abilities.Water.IceBullet.AnimationSpeed");
        this.speed = 1.0;
        double aug = WaterAbility.getNightFactor(player.getWorld());
        if (aug > 1.0) {
            aug = 1.0 + (aug - 1.0) / 3.0;
        }
        this.damage *= aug;
        this.range *= aug;
        this.shootTime *= aug;
        this.maxShots *= aug;
        this.radius *= aug;
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = AvatarState.getValue(this.damage);
            this.range = AvatarState.getValue(this.range);
            this.shootTime = AvatarState.getValue(this.shootTime);
            this.maxShots = AvatarState.getValue(this.maxShots);
        }
        this.start();
    }
    
    @Override
    public String getName() {
        return "IceBullet";
    }
    
    @Override
    public void handleCollision(final Collision collision) {
        if (collision.isRemovingFirst()) {
            final List<FireComboStream> newTasks = new ArrayList<FireComboStream>();
            final double collisionDistanceSquared = Math.pow(this.getCollisionRadius() + collision.getAbilitySecond().getCollisionRadius(), 2.0);
            for (final FireComboStream fireComboStream : this.tasks) {
                if (fireComboStream.getLocation().distanceSquared(collision.getLocationSecond()) > collisionDistanceSquared) {
                    newTasks.add(fireComboStream);
                }
                else {
                    fireComboStream.cancel();
                }
            }
            this.setTasks(newTasks);
        }
    }
    
    @Override
    public List<Location> getLocations() {
        final List<Location> locations = new ArrayList<Location>();
        for (final FireComboStream task : this.tasks) {
            locations.add(task.getLocation());
        }
        return locations;
    }
    
    public void manageShots() {
        this.tasks.removeIf(FireComboStream::isCancelled);
        for (int i = 0; i < this.tasks.size(); ++i) {
            final FireComboStream fireComboStream = this.tasks.get(i);
            final Location loc = fireComboStream.getLocation();
            if (!ElementalAbility.isTransparent(this.player, loc.clone().add(0.0, 0.2, 0.0).getBlock())) {
                fireComboStream.remove();
                return;
            }
            if (i % 2 == 0) {
                for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(loc, 1.5)) {
                    if (GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterManipulation", entity.getLocation())) {
                        this.remove();
                        return;
                    }
                    if (entity.equals(this.player) || this.damage == 0.0 || !(entity instanceof LivingEntity)) {
                        continue;
                    }
                    DamageHandler.damageEntity(entity, this.damage, this);
                }
            }
        }
    }
    
    public void createBlock(final Block block, final Material mat) {
        this.affectedBlocks.put(block, TempBlockManager.createTempBlock(block, mat));
    }
    
    public void drawWaterCircle(final Location loc, final double theta, final double increment, final double radius) {
        this.drawWaterCircle(loc, theta, increment, radius, Material.WATER);
    }
    
    public void drawWaterCircle(final Location loc, final double theta, final double increment, final double radius, final Material mat) {
        this.direction = GeneralMethods.rotateXZ(this.direction, theta);
        for (double i = 0.0; i < theta; i += increment) {
            final Vector dir = GeneralMethods.rotateXZ(this.direction, i - theta / 2.0).normalize().multiply(radius);
            dir.setY(0);
            final Block block = loc.clone().add(dir).getBlock();
            this.location = block.getLocation();
            if (block.getType() == Material.AIR && !GeneralMethods.isRegionProtectedFromBuild(this.player, "WaterManipulation", block.getLocation())) {
                this.createBlock(block, mat);
            }
        }
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.shots > this.maxShots || !this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.getName().equalsIgnoreCase("IceBulletLeftClick") && !this.getName().equalsIgnoreCase("IceBulletRightClick")) {
            if (this.origin == null) {
                if (this.bPlayer.isOnCooldown(this) && !this.bPlayer.isAvatarState()) {
                    this.remove();
                    return;
                }
                final Block waterBlock = BlockSource.getWaterSourceBlock(this.player, this.range, ClickType.SHIFT_DOWN, true, true, this.bPlayer.canPlantbend());
                if (waterBlock == null) {
                    this.remove();
                    return;
                }
                this.time = 0L;
                this.origin = waterBlock.getLocation();
                this.location = this.origin.clone();
                this.state = AbilityState.ICE_BULLET_FORMING;
                this.bPlayer.addCooldown(this, this.cooldown);
                this.direction = new Vector(1, 0, 1);
                this.waterGrabber = new WaterSourceGrabber(this.player, this.origin.clone());
            }
            else if (this.waterGrabber.getState() == WaterSourceGrabber.AnimationState.FAILED) {
                this.remove();
            }
            else if (this.waterGrabber.getState() == WaterSourceGrabber.AnimationState.FINISHED) {
                if (this.time == 0L) {
                    this.time = System.currentTimeMillis();
                }
                final long timeDiff = System.currentTimeMillis() - this.time;
                if (this.state == AbilityState.ICE_BULLET_FORMING) {
                    if (timeDiff < 1000.0 * this.animationSpeed) {
                        final double steps = this.radius * ((timeDiff + 100L) / (1000.0 * this.animationSpeed));
                        this.revertBlocks();
                        for (double i = 0.0; i < steps; ++i) {
                            this.drawWaterCircle(this.player.getEyeLocation().clone().add(0.0, i, 0.0), 360.0, 5.0, this.radius - i);
                            this.drawWaterCircle(this.player.getEyeLocation().clone().add(0.0, -i, 0.0), 360.0, 5.0, this.radius - i);
                        }
                    }
                    else if (timeDiff < 2500.0 * this.animationSpeed) {
                        this.revertBlocks();
                        for (double j = 0.0; j < this.radius; ++j) {
                            this.drawWaterCircle(this.player.getEyeLocation().clone().add(0.0, j, 0.0), 360.0, 5.0, this.radius - j, Material.ICE);
                            this.drawWaterCircle(this.player.getEyeLocation().clone().add(0.0, -j, 0.0), 360.0, 5.0, this.radius - j, Material.ICE);
                        }
                    }
                    if (timeDiff < this.shootTime) {
                        if (this.shots < this.rightClicks + this.leftClicks) {
                            ++this.shots;
                            final Vector vec = this.player.getEyeLocation().getDirection().normalize();
                            final Location loc = this.player.getEyeLocation().add(vec.clone().multiply(this.radius + 1.3));
                            final FireComboStream fs = new FireComboStream(this.player, this, vec, loc, this.range, this.speed);
                            fs.setDensity(10);
                            fs.setSpread(0.1f);
                            fs.setUseNewParticles(true);
                            fs.setParticleEffect(ParticleEffect.SNOW_SHOVEL);
                            fs.setCollides(false);
                            fs.runTaskTimer((Plugin)ProjectKorra.plugin, 0L, 1L);
                            this.tasks.add(fs);
                        }
                        this.manageShots();
                    }
                    else {
                        this.remove();
                    }
                }
            }
            else {
                this.waterGrabber.progress();
            }
            return;
        }
        final Collection<IceBullet> bullets = CoreAbility.getAbilities(this.player, IceBullet.class);
        if (bullets.isEmpty()) {
            return;
        }
        for (final IceBullet bullet : bullets) {
            if (this.getName().equalsIgnoreCase("IceBulletLeftClick")) {
                if (bullet.leftClicks > bullet.rightClicks) {
                    continue;
                }
                final IceBullet iceBullet = bullet;
                ++iceBullet.leftClicks;
            }
            else {
                if (bullet.leftClicks < bullet.rightClicks) {
                    continue;
                }
                final IceBullet iceBullet2 = bullet;
                ++iceBullet2.rightClicks;
            }
        }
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
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new IceBullet(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> iceBullet = new ArrayList<ComboManager.AbilityInformation>();
        iceBullet.add(new ComboManager.AbilityInformation("WaterBubble", ClickType.SHIFT_DOWN));
        iceBullet.add(new ComboManager.AbilityInformation("WaterBubble", ClickType.SHIFT_UP));
        iceBullet.add(new ComboManager.AbilityInformation("IceBlast", ClickType.SHIFT_DOWN));
        return iceBullet;
    }
    
    @Override
    public void remove() {
        super.remove();
        for (final FireComboStream task : this.tasks) {
            task.cancel();
        }
        this.revertBlocks();
        if (this.waterGrabber != null) {
            this.waterGrabber.remove();
        }
        this.bPlayer.addCooldown(this);
    }
    
    public void revertBlocks() {
        final Iterator<Map.Entry<Block, TempBlock>> iterator = this.affectedBlocks.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<Block, TempBlock> entry = iterator.next();
            entry.getValue().revertBlock();
            iterator.remove();
        }
    }
    
    @Override
    public String getInstructions() {
        return "WaterBubble (Tap Shift) > IceBlast (Hold Shift) > Wait for ice to Form > Then alternate between Left and Right click with IceBlast";
    }
    
    @Generated
    public Map<Block, TempBlock> getAffectedBlocks() {
        return this.affectedBlocks;
    }
    
    @Generated
    public int getLeftClicks() {
        return this.leftClicks;
    }
    
    @Generated
    public int getRightClicks() {
        return this.rightClicks;
    }
    
    @Generated
    public double getDamage() {
        return this.damage;
    }
    
    @Generated
    public double getSpeed() {
        return this.speed;
    }
    
    @Generated
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getRadius() {
        return this.radius;
    }
    
    @Generated
    public double getShootTime() {
        return this.shootTime;
    }
    
    @Generated
    public double getShots() {
        return this.shots;
    }
    
    @Generated
    public double getMaxShots() {
        return this.maxShots;
    }
    
    @Generated
    public double getAnimationSpeed() {
        return this.animationSpeed;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public AbilityState getState() {
        return this.state;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public Vector getDirection() {
        return this.direction;
    }
    
    @Generated
    public WaterSourceGrabber getWaterGrabber() {
        return this.waterGrabber;
    }
    
    @Generated
    public List<FireComboStream> getTasks() {
        return this.tasks;
    }
    
    @Generated
    public void setLeftClicks(final int leftClicks) {
        this.leftClicks = leftClicks;
    }
    
    @Generated
    public void setRightClicks(final int rightClicks) {
        this.rightClicks = rightClicks;
    }
    
    @Generated
    public void setDamage(final double damage) {
        this.damage = damage;
    }
    
    @Generated
    public void setSpeed(final double speed) {
        this.speed = speed;
    }
    
    @Generated
    public void setRange(final double range) {
        this.range = range;
    }
    
    @Generated
    public void setRadius(final double radius) {
        this.radius = radius;
    }
    
    @Generated
    public void setShootTime(final double shootTime) {
        this.shootTime = shootTime;
    }
    
    @Generated
    public void setShots(final double shots) {
        this.shots = shots;
    }
    
    @Generated
    public void setMaxShots(final double maxShots) {
        this.maxShots = maxShots;
    }
    
    @Generated
    public void setAnimationSpeed(final double animationSpeed) {
        this.animationSpeed = animationSpeed;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setState(final AbilityState state) {
        this.state = state;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setLocation(final Location location) {
        this.location = location;
    }
    
    @Generated
    public void setDirection(final Vector direction) {
        this.direction = direction;
    }
    
    @Generated
    public void setWaterGrabber(final WaterSourceGrabber waterGrabber) {
        this.waterGrabber = waterGrabber;
    }
    
    @Generated
    public void setTasks(final List<FireComboStream> tasks) {
        this.tasks = tasks;
    }
    
    public enum AbilityState
    {
        ICE_PILLAR_RISING, 
        ICE_BULLET_FORMING;
    }
    
    public static class IceBulletLeftClick extends IceBullet
    {
        public IceBulletLeftClick(final Player player) {
            super(player);
        }
        
        @Override
        public String getName() {
            return "IceBulletLeftClick";
        }
    }
    
    public static class IceBulletRightClick extends IceBullet
    {
        public IceBulletRightClick(final Player player) {
            super(player);
        }
        
        @Override
        public String getName() {
            return "IceBulletRightClick";
        }
    }
}
