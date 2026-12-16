// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import org.bukkit.plugin.Plugin;

interface SetupProvider
{
    Setup provide(final Plugin p0, final NamesAndUUIDs p1, final Scheduler p2, final OpenSpectatorsCache p3);
}
