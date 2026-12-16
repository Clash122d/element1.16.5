// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot;

import com.janboerman.invsee.spigot.api.OfflinePlayerProvider;
import com.janboerman.invsee.spigot.internal.InvseePlatform;
import com.janboerman.invsee.spigot.impl_1_18_2_R2.KnownPlayersProvider;
import com.janboerman.invsee.spigot.impl_1_18_2_R2.InvseeImpl;
import com.janboerman.invsee.spigot.internal.OpenSpectatorsCache;
import com.janboerman.invsee.spigot.api.Scheduler;
import com.janboerman.invsee.spigot.internal.NamesAndUUIDs;
import org.bukkit.plugin.Plugin;

class Impl_1_18_2 extends SetupImpl
{
    Impl_1_18_2(final Plugin plugin, final NamesAndUUIDs lookup, final Scheduler scheduler, final OpenSpectatorsCache cache) {
        super(new InvseeImpl(plugin, lookup, scheduler, cache), new KnownPlayersProvider(plugin, scheduler));
    }
}
