// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.airbending.combo;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.Iterator;
import org.bukkit.block.Block;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.entity.Entity;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Twister extends AirAbility implements ComboAbility
{
    private final ArrayList<Entity> affectedEntities;
    private long cooldown;
    private long time;
    @Attribute("Damage")
    private double damage;
    @Attribute("Speed")
    private double speed;
    @Attribute("Range")
    private double range;
    @Attribute("Height")
    private double twisterHeight;
    @Attribute("Radius")
    private double twisterRadius;
    private double twisterDegreeParticles;
    private double twisterHeightParticles;
    private double twisterRemoveDelay;
    private AbilityState state;
    private Location origin;
    private Location currentLoc;
    private Location destination;
    private Vector direction;
    
    public Twister(final Player player) {
        super(player);
        this.affectedEntities = new ArrayList<Entity>();
        if (!this.bPlayer.canBendIgnoreBindsCooldowns(this)) {
            return;
        }
        if (this.bPlayer.isOnCooldown(this)) {
            return;
        }
        this.range = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.Range");
        this.speed = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.Speed");
        this.cooldown = CoreAbility.getConfig().getLong("Abilities.Air.Twister.Cooldown");
        this.twisterHeight = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.Height");
        this.twisterRadius = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.Radius");
        this.twisterDegreeParticles = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.DegreesPerParticle");
        this.twisterHeightParticles = CoreAbility.getConfig().getDouble("Abilities.Air.Twister.HeightPerParticle");
        this.twisterRemoveDelay = (double)CoreAbility.getConfig().getLong("Abilities.Air.Twister.RemoveDelay");
        if (this.bPlayer.isAvatarState()) {
            this.cooldown = 0L;
            this.damage = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.Twister.Damage");
            this.range = CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Air.Twister.Range");
        }
        this.bPlayer.addCooldown(this);
        this.start();
    }
    
    @Override
    public String getName() {
        return "Twister";
    }
    
    @Override
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline()) {
            this.remove();
            return;
        }
        if (this.currentLoc != null && GeneralMethods.isRegionProtectedFromBuild(this, this.currentLoc)) {
            this.remove();
            return;
        }
        if (this.destination == null) {
            this.state = AbilityState.TWISTER_MOVING;
            (this.direction = this.player.getEyeLocation().getDirection().clone().normalize()).setY(0);
            this.origin = this.player.getLocation().add(this.direction.clone().multiply(2));
            this.destination = this.player.getLocation().add(this.direction.clone().multiply(this.range));
            this.currentLoc = this.origin.clone();
        }
        if (this.origin.distanceSquared(this.currentLoc) < this.origin.distanceSquared(this.destination) && this.state == AbilityState.TWISTER_MOVING) {
            this.currentLoc.add(this.direction.clone().multiply(this.speed));
        }
        else if (this.state == AbilityState.TWISTER_MOVING) {
            this.state = AbilityState.TWISTER_STATIONARY;
            this.time = System.currentTimeMillis();
        }
        else {
            if (System.currentTimeMillis() - this.time >= this.twisterRemoveDelay) {
                this.remove();
                return;
            }
            if (GeneralMethods.isRegionProtectedFromBuild(this, this.currentLoc)) {
                this.remove();
                return;
            }
        }
        final Block topBlock = GeneralMethods.getTopBlock(this.currentLoc, 3, -3);
        if (topBlock == null) {
            this.remove();
            return;
        }
        this.currentLoc.setY(topBlock.getLocation().getY());
        final double height = this.twisterHeight;
        final double radius = this.twisterRadius;
        for (double y = 0.0; y < height; y += this.twisterHeightParticles) {
            final double animRadius = radius / height * y;
            for (double i = -180.0; i <= 180.0; i += this.twisterDegreeParticles) {
                final Vector animDir = GeneralMethods.rotateXZ(new Vector(1, 0, 1), i);
                final Location animLoc = this.currentLoc.clone().add(animDir.multiply(animRadius));
                animLoc.add(0.0, y, 0.0);
                AirAbility.playAirbendingParticles(animLoc, 1, 0.0f, 0.0f, 0.0f);
            }
        }
        AirAbility.playAirbendingSound(this.currentLoc);
        for (int j = 0; j < height; j += 3) {
            for (final Entity entity : GeneralMethods.getEntitiesAroundPoint(this.currentLoc.clone().add(0.0, (double)j, 0.0), radius * 0.75)) {
                if (!this.affectedEntities.contains(entity) && !entity.equals(this.player)) {
                    this.affectedEntities.add(entity);
                }
            }
        }
        for (final Entity entity2 : this.affectedEntities) {
            final Vector forceDir = GeneralMethods.getDirection(entity2.getLocation(), this.currentLoc.clone().add(0.0, height, 0.0));
            if (entity2 instanceof Player && Commands.invincible.contains(entity2.getName())) {
                break;
            }
            entity2.setVelocity(forceDir.clone().normalize().multiply(0.3));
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
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Override
    public Location getLocation() {
        return this.origin;
    }
    
    public void setLocation(final Location location) {
        this.origin = location;
    }
    
    @Override
    public Object createNewComboInstance(final Player player) {
        return new Twister(player);
    }
    
    @Override
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> twister = new ArrayList<ComboManager.AbilityInformation>();
        twister.add(new ComboManager.AbilityInformation("AirShield", ClickType.SHIFT_DOWN));
        twister.add(new ComboManager.AbilityInformation("AirShield", ClickType.SHIFT_UP));
        twister.add(new ComboManager.AbilityInformation("Tornado", ClickType.SHIFT_DOWN));
        twister.add(new ComboManager.AbilityInformation("AirBlast", ClickType.LEFT_CLICK));
        return twister;
    }
    
    @Override
    public String getInstructions() {
        return "AirShield (Tap Shift) > Tornado (Hold Shift) > AirBlast (Left Click)";
    }
    
    public enum AbilityState
    {
        TWISTER_MOVING, 
        TWISTER_STATIONARY;
    }
}
