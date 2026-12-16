// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface PermissionGroupHook extends PluginHook
{
    boolean isInGroup(final Player p0, final String p1);
    
    boolean isInGroup(final Player p0, final String p1, final String p2);
}
