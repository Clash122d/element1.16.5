// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu.click;

import java.util.List;
import org.bukkit.entity.Player;
import org.by1337.blib.chat.Placeholderable;

public interface IClick
{
    ClickType getClickType();
    
    List<String> run(final Placeholderable placeholderable, final Player clicker);
}
