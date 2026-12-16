// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import com.janboerman.invsee.glowstone.KnownPlayersProvider;
import com.janboerman.invsee.glowstone.InvseeImpl;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import org.bukkit.plugin.Plugin;

class Impl_Glowstone extends SetupImpl
{
    Impl_Glowstone(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cache) {
        super(new InvseeImpl(plugin, lookup, scheduler, cache), new KnownPlayersProvider(plugin, scheduler));
    }
}
