// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.network;

import org.jetbrains.annotations.Nullable;
import org.slf4j.LoggerFactory;
import java.util.ArrayList;
import org.bukkit.event.HandlerList;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bauction.event.Event;
import org.by1337.bauction.network.impl.PacketCallEvent;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import org.by1337.bauction.network.impl.PacketSendMessage;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.util.Pair;
import org.jetbrains.annotations.Contract;
import org.by1337.bauction.network.impl.PacketPingRequest;
import org.bukkit.Bukkit;
import redis.clients.jedis.BinaryJedisPubSub;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import redis.clients.jedis.JedisPoolConfig;
import org.by1337.bauction.Main;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import org.by1337.bauction.util.config.DbCfg;
import org.by1337.bauction.db.kernel.redis.RedisSubscriber;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import org.by1337.bauction.network.impl.PacketPingResponse;
import org.bukkit.scheduler.BukkitTask;
import java.util.List;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import org.slf4j.Logger;
import org.bukkit.event.Listener;

public class PacketConnection implements org.bukkit.event.Listener
{
    private static final Logger LOGGER;
    private final PacketListener listener;
    private final Plugin plugin;
    private final byte[] redisChannelName;
    private final Map<String, Map<PacketType<? extends Packet>, Listener<? extends Packet>>> packetListeners;
    private final Map<PacketType<? extends Packet>, List<CallBack<? extends Packet>>> callbacks;
    private final BukkitTask pingTask;
    private final List<String> serverList;
    private final String currentServerId;
    private final WaitNotifyCallBack<PacketPingResponse> pingCallBack;
    private final JedisPool jedisPool;
    private final int dbIndex;
    private final Jedis jedisReceiver;
    private final RedisSubscriber subscriber;
    
    public PacketConnection(final PacketListener listener, final DbCfg.RedisConfig redisConfig) {
        this.redisChannelName = "auction".getBytes(StandardCharsets.UTF_8);
        this.packetListeners = new ConcurrentHashMap<String, Map<PacketType<? extends Packet>, Listener<? extends Packet>>>();
        this.callbacks = new ConcurrentHashMap<PacketType<? extends Packet>, List<CallBack<? extends Packet>>>();
        this.serverList = new CopyOnWriteArrayList<String>();
        this.listener = listener;
        this.plugin = Main.getInstance();
        this.currentServerId = Main.getServerId();
        this.dbIndex = redisConfig.dbIndex();
        this.plugin.getServer().getPluginManager().registerEvents((org.bukkit.event.Listener)this, this.plugin);
        this.subscriber = new RedisSubscriber() {
            @Override
            public void onMessage(final byte[] channel, final byte[] message) {
                PacketConnection.this.readAndProcess(message);
            }
        };
        final JedisPoolConfig jedisconfig = new JedisPoolConfig();
        jedisconfig.setMaxTotal(redisConfig.maxTotal());
        jedisconfig.setMaxIdle(redisConfig.maxIdle());
        jedisconfig.setMinIdle(redisConfig.minIdle());
        final String user = redisConfig.user();
        final String password = redisConfig.password();
        final int port = redisConfig.port();
        final String url = redisConfig.host();
        this.jedisPool = new JedisPool((GenericObjectPoolConfig)jedisconfig, url, port, user, password);
        try {
            (this.jedisReceiver = this.jedisPool.getResource()).select(this.dbIndex);
            final Thread jedisThread = new Thread(() -> this.jedisReceiver.subscribe((BinaryJedisPubSub)this.subscriber, new byte[][] { this.redisChannelName }));
            jedisThread.setName("BAuction#JedisSubscriber");
            jedisThread.start();
        }
        catch (final Exception e) {
            throw new RuntimeException(e);
        }
        this.register("message", PacketType.SEND_MESSAGE, this::processSendMessagePacket);
        this.register("pingListener", PacketType.PING_REQUEST, this::pingResponse);
        this.register("callEventListener", PacketType.CALL_EVENT, this::processCallEventPacket);
        this.pingCallBack = new WaitNotifyCallBack<PacketPingResponse>() {
            @Override
            protected void back0(final PacketPingResponse packet) {
                if (packet.getTo().equals(PacketConnection.this.currentServerId)) {
                    PacketConnection.this.serverList.add(packet.getFrom());
                }
            }
        };
        this.pingTask = Bukkit.getScheduler().runTaskTimerAsynchronously(Main.getInstance(), this::pining, 600L, 600L);
    }
    
    public void pining() {
        if (this.hasCallBack(PacketType.PING_RESPONSE, this.pingCallBack)) {
            return;
        }
        this.serverList.clear();
        this.registerCallBack(PacketType.PING_RESPONSE, this.pingCallBack);
        final PacketPingRequest packet = new PacketPingRequest(this.currentServerId);
        this.saveSend(packet);
        try {
            this.pingCallBack.wait_(2000L);
            Thread.sleep(200L);
        }
        catch (final Exception e) {
            Main.getMessage().error((Throwable)e);
        }
        this.unregisterCallBack(PacketType.PING_RESPONSE, this.pingCallBack);
    }
    
    public void saveSend(final Packet packet) {
        try {
            final ByteBuffer buffer = new ByteBuffer();
            buffer.writeUtf(this.currentServerId);
            buffer.writeVarInt(packet.getType().getId());
            packet.write(buffer);
            final byte[] arr = buffer.toByteArray();
            if (arr.length > 32766) {
                return;
            }
            this.send(arr);
        }
        catch (final Throwable t) {}
    }
    
    private void send(final byte[] arr) {
        if (arr.length > 32766) {
            throw new IllegalStateException("packet to large!");
        }
        try (final Jedis jedisSender = this.jedisPool.getResource()) {
            jedisSender.select(this.dbIndex);
            jedisSender.publish(this.redisChannelName, arr);
        }
        catch (final Exception e) {
            PacketConnection.LOGGER.error("Failed to send packet to channel!", (Throwable)e);
        }
    }
    
    @Contract(" -> true")
    public boolean hasConnection() {
        return true;
    }
    
    @NotNull
    public <T extends Packet> Pair<PacketType<T>, T> readBytes(final ByteBuffer buffer) {
        final PacketType<T> type = (PacketType<T>)PacketType.byId(buffer.readVarInt());
        final T packet = (T)type.getSuppler().get();
        packet.read(buffer);
        if (buffer.readableBytes() > 0) {
            throw new IllegalArgumentException(String.format("Packet %s has extra bytes!, %s, %s", type.getId(), packet, buffer.readableBytes()));
        }
        return (Pair<PacketType<T>, T>)new Pair((Object)type, (Object)packet);
    }
    
    private <T extends Packet> void readAndProcess(final byte[] bytes) {
        final ByteBuffer buffer = new ByteBuffer(bytes);
        final String fromServer = buffer.readUtf();
        if (fromServer.equals(this.currentServerId)) {
            return;
        }
        final Pair<PacketType<T>, T> pair = this.readBytes(buffer);
        final PacketType<T> type = (PacketType<T>)pair.getKey();
        T packet = (T)pair.getValue();
        for (final Map<PacketType<? extends Packet>, Listener<? extends Packet>> map : this.packetListeners.values()) {
            for (final Map.Entry<PacketType<? extends Packet>, Listener<? extends Packet>> entry : map.entrySet()) {
                if (packet == null) {
                    return;
                }
                final PacketType<?> type2 = entry.getKey();
                if (!type2.equals(type)) {
                    continue;
                }
                final Listener<T> listener1 = (Listener<T>)entry.getValue();
                packet = listener1.accept(packet);
            }
        }
        if (packet == null) {
            return;
        }
        final List<CallBack<? extends Packet>> list = this.callbacks.get(type);
        if (list != null) {
            for (final Object o : list.toArray()) {
                ((CallBack)o).back(packet);
            }
        }
        this.listener.update(packet);
    }
    
    public PacketSendMessage processSendMessagePacket(final PacketSendMessage packet) {
        final Player player1 = Bukkit.getPlayer(packet.getReceiver());
        if (player1 != null) {
            Main.getMessage().sendMsg((CommandSender)player1, packet.getMessage());
        }
        return null;
    }
    
    public PacketCallEvent processCallEventPacket(final PacketCallEvent packet) {
        final Player forPlayer = Bukkit.getPlayer(packet.forPlayer());
        if (forPlayer != null) {
            Main.getEventManager().onEvent(new Event(forPlayer, packet.eventType(), (Placeholderable)packet.placeholder()));
        }
        return null;
    }
    
    public PacketPingRequest pingResponse(final PacketPingRequest packet) {
        if (packet.getTo().equals("any") || packet.getTo().equals(Main.getServerId())) {
            final PacketPingResponse packet2 = new PacketPingResponse((int)(System.currentTimeMillis() - packet.getTime()), Main.getServerId(), packet.getServer());
            this.saveSend(packet2);
            return null;
        }
        return packet;
    }
    
    public void close() {
        HandlerList.unregisterAll((org.bukkit.event.Listener)this);
        this.subscriber.close();
        this.jedisReceiver.close();
        this.jedisPool.close();
        this.pingTask.cancel();
    }
    
    public <T extends Packet> boolean hasCallBack(final PacketType<T> type, final CallBack<T> callBack) {
        final List<CallBack<? extends Packet>> list = this.callbacks.getOrDefault(type, new ArrayList<CallBack<? extends Packet>>());
        return list.contains(callBack);
    }
    
    public <T extends Packet> void registerCallBack(final PacketType<T> type, final CallBack<T> callBack) {
        final List<CallBack<? extends Packet>> list = this.callbacks.getOrDefault(type, new CopyOnWriteArrayList<CallBack<? extends Packet>>());
        if (list.contains(callBack)) {
            throw new IllegalStateException("callback already exist!");
        }
        list.add(callBack);
        this.callbacks.put(type, list);
    }
    
    public <T extends Packet> void unregisterCallBack(final PacketType<T> type, final CallBack<T> callBack) {
        final List<CallBack<? extends Packet>> list = this.callbacks.getOrDefault(type, new CopyOnWriteArrayList<CallBack<? extends Packet>>());
        if (!list.remove(callBack)) {
            throw new IllegalStateException("callback non-exist!");
        }
        this.callbacks.put(type, list);
    }
    
    public <T extends Packet> void register(final String listenerName, final PacketType<T> packetType, final Listener<T> listener) {
        final Map<PacketType<? extends Packet>, Listener<? extends Packet>> listeners = this.packetListeners.getOrDefault(listenerName, new ConcurrentHashMap<PacketType<? extends Packet>, Listener<? extends Packet>>());
        if (listeners.containsKey(packetType)) {
            throw new IllegalStateException("listener for " + packetType.ordinal() + " already exist!");
        }
        listeners.put(packetType, listener);
        this.packetListeners.put(listenerName, listeners);
    }
    
    public void unregister(final String listenerName, final PacketType<? extends Packet> packetType) {
        final Map<PacketType<? extends Packet>, Listener<? extends Packet>> listeners = this.packetListeners.get(listenerName);
        if (listeners != null) {
            listeners.remove(packetType);
            if (listeners.isEmpty()) {
                this.packetListeners.remove(listenerName);
            }
        }
    }
    
    public boolean hasListener(final String listener) {
        return this.packetListeners.containsKey(listener);
    }
    
    public List<String> getServerList() {
        return this.serverList;
    }
    
    static {
        LOGGER = LoggerFactory.getLogger("BAuction#Connection");
    }
    
    @FunctionalInterface
    public interface Listener<T extends Packet>
    {
        @Nullable
        T accept(final T paket);
    }
}
