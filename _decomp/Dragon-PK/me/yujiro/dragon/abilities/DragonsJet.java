// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities;

import org.bukkit.ChatColor;
import me.yujiro.dragon.Methods;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.Bukkit;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.boss.BossBar;
import org.bukkit.util.Vector;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.FireAbility;

public class DragonsJet extends FireAbility
{
    private long cooldown;
    private double manatotal;
    private double manaregen;
    private double manausehover;
    private double manauseleap;
    private double manauseslowfly;
    private double manausefastfly;
    private double leapspeed;
    private double fastflyspeed;
    private double slowflyspeed;
    private Location playerloc;
    private Vector dir;
    private double manaleft;
    private BossBar barduration;
    private JetState dragonsjetstate;
    
    public DragonsJet(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsJet.Cooldown");
        this.manatotal = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaTotal");
        this.manaregen = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaRegenPerSecond");
        this.manausehover = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaUseHoverPerSecond");
        this.manauseleap = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaUseLeap");
        this.manauseslowfly = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaUseSlowFlyPerSecond");
        this.manausefastfly = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.ManaUseFastFlyPerSecond");
        this.leapspeed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.LeapSpeed");
        this.slowflyspeed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.SlowFlySpeed");
        this.fastflyspeed = Dragon.plugin.getConfig().getDouble("Dragon.DragonsJet.FastFlySpeed");
        this.playerloc = this.player.getLocation();
        this.dir = this.playerloc.getDirection().normalize();
        this.manaleft = this.manatotal;
        this.onRightClick();
        (this.barduration = Bukkit.getServer().createBossBar("DragonsJet", BarColor.RED, BarStyle.SOLID, new BarFlag[0])).addPlayer(this.player);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.playerloc;
    }
    
    public String getName() {
        return "DragonsJet";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.bPlayer.isChiBlocked() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        this.playerloc = this.player.getLocation();
        this.dir = this.playerloc.getDirection().normalize();
        if (this.manaleft <= 0.0) {
            this.remove();
            return;
        }
        final double progress = this.manaleft / this.manatotal;
        if (progress < 0.0) {
            this.remove();
            return;
        }
        this.barduration.setProgress(progress);
        if ((this.dragonsjetstate == JetState.FLY && this.player.isSneaking()) || this.player.isGliding()) {}
        if (this.dragonsjetstate == JetState.OFF) {
            if (this.manaleft + this.manaregen / 20.0 < this.manatotal) {
                this.manaleft += this.manaregen / 20.0;
            }
            if (!this.bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsJet")) {
                this.barduration.setVisible(false);
            }
        }
        else {
            if (this.playerloc.getBlock().isLiquid()) {
                this.remove();
                return;
            }
            if (!this.barduration.isVisible()) {
                this.barduration.setVisible(true);
            }
        }
        if (this.dragonsjetstate == JetState.LEAP) {
            this.playParticles(false, true, JetState.LEAP);
            this.dragonsjetstate = JetState.FLY;
        }
        if (this.dragonsjetstate == JetState.HOVER) {
            this.player.setFallDistance(0.0f);
            this.playParticles(true, false, this.dragonsjetstate);
            ParticleEffect.SMOKE_NORMAL.display(this.playerloc.clone().subtract(0.0, 0.2, 0.0), 0.1f, 0.1f, 0.1f, 0.0f, 3);
            GeneralMethods.setVelocity((Entity)this.player, new Vector(0, 0, 0));
            this.manaleft -= this.manausehover / 20.0;
        }
        if (this.dragonsjetstate == JetState.FLY) {
            this.player.setFallDistance(0.0f);
            this.playParticles(true, true, this.dragonsjetstate);
            if (this.player.isSneaking()) {
                this.manaleft -= this.manausefastfly / 20.0;
                GeneralMethods.setVelocity((Entity)this.player, this.dir.clone().multiply(this.fastflyspeed));
            }
            else {
                this.manaleft -= this.manauseslowfly / 20.0;
                GeneralMethods.setVelocity((Entity)this.player, this.dir.clone().multiply(this.slowflyspeed));
            }
        }
    }
    
    private void playParticles(final Boolean feet, final Boolean hands, final JetState position) {
        final Location ploc = this.playerloc.clone();
        if (position.equals(JetState.FLY)) {
            if (feet) {
                if (!this.player.isSneaking()) {
                    Methods.playFireBall(GeneralMethods.getRightSide(ploc.clone().subtract(this.dir), 0.2), 0.5, 4.0, 1);
                    Methods.playFireBall(GeneralMethods.getLeftSide(ploc.clone().subtract(this.dir), 0.2), 0.5, 4.0, 1);
                }
                else {
                    Methods.playFireBall(GeneralMethods.getRightSide(ploc, 0.2), 0.5, 4.0, 1);
                    Methods.playFireBall(GeneralMethods.getLeftSide(ploc, 0.2), 0.5, 4.0, 1);
                }
            }
            if (hands) {
                if (!this.player.isSneaking()) {
                    Methods.playFireBall(GeneralMethods.getRightSide(ploc.clone().add(0.0, 1.2, 0.0), 0.2), 0.5, 4.0, 1);
                    Methods.playFireBall(GeneralMethods.getLeftSide(ploc.clone().add(0.0, 1.2, 0.0), 0.2), 0.5, 4.0, 1);
                }
                if (this.player.isSneaking()) {
                    Methods.playFireBall(GeneralMethods.getRightSide(ploc.clone().add(this.dir.clone().multiply(1.2)), 0.2), 0.5, 4.0, 1);
                    Methods.playFireBall(GeneralMethods.getLeftSide(ploc.clone().add(this.dir.clone().multiply(1.2)), 0.2), 0.5, 4.0, 1);
                }
            }
        }
        else {
            if (feet) {
                Methods.playFireBall(GeneralMethods.getRightSide(ploc, 0.2), 0.5, 4.0, 1);
                Methods.playFireBall(GeneralMethods.getLeftSide(ploc, 0.2), 0.5, 4.0, 1);
            }
            if (hands) {
                Methods.playFireBall(GeneralMethods.getRightSide(ploc.clone().add(0.0, 1.0, 0.0), 0.2), 0.5, 4.0, 1);
                Methods.playFireBall(GeneralMethods.getLeftSide(ploc.clone().add(0.0, 1.0, 0.0), 0.2), 0.5, 4.0, 1);
            }
        }
    }
    
    public void onLeftClick() {
        if (this.player.isSneaking()) {
            if (this.dragonsjetstate == JetState.OFF) {
                this.dragonsjetstate = JetState.HOVER;
                return;
            }
            if (this.dragonsjetstate == JetState.HOVER || this.dragonsjetstate == JetState.FLY) {
                this.dragonsjetstate = JetState.OFF;
            }
        }
        else {
            if (this.dragonsjetstate == JetState.FLY) {
                this.dragonsjetstate = JetState.HOVER;
                return;
            }
            if (this.dragonsjetstate == JetState.HOVER) {
                this.dragonsjetstate = JetState.FLY;
            }
        }
    }
    
    public void onRightClick() {
        Methods.playExplosion((Ability)this, this.playerloc, 2.0f, 0L, false);
        GeneralMethods.setVelocity((Entity)this.player, new Vector(0, 1, 0).multiply(this.leapspeed));
        this.dragonsjetstate = JetState.LEAP;
        this.player.sendActionBar(ChatColor.DARK_RED + "\u041f\u0440\u044b\u0436\u043e\u043a");
        this.manaleft -= this.manauseleap;
    }
    
    public void remove() {
        this.barduration.removeAll();
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nPhoenix King Ozai demonstrated the power of DragonsJet during Sozin's Comet against Avatar Aang.";
    }
    
    public String getInstructions() {
        return """
               DragonsLeap: Shift + right click a block to leap in the opposite direction.
               Hold shift and left click to toggle DragonsJet on and off, whilst off duration will regenerate.
               Alternatively, left click to alternate between DragonsHover and DragonsFly.
               DragonsHover: the most practical variation - useful for aiming midair. 
               DragonsFly: Traverse ground quickly, hold shift to go even faster.""";
    }
    
    public enum JetState
    {
        OFF, 
        LEAP, 
        HOVER, 
        FLY;
    }
}
