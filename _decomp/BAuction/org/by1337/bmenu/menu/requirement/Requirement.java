// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.requirement;

import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;

public interface Requirement
{
    boolean test(final Placeholderable placeholderable, final Player clicker);
    
    RequirementType getType();
}
