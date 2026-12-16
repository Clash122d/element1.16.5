// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.chi;

import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.GeneralMethods;
import com.projectkorra.projectkorra.BendingPlayer;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class ChiblockJab extends ChiAbility implements ComboAbility, AddonAbility
{
    @Attribute("Duration")
    private long duration;
    @Attribute("Cooldown")
    private long cooldown;
    private Player attacked;
    private BendingPlayer bp;
    
    public ChiblockJab(final Player player) {
        super(player);
        final Entity entity = GeneralMethods.getTargetedEntity(player, 4.0);
        if (entity instanceof Player) {
            this.attacked = (Player)entity;
            this.duration = ProjectAddons.instance.getConfig().getLong("Combos.Chi.ChiblockJab.Duration");
            this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Chi.ChiblockJab.Cooldown");
            if (this.attacked != null) {
                this.bp = BendingPlayer.getBendingPlayer(this.attacked);
                if (this.bp != null) {
                    this.bp.blockChi();
                    this.start();
                }
            }
        }
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.attacked.getLocation().add(0.0, 1.0, 0.0);
    }
    
    public String getName() {
        return "ChiblockJab";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        ParticleEffect.CRIT.display(this.attacked.getLocation().add(0.0, 1.0, 0.0), 3.0f, 0.2f, 1.0f, 0.2f, 4);
        if (System.currentTimeMillis() >= this.getStartTime() + this.duration) {
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
        this.bPlayer.addCooldown((Ability)this);
        this.bp.unblockChi();
    }
    
    public Object createNewComboInstance(final Player player) {
        return new ChiblockJab(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.RIGHT_CLICK_ENTITY));
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.LEFT_CLICK_ENTITY));
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.RIGHT_CLICK_ENTITY));
        return combo;
    }
    
    public String getDescription() {
        return "A special jab that will always chiblock the enemy!";
    }
    
    public String getInstructions() {
        return "Jab (Right) > Jab (Left) > Jab (Right)";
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Chi.ChiblockJab.Enabled");
    }
}
