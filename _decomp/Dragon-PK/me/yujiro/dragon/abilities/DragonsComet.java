// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities;

import com.projectkorra.projectkorra.patch.PatchConfig;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.ParticleEffect;
import me.yujiro.dragon.Methods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.patch.MaterialSet;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.FireAbility;

public class DragonsComet extends FireAbility
{
    private long cooldown;
    private long chargetime;
    private double cometradius;
    private double chargeradius;
    private double hitboxradius;
    private double speed;
    private double damage;
    private double range;
    private long starttime;
    private Location origin;
    private Location loc;
    private Vector dir;
    private boolean charged;
    private boolean cometstarted;
    private static final MaterialSet BLACKLIST_BLOCKS;
    
    public DragonsComet(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsComet.Cooldown");
        this.chargetime = Dragon.plugin.getConfig().getLong("Dragon.DragonsComet.ChargeTime");
        this.cometradius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.CometRadius");
        this.chargeradius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.ChargeRadius");
        this.hitboxradius = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.HitboxRadius");
        this.speed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.Speed");
        this.damage = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.Damage");
        this.range = Dragon.plugin.getConfig().getDouble("Dragon.DragonsComet.Range");
        this.starttime = System.currentTimeMillis();
        this.origin = this.player.getLocation();
        this.dir = this.origin.getDirection();
        this.loc = this.origin.clone();
        this.charged = false;
        this.cometstarted = false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "DragonsComet";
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
        if (System.currentTimeMillis() - this.starttime > this.chargetime && !this.charged) {
            this.charged = true;
        }
        if (!this.cometstarted && !this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.charged) {
            this.origin = this.player.getLocation();
            this.dir = this.origin.getDirection();
            this.loc = this.origin.clone();
            for (double theta = 0.0; theta < 360.0; theta += 5.0) {
                final Vector zpositive = new Vector(0.0, 0.0, this.chargeradius);
                final Location temploc = this.loc.clone().add(Methods.rotateAroundY(zpositive.clone(), Math.toRadians(theta))).add(0.0, Math.cos(Math.toRadians(theta * 4.0)), 0.0).add(0.0, 1.0, 0.0);
                ParticleEffect.FLAME.display(temploc, 0.1f, 0.3f, 0.1f, 0.0f, 3);
            }
        }
        else if (!this.cometstarted) {
            this.origin = this.player.getEyeLocation();
            this.dir = this.origin.getDirection();
            Methods.playFireBall(this.loc = this.player.getEyeLocation().clone().add(this.dir.clone().multiply(this.cometradius + 1.0)), this.cometradius, 20.0, 1);
        }
        else {
            FireAbility.playFirebendingSound(this.loc);
            this.loc.add(this.dir.clone().multiply(this.speed));
            Methods.playFireBall(this.loc, this.cometradius, 20.0, 1);
            ParticleEffect.SMOKE_NORMAL.display(this.loc, 0.2f, 0.2f, 0.2f, 0.0f, 5);
            final LivingEntity affected = Methods.getAffected(this.loc, this.hitboxradius, this.player);
            if (affected != null) {
                Methods.playExplosion((Ability)this, this.loc, (float)this.cometradius, 5000L, true, DragonsComet.BLACKLIST_BLOCKS);
                DamageHandler.damageEntity((Entity)affected, this.damage, (Ability)this);
                this.remove();
                return;
            }
            if (this.loc.distance(this.origin) > this.range) {
                this.remove();
                return;
            }
            if (this.loc.getBlock().getType().isSolid()) {
                Methods.playExplosion((Ability)this, this.loc, (float)this.cometradius, 5000L, true, DragonsComet.BLACKLIST_BLOCKS);
                this.remove();
            }
        }
    }
    
    public void onClick() {
        if (this.charged && !this.cometstarted) {
            this.cometstarted = true;
        }
    }
    
    public void remove() {
        if (this.cometstarted) {
            this.bPlayer.addCooldown((Ability)this);
        }
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nThe Dragon of the West, General Iroh obliterated the mighty walls of Ba Sing Se using DragonsComet.";
    }
    
    public String getInstructions() {
        return "Hold shift to charge, left click to fire.";
    }
    
    static {
        BLACKLIST_BLOCKS = PatchConfig.extractMaterialTypes("blacklist.dragonscomet.blocks");
    }
}
