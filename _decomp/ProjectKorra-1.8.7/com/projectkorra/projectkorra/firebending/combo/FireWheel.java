// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.combo;

import java.util.Iterator;
import org.bukkit.block.Block;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.firebending.util.FireDamageTimer;
import com.projectkorra.projectkorra.util.DamageHandler;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.ElementalAbility;
import org.bukkit.block.BlockFace;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import java.util.ArrayList;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class FireWheel extends FireAbility implements ComboAbility
{
    private Location origin;
    private Location location;
    private Vector direction;
    private long cooldown;
    private double range;
    private int height;
    private int radius;
    private double speed;
    private double fireTicks;
    private double damage;
    private ArrayList<LivingEntity> affectedEntities;
    
    public FireWheel(final Player player) {
        super(player);
        if (this.bPlayer.isOnCooldown("FireWheel") && !this.bPlayer.isAvatarState()) {
            this.remove();
            return;
        }
        this.damage = CoreAbility.getConfig().getDouble("Abilities.Fire.FireWheel.Damage");
        this.range = CoreAbility.getConfig().getDouble("Abilities.Fire.FireWheel.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Fire.FireWheel.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Fire.FireWheel.Cooldown");
        this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Fire.FireWheel.FireTicks");
        this.height = CoreAbility.getConfig().getInt("Abilities.Fire.FireWheel.Height");
        this.bPlayer.addCooldown(this);
        this.affectedEntities = new ArrayList<LivingEntity>();
        if (GeneralMethods.getTopBlock(player.getLocation(), 3, 3) == null) {
            this.remove();
            return;
        }
        (this.location = player.getLocation().clone()).setPitch(0.0f);
        (this.direction = this.location.getDirection().clone().normalize()).setY(0);
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireWheel.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireWheel.Range");
            this.speed = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireWheel.Speed");
            this.fireTicks = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Fire.FireWheel.FireTicks");
            this.height = CoreAbility.getConfig().getInt("Abilities.Avatar.AvatarState.Fire.FireWheel.Height");
        }
        this.radius = this.height - 1;
        this.origin = player.getLocation().clone().add(0.0, (double)this.radius, 0.0);
        this.start();
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new FireWheel(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> fireWheel = new ArrayList<ComboManager.AbilityInformation>();
        fireWheel.add(new ComboManager.AbilityInformation("FireShield", ClickType.SHIFT_DOWN));
        fireWheel.add(new ComboManager.AbilityInformation("FireShield", ClickType.RIGHT_CLICK_BLOCK));
        fireWheel.add(new ComboManager.AbilityInformation("FireShield", ClickType.RIGHT_CLICK_BLOCK));
        fireWheel.add(new ComboManager.AbilityInformation("Blaze", ClickType.SHIFT_UP));
        return fireWheel;
    }
    
    @Override
    public void progress() {
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this) || GeneralMethods.isRegionProtectedFromBuild(this, this.location)) {
            this.remove();
            return;
        }
        if (this.location.distanceSquared(this.origin) > this.range * this.range) {
            this.remove();
            return;
        }
        Block topBlock = GeneralMethods.getTopBlock(this.location, this.radius, this.radius + 2);
        if (topBlock.getType().equals((Object)Material.SNOW)) {
            topBlock.breakNaturally();
            topBlock = topBlock.getRelative(BlockFace.DOWN);
        }
        if (topBlock == null || ElementalAbility.isWater(topBlock)) {
            this.remove();
            return;
        }
        if (topBlock.getType() == Material.FIRE) {
            topBlock = topBlock.getRelative(BlockFace.DOWN);
        }
        else if (ElementalAbility.isPlant(topBlock)) {
            topBlock.breakNaturally();
            topBlock = topBlock.getRelative(BlockFace.DOWN);
        }
        else {
            if (topBlock.getType() == Material.AIR) {
                this.remove();
                return;
            }
            if (GeneralMethods.isSolid(topBlock.getRelative(BlockFace.UP)) || ElementalAbility.isWater(topBlock.getRelative(BlockFace.UP))) {
                this.remove();
                return;
            }
        }
        this.location.setY((double)(topBlock.getY() + this.height));
        for (double i = -180.0; i <= 180.0; i += 3.0) {
            final Location tempLoc = this.location.clone();
            final Vector newDir = this.direction.clone().multiply(this.radius * Math.cos(Math.toRadians(i)));
            tempLoc.add(newDir);
            tempLoc.setY(tempLoc.getY() + this.radius * Math.sin(Math.toRadians(i)));
            ParticleEffect.FLAME.display(tempLoc, 0.0f, 0.0f, 0.0f, 0.0f, 1);
        }
        for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.location, this.radius + 0.5)) {
            if (entity instanceof LivingEntity && !entity.equals(this.player) && !this.affectedEntities.contains(entity)) {
                this.affectedEntities.add((LivingEntity)entity);
                DamageHandler.damageEntity(entity, this.damage, this);
                entity.setFireTicks((int)(this.fireTicks * 20.0));
                new FireDamageTimer(entity, this.player);
            }
        }
        this.location = this.location.add(this.direction.clone().multiply(this.speed));
        this.location.getWorld().playSound(this.location, Sound.BLOCK_FIRE_AMBIENT, 1.0f, 1.0f);
    }
    
    @Override
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Override
    public String getName() {
        return "FireWheel";
    }
    
    @Override
    public Location getLocation() {
        return this.location;
    }
    
    @Override
    public boolean isSneakAbility() {
        return true;
    }
    
    @Override
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public ArrayList<LivingEntity> getAffectedEntities() {
        return this.affectedEntities;
    }
    
    @Override
    public String getInstructions() {
        return "FireShield (Hold Shift) > Right Click a block in front of you twice > Switch to Blaze > Release Shift";
    }
}
