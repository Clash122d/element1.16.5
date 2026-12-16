// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.BendingPlayer;
import me.yujiro.dragon.Methods;
import java.util.ArrayList;
import com.projectkorra.projectkorra.GeneralMethods;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import java.util.List;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.LightningAbility;

public class DragonsBolt extends LightningAbility
{
    private long cooldown;
    private double speed;
    private double damage;
    private double range;
    private double hitbox;
    private Location origin;
    private Location locleft;
    private Location locright;
    private Location loc;
    private Location closestleft;
    private Location closestright;
    private Vector dir;
    private List<Location> leftarcs;
    private List<Location> rightarcs;
    private double distance;
    
    public DragonsBolt(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsBolt.Cooldown");
        this.speed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBolt.Speed");
        this.damage = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBolt.Damage");
        this.range = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBolt.Range");
        this.hitbox = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBolt.Hitbox");
        this.origin = this.player.getEyeLocation();
        this.dir = this.origin.getDirection();
        this.loc = this.origin.clone().add(this.dir);
        this.locleft = GeneralMethods.getLeftSide(this.loc, 0.5);
        this.closestleft = this.locleft.clone();
        this.locright = GeneralMethods.getRightSide(this.loc, 0.5);
        this.closestright = this.locright.clone();
        (this.leftarcs = new ArrayList<Location>()).add(this.closestleft);
        (this.rightarcs = new ArrayList<Location>()).add(this.closestright);
        this.distance = 0.0;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.loc;
    }
    
    public String getName() {
        return "DragonsBolt";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        this.distance = this.loc.distance(this.origin);
        if (this.distance > this.range) {
            this.remove();
            return;
        }
        if (this.loc.getBlock().getType().isSolid()) {
            this.remove();
            return;
        }
        this.loc.add(this.dir.clone().multiply(this.speed));
        LightningAbility.playLightningbendingSound(this.loc);
        final LivingEntity affected = Methods.getAffected(this.loc, this.hitbox, this.player);
        if (affected != null) {
            if (affected instanceof final Player target) {
                final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(target);
                if (bendingPlayer != null && bendingPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsBolt") && target.isSneaking()) {
                    GeneralMethods.displayColoredParticle(target.getLocation().clone(), "01e1ff", 0.0f, 0.0f, 0.0f);
                    new DragonsBolt(target);
                }
            }
            DamageHandler.damageEntity((Entity)affected, this.damage, (Ability)this);
            this.remove();
            return;
        }
        this.locleft.add(this.dir.clone().multiply(this.speed));
        if (this.locleft.distance(this.closestleft) > 1.0) {
            this.closestleft = this.randomMidwayVertex(this.locleft, this.closestleft);
            this.leftarcs.add(this.closestleft);
        }
        for (int i = 0; i < this.leftarcs.size() - 2; ++i) {
            this.playParticlesBetweenPoints(this.leftarcs.get(i), this.leftarcs.get(i + 1));
        }
        this.locright.add(this.dir.clone().multiply(this.speed));
        if (this.locright.distance(this.closestright) > 1.0) {
            this.closestright = this.randomMidwayVertex(this.locright, this.closestright);
            this.rightarcs.add(this.closestright);
        }
        for (int i = 0; i < this.rightarcs.size() - 2; ++i) {
            this.playParticlesBetweenPoints(this.rightarcs.get(i), this.rightarcs.get(i + 1));
        }
        GeneralMethods.displayColoredParticle(this.locleft.clone(), "01e1ff", 0.0f, 0.0f, 0.0f);
        GeneralMethods.displayColoredParticle(this.locright.clone(), "01e1ff", 0.0f, 0.0f, 0.0f);
    }
    
    public Location randomMidwayVertex(final Location start, final Location end) {
        final Vector midpoint = end.clone().subtract(start.clone()).toVector().multiply(0.5);
        final Vector random = new Vector(Math.random() - 0.5, Math.random() - 0.5, Math.random() - 0.5).normalize().multiply(Math.log(this.distance));
        return start.clone().add(midpoint).add(random);
    }
    
    public void playParticlesBetweenPoints(final Location start, final Location end) {
        final Vector difference = end.clone().subtract(start.clone()).toVector();
        final double distance = difference.length();
        final Vector normalised = difference.normalize();
        for (double d = 0.0; d < distance; d += 0.2) {
            final Location temploc = start.clone().add(normalised.clone().multiply(d));
            GeneralMethods.displayColoredParticle(temploc.clone(), "01e1ff", 0.0f, 0.0f, 0.0f);
        }
    }
    
    public void remove() {
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nFire Lord Ozai was shown to be able to generate a powerful lightning strike with great speed during Sozin's Comet.";
    }
    
    public String getInstructions() {
        return "Left click to fire or hold shift to absorb, and if off cooldown - fire back.";
    }
}
