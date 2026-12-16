// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import org.bukkit.Location;
import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;

public interface Ability
{
    void progress();
    
    default boolean canProgress() {
        return true;
    }
    
    void remove();
    
    default void remove0() {
    }
    
    boolean isSneakAbility();
    
    boolean isHarmlessAbility();
    
    boolean isIgniteAbility();
    
    boolean isExplosiveAbility();
    
    boolean isHiddenAbility();
    
    default boolean isIgnoredInRegion() {
        return false;
    }
    
    boolean isEnabled();
    
    long getCooldown();
    
    Player getPlayer();
    
    String getName();
    
    String getInstructions();
    
    String getDescription();
    
    Element getElement();
    
    Location getLocation();
}
