// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit.combo;

import lombok.Generated;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.avatar.AvatarState;
import me.xnuminousx.spirits.Methods;
import java.util.Random;
import java.util.Iterator;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.util.DamageHandler;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.GameMode;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Fuse extends SpiritAbility implements AddonAbility, ComboAbility
{
    private int potDuration;
    private long cooldown;
    private long time;
    private long maxDuration;
    private long dangerDelay;
    private boolean enableNPCMerge;
    private boolean isFusing;
    private boolean canCancel;
    private boolean killAfterDuration;
    private boolean enableAvatarState;
    private LivingEntity target;
    private Location origin;
    private GameMode originGM;
    
    public Fuse(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.time = System.currentTimeMillis();
        this.start();
        this.bPlayer.addCooldown((Ability)this);
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Fuse.Cooldown");
        this.maxDuration = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Fuse.Duration");
        this.killAfterDuration = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Combo.Fuse.Players.KillAfterDuration");
        this.dangerDelay = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Fuse.NonPlayers.HarmfulFuseDelay");
        this.enableNPCMerge = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Combo.Fuse.NonPlayers.Enabled");
        this.potDuration = Main.plugin.getConfig().getInt("Abilities.Spirits.Neutral.Combo.Fuse.NonPlayers.BuffDuration");
        this.origin = this.player.getLocation();
        this.originGM = this.player.getGameMode();
        this.isFusing = false;
        this.canCancel = false;
        this.enableAvatarState = false;
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.origin)) {
            this.remove();
            return;
        }
        this.dash();
        if (System.currentTimeMillis() > this.time + this.maxDuration) {
            ParticleEffect.FIREWORKS_SPARK.display(this.player.getLocation(), 0.5f, 0.5f, 0.5f, 0.5f, 20);
            ParticleEffect.DRAGON_BREATH.display(this.player.getLocation(), 0.5f, 0.5f, 0.5f, 1.0f, 20);
            if (this.target instanceof Player && this.killAfterDuration) {
                DamageHandler.damageEntity((Entity)this.target, 30.0, (Ability)this);
            }
            this.remove();
            return;
        }
        if (System.currentTimeMillis() > this.time + 1000L) {
            this.canCancel = true;
        }
        if (this.player.isSneaking() && this.isFusing && this.canCancel) {
            this.remove();
        }
    }
    
    public void dash() {
        for (final Entity target : GeneralMethods.getEntitiesAroundPoint(this.player.getLocation(), 1.0)) {
            if (!(target instanceof Player) || target.getEntityId() == this.player.getEntityId()) {
                if (!(target instanceof LivingEntity) || !this.enableNPCMerge) {
                    continue;
                }
                if (target.getEntityId() == this.player.getEntityId()) {
                    continue;
                }
            }
            this.target = (LivingEntity)target;
            this.fuse(target);
        }
    }
    
    public void fuse(final Entity target) {
        this.isFusing = true;
        this.player.setGameMode(GameMode.SPECTATOR);
        this.player.setSpectatorTarget(target);
        if (new Random().nextInt(5) == 0) {
            Methods.playSpiritParticles(this.bPlayer, this.player.getLocation().add(0.0, 1.0, 0.0), 0.5f, 0.5f, 0.5f, 0.2f, 5);
        }
        if (target instanceof final Player targetPlayer) {
            this.enableAvatarState = true;
            if (this.enableAvatarState) {
                new AvatarState(targetPlayer);
                this.enableAvatarState = false;
            }
            if (System.currentTimeMillis() > this.time + this.dangerDelay && new Random().nextInt(10) == 0) {
                DamageHandler.damageEntity(target, 1.0, (Ability)this);
                ParticleEffect.MAGIC_CRIT.display(target.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 0.2f, 10);
            }
        }
        else if (target instanceof final LivingEntity le) {
            if (!this.enableNPCMerge) {
                this.remove();
                return;
            }
            if (System.currentTimeMillis() > this.time + this.dangerDelay && new Random().nextInt(10) == 0) {
                DamageHandler.damageEntity(target, 1.0, (Ability)this);
                ParticleEffect.MAGIC_CRIT.display(target.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 0.2f, 10);
            }
            le.addPotionEffect(new PotionEffect(PotionEffectType.SPEED, this.potDuration * 24, 2));
            le.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, this.potDuration * 24, 1));
            le.addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, this.potDuration * 24, 2));
        }
    }
    
    public void defuse() {
        if (this.player.getGameMode() == GameMode.SPECTATOR) {
            this.player.setSpectatorTarget((Entity)null);
            this.player.setGameMode(this.originGM);
        }
        final LivingEntity target = this.target;
        if (target instanceof final Player targetPlayer) {
            final BendingPlayer bTarget = BendingPlayer.getBendingPlayer(targetPlayer);
            if (bTarget != null && bTarget.isAvatarState()) {
                final AvatarState avatarState = (AvatarState)getAbility(targetPlayer, (Class)AvatarState.class);
                if (avatarState != null) {
                    avatarState.remove();
                }
            }
        }
    }
    
    public void remove() {
        this.defuse();
        super.remove();
    }
    
    public Object createNewComboInstance(final Player player) {
        return new Fuse(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Possess", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation("Agility", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation("Agility", ClickType.SHIFT_DOWN));
        return combo;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Fuse";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.NEUTRAL, "Combo") + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Fuse.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Fuse.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return false;
    }
    
    public boolean isHiddenAbility() {
        return true;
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
        return true;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    @Generated
    public int getPotDuration() {
        return this.potDuration;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getMaxDuration() {
        return this.maxDuration;
    }
    
    @Generated
    public long getDangerDelay() {
        return this.dangerDelay;
    }
    
    @Generated
    public boolean isEnableNPCMerge() {
        return this.enableNPCMerge;
    }
    
    @Generated
    public boolean isFusing() {
        return this.isFusing;
    }
    
    @Generated
    public boolean isCanCancel() {
        return this.canCancel;
    }
    
    @Generated
    public boolean isKillAfterDuration() {
        return this.killAfterDuration;
    }
    
    @Generated
    public boolean isEnableAvatarState() {
        return this.enableAvatarState;
    }
    
    @Generated
    public LivingEntity getTarget() {
        return this.target;
    }
    
    @Generated
    public Location getOrigin() {
        return this.origin;
    }
    
    @Generated
    public GameMode getOriginGM() {
        return this.originGM;
    }
    
    @Generated
    public void setPotDuration(final int potDuration) {
        this.potDuration = potDuration;
    }
    
    @Generated
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    @Generated
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Generated
    public void setMaxDuration(final long maxDuration) {
        this.maxDuration = maxDuration;
    }
    
    @Generated
    public void setDangerDelay(final long dangerDelay) {
        this.dangerDelay = dangerDelay;
    }
    
    @Generated
    public void setEnableNPCMerge(final boolean enableNPCMerge) {
        this.enableNPCMerge = enableNPCMerge;
    }
    
    @Generated
    public void setFusing(final boolean isFusing) {
        this.isFusing = isFusing;
    }
    
    @Generated
    public void setCanCancel(final boolean canCancel) {
        this.canCancel = canCancel;
    }
    
    @Generated
    public void setKillAfterDuration(final boolean killAfterDuration) {
        this.killAfterDuration = killAfterDuration;
    }
    
    @Generated
    public void setEnableAvatarState(final boolean enableAvatarState) {
        this.enableAvatarState = enableAvatarState;
    }
    
    @Generated
    public void setTarget(final LivingEntity target) {
        this.target = target;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setOriginGM(final GameMode originGM) {
        this.originGM = originGM;
    }
}
