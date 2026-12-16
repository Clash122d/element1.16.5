// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.ability.avatar.elementsphere;

import com.projectkorra.projectkorra.Element;
import java.util.ArrayList;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.util.VectorUtils;
import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import org.bukkit.block.Block;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.GameMode;
import org.bukkit.configuration.ConfigurationSection;
import com.jedk1.jedcore.configuration.JedCoreConfig;
import org.bukkit.ChatColor;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.util.MultiAbilityManager;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import org.bukkit.World;
import java.util.Random;
import com.projectkorra.projectkorra.ability.MultiAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class ElementSphere extends AvatarAbility implements AddonAbility, MultiAbility
{
    private final Random rand;
    private int airUses;
    private int fireUses;
    private int waterUses;
    private int earthUses;
    private long cooldown;
    private long duration;
    private World world;
    private double height;
    private double speed;
    private boolean setup;
    private Location location;
    private double yaw;
    private int point;
    private long time;
    private long lastClickTime;
    
    public ElementSphere(final Player player) {
        super(player);
        this.rand = new Random();
        final ElementSphere oldES = (ElementSphere)getAbility(player, (Class)ElementSphere.class);
        if (oldES != null) {
            if (player.isSneaking()) {
                oldES.prepareCancel();
                return;
            }
            if (!oldES.setup) {
                return;
            }
            if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
                return;
            }
            switch (player.getInventory().getHeldItemSlot()) {
                case 0: {
                    if (player.hasPermission("bending.ability.ElementSphere.Air")) {
                        new ESAir(player);
                        break;
                    }
                    break;
                }
                case 1: {
                    if (player.hasPermission("bending.ability.ElementSphere.Earth")) {
                        new ESEarth(player);
                        break;
                    }
                    break;
                }
                case 2: {
                    if (player.hasPermission("bending.ability.ElementSphere.Fire")) {
                        new ESFire(player);
                        break;
                    }
                    break;
                }
                case 3: {
                    if (player.hasPermission("bending.ability.ElementSphere.Water")) {
                        new ESWater(player);
                        break;
                    }
                    break;
                }
                case 4: {
                    if (player.hasPermission("bending.ability.ElementSphere.Stream")) {
                        new ESStream(player);
                        break;
                    }
                    break;
                }
            }
        }
        else {
            this.setFields();
            this.location = player.getLocation().clone().subtract(0.0, 1.0, 0.0);
            if (!this.bPlayer.canBend((CoreAbility)this)) {
                return;
            }
            this.world = player.getWorld();
            this.time = System.currentTimeMillis() + this.duration;
            MultiAbilityManager.bindMultiAbility(player, "ElementSphere");
            this.bPlayer.addCooldown((Ability)this);
            ProjectKorra.flightHandler.createInstance(player, (Player)null, -1L, this.getName(), true);
            this.start();
            if (ChatColor.stripColor(this.bPlayer.getBoundAbilityName()) == null) {
                this.remove();
            }
        }
    }
    
    public void setFields() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        this.airUses = config.getInt("Abilities.Avatar.ElementSphere.Air.Uses");
        this.fireUses = config.getInt("Abilities.Avatar.ElementSphere.Fire.Uses");
        this.waterUses = config.getInt("Abilities.Avatar.ElementSphere.Water.Uses");
        this.earthUses = config.getInt("Abilities.Avatar.ElementSphere.Earth.Uses");
        this.cooldown = config.getLong("Abilities.Avatar.ElementSphere.Cooldown");
        this.duration = config.getLong("Abilities.Avatar.ElementSphere.Duration");
        this.height = config.getDouble("Abilities.Avatar.ElementSphere.MaxControlledHeight");
        this.speed = config.getDouble("Abilities.Avatar.ElementSphere.FlySpeed");
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.world != this.player.getWorld()) {
            this.remove();
            return;
        }
        if (this.player.getGameMode().equals((Object)GameMode.SPECTATOR)) {
            this.remove();
            return;
        }
        if (!this.bPlayer.isToggled()) {
            this.remove();
            return;
        }
        if (!MultiAbilityManager.hasMultiAbilityBound(this.player, "ElementSphere")) {
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time && this.duration > 0L) {
            this.remove();
            return;
        }
        if (this.airUses == 0 && this.fireUses == 0 && this.waterUses == 0 && this.earthUses == 0) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreBindsCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        this.player.setFallDistance(0.0f);
        if (this.player.isSneaking()) {
            GeneralMethods.setVelocity((Entity)this.player, this.player.getLocation().getDirection().multiply(this.speed));
        }
        final Block block = this.getGround();
        if (block != null) {
            final double dy = this.player.getLocation().getY() - block.getY();
            if (dy > this.height) {
                this.removeFlight();
            }
            else {
                this.allowFlight();
            }
        }
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, 2.5)) {
            if (!GeneralMethods.isRegionProtectedFromBuild(this.player, "ElementSphere", entity.getLocation()) && entity instanceof LivingEntity && entity.getEntityId() != this.player.getEntityId() && !(entity instanceof ArmorStand)) {
                GeneralMethods.setVelocity(entity, entity.getLocation().toVector().subtract(this.player.getLocation().toVector()).multiply(1));
            }
        }
        this.location = this.player.getLocation().clone().subtract(0.0, 1.0, 0.0);
        this.playParticles();
        this.setup = true;
    }
    
    private void allowFlight() {
        if (!this.player.getAllowFlight()) {
            this.player.setAllowFlight(true);
        }
        if (!this.player.isFlying()) {
            this.player.setFlying(true);
        }
    }
    
    private void removeFlight() {
        if (this.player.getAllowFlight()) {
            this.player.setAllowFlight(false);
        }
        if (this.player.isFlying()) {
            this.player.setFlying(false);
        }
    }
    
    private Block getGround() {
        final Block standingblock = this.player.getLocation().getBlock();
        for (int i = 0; i <= this.height + 5.0; ++i) {
            final Block block = standingblock.getRelative(BlockFace.DOWN, i);
            if (GeneralMethods.isSolid(block) || block.isLiquid()) {
                return block;
            }
        }
        return null;
    }
    
    private void playParticles() {
        final Location fakeLoc = this.location.clone();
        fakeLoc.setPitch(0.0f);
        final Location location2 = fakeLoc;
        final double yaw = this.yaw + 40.0;
        this.yaw = yaw;
        location2.setYaw((float)yaw);
        final Vector direction = fakeLoc.getDirection();
        if (this.airUses != 0) {
            for (double j = -180.0; j <= 180.0; j += 45.0) {
                final Location tempLoc = fakeLoc.clone();
                final Vector newDir = direction.clone().multiply(2.0 * Math.cos(Math.toRadians(j)));
                tempLoc.add(newDir);
                tempLoc.setY(tempLoc.getY() + 2.0 + 2.0 * Math.sin(Math.toRadians(j)));
                if (this.rand.nextInt(30) == 0) {
                    ParticleEffect.SPELL_MOB.display(tempLoc, 0.0f, 255.0f, 255.0f, 255.0f, 0);
                }
                else {
                    ParticleEffect.SPELL_MOB_AMBIENT.display(tempLoc, 1.0f, 0.0f, 0.0f, 0.0f, 0);
                }
            }
        }
        ++this.point;
        if (this.fireUses != 0) {
            for (int i = -180; i < 180; i += 40) {
                final double angle = i * 3.141592653589793 / 180.0;
                final double x = 2.0 * Math.cos(angle + this.point);
                final double z = 2.0 * Math.sin(angle + this.point);
                final Location loc = this.location.clone();
                loc.add(x, 2.0, z);
                ParticleEffect.FLAME.display(loc, 0.0f, 0.0f, 0.0f, 0.0f, 1);
            }
        }
        ++this.point;
        final Location location = this.location.clone().add(0.0, 2.0, 0.0);
        for (int k = -180; k < 180; k += 30) {
            final double angle2 = k * 3.141592653589793 / 180.0;
            final double xRotation = 2.199114857512855;
            final Vector v = new Vector(Math.cos(angle2 + this.point), Math.sin(angle2 + this.point), 0.0).multiply(2);
            final Vector v2 = v.clone();
            VectorUtils.rotateAroundAxisX(v, xRotation);
            VectorUtils.rotateAroundAxisY(v, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            VectorUtils.rotateAroundAxisX(v2, -xRotation);
            VectorUtils.rotateAroundAxisY(v2, -(location.getYaw() * 3.141592653589793 / 180.0 - 1.575));
            if (this.waterUses != 0) {
                GeneralMethods.displayColoredParticle(location.clone().add(v), "06C1FF");
            }
            if (this.earthUses != 0) {
                GeneralMethods.displayColoredParticle(location.clone().add(v2), "754719");
            }
        }
        if (this.point == 360) {
            this.point = 0;
        }
    }
    
    public void remove() {
        super.remove();
        MultiAbilityManager.unbindMultiAbility(this.player);
        ProjectKorra.flightHandler.removeInstance(this.player, this.getName());
    }
    
    public void prepareCancel() {
        if (System.currentTimeMillis() < this.lastClickTime + 500L) {
            this.remove();
        }
        else {
            this.lastClickTime = System.currentTimeMillis();
        }
    }
    
    public int getAirUses() {
        return this.airUses;
    }
    
    public void setAirUses(final int airuses) {
        this.airUses = airuses;
    }
    
    public int getEarthUses() {
        return this.earthUses;
    }
    
    public void setEarthUses(final int earthuses) {
        this.earthUses = earthuses;
    }
    
    public int getFireUses() {
        return this.fireUses;
    }
    
    public void setFireUses(final int fireuses) {
        this.fireUses = fireuses;
    }
    
    public int getWaterUses() {
        return this.waterUses;
    }
    
    public void setWaterUses(final int wateruses) {
        this.waterUses = wateruses;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.location;
    }
    
    public String getName() {
        return "ElementSphere";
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
        return "* JedCore Addon *\n" + config.getString("Abilities.Avatar.ElementSphere.Description");
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public boolean isEnabled() {
        final ConfigurationSection config = JedCoreConfig.getConfig(this.player);
        return config.getBoolean("Abilities.Avatar.ElementSphere.Enabled");
    }
    
    public ArrayList<MultiAbilityManager.MultiAbilityInfoSub> getMultiAbilities() {
        final ArrayList<MultiAbilityManager.MultiAbilityInfoSub> elementSphere = new ArrayList<MultiAbilityManager.MultiAbilityInfoSub>();
        elementSphere.add(new MultiAbilityManager.MultiAbilityInfoSub("Air", Element.AIR));
        elementSphere.add(new MultiAbilityManager.MultiAbilityInfoSub("Earth", Element.EARTH));
        elementSphere.add(new MultiAbilityManager.MultiAbilityInfoSub("Fire", Element.FIRE));
        elementSphere.add(new MultiAbilityManager.MultiAbilityInfoSub("Water", Element.WATER));
        elementSphere.add(new MultiAbilityManager.MultiAbilityInfoSub("Stream", Element.AVATAR));
        return elementSphere;
    }
}
