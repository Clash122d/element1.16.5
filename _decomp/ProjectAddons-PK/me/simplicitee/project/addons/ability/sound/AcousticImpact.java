// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import me.frep.vulcan.api.event.VulcanFlagEvent;
import java.time.Duration;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.Ability;
import org.bukkit.plugin.Plugin;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.Sound;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.CoreAbility;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class AcousticImpact extends SoundAbility implements AddonAbility
{
    private final long duration;
    private final long cooldown;
    private final double knockBack;
    private final LivingEntity victim;
    
    public AcousticImpact(final Player player) {
        this(player, null);
    }
    
    public AcousticImpact(final Player player, final LivingEntity victim) {
        super(player);
        this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.AcousticImpact.Duration");
        this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.AcousticImpact.Cooldown");
        this.knockBack = ProjectAddons.instance.getConfig().getDouble("Abilities.Air.AcousticImpact.KnockBack");
        this.victim = victim;
        if (hasAbility(player, (Class)this.getClass())) {
            return;
        }
        this.start();
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (!this.bPlayer.canBendIgnoreCooldowns((CoreAbility)this)) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (this.victim != null) {
            this.bypassAntiCheat((Entity)this.victim);
            GeneralMethods.setVelocity((Entity)this.victim, this.player.getEyeLocation().getDirection().clone().normalize().multiply(this.knockBack));
            this.victim.getLocation().getWorld().playSound(this.victim.getLocation(), Sound.ENTITY_ENDER_DRAGON_SHOOT, 1.0f, 1.0f);
            new BukkitRunnable() {
                private int maxTime = 30;
                
                public void run() {
                    if (!AcousticImpact.this.victim.isValid()) {
                        this.cancel();
                        return;
                    }
                    ParticleEffect.ENCHANTMENT_TABLE.display(AcousticImpact.this.victim.getLocation().clone().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.0f, 10);
                    --this.maxTime;
                    if (this.maxTime <= 0) {
                        this.cancel();
                    }
                }
            }.runTaskTimer((Plugin)ProjectKorra.plugin, 1L, 1L);
        }
        this.remove();
    }
    
    public void remove() {
        this.bPlayer.addCooldown((Ability)this);
        super.remove();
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
        return "AcousticImpact";
    }
    
    public Location getLocation() {
        return this.player.getLocation();
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "BoomEaro";
    }
    
    public String getVersion() {
        return "1.0";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.AcousticImpact.Enabled");
    }
    
    private void bypassAntiCheat(final Entity entity) {
        if (entity instanceof final Player targetPlayer) {
            ProjectKorra.vulcanBypassManager.applyTempBypass(Duration.ofSeconds(5L), event -> {
                if (!event.getPlayer().equals(targetPlayer)) {
                    return false;
                }
                else {
                    final String check = event.getCheck().getName();
                    return check.equals("jump") || check.equals("flight");
                }
            });
        }
    }
}
