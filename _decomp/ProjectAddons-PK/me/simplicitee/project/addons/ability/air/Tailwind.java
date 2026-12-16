// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.air;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AirAbility;

public class Tailwind extends AirAbility implements ComboAbility, AddonAbility
{
    @Attribute("Cooldown")
    private long cooldown;
    @Attribute("Duration")
    private long duration;
    @Attribute("Speed")
    private int speed;
    
    public Tailwind(final Player player) {
        super(player);
        if (hasAbility(player, (Class)Tailwind.class)) {
            return;
        }
        if (this.bPlayer.isOnCooldown((Ability)this)) {
            return;
        }
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Air.Tailwind.Cooldown");
        this.duration = ProjectAddons.instance.getConfig().getLong("Combos.Air.Tailwind.Duration");
        this.speed = ProjectAddons.instance.getConfig().getInt("Combos.Air.Tailwind.Speed") - 1;
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.player.getLocation().getBlock().isLiquid() && this.player.getEyeLocation().getBlock().isLiquid()) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        final PotionEffect speedEffect = this.player.getPotionEffect(PotionEffectType.SPEED);
        if (speedEffect != null && (speedEffect.getAmplifier() != this.speed || !speedEffect.isAmbient() || speedEffect.hasParticles())) {
            this.player.removePotionEffect(PotionEffectType.SPEED);
        }
        this.player.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, 10, this.speed, true, false));
        playAirbendingParticles(this.player.getEyeLocation(), 1, 0.1f, 0.1f, 0.1f);
        playAirbendingParticles(this.player.getLocation().add(0.0, 0.4, 0.0), 1, 0.06f, 0.3f, 0.06f);
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Tailwind";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public Object createNewComboInstance(final Player player) {
        return new Tailwind(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("AirBlast", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("AirBurst", ClickType.SHIFT_UP));
        return combo;
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Air.Tailwind.Enabled");
    }
    
    public String getDescription() {
        return "Create a tailwind behind you to increase your speed immensely!";
    }
    
    public String getInstructions() {
        return "Hold Sneak AirBlast > Release Sneak AirBurst";
    }
}
