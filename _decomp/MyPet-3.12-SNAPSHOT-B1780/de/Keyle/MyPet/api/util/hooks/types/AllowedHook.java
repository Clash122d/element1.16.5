// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import de.Keyle.MyPet.api.player.MyPetPlayer;
import de.Keyle.MyPet.api.util.hooks.PluginHook;

public interface AllowedHook extends PluginHook
{
    boolean isPetAllowed(final MyPetPlayer p0);
}
