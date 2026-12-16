// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import com.janboerman.invsee.spigot.impl_1_20_6_R4.KnownPlayersProvider;
import com.janboerman.invsee.spigot.impl_1_20_6_R4.InvseeImpl;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import org.bukkit.plugin.Plugin;

class Impl_1_20_6 extends SetupImpl
{
    Impl_1_20_6(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cache) {
        super(new InvseeImpl(plugin, lookup, scheduler, cache), new KnownPlayersProvider(plugin, scheduler));
    }
}
