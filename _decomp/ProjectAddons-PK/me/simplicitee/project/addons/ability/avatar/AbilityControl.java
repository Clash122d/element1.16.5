// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.avatar;

import org.bukkit.util.Vector;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.awt.Color;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.AvatarAbility;

public class AbilityControl extends AvatarAbility implements AddonAbility
{
    private final long cooldown;
    private final int duration;
    private long started;
    private boolean charging;
    
    public AbilityControl(final Player player) {
        super(player);
        this.started = System.currentTimeMillis();
        this.charging = true;
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Avatar.AbilityControl.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getInt("Abilities.Avatar.AbilityControl.Duration");
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        if (hasAbility(player, (Class)AbilityControl.class)) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this, false, false, false, false, true)) {
            this.remove();
            return;
        }
        if (this.charging) {
            if (!this.player.isSneaking()) {
                super.remove();
                return;
            }
            if (System.currentTimeMillis() - this.started > 1000L) {
                this.charging = false;
                this.started = System.currentTimeMillis();
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_HURT, 10.0f, 1.0f);
            }
        }
        else {
            if (System.currentTimeMillis() - this.started > this.duration) {
                this.remove();
                return;
            }
            createEffect(this.player.getLocation(), Color.CYAN);
        }
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "AbilityControl";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "ElementCraft";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
    }
    
    public boolean onDamageReceived(final Entity entity) {
        if (this.charging) {
            return false;
        }
        final Location loc = entity.getLocation().clone().add(0.0, 0.5, 0.0);
        for (int i = 0; i < 30; ++i) {
            GeneralMethods.displayColoredParticle(loc.clone(), new Color(13, 208, 215), 2.0f, 2.0f, 2.0f);
        }
        return true;
    }
    
    private static void createEffect(final Location loc, final Color color) {
        for (int k = 0; k < 5; ++k) {
            final Location tmpLoc = loc.clone();
            final Vector dir = tmpLoc.getDirection();
            final Vector rightTmpVec = new Vector(-dir.getZ(), 0.0, dir.getX());
            rightTmpVec.normalize();
            rightTmpVec.multiply(0.4);
            final Vector leftTmpVec = rightTmpVec.clone().multiply(-1);
            final Location tmpLocLeft = tmpLoc.clone();
            tmpLocLeft.add(leftTmpVec);
            final Location tmpLocRight = tmpLoc.clone();
            tmpLocRight.add(rightTmpVec);
            for (double i = 0.0; i < 1.8; i += 0.2) {
                GeneralMethods.displayColoredParticle(tmpLoc.clone(), color, 0.25f, 0.25f, 0.25f);
                if (i >= 1.0 && i <= 1.2) {
                    GeneralMethods.displayColoredParticle(tmpLocLeft.clone(), color, 0.25f, 0.25f, 0.25f);
                    GeneralMethods.displayColoredParticle(tmpLocRight.clone(), color, 0.25f, 0.25f, 0.25f);
                }
                tmpLoc.add(0.0, 0.2, 0.0);
                tmpLocLeft.add(0.0, 0.2, 0.0);
                tmpLocRight.add(0.0, 0.2, 0.0);
            }
        }
    }
}
