// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.chi;

import java.util.HashSet;
import com.projectkorra.projectkorra.util.ClickType;
import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import com.projectkorra.projectkorra.ability.Ability;
import com.projectkorra.projectkorra.util.ParticleEffect;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import com.projectkorra.projectkorra.attribute.Attribute;
import java.util.Set;
import com.projectkorra.projectkorra.ability.AddonAbility;
import com.projectkorra.projectkorra.ability.ComboAbility;
import com.projectkorra.projectkorra.ability.ChiAbility;

public class WeakeningJab extends ChiAbility implements ComboAbility, AddonAbility
{
    private static final Set<Integer> entities;
    @Attribute("Duration")
    public long duration;
    @Attribute("Cooldown")
    public long cooldown;
    public LivingEntity entity;
    
    public WeakeningJab(final Player player) {
        super(player);
        this.entity = null;
        final Entity e = GeneralMethods.getTargetedEntity(player, 4.0);
        if (e instanceof LivingEntity) {
            this.entity = (LivingEntity)e;
            this.duration = ProjectAddons.instance.getConfig().getLong("Combos.Chi.WeakeningJab.Duration");
            this.cooldown = ProjectAddons.instance.getConfig().getLong("Combos.Chi.WeakeningJab.Cooldown");
            if (this.entity != null && !WeakeningJab.entities.contains(this.entity.getEntityId())) {
                WeakeningJab.entities.add(this.entity.getEntityId());
                this.start();
            }
        }
    }
    
    public static boolean isAffected(final Entity e) {
        return WeakeningJab.entities.contains(e.getEntityId());
    }
    
    public static double getModifier() {
        return ProjectAddons.instance.getConfig().getDouble("Combos.Chi.WeakeningJab.Modifier");
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public Location getLocation() {
        return this.entity.getLocation().clone().add(0.0, 1.0, 0.0);
    }
    
    public String getName() {
        return "WeakeningJab";
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public void progress() {
        ParticleEffect.DAMAGE_INDICATOR.display(this.entity.getLocation(), 4.0E-4f, 0.2f, 1.0f, 0.2f, 3);
        if (System.currentTimeMillis() >= this.getStartTime() + this.duration) {
            this.remove();
        }
    }
    
    public void remove() {
        super.remove();
        WeakeningJab.entities.remove(this.entity.getEntityId());
        this.bPlayer.addCooldown((Ability)this);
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
    
    public Object createNewComboInstance(final Player player) {
        return new WeakeningJab(player);
    }
    
    public ArrayList<ComboManager.AbilityInformation> getCombination() {
        final ArrayList<ComboManager.AbilityInformation> combo = new ArrayList<ComboManager.AbilityInformation>();
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.LEFT_CLICK_ENTITY));
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.LEFT_CLICK_ENTITY));
        combo.add(new ComboManager.AbilityInformation("Jab", ClickType.RIGHT_CLICK_ENTITY));
        return combo;
    }
    
    public String getDescription() {
        return "This special jab damages the enemy's defenses, making them more susceptible to damage!";
    }
    
    public String getInstructions() {
        return "Jab (Left) > Jab (Left) > Jab (Right)";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Combos.Chi.WeakeningJab.Enabled");
    }
    
    static {
        entities = new HashSet<Integer>();
    }
}
