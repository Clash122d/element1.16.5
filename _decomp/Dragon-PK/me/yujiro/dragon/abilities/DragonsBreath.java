// 
// Decompiled by Procyon v0.6.0
// 

package me.yujiro.dragon.abilities;

import org.bukkit.entity.LivingEntity;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.ParticleEffect;
import me.yujiro.dragon.Methods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.Bukkit;
import me.yujiro.dragon.Dragon;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.boss.BossBar;
import com.projectkorra.projectkorra.ability.FireAbility;

public class DragonsBreath extends FireAbility
{
    private long cooldown;
    private long chargetime;
    private long duration;
    private double damage;
    private double range;
    private int firehelixes;
    private long chargestarttime;
    private long breathstarttime;
    private boolean charged;
    private boolean started;
    private double arbitraryangleincrement;
    private double angledifference;
    private BossBar barduration;
    
    public DragonsBreath(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this) || CoreAbility.hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    public void setFields() {
        this.cooldown = Dragon.plugin.getConfig().getLong("Dragon.DragonsBreath.Cooldown");
        this.chargetime = Dragon.plugin.getConfig().getLong("Dragon.DragonsBreath.ChargeTime");
        this.duration = Dragon.plugin.getConfig().getLong("Dragon.DragonsBreath.Duration");
        this.damage = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBreath.Damage");
        this.range = Dragon.plugin.getConfig().getDouble("Dragon.DragonsBreath.Range");
        this.firehelixes = Dragon.plugin.getConfig().getInt("Dragon.DragonsBreath.FireHelixes");
        this.chargestarttime = System.currentTimeMillis();
        this.charged = false;
        this.started = false;
        if (this.firehelixes != 0) {
            this.angledifference = 360.0 / (this.firehelixes + 1);
        }
        this.arbitraryangleincrement = 0.0;
        this.barduration = Bukkit.getServer().createBossBar("DragonsBreath", BarColor.RED, BarStyle.SEGMENTED_10, new BarFlag[0]);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getName() {
        return "DragonsBreath";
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
        final long timeCharged = System.currentTimeMillis() - this.chargestarttime;
        if (timeCharged < this.chargetime && !this.player.isSneaking()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.getBoundAbilityName().equalsIgnoreCase("DragonsBreath")) {
            this.remove();
            return;
        }
        if (timeCharged > this.chargetime) {
            this.charged = true;
        }
        if (this.started) {
            this.player.setFireTicks(0);
            final long timeElapsed = System.currentTimeMillis() - this.breathstarttime;
            final double progress = 1.0 - timeElapsed / (double)this.duration;
            this.barduration.setProgress(Math.max(progress, 0.0));
            if (timeElapsed > this.duration) {
                this.remove();
                return;
            }
            final Location origin;
            FireAbility.playFirebendingSound(origin = this.player.getEyeLocation());
            final Vector dir = origin.getDirection().normalize();
            this.arbitraryangleincrement += 5.0;
            for (double d = 0.0; d < this.range; d += 0.5) {
                final double angle = this.arbitraryangleincrement + 10.0 * d;
                final Location loc = origin.clone().add(dir.clone().multiply(d));
                if (!loc.getBlock().getType().isTransparent()) {
                    return;
                }
                if (d < 1.0) {
                    final Vector smokeOrthagonal = GeneralMethods.getOrthogonalVector(dir, 90.0, 1.0);
                    for (double smokeangle = 0.0; smokeangle < 360.0; smokeangle += 20.0) {
                        final Location smokeLoc = loc.clone().add(dir.clone().multiply(2)).add(Methods.rotateAroundAxis(smokeOrthagonal.clone().multiply(d + 0.5), dir, Math.toRadians(smokeangle)));
                        ParticleEffect.SMOKE_NORMAL.display(smokeLoc, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                    }
                }
                for (int i = 0; i < this.firehelixes; ++i) {
                    final Vector orthagonal = GeneralMethods.getOrthogonalVector(dir, 90.0, Math.log(d + 2.0) * Math.log(d + 2.0));
                    final Location helixLoc = loc.clone().add(dir.clone().multiply(2)).add(Methods.rotateAroundAxis(orthagonal.clone(), dir, Math.toRadians(angle + this.angledifference * i)));
                    if (!GeneralMethods.isObstructed(loc, helixLoc)) {
                        ParticleEffect.FLAME.display(helixLoc, 0.1f, 0.1f, 0.1f, 0.0f, 1);
                    }
                }
                ParticleEffect.FLAME.display(loc.clone().add(dir.clone().multiply(2)), (float)(d / 3.0), (float)(d / 3.0), (float)(d / 3.0), 0.0f, 1);
                final LivingEntity affected = Methods.getAffected(loc, d, this.player);
                if (affected != null) {
                    DamageHandler.damageEntity((Entity)affected, this.damage, (Ability)this);
                }
            }
        }
    }
    
    public void onClick() {
        if (this.charged && !this.started) {
            this.started = true;
            this.breathstarttime = System.currentTimeMillis();
            this.barduration.addPlayer(this.player);
        }
    }
    
    public void remove() {
        this.barduration.removeAll();
        if (this.started) {
            this.bPlayer.addCooldown((Ability)this);
        }
        super.remove();
    }
    
    public String getDescription() {
        return "By: __Yujiro\nPhoenix King Ozai showed us a breath which rivalled even that of the dragons. Scorch the earth.";
    }
    
    public String getInstructions() {
        return "Hold shift to charge, left click to fire.";
    }
}
