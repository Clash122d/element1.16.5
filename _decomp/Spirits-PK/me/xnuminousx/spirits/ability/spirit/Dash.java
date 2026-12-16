// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit;

import org.bukkit.Sound;
import me.xnuminousx.spirits.Methods;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Dash extends SpiritAbility implements AddonAbility
{
    private long dashCooldown;
    private long distance;
    private Location location;
    
    public Dash(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.dashCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Agility.Dash.Cooldown");
        this.distance = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Agility.Dash.Distance");
        this.location = this.player.getLocation();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location)) {
            this.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown("Dash")) {
            this.remove();
            return;
        }
        this.progressDash();
    }
    
    private void progressDash() {
        final Location loc = this.player.getLocation();
        Methods.setPlayerVelocity(this.player, true, (float)this.distance, 0.2);
        loc.getWorld().playSound(loc, Sound.ENTITY_ELDER_GUARDIAN_HURT, 1.5f, 0.5f);
        loc.getWorld().playSound(loc, Sound.ENTITY_PLAYER_ATTACK_SWEEP, 0.3f, 0.5f);
        Methods.playSpiritParticles(this.bPlayer, this.player.getLocation(), 0.5f, 0.5f, 0.5f, 0.0f, 10);
        this.bPlayer.addCooldown("Dash", this.dashCooldown);
        this.remove();
    }
    
    public long getCooldown() {
        return this.dashCooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Agility";
    }
    
    public String getAuthor() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Agility.Enabled");
    }
    
    public boolean isExplosiveAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isIgniteAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
}
