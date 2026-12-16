// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface LeashHook extends PluginHook
{
    boolean canLeash(final Player p0, final Entity p1);
}
