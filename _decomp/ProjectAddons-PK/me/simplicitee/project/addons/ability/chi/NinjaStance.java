// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.chi;

import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.PrioritizedEffectApplier;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.Location;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.chiblocking.StanceAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class NinjaStance extends ChiAbility implements AddonAbility, StanceAbility
{
    @Attribute("Duration")
    public long stealthDuration;
    @Attribute("SpeedBoost")
    public int speedAmp;
    @Attribute("JumpBoost")
    public int jumpAmp;
    public boolean stealth;
    public boolean stealthReady;
    public boolean stealthStarted;
    public long stealthStart;
    public long stealthChargeTime;
    public long stealthReadyStart;
    
    public NinjaStance(final Player player) {
        super(player);
        final ChiAbility stance = this.bPlayer.getStance();
        if (stance != null) {
            stance.remove();
            if (stance instanceof NinjaStance) {
                this.bPlayer.setStance((ChiAbility)null);
                return;
            }
        }
        this.stealthDuration = ProjectAddons.instance.getConfig().getLong("Abilities.Chi.NinjaStance.Stealth.Duration");
        this.stealthChargeTime = ProjectAddons.instance.getConfig().getLong("Abilities.Chi.NinjaStance.Stealth.ChargeTime");
        this.speedAmp = ProjectAddons.instance.getConfig().getInt("Abilities.Chi.NinjaStance.SpeedAmplifier") + 1;
        this.jumpAmp = ProjectAddons.instance.getConfig().getInt("Abilities.Chi.NinjaStance.JumpAmplifier") + 1;
        this.start();
        this.bPlayer.setStance((ChiAbility)this);
        GeneralMethods.displayMovePreview(player);
        player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_HURT, 0.2f, 2.0f);
    }
    
    public static double getDamageModifier() {
        return ProjectAddons.instance.getConfig().getDouble("Abilities.Chi.NinjaStance.DamageModifier");
    }
    
    public long getCooldown() {
        return ProjectAddons.instance.getConfig().getLong("Abilities.Chi.NinjaStance.Cooldown");
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public String getName() {
        return "NinjaStance";
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public long getProgressDelay() {
        return 100L;
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBend((CoreAbility)this, true, false, false, true) || !this.bPlayer.hasElement(Element.CHI)) {
            this.remove();
            return;
        }
        if (this.stealth) {
            if (System.currentTimeMillis() >= this.stealthStart + this.stealthChargeTime) {
                this.stealthReady = true;
            }
            if (!this.stealthStarted) {
                if (this.stealthReady && !this.player.isSneaking()) {
                    this.stealthReadyStart = System.currentTimeMillis();
                    this.stealthStarted = true;
                }
                else if (!this.player.isSneaking()) {
                    this.stopStealth();
                }
                else if (this.stealthReady && this.player.isSneaking()) {
                    final Location play = this.player.getEyeLocation().clone().add(this.player.getEyeLocation().getDirection().normalize());
                    GeneralMethods.displayColoredParticle(play, "#00ee00");
                }
                else {
                    final Location play = this.player.getEyeLocation().clone().add(this.player.getEyeLocation().getDirection().normalize());
                    GeneralMethods.displayColoredParticle(play, "#000000");
                }
            }
            else if (System.currentTimeMillis() >= this.stealthReadyStart + this.stealthDuration) {
                this.stopStealth();
            }
            else {
                this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, 100, 2, true, false));
            }
        }
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.SPEED, 20, this.speedAmp, 100);
        PrioritizedEffectApplier.apply(this.player, PotionEffectType.JUMP, 20, this.jumpAmp, 100);
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
        this.bPlayer.setStance((ChiAbility)null);
        GeneralMethods.displayMovePreview(this.player);
        this.player.playSound(this.player.getLocation(), Sound.ENTITY_ENDER_DRAGON_SHOOT, 0.5f, 2.0f);
        this.player.removePotionEffect(PotionEffectType.SPEED);
        this.player.removePotionEffect(PotionEffectType.JUMP);
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getDescription() {
        return "This stance allows chiblockers to become faster and more stealthy (like a ninja)!";
    }
    
    public String getInstructions() {
        return "Left click to begin to this stance > Hold sneak to begin stealth mode";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Chi.NinjaStance.Enabled");
    }
    
    public void beginStealth() {
        if (this.stealth) {
            this.player.sendMessage("\u0412\u044b \u0443\u0436\u0435 \u043d\u0435\u0432\u0438\u0434\u0438\u043c\u044b!");
            return;
        }
        this.stealth = true;
        this.stealthStart = System.currentTimeMillis();
    }
    
    public void stopStealth() {
        this.stealth = false;
        this.stealthReady = false;
        this.stealthStarted = false;
    }
}
