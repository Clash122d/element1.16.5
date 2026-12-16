// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import com.projectkorra.projectkorra.ability.util.ComboManager;
import java.util.ArrayList;
import org.bukkit.entity.Player;

public interface ComboAbility
{
    Object createNewComboInstance(final Player player);
    
    ArrayList<ComboManager.AbilityInformation> getCombination();
}
