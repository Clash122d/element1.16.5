// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities.combos;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.ParticleEffect;
import me.yujiro.dragon.Methods;
import org.bukkit.util.Vector;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.FireAbility;

public class DragonsSlam extends FireAbility implements ComboAbility
{
    private long cooldown;
    private double maxradius;
    private double speed;
    private double damage;
    private double hitbox;
    private double angleincrement;
    private boolean hastouchedground;
    private Location origin;
    private double currentradius;
    private double angle;
    
    public DragonsSlam(final Player player) {
        super(player);
        if (CoreAbility.hasAbility(player, (Class)this.getClass()) || this.bPlayer.isOnCooldown((Ability)this) || GeneralMethods.isRegionProtectedFromBuild((Ability)this, player.getLocation())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsSlam.Cooldown");
        this.maxradius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.MaxRadius");
        this.speed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.Speed");
        this.angleincrement = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.AngleIncrement");
        this.damage = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.Damage");
        final double jumpheight = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.JumpHeight");
        this.hitbox = Dragon.plugin.getConfig().getDouble("Dragon.DragonsSlam.Hitbox");
        this.hastouchedground = false;
        this.currentradius = 0.0;
        this.player.setVelocity(new Vector(0.0, jumpheight, 0.0));
        this.angle = 0.0;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.origin;
    }
    
    public String getName() {
        return "DragonsSlam";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (!this.hastouchedground) {
            this.player.setFallDistance(0.0f);
            final Location ploc = this.player.getLocation().clone().subtract(0.0, 0.5, 0.0);
            Methods.playFireBall(GeneralMethods.getRightSide(ploc, 0.2), 0.5, 4.0, 1);
            Methods.playFireBall(GeneralMethods.getLeftSide(ploc, 0.2), 0.5, 4.0, 1);
        }
        if (!this.hastouchedground && this.player.isOnGround()) {
            this.bPlayer.addCooldown((Ability)this);
            this.hastouchedground = true;
            Methods.playExplosion((Ability)this, this.origin = this.player.getLocation().add(0.0, 1.0, 0.0), (float)(this.maxradius / 3.0), 0L, false);
        }
        if (this.hastouchedground) {
            this.currentradius += this.speed;
            this.angle += this.angleincrement;
            if (this.currentradius > this.maxradius) {
                this.remove();
                return;
            }
            final Vector zpositive = new Vector(0.0, 0.0, this.currentradius);
            for (double theta = 0.0; theta < 360.0; theta += 5.0) {
                final Location temploc = this.origin.clone().add(Methods.rotateAroundY(zpositive.clone(), Math.toRadians(theta)));
                temploc.add(0.0, Math.sin(Math.toRadians(this.angle)), 0.0);
                ParticleEffect.FLAME.display(temploc, 0.2f, 0.0f, 0.2f, 0.0f, 1);
                final LivingEntity affected = Methods.getAffected(temploc, this.hitbox, this.player);
                if (affected != null) {
                    DamageHandler.damageEntity((Entity)affected, this.damage, (Ability)this);
                    this.remove();
                    return;
                }
            }
        }
    }
    
    public Object createNewComboInstance(final Player player) {
        return new DragonsSlam(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("DragonsComet", ClickType.RIGHT_CLICK_BLOCK));
        combo.add(new ComboManager.AbilityInformation("DragonsScales", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("DragonsScales", ClickType.SHIFT_UP));
        return combo;
    }
    
    public void remove() {
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nFire Lord Ozai used this in his fight with Avatar Aang.";
    }
    
    public String getInstructions() {
        return "DragonsComet <Right Click a block> >> DragonsScales <Tap Shift>.";
    }
}
