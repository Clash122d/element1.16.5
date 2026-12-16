// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram.line;

import org.jetbrains.annotations.NotNull;

@FunctionalInterface
public interface HologramLinePickupListener
{
    void onPickup(@NotNull final HologramLinePickupEvent p0);
}
