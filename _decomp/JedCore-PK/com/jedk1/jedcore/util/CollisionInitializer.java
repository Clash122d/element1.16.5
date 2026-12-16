// 
// Decompiled by Procyon v0.6.0
// 

package com.jedk1.jedcore.util;

import java.util.HashMap;
import com.projectkorra.projectkorra.ability.ComboAbility;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import com.projectkorra.projectkorra.ability.util.Collision;
import com.projectkorra.projectkorra.ProjectKorra;
import com.jedk1.jedcore.JedCore;
import com.projectkorra.projectkorra.Element;
import java.util.Map;
import com.projectkorra.projectkorra.ability.CoreAbility;

public class CollisionInitializer<T extends CoreAbility>
{
    public static Map<String, String> abilityMap;
    private final Class<T> type;
    
    public CollisionInitializer(final Class<T> type) {
        this.type = type;
    }
    
    public boolean initialize() {
        final CoreAbility ability = CoreAbility.getAbility((Class)this.type);
        if (ability == null) {
            return false;
        }
        String abilityName = ability.getName();
        Element element = ability.getElement();
        if (element instanceof final Element.SubElement subElement) {
            element = subElement.getParentElement();
            if (element == null) {
                element = ability.getElement();
            }
        }
        if (CollisionInitializer.abilityMap.containsKey(abilityName)) {
            abilityName = CollisionInitializer.abilityMap.get(abilityName);
        }
        final String collisionPath = this.getCollisionPath(abilityName, element);
        final ConfigurationSection section = JedCore.plugin.getConfig().getConfigurationSection(collisionPath);
        for (String key : section.getKeys(false)) {
            final ConfigurationSection abilityConfig = section.getConfigurationSection(key);
            final boolean enabled = abilityConfig.getBoolean("Enabled");
            if (!enabled) {
                continue;
            }
            final boolean removeFirst = abilityConfig.getBoolean("RemoveFirst");
            final boolean removeSecond = abilityConfig.getBoolean("RemoveSecond");
            final CoreAbility secondAbility = AbilitySelector.getAbility(key);
            if (secondAbility == null) {
                continue;
            }
            JedCore.logDebug("Initializing collision for " + abilityName + " => " + key);
            ProjectKorra.getCollisionManager().addCollision(new Collision(ability, secondAbility, removeFirst, removeSecond));
        }
        return true;
    }
    
    private String getCollisionPath(final String abilityName, final Element element) {
        final CoreAbility ability = CoreAbility.getAbility(abilityName);
        if (ability == null) {
            return "";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append("Abilities.").append(element.getName()).append(".");
        if (ability instanceof ComboAbility) {
            sb.append(element.getName()).append("Combo.");
        }
        sb.append(abilityName).append(".Collisions");
        return sb.toString();
    }
    
    static {
        CollisionInitializer.abilityMap = new HashMap<String, String>();
    }
}
