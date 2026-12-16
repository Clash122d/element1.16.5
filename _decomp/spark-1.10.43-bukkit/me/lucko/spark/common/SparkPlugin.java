// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common;

import me.lucko.spark.api.Spark;
import me.lucko.spark.common.platform.PlatformInfo;
import me.lucko.spark.common.platform.world.WorldInfoProvider;
import me.lucko.spark.common.platform.MetadataProvider;
import me.lucko.spark.common.platform.serverconfig.ServerConfigProvider;
import me.lucko.spark.common.monitor.ping.PlayerPingProvider;
import java.util.Collections;
import me.lucko.spark.common.sampler.source.SourceMetadata;
import java.util.Collection;
import me.lucko.spark.common.sampler.source.ClassSourceLookup;
import me.lucko.spark.common.monitor.tick.TickStatistics;
import me.lucko.spark.common.tick.TickReporter;
import me.lucko.spark.common.tick.TickHook;
import me.lucko.spark.common.sampler.ThreadDumper;
import java.util.logging.Level;
import me.lucko.spark.common.command.sender.CommandSender;
import java.util.stream.Stream;
import java.nio.file.Path;

public interface SparkPlugin
{
    String getVersion();
    
    Path getPluginDirectory();
    
    String getCommandName();
    
    Stream<? extends CommandSender> getCommandSenders();
    
    void executeAsync(final Runnable p0);
    
    default void executeSync(final Runnable task) {
        throw new UnsupportedOperationException();
    }
    
    void log(final Level p0, final String p1);
    
    default ThreadDumper getDefaultThreadDumper() {
        return ThreadDumper.ALL;
    }
    
    default TickHook createTickHook() {
        return null;
    }
    
    default TickReporter createTickReporter() {
        return null;
    }
    
    default TickStatistics createTickStatistics() {
        return null;
    }
    
    default ClassSourceLookup createClassSourceLookup() {
        return ClassSourceLookup.NO_OP;
    }
    
    default Collection<SourceMetadata> getKnownSources() {
        return (Collection<SourceMetadata>)Collections.emptyList();
    }
    
    default PlayerPingProvider createPlayerPingProvider() {
        return null;
    }
    
    default ServerConfigProvider createServerConfigProvider() {
        return null;
    }
    
    default MetadataProvider createExtraMetadataProvider() {
        return null;
    }
    
    default WorldInfoProvider createWorldInfoProvider() {
        return WorldInfoProvider.NO_OP;
    }
    
    PlatformInfo getPlatformInfo();
    
    default void registerApi(final Spark api) {
    }
}
