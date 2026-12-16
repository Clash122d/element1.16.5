// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.hooks.types;

import org.bukkit.entity.Entity;
import de.Keyle.MyPet.api.player.MyPetPlayer;

public interface MountInsideHook
{
    boolean playerCanMount(final MyPetPlayer p0, final Entity p1);
}
