// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.Location;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface FlyHook extends PluginHook
{
    boolean canFly(final Location p0);
}
