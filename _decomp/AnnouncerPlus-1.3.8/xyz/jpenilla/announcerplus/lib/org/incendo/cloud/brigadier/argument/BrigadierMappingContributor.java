// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.CloudBrigadierManager;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;

public interface BrigadierMappingContributor
{
     <C, S> void contribute(final CommandManager<C> manager, final CloudBrigadierManager<C, S> brigadierManager);
}
