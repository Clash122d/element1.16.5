// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.entity.LivingEntity;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface LeashEntityHook extends PluginHook
{
    boolean prepare(final LivingEntity p0);
}
