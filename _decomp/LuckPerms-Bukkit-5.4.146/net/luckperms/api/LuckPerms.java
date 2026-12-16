// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api;

import net.luckperms.api.actionlog.filter.ActionFilterFactory;
import net.luckperms.api.node.matcher.NodeMatcherFactory;
import net.luckperms.api.query.QueryOptionsRegistry;
import org.jetbrains.annotations.ApiStatus;
import net.luckperms.api.node.NodeBuilderRegistry;
import net.luckperms.api.messenger.MessengerProvider;
import net.luckperms.api.platform.Health;
import java.util.concurrent.CompletableFuture;
import net.luckperms.api.metastacking.MetaStackFactory;
import net.luckperms.api.context.ContextManager;
import net.luckperms.api.actionlog.ActionLogger;
import net.luckperms.api.messaging.MessagingService;
import java.util.Optional;
import net.luckperms.api.event.EventBus;
import net.luckperms.api.platform.PluginMetadata;
import net.luckperms.api.platform.Platform;
import net.luckperms.api.platform.PlayerAdapter;
import net.luckperms.api.track.TrackManager;
import net.luckperms.api.model.group.GroupManager;
import net.luckperms.api.model.user.UserManager;

public interface LuckPerms
{
    String getServerName();
    
    UserManager getUserManager();
    
    GroupManager getGroupManager();
    
    TrackManager getTrackManager();
    
     <T> PlayerAdapter<T> getPlayerAdapter(final Class<T> p0);
    
    Platform getPlatform();
    
    PluginMetadata getPluginMetadata();
    
    EventBus getEventBus();
    
    Optional<MessagingService> getMessagingService();
    
    ActionLogger getActionLogger();
    
    ContextManager getContextManager();
    
    MetaStackFactory getMetaStackFactory();
    
    CompletableFuture<Void> runUpdateTask();
    
    Health runHealthCheck();
    
    void registerMessengerProvider(final MessengerProvider p0);
    
    @ApiStatus.Internal
    NodeBuilderRegistry getNodeBuilderRegistry();
    
    @ApiStatus.Internal
    QueryOptionsRegistry getQueryOptionsRegistry();
    
    @ApiStatus.Internal
    NodeMatcherFactory getNodeMatcherFactory();
    
    @ApiStatus.Internal
    ActionFilterFactory getActionFilterFactory();
}
