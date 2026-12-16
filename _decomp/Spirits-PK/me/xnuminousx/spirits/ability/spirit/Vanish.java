// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit;

import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import me.xnuminousx.spirits.Methods;
import org.bukkit.Sound;
import org.bukkit.Material;
import com.projectkorra.projectkorra.util.ParticleEffect;
import java.util.Random;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Vanish extends SpiritAbility implements AddonAbility
{
    private long cooldown;
    private long time;
    private long chargeTime;
    private long duration;
    private boolean removeFire;
    private boolean isCharged;
    private Location origin;
    private long range;
    private long radius;
    private boolean applyInvis;
    private int particleFrequency;
    
    public Vanish(final Player player) {
        super(player);
        this.applyInvis = true;
        if (!this.bPlayer.canBend((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.Duration");
        this.chargeTime = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.ChargeTime");
        this.radius = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.Radius");
        this.particleFrequency = Main.plugin.getConfig().getInt("Abilities.Spirits.Neutral.Vanish.ParticleFrequency");
        this.removeFire = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Vanish.RemoveFire");
        final boolean doHalfEffect = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Vanish.DivideRange.Enabled");
        final double healthReq = Main.plugin.getConfig().getDouble("Abilities.Spirits.Neutral.Vanish.DivideRange.HealthRequired");
        final int divideFactor = Main.plugin.getConfig().getInt("Abilities.Spirits.Neutral.Vanish.DivideRange.DivideFactor");
        if (doHalfEffect && this.player.getHealth() < healthReq) {
            this.range = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.Range") / divideFactor;
        }
        else {
            this.range = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Vanish.Range");
        }
        this.origin = this.player.getLocation();
        this.isCharged = false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.player.getLocation())) {
            this.remove();
            return;
        }
        if (!this.isCharged) {
            if (!this.player.isSneaking()) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() > this.time + this.chargeTime) {
                this.isCharged = true;
            }
            else if (new Random().nextInt(this.particleFrequency) == 0) {
                ParticleEffect.DRAGON_BREATH.display(this.player.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 0.09f, 1);
            }
        }
        else {
            if (!this.player.isSneaking()) {
                this.vanishPlayer();
                final Location targetLoc = GeneralMethods.getTargetedLocation(this.player, (double)this.range, new Material[0]);
                this.player.teleport(targetLoc);
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 0.5f, -1.0f);
                ParticleEffect.DRAGON_BREATH.display(this.player.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 0.09f, 20);
                ParticleEffect.PORTAL.display(this.player.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 2.0f, 30);
                Methods.playSpiritParticles(this.bPlayer, this.player.getLocation().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.0f, 10);
                this.remove();
                return;
            }
            this.playEffects();
            if (this.origin.distanceSquared(this.player.getLocation()) > this.radius * this.radius || System.currentTimeMillis() > this.time + this.duration) {
                this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 0.5f, -1.0f);
                this.remove();
            }
        }
    }
    
    public void vanishPlayer() {
        if (this.removeFire) {
            this.player.setFireTicks(-1);
        }
        this.bPlayer.addCooldown((Ability)this);
    }
    
    public void playEffects() {
        if (new Random().nextInt(this.particleFrequency) == 0) {
            Methods.playSpiritParticles(this.bPlayer, this.player.getLocation().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.0f, 2);
        }
        if (this.applyInvis) {
            this.applyInvis = false;
            this.player.addPotionEffect(new PotionEffect(PotionEffectType.INVISIBILITY, (int)this.duration, 2), true);
            this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 0.5f, -1.0f);
        }
    }
    
    public void remove() {
        if (this.player.hasPotionEffect(PotionEffectType.INVISIBILITY)) {
            this.player.removePotionEffect(PotionEffectType.INVISIBILITY);
        }
        super.remove();
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Vanish";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.NEUTRAL, "Mobility") + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Vanish.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Vanish.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Vanish.Enabled");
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
