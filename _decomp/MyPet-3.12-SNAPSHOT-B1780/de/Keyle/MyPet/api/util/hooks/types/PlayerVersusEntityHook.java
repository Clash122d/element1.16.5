// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface PlayerVersusEntityHook extends PluginHook
{
    boolean canHurt(final Player p0, final Entity p1);
}
