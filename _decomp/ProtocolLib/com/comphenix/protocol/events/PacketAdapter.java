// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.events;

import com.google.common.collect.Sets;
import java.util.Set;
import com.google.common.base.Preconditions;
import com.comphenix.protocol.injector.GamePhase;
import com.google.common.collect.Iterables;
import com.comphenix.protocol.PacketType;
import javax.annotation.Nonnull;
import org.bukkit.plugin.Plugin;

public abstract class PacketAdapter implements PacketListener
{
    protected Plugin plugin;
    protected ConnectionSide connectionSide;
    protected ListeningWhitelist receivingWhitelist;
    protected ListeningWhitelist sendingWhitelist;
    
    public PacketAdapter(@Nonnull final AdapterParameteters params) {
        this(checkValidity(params).plugin, params.connectionSide, params.listenerPriority, params.gamePhase, params.options, params.packets);
    }
    
    public PacketAdapter(final Plugin plugin, final PacketType... types) {
        this(plugin, ListenerPriority.NORMAL, types);
    }
    
    public PacketAdapter(final Plugin plugin, final Iterable<? extends PacketType> types) {
        this(params(plugin, (PacketType[])Iterables.toArray((Iterable)types, (Class)PacketType.class)));
    }
    
    public PacketAdapter(final Plugin plugin, final ListenerPriority listenerPriority, final Iterable<? extends PacketType> types) {
        this(params(plugin, (PacketType[])Iterables.toArray((Iterable)types, (Class)PacketType.class)).listenerPriority(listenerPriority));
    }
    
    public PacketAdapter(final Plugin plugin, final ListenerPriority listenerPriority, final Iterable<? extends PacketType> types, final ListenerOptions... options) {
        this(params(plugin, (PacketType[])Iterables.toArray((Iterable)types, (Class)PacketType.class)).listenerPriority(listenerPriority).options(options));
    }
    
    public PacketAdapter(final Plugin plugin, final ListenerPriority listenerPriority, final PacketType... types) {
        this(params(plugin, types).listenerPriority(listenerPriority));
    }
    
    private PacketAdapter(final Plugin plugin, final ConnectionSide connectionSide, final ListenerPriority listenerPriority, final GamePhase gamePhase, final ListenerOptions[] options, final PacketType... packets) {
        this.receivingWhitelist = ListeningWhitelist.EMPTY_WHITELIST;
        this.sendingWhitelist = ListeningWhitelist.EMPTY_WHITELIST;
        if (plugin == null) {
            throw new IllegalArgumentException("plugin cannot be null");
        }
        if (connectionSide == null) {
            throw new IllegalArgumentException("connectionSide cannot be null");
        }
        if (listenerPriority == null) {
            throw new IllegalArgumentException("listenerPriority cannot be null");
        }
        if (gamePhase == null) {
            throw new IllegalArgumentException("gamePhase cannot be NULL");
        }
        if (packets == null) {
            throw new IllegalArgumentException("packets cannot be null");
        }
        if (options == null) {
            throw new IllegalArgumentException("options cannot be null");
        }
        if (connectionSide.isForServer()) {
            this.sendingWhitelist = ListeningWhitelist.newBuilder().priority(listenerPriority).types(packets).gamePhase(gamePhase).options(options).build();
        }
        if (connectionSide.isForClient()) {
            this.receivingWhitelist = ListeningWhitelist.newBuilder().priority(listenerPriority).types(packets).gamePhase(gamePhase).options(options).build();
        }
        this.plugin = plugin;
        this.connectionSide = connectionSide;
    }
    
    public static String getPluginName(final PacketListener listener) {
        return getPluginName(listener.getPlugin());
    }
    
    public static String getPluginName(final Plugin plugin) {
        if (plugin == null) {
            return "UNKNOWN";
        }
        try {
            return plugin.getName();
        }
        catch (final NoSuchMethodError e) {
            return plugin.toString();
        }
    }
    
    public static AdapterParameteters params() {
        return new AdapterParameteters();
    }
    
    public static AdapterParameteters params(final Plugin plugin, final PacketType... packets) {
        return new AdapterParameteters().plugin(plugin).types(packets);
    }
    
    private static AdapterParameteters checkValidity(final AdapterParameteters params) {
        if (params == null) {
            throw new IllegalArgumentException("params cannot be NULL.");
        }
        if (params.plugin == null) {
            throw new IllegalStateException("Plugin was never set in the parameters.");
        }
        if (params.connectionSide == null) {
            throw new IllegalStateException("Connection side was never set in the parameters.");
        }
        if (params.packets == null) {
            throw new IllegalStateException("Packet IDs was never set in the parameters.");
        }
        return params;
    }
    
    @Override
    public void onPacketReceiving(final PacketEvent event) {
        throw new IllegalStateException("Override onPacketReceiving to get notifcations of received packets!");
    }
    
    @Override
    public void onPacketSending(final PacketEvent event) {
        throw new IllegalStateException("Override onPacketSending to get notifcations of sent packets!");
    }
    
    @Override
    public ListeningWhitelist getReceivingWhitelist() {
        return this.receivingWhitelist;
    }
    
    @Override
    public ListeningWhitelist getSendingWhitelist() {
        return this.sendingWhitelist;
    }
    
    @Override
    public Plugin getPlugin() {
        return this.plugin;
    }
    
    @Override
    public String toString() {
        return String.format("PacketAdapter[plugin=%s, sending=%s, receiving=%s]", getPluginName(this), this.sendingWhitelist, this.receivingWhitelist);
    }
    
    public static class AdapterParameteters
    {
        private Plugin plugin;
        private ConnectionSide connectionSide;
        private PacketType[] packets;
        private GamePhase gamePhase;
        private ListenerOptions[] options;
        private ListenerPriority listenerPriority;
        
        public AdapterParameteters() {
            this.gamePhase = GamePhase.PLAYING;
            this.options = new ListenerOptions[0];
            this.listenerPriority = ListenerPriority.NORMAL;
        }
        
        public AdapterParameteters plugin(@Nonnull final Plugin plugin) {
            this.plugin = (Plugin)Preconditions.checkNotNull((Object)plugin, (Object)"plugin cannot be NULL.");
            return this;
        }
        
        public AdapterParameteters connectionSide(@Nonnull final ConnectionSide connectionSide) {
            this.connectionSide = (ConnectionSide)Preconditions.checkNotNull((Object)connectionSide, (Object)"connectionside cannot be NULL.");
            return this;
        }
        
        public AdapterParameteters clientSide() {
            return this.connectionSide(ConnectionSide.add(this.connectionSide, ConnectionSide.CLIENT_SIDE));
        }
        
        public AdapterParameteters serverSide() {
            return this.connectionSide(ConnectionSide.add(this.connectionSide, ConnectionSide.SERVER_SIDE));
        }
        
        public AdapterParameteters listenerPriority(@Nonnull final ListenerPriority listenerPriority) {
            this.listenerPriority = (ListenerPriority)Preconditions.checkNotNull((Object)listenerPriority, (Object)"listener priority cannot be NULL.");
            return this;
        }
        
        public AdapterParameteters gamePhase(@Nonnull final GamePhase gamePhase) {
            this.gamePhase = (GamePhase)Preconditions.checkNotNull((Object)gamePhase, (Object)"gamePhase cannot be NULL.");
            return this;
        }
        
        public AdapterParameteters loginPhase() {
            return this.gamePhase(GamePhase.LOGIN);
        }
        
        public AdapterParameteters options(@Nonnull final ListenerOptions... options) {
            this.options = (ListenerOptions[])Preconditions.checkNotNull((Object)options, (Object)"options cannot be NULL.");
            return this;
        }
        
        public AdapterParameteters options(@Nonnull final Set<? extends ListenerOptions> options) {
            Preconditions.checkNotNull((Object)options, (Object)"options cannot be NULL.");
            this.options = options.toArray(new ListenerOptions[0]);
            return this;
        }
        
        private AdapterParameteters addOption(final ListenerOptions option) {
            if (this.options == null) {
                return this.options(option);
            }
            final Set<ListenerOptions> current = Sets.newHashSet((Object[])this.options);
            current.add(option);
            return this.options(current);
        }
        
        public AdapterParameteters optionAsync() {
            return this.addOption(ListenerOptions.ASYNC);
        }
        
        public AdapterParameteters optionSync() {
            return this.addOption(ListenerOptions.SYNC);
        }
        
        public AdapterParameteters types(@Nonnull final PacketType... packets) {
            if (this.connectionSide == null) {
                for (final PacketType type : packets) {
                    this.connectionSide = ConnectionSide.add(this.connectionSide, type.getSender().toSide());
                }
            }
            this.packets = (PacketType[])Preconditions.checkNotNull((Object)packets, (Object)"packets cannot be NULL");
            if (packets.length == 0) {
                throw new IllegalArgumentException("Passed an empty packet type array.");
            }
            return this;
        }
        
        public AdapterParameteters types(@Nonnull final Set<PacketType> packets) {
            return this.types((PacketType[])packets.toArray(new PacketType[0]));
        }
    }
}
