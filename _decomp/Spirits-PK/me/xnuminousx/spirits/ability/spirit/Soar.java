// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit;

import org.bukkit.util.Vector;
import me.xnuminousx.spirits.Methods;
import org.bukkit.Sound;
import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Soar extends SpiritAbility implements AddonAbility
{
    private long time;
    private long duration;
    private double speed;
    private Location location;
    private long soarCooldown;
    
    public Soar(final Player player) {
        super(player);
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.time = System.currentTimeMillis();
        this.setFields();
        this.start();
    }
    
    private void setFields() {
        this.soarCooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Agility.Soar.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Agility.Soar.Duration");
        this.speed = Main.plugin.getConfig().getDouble("Abilities.Spirits.Neutral.Agility.Soar.Speed");
        this.location = this.player.getLocation();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.location)) {
            this.remove();
            return;
        }
        if (this.bPlayer.isOnCooldown("Soar")) {
            this.remove();
            return;
        }
        this.progressSoar();
    }
    
    private void progressSoar() {
        if (!this.player.isSneaking()) {
            this.bPlayer.addCooldown("Soar", this.soarCooldown);
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + this.duration) {
            this.bPlayer.addCooldown("Soar", this.soarCooldown);
            this.remove();
            return;
        }
        final Vector vec = this.player.getLocation().getDirection().normalize().multiply(this.speed);
        this.player.setVelocity(vec);
        if (new Random().nextInt(4) == 0) {
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ELDER_GUARDIAN_AMBIENT, 0.3f, 5.0f);
        }
        Methods.playSpiritParticles(this.bPlayer, this.player.getLocation(), 0.5f, 0.5f, 0.5f, 0.0f, 10);
    }
    
    public long getCooldown() {
        return this.soarCooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Agility";
    }
    
    public String getDescription() {
        return String.valueOf(Methods.setSpiritDescription(Methods.SpiritType.NEUTRAL, "Mobility")) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Agility.Description");
    }
    
    public String getInstructions() {
        return String.valueOf(Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL)) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Agility.Instructions");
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
