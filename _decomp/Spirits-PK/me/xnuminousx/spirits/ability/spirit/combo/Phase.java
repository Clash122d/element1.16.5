// 
// Decompiled by Procyon v0.6.0
// 

package me.xnuminousx.spirits.ability.spirit.combo;

import lombok.Generated;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.Sound;
import me.xnuminousx.spirits.Methods;
import com.projectkorra.projectkorra.util.ParticleEffect;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.GeneralMethods;
import me.xnuminousx.spirits.Main;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.GameMode;
import org.bukkit.Location;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.AddonAbility;
import me.xnuminousx.spirits.ability.api.SpiritAbility;

public class Phase extends SpiritAbility implements AddonAbility, ComboAbility
{
    private int range;
    private long cooldown;
    private long time;
    private long duration;
    private long vanishCD;
    private int minHealth;
    private boolean isPhased;
    private boolean playEffects;
    private boolean applyVanishCD;
    private Location origin;
    private GameMode originGM;
    private World playerWorld;
    
    public Phase(final Player player) {
        super(player);
        if (!this.bPlayer.canBendIgnoreBinds((CoreAbility)this)) {
            return;
        }
        this.setFields();
        this.isPhased = false;
        this.playEffects = true;
        this.time = System.currentTimeMillis();
        this.originGM = player.getGameMode();
        this.playerWorld = player.getWorld();
        this.start();
    }
    
    private void setFields() {
        this.cooldown = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Phase.Cooldown");
        this.duration = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Phase.Duration");
        this.range = Main.plugin.getConfig().getInt("Abilities.Spirits.Neutral.Combo.Phase.Range");
        this.minHealth = Main.plugin.getConfig().getInt("Abilities.Spirits.Neutral.Combo.Phase.MinHealth");
        this.applyVanishCD = Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Combo.Phase.Vanish.ApplyCooldown");
        this.vanishCD = Main.plugin.getConfig().getLong("Abilities.Spirits.Neutral.Combo.Phase.Vanish.Cooldown");
        this.origin = this.player.getLocation();
    }
    
    public void progress() {
        if (this.player.isDead() || !this.player.isOnline() || this.player.getWorld() != this.playerWorld || GeneralMethods.isRegionProtectedFromBuild((Ability)this, this.origin)) {
            this.remove();
            return;
        }
        if (this.player.getHealth() <= this.minHealth) {
            this.remove();
            return;
        }
        this.setGameMode();
        if (this.playEffects) {
            this.playEffects = false;
            this.playEffects();
        }
        if (System.currentTimeMillis() > this.time + this.duration || this.origin.distanceSquared(this.player.getLocation()) > this.range * this.range) {
            this.playEffects();
            this.remove();
            return;
        }
        if (this.player.isSneaking() && this.isPhased) {
            this.playEffects();
            this.remove();
        }
    }
    
    public void remove() {
        this.resetGameMode();
        super.remove();
    }
    
    public void setGameMode() {
        this.player.setGameMode(GameMode.SPECTATOR);
        this.isPhased = true;
    }
    
    public void resetGameMode() {
        this.player.setGameMode(this.originGM);
        this.isPhased = false;
        this.bPlayer.addCooldown((Ability)this);
        if (this.applyVanishCD) {
            this.bPlayer.addCooldown("Vanish", this.vanishCD);
        }
    }
    
    public void playEffects() {
        ParticleEffect.PORTAL.display(this.player.getLocation().add(0.0, 1.0, 0.0), 0.0f, 0.0f, 0.0f, 1.5f, 100);
        Methods.playSpiritParticles(this.bPlayer, this.player.getLocation().add(0.0, 1.0, 0.0), 1.0f, 1.0f, 1.0f, 0.0f, 20);
        this.player.getWorld().playSound(this.player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 0.5f, -1.0f);
    }
    
    public Object createNewComboInstance(final Player player) {
        return new Phase(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Vanish", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation("Vanish", ClickType.LEFT_CLICK));
        combo.add(new ComboManager.AbilityInformation("Possess", ClickType.SHIFT_DOWN));
        combo.add(new ComboManager.AbilityInformation("Possess", ClickType.SHIFT_UP));
        combo.add(new ComboManager.AbilityInformation("Vanish", ClickType.LEFT_CLICK));
        return combo;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public String getName() {
        return "Phase";
    }
    
    public String getDescription() {
        return Methods.setSpiritDescription(Methods.SpiritType.NEUTRAL, "Combo") + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Phase.Description");
    }
    
    public String getInstructions() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Main.plugin.getConfig().getString("Language.Abilities.Spirit.Phase.Instructions");
    }
    
    public String getAuthor() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + String.valueOf(Methods.getAuthor());
    }
    
    public String getVersion() {
        return Methods.setSpiritDescriptionColor(Methods.SpiritType.NEUTRAL) + Methods.getVersion();
    }
    
    public boolean isEnabled() {
        return Main.plugin.getConfig().getBoolean("Abilities.Spirits.Neutral.Combo.Phase.Enabled");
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
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public long getTime() {
        return this.time;
    }
    
    @Generated
    public long getDuration() {
        return this.duration;
    }
    
    @Generated
    public long getVanishCD() {
        return this.vanishCD;
    }
    
    @Generated
    public int getMinHealth() {
        return this.minHealth;
    }
    
    @Generated
    public boolean isPhased() {
        return this.isPhased;
    }
    
    @Generated
    public boolean isPlayEffects() {
        return this.playEffects;
    }
    
    @Generated
    public boolean isApplyVanishCD() {
        return this.applyVanishCD;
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
    public World getPlayerWorld() {
        return this.playerWorld;
    }
    
    @Generated
    public void setRange(final int range) {
        this.range = range;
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
    public void setDuration(final long duration) {
        this.duration = duration;
    }
    
    @Generated
    public void setVanishCD(final long vanishCD) {
        this.vanishCD = vanishCD;
    }
    
    @Generated
    public void setMinHealth(final int minHealth) {
        this.minHealth = minHealth;
    }
    
    @Generated
    public void setPhased(final boolean isPhased) {
        this.isPhased = isPhased;
    }
    
    @Generated
    public void setPlayEffects(final boolean playEffects) {
        this.playEffects = playEffects;
    }
    
    @Generated
    public void setApplyVanishCD(final boolean applyVanishCD) {
        this.applyVanishCD = applyVanishCD;
    }
    
    @Generated
    public void setOrigin(final Location origin) {
        this.origin = origin;
    }
    
    @Generated
    public void setOriginGM(final GameMode originGM) {
        this.originGM = originGM;
    }
    
    @Generated
    public void setPlayerWorld(final World playerWorld) {
        this.playerWorld = playerWorld;
    }
}
