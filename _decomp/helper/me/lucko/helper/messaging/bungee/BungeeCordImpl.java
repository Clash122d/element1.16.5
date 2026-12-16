// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.bungee;

import java.util.Collection;
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import javax.annotation.Nullable;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.UUID;
import java.util.Map;
import me.lucko.helper.promise.Promise;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.collect.Iterables;
import me.lucko.helper.utils.Players;
import java.util.Iterator;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import java.io.ByteArrayInputStream;
import org.bukkit.entity.Player;
import java.util.concurrent.TimeUnit;
import me.lucko.helper.Schedulers;
import me.lucko.helper.terminable.composite.CompositeTerminable;
import org.bukkit.plugin.Plugin;
import java.util.concurrent.ConcurrentHashMap;
import java.util.LinkedList;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import me.lucko.helper.plugin.HelperPlugin;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import org.bukkit.plugin.messaging.PluginMessageListener;

@NonnullByDefault
public final class BungeeCordImpl implements BungeeCord, PluginMessageListener
{
    private static final String CHANNEL = "BungeeCord";
    private final HelperPlugin plugin;
    private final AtomicBoolean setup;
    private final List<MessageCallback> listeners;
    private final ReentrantLock lock;
    private final Set<MessageAgent> queuedMessages;
    
    public BungeeCordImpl(final HelperPlugin plugin) {
        this.setup = new AtomicBoolean(false);
        this.listeners = new LinkedList<MessageCallback>();
        this.lock = new ReentrantLock();
        this.queuedMessages = (Set<MessageAgent>)ConcurrentHashMap.newKeySet();
        this.plugin = plugin;
    }
    
    private void ensureSetup() {
        if (!this.setup.compareAndSet(false, true)) {
            return;
        }
        this.plugin.getServer().getMessenger().registerOutgoingPluginChannel((Plugin)this.plugin, "BungeeCord");
        this.plugin.getServer().getMessenger().registerIncomingPluginChannel((Plugin)this.plugin, "BungeeCord", (PluginMessageListener)this);
        this.plugin.bind(CompositeTerminable.create().with(() -> {
            this.plugin.getServer().getMessenger().unregisterOutgoingPluginChannel((Plugin)this.plugin, "BungeeCord");
            this.plugin.getServer().getMessenger().unregisterIncomingPluginChannel((Plugin)this.plugin, "BungeeCord", (PluginMessageListener)this);
        }).with(Schedulers.builder().sync().afterAndEvery(3L, TimeUnit.SECONDS).run(this::flushQueuedMessages)));
    }
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] data) {
        if (!channel.equals("BungeeCord")) {
            return;
        }
        final ByteArrayInputStream byteIn = new ByteArrayInputStream(data);
        final ByteArrayDataInput in = ByteStreams.newDataInput(byteIn);
        final String subChannel = in.readUTF();
        byteIn.mark(0);
        this.lock.lock();
        try {
            final Iterator<MessageCallback> it = this.listeners.iterator();
            while (it.hasNext()) {
                final MessageCallback e = it.next();
                if (!e.getSubChannel().equals(subChannel)) {
                    continue;
                }
                byteIn.reset();
                final boolean accepted = e.testResponse(player, in);
                if (!accepted) {
                    continue;
                }
                byteIn.reset();
                final boolean shouldRemove = e.acceptResponse(player, in);
                if (!shouldRemove) {
                    continue;
                }
                it.remove();
            }
        }
        finally {
            this.lock.unlock();
        }
    }
    
    private void sendMessage(final MessageAgent agent) {
        Player player = agent.getHandle();
        if (player == null) {
            player = (Player)Iterables.getFirst((Iterable)Players.all(), (Object)null);
            if (player != null) {
                this.sendToChannel(agent, player);
            }
            else {
                this.queuedMessages.add(agent);
                this.ensureSetup();
            }
            return;
        }
        if (!player.isOnline()) {
            throw new IllegalStateException("Player not online");
        }
        this.sendToChannel(agent, player);
    }
    
    private void flushQueuedMessages() {
        if (this.queuedMessages.isEmpty()) {
            return;
        }
        final Player p = (Player)Iterables.getFirst((Iterable)Players.all(), (Object)null);
        if (p != null) {
            this.queuedMessages.removeIf(ma -> {
                this.sendToChannel(ma, p);
                return true;
            });
        }
    }
    
    private void sendToChannel(final MessageAgent agent, final Player player) {
        this.ensureSetup();
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        out.writeUTF(agent.getSubChannel());
        agent.appendPayload(out);
        final byte[] buf = out.toByteArray();
        player.sendPluginMessage((Plugin)this.plugin, "BungeeCord", buf);
        if (agent instanceof MessageCallback) {
            final MessageCallback callback = (MessageCallback)agent;
            this.registerCallback(callback);
        }
    }
    
    private void registerCallback(final MessageCallback callback) {
        this.ensureSetup();
        this.lock.lock();
        try {
            this.listeners.add(callback);
        }
        finally {
            this.lock.unlock();
        }
    }
    
    @Override
    public void connect(final Player player, final String serverName) {
        this.sendMessage(new ConnectAgent(player, serverName));
    }
    
    @Override
    public void connectOther(final String playerName, final String serverName) {
        this.sendMessage(new ConnectOtherAgent(playerName, serverName));
    }
    
    @Override
    public Promise<Map.Entry<String, Integer>> ip(final Player player) {
        final Promise<Map.Entry<String, Integer>> fut = Promise.empty();
        this.sendMessage(new IPAgent(player, (Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<Integer> playerCount(final String serverName) {
        final Promise<Integer> fut = Promise.empty();
        this.sendMessage(new PlayerCountAgent(serverName, (Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<List<String>> playerList(final String serverName) {
        final Promise<List<String>> fut = Promise.empty();
        this.sendMessage(new PlayerListAgent(serverName, (Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<List<String>> getServers() {
        final Promise<List<String>> fut = Promise.empty();
        this.sendMessage(new GetServersAgent((Promise)fut));
        return fut;
    }
    
    @Override
    public void message(final String playerName, final String message) {
        this.sendMessage(new PlayerMessageAgent(playerName, message));
    }
    
    @Override
    public Promise<String> getServer() {
        final Promise<String> fut = Promise.empty();
        this.sendMessage(new GetServerAgent((Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<UUID> uuid(final Player player) {
        final Promise<UUID> fut = Promise.empty();
        this.sendMessage(new UUIDAgent(player, (Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<UUID> uuidOther(final String playerName) {
        final Promise<UUID> fut = Promise.empty();
        this.sendMessage(new UUIDOtherAgent(playerName, (Promise)fut));
        return fut;
    }
    
    @Override
    public Promise<Map.Entry<String, Integer>> serverIp(final String serverName) {
        final Promise<Map.Entry<String, Integer>> fut = Promise.empty();
        this.sendMessage(new ServerIPAgent(serverName, (Promise)fut));
        return fut;
    }
    
    @Override
    public void kickPlayer(final String playerName, final String reason) {
        this.sendMessage(new KickPlayerAgent(playerName, reason));
    }
    
    @Override
    public void forward(final String serverName, final String channelName, final byte[] data) {
        this.sendMessage(new ForwardAgent(serverName, channelName, data));
    }
    
    @Override
    public void forward(final String serverName, final String channelName, final ByteArrayDataOutput data) {
        this.sendMessage(new ForwardAgent(serverName, channelName, data));
    }
    
    @Override
    public void forwardToPlayer(final String playerName, final String channelName, final byte[] data) {
        this.sendMessage(new ForwardToPlayerAgent(playerName, channelName, data));
    }
    
    @Override
    public void forwardToPlayer(final String playerName, final String channelName, final ByteArrayDataOutput data) {
        this.sendMessage(new ForwardToPlayerAgent(playerName, channelName, data));
    }
    
    @Override
    public void registerForwardCallbackRaw(final String channelName, final Predicate<byte[]> callback) {
        final ForwardCustomCallback customCallback = new ForwardCustomCallback(channelName, (Predicate)callback);
        this.registerCallback(customCallback);
    }
    
    @Override
    public void registerForwardCallback(final String channelName, final Predicate<ByteArrayDataInput> callback) {
        final Predicate<ByteArrayDataInput> cb = Objects.requireNonNull(callback, "callback");
        final ForwardCustomCallback customCallback = new ForwardCustomCallback(channelName, bytes -> cb.test(ByteStreams.newDataInput(bytes)));
        this.registerCallback(customCallback);
    }
    
    private interface MessageAgent
    {
        String getSubChannel();
        
        @Nullable
        default Player getHandle() {
            return null;
        }
        
        default void appendPayload(final ByteArrayDataOutput out) {
        }
    }
    
    private interface MessageCallback
    {
        String getSubChannel();
        
        default boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return true;
        }
        
        boolean acceptResponse(final Player p0, final ByteArrayDataInput p1);
    }
    
    private static final class ConnectAgent implements MessageAgent
    {
        private static final String CHANNEL = "Connect";
        private final Player player;
        private final String serverName;
        
        private ConnectAgent(final Player player, final String serverName) {
            this.player = Objects.requireNonNull(player, "player");
            this.serverName = Objects.requireNonNull(serverName, "serverName");
        }
        
        @Override
        public String getSubChannel() {
            return "Connect";
        }
        
        @Override
        public Player getHandle() {
            return this.player;
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.serverName);
        }
    }
    
    private static final class ConnectOtherAgent implements MessageAgent
    {
        private static final String CHANNEL = "ConnectOther";
        private final String playerName;
        private final String serverName;
        
        private ConnectOtherAgent(final String playerName, final String serverName) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.serverName = Objects.requireNonNull(serverName, "serverName");
        }
        
        @Override
        public String getSubChannel() {
            return "ConnectOther";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.playerName);
            out.writeUTF(this.serverName);
        }
    }
    
    private static final class IPAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "IP";
        private final Player player;
        private final Promise<Map.Entry<String, Integer>> callback;
        
        private IPAgent(final Player player, final Promise<Map.Entry<String, Integer>> callback) {
            this.player = Objects.requireNonNull(player, "player");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "IP";
        }
        
        @Override
        public Player getHandle() {
            return this.player;
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return receiver.getUniqueId().equals(this.player.getUniqueId());
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            final String ip = in.readUTF();
            final int port = in.readInt();
            this.callback.supply(Maps.immutableEntry((Object)ip, (Object)port));
            return true;
        }
    }
    
    private static final class PlayerCountAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "PlayerCount";
        private final String serverName;
        private final Promise<Integer> callback;
        
        private PlayerCountAgent(final String serverName, final Promise<Integer> callback) {
            this.serverName = Objects.requireNonNull(serverName, "serverName");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "PlayerCount";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.serverName);
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return in.readUTF().equalsIgnoreCase(this.serverName);
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            in.readUTF();
            final int count = in.readInt();
            this.callback.supply(count);
            return true;
        }
    }
    
    private static final class PlayerListAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "PlayerList";
        private final String serverName;
        private final Promise<List<String>> callback;
        
        private PlayerListAgent(final String serverName, final Promise<List<String>> callback) {
            this.serverName = Objects.requireNonNull(serverName, "serverName");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "PlayerList";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.serverName);
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return in.readUTF().equalsIgnoreCase(this.serverName);
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            in.readUTF();
            final String csv = in.readUTF();
            if (csv.isEmpty()) {
                this.callback.supply((List<String>)ImmutableList.of());
                return true;
            }
            this.callback.supply((List<String>)ImmutableList.copyOf((Collection)Splitter.on(", ").splitToList((CharSequence)csv)));
            return true;
        }
    }
    
    private static final class GetServersAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "GetServers";
        private final Promise<List<String>> callback;
        
        private GetServersAgent(final Promise<List<String>> callback) {
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "GetServers";
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            final String csv = in.readUTF();
            if (csv.isEmpty()) {
                this.callback.supply((List<String>)ImmutableList.of());
                return true;
            }
            this.callback.supply((List<String>)ImmutableList.copyOf((Collection)Splitter.on(", ").splitToList((CharSequence)csv)));
            return true;
        }
    }
    
    private static final class PlayerMessageAgent implements MessageAgent
    {
        private static final String CHANNEL = "Message";
        private final String playerName;
        private final String message;
        
        private PlayerMessageAgent(final String playerName, final String message) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.message = Objects.requireNonNull(message, "message");
        }
        
        @Override
        public String getSubChannel() {
            return "Message";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.playerName);
            out.writeUTF(this.message);
        }
    }
    
    private static final class GetServerAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "GetServer";
        private final Promise<String> callback;
        
        private GetServerAgent(final Promise<String> callback) {
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "GetServer";
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            this.callback.supply(in.readUTF());
            return true;
        }
    }
    
    private static final class UUIDAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "UUID";
        private final Player player;
        private final Promise<UUID> callback;
        
        private UUIDAgent(final Player player, final Promise<UUID> callback) {
            this.player = Objects.requireNonNull(player, "player");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "UUID";
        }
        
        @Override
        public Player getHandle() {
            return this.player;
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return receiver.getUniqueId().equals(this.player.getUniqueId());
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            final String uuid = in.readUTF();
            this.callback.supply(UUID.fromString(uuid));
            return true;
        }
    }
    
    private static final class UUIDOtherAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "UUIDOther";
        private final String playerName;
        private final Promise<UUID> callback;
        
        private UUIDOtherAgent(final String playerName, final Promise<UUID> callback) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "UUIDOther";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.playerName);
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return in.readUTF().equalsIgnoreCase(this.playerName);
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            in.readUTF();
            final String uuid = in.readUTF();
            this.callback.supply(UUID.fromString(uuid));
            return true;
        }
    }
    
    private static final class ServerIPAgent implements MessageAgent, MessageCallback
    {
        private static final String CHANNEL = "ServerIP";
        private final String serverName;
        private final Promise<Map.Entry<String, Integer>> callback;
        
        private ServerIPAgent(final String serverName, final Promise<Map.Entry<String, Integer>> callback) {
            this.serverName = Objects.requireNonNull(serverName, "serverName");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return "ServerIP";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.serverName);
        }
        
        @Override
        public boolean testResponse(final Player receiver, final ByteArrayDataInput in) {
            return in.readUTF().equalsIgnoreCase(this.serverName);
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            in.readUTF();
            final String ip = in.readUTF();
            final int port = in.readInt();
            this.callback.supply(Maps.immutableEntry((Object)ip, (Object)port));
            return true;
        }
    }
    
    private static final class KickPlayerAgent implements MessageAgent
    {
        private static final String CHANNEL = "KickPlayer";
        private final String playerName;
        private final String reason;
        
        private KickPlayerAgent(final String playerName, final String reason) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.reason = Objects.requireNonNull(reason, "reason");
        }
        
        @Override
        public String getSubChannel() {
            return "KickPlayer";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.playerName);
            out.writeUTF(this.reason);
        }
    }
    
    private static final class ForwardAgent implements MessageAgent
    {
        private static final String CHANNEL = "Forward";
        private final String serverName;
        private final String channelName;
        private final byte[] data;
        
        private ForwardAgent(final String serverName, final String channelName, final byte[] data) {
            this.serverName = Objects.requireNonNull(serverName, "serverName");
            this.channelName = Objects.requireNonNull(channelName, "channelName");
            this.data = data;
        }
        
        private ForwardAgent(final String serverName, final String channelName, final ByteArrayDataOutput data) {
            this.serverName = Objects.requireNonNull(serverName, "serverName");
            this.channelName = Objects.requireNonNull(channelName, "channelName");
            this.data = Objects.requireNonNull(data, "data").toByteArray();
        }
        
        @Override
        public String getSubChannel() {
            return "Forward";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.serverName);
            out.writeUTF(this.channelName);
            out.writeShort(this.data.length);
            out.write(this.data);
        }
    }
    
    private static final class ForwardToPlayerAgent implements MessageAgent
    {
        private static final String CHANNEL = "ForwardToPlayer";
        private final String playerName;
        private final String channelName;
        private final byte[] data;
        
        private ForwardToPlayerAgent(final String playerName, final String channelName, final byte[] data) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.channelName = Objects.requireNonNull(channelName, "channelName");
            this.data = data;
        }
        
        private ForwardToPlayerAgent(final String playerName, final String channelName, final ByteArrayDataOutput data) {
            this.playerName = Objects.requireNonNull(playerName, "playerName");
            this.channelName = Objects.requireNonNull(channelName, "channelName");
            this.data = Objects.requireNonNull(data, "data").toByteArray();
        }
        
        @Override
        public String getSubChannel() {
            return "ForwardToPlayer";
        }
        
        @Override
        public void appendPayload(final ByteArrayDataOutput out) {
            out.writeUTF(this.playerName);
            out.writeUTF(this.channelName);
            out.writeShort(this.data.length);
            out.write(this.data);
        }
    }
    
    private static final class ForwardCustomCallback implements MessageCallback
    {
        private final String subChannel;
        private final Predicate<byte[]> callback;
        
        private ForwardCustomCallback(final String subChannel, final Predicate<byte[]> callback) {
            this.subChannel = Objects.requireNonNull(subChannel, "subChannel");
            this.callback = Objects.requireNonNull(callback, "callback");
        }
        
        @Override
        public String getSubChannel() {
            return this.subChannel;
        }
        
        @Override
        public boolean acceptResponse(final Player receiver, final ByteArrayDataInput in) {
            final short len = in.readShort();
            final byte[] data = new byte[len];
            in.readFully(data);
            return this.callback.test(data);
        }
    }
}
