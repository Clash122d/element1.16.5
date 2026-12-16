// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.network;

import javax.annotation.Nonnull;
import me.lucko.helper.internal.LoaderUtils;
import java.util.concurrent.TimeUnit;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import me.lucko.helper.cooldown.Cooldown;
import com.google.gson.JsonElement;
import java.util.Set;
import me.lucko.helper.network.event.ServerConnectEvent;
import me.lucko.helper.network.event.ServerDisconnectEvent;
import me.lucko.helper.messaging.ChannelAgent;
import me.lucko.helper.messaging.Channel;
import org.bukkit.entity.Player;
import me.lucko.helper.profiles.Profile;
import java.util.UUID;
import java.util.Collections;
import me.lucko.helper.network.event.ServerStatusEvent;
import java.util.function.Function;
import java.util.Iterator;
import me.lucko.helper.network.metadata.ServerMetadata;
import org.bukkit.Bukkit;
import me.lucko.helper.utils.Players;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import me.lucko.helper.eventbus.PostResult;
import me.lucko.helper.network.metadata.TpsMetadataProvider;
import java.util.Map;
import me.lucko.helper.network.metadata.ServerMetadataProvider;
import java.util.List;
import me.lucko.helper.network.event.NetworkEvent;
import me.lucko.helper.eventbus.EventBus;
import me.lucko.helper.messaging.InstanceData;
import me.lucko.helper.messaging.Messenger;
import me.lucko.helper.terminable.composite.CompositeTerminable;

public class AbstractNetwork implements Network
{
    protected final CompositeTerminable compositeTerminable;
    protected final Messenger messenger;
    protected final InstanceData instanceData;
    private final EventBus<NetworkEvent> eventBus;
    private final List<ServerMetadataProvider> metadataProviders;
    private final Map<String, ServerImpl> servers;
    
    public AbstractNetwork(final Messenger messenger, final InstanceData instanceData) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokespecial   java/lang/Object.<init>:()V
        //     4: aload_0         /* this */
        //     5: invokestatic    me/lucko/helper/terminable/composite/CompositeTerminable.create:()Lme/lucko/helper/terminable/composite/CompositeTerminable;
        //     8: putfield        me/lucko/helper/network/AbstractNetwork.compositeTerminable:Lme/lucko/helper/terminable/composite/CompositeTerminable;
        //    11: aload_0         /* this */
        //    12: new             Lme/lucko/helper/eventbus/SimpleEventBus;
        //    15: dup            
        //    16: ldc             Lme/lucko/helper/network/event/NetworkEvent;.class
        //    18: invokespecial   me/lucko/helper/eventbus/SimpleEventBus.<init>:(Ljava/lang/Class;)V
        //    21: putfield        me/lucko/helper/network/AbstractNetwork.eventBus:Lme/lucko/helper/eventbus/EventBus;
        //    24: aload_0         /* this */
        //    25: new             Ljava/util/concurrent/CopyOnWriteArrayList;
        //    28: dup            
        //    29: invokespecial   java/util/concurrent/CopyOnWriteArrayList.<init>:()V
        //    32: putfield        me/lucko/helper/network/AbstractNetwork.metadataProviders:Ljava/util/List;
        //    35: aload_0         /* this */
        //    36: new             Ljava/util/concurrent/ConcurrentHashMap;
        //    39: dup            
        //    40: invokespecial   java/util/concurrent/ConcurrentHashMap.<init>:()V
        //    43: putfield        me/lucko/helper/network/AbstractNetwork.servers:Ljava/util/Map;
        //    46: aload_0         /* this */
        //    47: aload_1         /* messenger */
        //    48: putfield        me/lucko/helper/network/AbstractNetwork.messenger:Lme/lucko/helper/messaging/Messenger;
        //    51: aload_0         /* this */
        //    52: aload_2         /* instanceData */
        //    53: putfield        me/lucko/helper/network/AbstractNetwork.instanceData:Lme/lucko/helper/messaging/InstanceData;
        //    56: aload_1         /* messenger */
        //    57: ldc             "hnet-events"
        //    59: ldc             Lme/lucko/helper/network/AbstractNetwork$EventMessage;.class
        //    61: invokeinterface me/lucko/helper/messaging/Messenger.getChannel:(Ljava/lang/String;Ljava/lang/Class;)Lme/lucko/helper/messaging/Channel;
        //    66: astore_3        /* eventsChannel */
        //    67: aload_3         /* eventsChannel */
        //    68: aload_0         /* this */
        //    69: aload_2         /* instanceData */
        //    70: invokedynamic   BootstrapMethod #0, onMessage:(Lme/lucko/helper/network/AbstractNetwork;Lme/lucko/helper/messaging/InstanceData;)Lme/lucko/helper/messaging/ChannelListener;
        //    75: invokeinterface me/lucko/helper/messaging/Channel.newAgent:(Lme/lucko/helper/messaging/ChannelListener;)Lme/lucko/helper/messaging/ChannelAgent;
        //    80: aload_0         /* this */
        //    81: getfield        me/lucko/helper/network/AbstractNetwork.compositeTerminable:Lme/lucko/helper/terminable/composite/CompositeTerminable;
        //    84: invokeinterface me/lucko/helper/messaging/ChannelAgent.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //    89: new             Lme/lucko/helper/network/AbstractNetwork$1;
        //    92: dup            
        //    93: aload_0         /* this */
        //    94: aload_2         /* instanceData */
        //    95: aload_3         /* eventsChannel */
        //    96: invokespecial   me/lucko/helper/network/AbstractNetwork$1.<init>:(Lme/lucko/helper/network/AbstractNetwork;Lme/lucko/helper/messaging/InstanceData;Lme/lucko/helper/messaging/Channel;)V
        //    99: astore          disconnectListener
        //   101: aload_0         /* this */
        //   102: getfield        me/lucko/helper/network/AbstractNetwork.eventBus:Lme/lucko/helper/eventbus/EventBus;
        //   105: ldc             Lme/lucko/helper/network/event/ServerDisconnectEvent;.class
        //   107: aload           disconnectListener
        //   109: invokeinterface me/lucko/helper/eventbus/EventBus.register:(Ljava/lang/Class;Lme/lucko/helper/eventbus/EventSubscriber;)V
        //   114: invokestatic    me/lucko/helper/internal/LoaderUtils.getPlugin:()Lme/lucko/helper/plugin/HelperPlugin;
        //   117: aload_0         /* this */
        //   118: aload_2         /* instanceData */
        //   119: invokedynamic   BootstrapMethod #1, close:(Lme/lucko/helper/network/AbstractNetwork;Lme/lucko/helper/messaging/InstanceData;)Ljava/lang/AutoCloseable;
        //   124: invokeinterface me/lucko/helper/plugin/HelperPlugin.bind:(Ljava/lang/AutoCloseable;)Ljava/lang/AutoCloseable;
        //   129: pop            
        //   130: aload_0         /* this */
        //   131: invokevirtual   me/lucko/helper/network/AbstractNetwork.registerMetadataProviders:()V
        //   134: new             Lme/lucko/helper/network/AbstractNetwork$EventMessage;
        //   137: dup            
        //   138: aconst_null    
        //   139: invokespecial   me/lucko/helper/network/AbstractNetwork$EventMessage.<init>:(Lme/lucko/helper/network/AbstractNetwork$1;)V
        //   142: astore          connectionMessage
        //   144: aload           connectionMessage
        //   146: aload_2         /* instanceData */
        //   147: invokeinterface me/lucko/helper/messaging/InstanceData.getId:()Ljava/lang/String;
        //   152: invokestatic    me/lucko/helper/network/AbstractNetwork$EventMessage.access$102:(Lme/lucko/helper/network/AbstractNetwork$EventMessage;Ljava/lang/String;)Ljava/lang/String;
        //   155: pop            
        //   156: aload           connectionMessage
        //   158: ldc             "connect"
        //   160: invokestatic    me/lucko/helper/network/AbstractNetwork$EventMessage.access$202:(Lme/lucko/helper/network/AbstractNetwork$EventMessage;Ljava/lang/String;)Ljava/lang/String;
        //   163: pop            
        //   164: aload           connectionMessage
        //   166: aload_0         /* this */
        //   167: invokespecial   me/lucko/helper/network/AbstractNetwork.produceStatusMessage:()Lme/lucko/helper/network/AbstractNetwork$StatusMessage;
        //   170: invokestatic    me/lucko/helper/network/AbstractNetwork$EventMessage.access$502:(Lme/lucko/helper/network/AbstractNetwork$EventMessage;Lme/lucko/helper/network/AbstractNetwork$StatusMessage;)Lme/lucko/helper/network/AbstractNetwork$StatusMessage;
        //   173: pop            
        //   174: aload_3         /* eventsChannel */
        //   175: aload           connectionMessage
        //   177: invokeinterface me/lucko/helper/messaging/Channel.sendMessage:(Ljava/lang/Object;)Lme/lucko/helper/promise/Promise;
        //   182: pop            
        //   183: aload_1         /* messenger */
        //   184: ldc             "hnet-status"
        //   186: ldc             Lme/lucko/helper/network/AbstractNetwork$StatusMessage;.class
        //   188: invokeinterface me/lucko/helper/messaging/Messenger.getChannel:(Ljava/lang/String;Ljava/lang/Class;)Lme/lucko/helper/messaging/Channel;
        //   193: astore          statusChannel
        //   195: aload           statusChannel
        //   197: aload_0         /* this */
        //   198: invokedynamic   BootstrapMethod #2, onMessage:(Lme/lucko/helper/network/AbstractNetwork;)Lme/lucko/helper/messaging/ChannelListener;
        //   203: invokeinterface me/lucko/helper/messaging/Channel.newAgent:(Lme/lucko/helper/messaging/ChannelListener;)Lme/lucko/helper/messaging/ChannelAgent;
        //   208: aload_0         /* this */
        //   209: getfield        me/lucko/helper/network/AbstractNetwork.compositeTerminable:Lme/lucko/helper/terminable/composite/CompositeTerminable;
        //   212: invokeinterface me/lucko/helper/messaging/ChannelAgent.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   217: invokestatic    me/lucko/helper/Schedulers.builder:()Lme/lucko/helper/scheduler/builder/TaskBuilder;
        //   220: invokeinterface me/lucko/helper/scheduler/builder/TaskBuilder.async:()Lme/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual;
        //   225: ldc2_w          3
        //   228: getstatic       java/util/concurrent/TimeUnit.SECONDS:Ljava/util/concurrent/TimeUnit;
        //   231: invokeinterface me/lucko/helper/scheduler/builder/TaskBuilder$ThreadContextual.afterAndEvery:(JLjava/util/concurrent/TimeUnit;)Lme/lucko/helper/scheduler/builder/ContextualTaskBuilder;
        //   236: aload_0         /* this */
        //   237: aload           statusChannel
        //   239: invokedynamic   BootstrapMethod #3, run:(Lme/lucko/helper/network/AbstractNetwork;Lme/lucko/helper/messaging/Channel;)Ljava/lang/Runnable;
        //   244: invokeinterface me/lucko/helper/scheduler/builder/ContextualTaskBuilder.run:(Ljava/lang/Runnable;)Lme/lucko/helper/scheduler/Task;
        //   249: aload_0         /* this */
        //   250: getfield        me/lucko/helper/network/AbstractNetwork.compositeTerminable:Lme/lucko/helper/terminable/composite/CompositeTerminable;
        //   253: invokeinterface me/lucko/helper/scheduler/Task.bindWith:(Lme/lucko/helper/terminable/TerminableConsumer;)V
        //   258: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected void registerMetadataProviders() {
        this.registerMetadataProvider(TpsMetadataProvider.INSTANCE);
    }
    
    protected void postEvent(final NetworkEvent event) {
        try {
            this.eventBus.post(event).raise();
        }
        catch (final PostResult.CompositeException e) {
            throw new RuntimeException(e);
        }
    }
    
    private StatusMessage produceStatusMessage() {
        final StatusMessage msg = new StatusMessage();
        msg.time = System.currentTimeMillis();
        msg.id = this.instanceData.getId();
        msg.groups = (List<String>)new ArrayList(this.instanceData.getGroups());
        msg.players = (Map<UUID, String>)new HashMap();
        Players.forEach(p -> msg.players.put(p.getUniqueId(), p.getName()));
        msg.maxPlayers = Bukkit.getMaxPlayers();
        msg.whitelisted = Bukkit.hasWhitelist();
        msg.metadata = (Map<String, JsonElement>)new HashMap();
        for (final ServerMetadataProvider metadataProvider : this.metadataProviders) {
            try {
                for (final ServerMetadata metadata : metadataProvider.provide()) {
                    msg.metadata.put(metadata.key(), metadata.data());
                }
            }
            catch (final Exception e) {
                new RuntimeException("Exception calling ServerMetadataProvider " + metadataProvider, e).printStackTrace();
            }
        }
        return msg;
    }
    
    private ServerImpl handleIncomingStatusMessage(final StatusMessage message) {
        final ServerImpl server = this.servers.computeIfAbsent(message.id, ServerImpl::new);
        server.loadData(message);
        this.postEvent(new ServerStatusEvent(server));
        return server;
    }
    
    @Override
    public Map<String, Server> getServers() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Server>)this.servers);
    }
    
    @Override
    public Map<UUID, Profile> getOnlinePlayers() {
        final Map<UUID, Profile> players = new HashMap<UUID, Profile>();
        for (final Server server : this.servers.values()) {
            players.putAll(server.getOnlinePlayers());
        }
        return Collections.unmodifiableMap((Map<? extends UUID, ? extends Profile>)players);
    }
    
    @Override
    public int getOverallPlayerCount() {
        return this.servers.values().stream().mapToInt(s -> s.getOnlinePlayers().size()).sum();
    }
    
    @Override
    public void registerMetadataProvider(final ServerMetadataProvider metadataProvider) {
        this.metadataProviders.add(metadataProvider);
    }
    
    @Override
    public EventBus<NetworkEvent> getEventBus() {
        return this.eventBus;
    }
    
    @Override
    public void close() {
        this.compositeTerminable.closeAndReportException();
    }
    
    private static final class ServerImpl implements Server
    {
        private static final long TIME_SYNC_THRESHOLD;
        private final String id;
        private long lastPing;
        private Set<String> groups;
        private Map<UUID, Profile> players;
        private int maxPlayers;
        private boolean whitelisted;
        private Map<String, JsonElement> metadata;
        private final Cooldown timeSyncWarningCooldown;
        
        ServerImpl(final String id) {
            this.lastPing = 0L;
            this.groups = (Set<String>)ImmutableSet.of();
            this.players = (Map<UUID, Profile>)ImmutableMap.of();
            this.maxPlayers = 0;
            this.whitelisted = false;
            this.timeSyncWarningCooldown = Cooldown.of(5L, TimeUnit.SECONDS);
            this.id = id;
        }
        
        private void checkTimeSync(final long messageTimestamp) {
            final long systemTime = System.currentTimeMillis();
            final long timeDifference = Math.abs(systemTime - messageTimestamp);
            if (timeDifference > ServerImpl.TIME_SYNC_THRESHOLD && this.timeSyncWarningCooldown.test()) {
                LoaderUtils.getPlugin().getLogger().warning("[network] Server '" + this.id + "' appears to have a system time difference of " + timeDifference + " ms. time now = " + systemTime + ", message timestamp = " + messageTimestamp + " - Check NTP is running? Is network stable?");
            }
        }
        
        private void loadData(final StatusMessage msg) {
            this.checkTimeSync(msg.time);
            this.lastPing = msg.time;
            this.groups = (Set<String>)ImmutableSet.copyOf((Collection)msg.groups);
            final ImmutableMap.Builder<UUID, Profile> players = (ImmutableMap.Builder<UUID, Profile>)ImmutableMap.builder();
            for (final Map.Entry<UUID, String> p : msg.players.entrySet()) {
                players.put((Object)p.getKey(), (Object)Profile.create(p.getKey(), p.getValue()));
            }
            this.players = (Map<UUID, Profile>)players.build();
            this.maxPlayers = msg.maxPlayers;
            this.whitelisted = msg.whitelisted;
            this.metadata = (Map<String, JsonElement>)ImmutableMap.copyOf(msg.metadata);
        }
        
        @Nonnull
        @Override
        public String getId() {
            return this.id;
        }
        
        @Nonnull
        @Override
        public Set<String> getGroups() {
            return this.groups;
        }
        
        @Override
        public boolean isOnline() {
            final long diff = System.currentTimeMillis() - this.lastPing;
            return diff < TimeUnit.SECONDS.toMillis(5L);
        }
        
        @Override
        public long getLastPing() {
            return this.lastPing;
        }
        
        @Override
        public Map<UUID, Profile> getOnlinePlayers() {
            if (!this.isOnline()) {
                return (Map<UUID, Profile>)ImmutableMap.of();
            }
            return this.players;
        }
        
        @Override
        public int getMaxPlayers() {
            if (!this.isOnline()) {
                return 0;
            }
            return this.maxPlayers;
        }
        
        @Override
        public boolean isFull() {
            return this.players.size() >= this.maxPlayers;
        }
        
        @Override
        public boolean isWhitelisted() {
            return this.whitelisted;
        }
        
        @Override
        public Map<String, JsonElement> getRawMetadata() {
            if (!this.isOnline()) {
                return (Map<String, JsonElement>)ImmutableMap.of();
            }
            return this.metadata;
        }
        
        static {
            TIME_SYNC_THRESHOLD = TimeUnit.SECONDS.toMillis(2L);
        }
    }
    
    private static final class StatusMessage
    {
        private String id;
        private List<String> groups;
        private long time;
        private Map<UUID, String> players;
        private int maxPlayers;
        private boolean whitelisted;
        private Map<String, JsonElement> metadata;
    }
    
    private static final class EventMessage
    {
        private String id;
        private String type;
        private String reason;
        private StatusMessage status;
    }
}
