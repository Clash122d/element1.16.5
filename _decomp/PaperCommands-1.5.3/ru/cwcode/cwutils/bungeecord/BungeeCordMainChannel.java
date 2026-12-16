// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bungeecord;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentLinkedDeque;
import com.google.common.collect.Iterables;
import org.bukkit.Bukkit;
import java.util.Arrays;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.Player;
import com.google.common.io.ByteArrayDataInput;
import java.util.function.BiConsumer;
import java.util.Deque;
import java.util.Map;

public final class BungeeCordMainChannel
{
    public static final String CHANNEL = "BungeeCord";
    private static final long DEFAULT_TIMEOUT_MS = 5000L;
    private static final Map<String, Deque<PendingRequest<?>>> PENDING;
    private static final Map<String, BiConsumer<ByteArrayDataInput, Player>> HANDLERS;
    private static volatile boolean registered;
    
    private BungeeCordMainChannel() {
    }
    
    public static void connect(final Plugin pl, final Player p, final String server) {
        sendCmd(pl, p, "Connect", server);
    }
    
    public static void connectOther(final Plugin pl, final Player p, final String playerName, final String server) {
        sendCmd(pl, p, "ConnectOther", playerName, server);
    }
    
    public static void message(final Plugin pl, final Player p, final String target, final String msg) {
        sendCmd(pl, p, "Message", target, msg);
    }
    
    public static void messageRaw(final Plugin pl, final Player p, final String target, final String json) {
        sendCmd(pl, p, "MessageRaw", target, json);
    }
    
    public static void kickPlayer(final Plugin pl, final Player p, final String target, final String reason) {
        sendCmd(pl, p, "KickPlayer", target, reason);
    }
    
    public static void kickPlayerRaw(final Plugin pl, final Player p, final String target, final String json) {
        sendCmd(pl, p, "KickPlayerRaw", target, json);
    }
    
    public static CompletableFuture<PlayerIp> ip(final Plugin pl, final Player p) {
        return sendRequest(pl, p, "IP", p.getName(), new Object[0]);
    }
    
    public static CompletableFuture<PlayerIpOther> ipOther(final Plugin pl, final Player p, final String other) {
        return sendRequest(pl, p, "IPOther", other, other);
    }
    
    public static CompletableFuture<PlayerCount> playerCount(final Plugin pl, final Player p, final String server) {
        return sendRequest(pl, p, "PlayerCount", server, server);
    }
    
    public static CompletableFuture<PlayerListResult> playerList(final Plugin pl, final Player p, final String server) {
        return sendRequest(pl, p, "PlayerList", server, server);
    }
    
    public static CompletableFuture<PlayerServer> getPlayerServer(final Plugin pl, final Player p, final String name) {
        return sendRequest(pl, p, "GetPlayerServer", name, name);
    }
    
    public static CompletableFuture<List<String>> getServers(final Plugin pl, final Player p) {
        return sendRequest(pl, p, "GetServers", null, new Object[0]);
    }
    
    public static CompletableFuture<String> getServer(final Plugin pl, final Player p) {
        return sendRequest(pl, p, "GetServer", p.getName(), new Object[0]);
    }
    
    public static CompletableFuture<String> uuid(final Plugin pl, final Player p) {
        return sendRequest(pl, p, "UUID", p.getName(), new Object[0]);
    }
    
    public static CompletableFuture<PlayerUuid> uuidOther(final Plugin pl, final Player p, final String name) {
        return sendRequest(pl, p, "UUIDOther", name, name);
    }
    
    public static CompletableFuture<ServerIp> serverIp(final Plugin pl, final Player p, final String server) {
        return sendRequest(pl, p, "ServerIP", server, server);
    }
    
    public static void forward(final Plugin pl, final Player p, final String target, final String subchannel, final byte[] payload) {
        sendCmd(pl, p, "Forward", target, subchannel, (short)payload.length, payload);
    }
    
    public static void forwardToPlayer(final Plugin pl, final Player p, final String target, final String subchannel, final byte[] payload) {
        sendCmd(pl, p, "ForwardToPlayer", target, subchannel, (short)payload.length, payload);
    }
    
    public static void handleIncoming(final String channel, final Player player, final byte[] data) {
        if (!"BungeeCord".equals(channel)) {
            return;
        }
        final ByteArrayDataInput in = ByteStreams.newDataInput(data);
        final String sub = in.readUTF();
        BungeeCordMainChannel.HANDLERS.getOrDefault(sub, (i, p) -> {}).accept(in, player);
    }
    
    private static void sendCmd(final Plugin pl, final Player carrier, final Object... parts) {
        ensureRegistered(pl);
        final Player c = resolveCarrier(carrier);
        final ByteArrayDataOutput out = ByteStreams.newDataOutput();
        for (final Object part : parts) {
            writePart(out, part);
        }
        c.sendPluginMessage(pl, "BungeeCord", out.toByteArray());
    }
    
    private static <T> CompletableFuture<T> sendRequest(final Plugin pl, final Player carrier, final String cmd, final String key, final Object... parts) {
        final CompletableFuture<T> fut = await(cmd, key);
        sendCmd(pl, carrier, merge(new Object[] { cmd }, parts));
        return fut;
    }
    
    private static void writePart(final ByteArrayDataOutput out, final Object p) {
        if (p instanceof final String s) {
            out.writeUTF(s);
        }
        else if (p instanceof final Short s2) {
            out.writeShort((int)s2);
        }
        else if (p instanceof final byte[]b) {
            out.write(b);
        }
    }
    
    private static Object[] merge(final Object[] a, final Object[] b) {
        final Object[] r = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, r, a.length, b.length);
        return r;
    }
    
    private static void ensureRegistered(final Plugin plugin) {
        if (BungeeCordMainChannel.registered) {
            return;
        }
        BungeeCordMainChannel.registered = true;
        Bukkit.getMessenger().registerOutgoingPluginChannel(plugin, "BungeeCord");
        Bukkit.getMessenger().registerIncomingPluginChannel(plugin, "BungeeCord", BungeeCordMainChannel::handleIncoming);
    }
    
    private static Player resolveCarrier(final Player preferred) {
        if (preferred != null && preferred.isOnline()) {
            return preferred;
        }
        final Player any = (Player)Iterables.getFirst((Iterable)Bukkit.getOnlinePlayers(), (Object)null);
        if (any == null) {
            throw new IllegalStateException("\u041d\u0435\u0442 \u043e\u043d\u043b\u0430\u0439\u043d-\u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u0434\u043b\u044f \u043e\u0442\u043f\u0440\u0430\u0432\u043a\u0438 plugin message");
        }
        return any;
    }
    
    private static <T> CompletableFuture<T> await(final String sub, final String key) {
        final PendingRequest<T> pr = new PendingRequest<T>(key);
        BungeeCordMainChannel.PENDING.computeIfAbsent(sub, k -> new ConcurrentLinkedDeque()).add((Object)pr);
        pr.future.orTimeout(5000L, TimeUnit.MILLISECONDS).whenComplete((r, e) -> BungeeCordMainChannel.PENDING.getOrDefault(sub, new ConcurrentLinkedDeque<PendingRequest<?>>()).remove(pr));
        return pr.future;
    }
    
    private static <T> void complete(final String sub, final String key, final T val) {
        final Deque<PendingRequest<?>> q = BungeeCordMainChannel.PENDING.get(sub);
        if (q == null) {
            return;
        }
        final Iterator<PendingRequest<?>> it = q.iterator();
        while (it.hasNext()) {
            final PendingRequest<?> pr = it.next();
            if (Objects.equals(pr.correlationKey, key) || (key == null && pr.correlationKey == null)) {
                it.remove();
                pr.future.complete(val);
            }
        }
    }
    
    static {
        PENDING = new ConcurrentHashMap<String, Deque<PendingRequest<?>>>();
        HANDLERS = new HashMap<String, BiConsumer<ByteArrayDataInput, Player>>();
        BungeeCordMainChannel.registered = false;
        BungeeCordMainChannel.HANDLERS.put("IP", (in, p) -> complete("IP", p.getName(), new PlayerIp(in.readUTF(), in.readInt())));
        BungeeCordMainChannel.HANDLERS.put("IPOther", (in, p) -> {
            final String name = in.readUTF();
            complete("IPOther", name, new PlayerIpOther(name, in.readUTF(), in.readInt()));
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("PlayerCount", (in, p) -> {
            final String server = in.readUTF();
            complete("PlayerCount", server, new PlayerCount(server, in.readInt()));
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("PlayerList", (in, p) -> {
            final String server2 = in.readUTF();
            final String csv = in.readUTF();
            final List<String> players = csv.isEmpty() ? List.of() : Arrays.asList(csv.split(", "));
            complete("PlayerList", server2, new PlayerListResult(server2, players));
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("GetPlayerServer", (in, p) -> {
            final String name2 = in.readUTF();
            complete("GetPlayerServer", name2, new PlayerServer(name2, in.readUTF()));
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("GetServers", (in, p) -> {
            final String csv2 = in.readUTF();
            final List<String> servers = csv2.isEmpty() ? List.of() : Arrays.asList(csv2.split(", "));
            complete("GetServers", null, servers);
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("GetServer", (in, p) -> complete("GetServer", p.getName(), in.readUTF()));
        BungeeCordMainChannel.HANDLERS.put("UUID", (in, p) -> complete("UUID", p.getName(), in.readUTF()));
        BungeeCordMainChannel.HANDLERS.put("UUIDOther", (in, p) -> {
            final String name3 = in.readUTF();
            complete("UUIDOther", name3, new PlayerUuid(name3, in.readUTF()));
            return;
        });
        BungeeCordMainChannel.HANDLERS.put("ServerIP", (in, p) -> {
            final String name4 = in.readUTF();
            complete("ServerIP", name4, new ServerIp(name4, in.readUTF(), in.readUnsignedShort()));
        });
    }
    
    record PlayerIp(String ip, int port) {}
    
    record PlayerIpOther(String userName, String address, int port) {}
    
    record PlayerCount(String server, int count) {}
    
    record PlayerListResult(String server, List<String> players) {}
    
    record PlayerServer(String userName, String serverName) {}
    
    record PlayerUuid(String userName, String uuid) {}
    
    record ServerIp(String serverName, String ip, int port) {}
    
    private static final class PendingRequest<T>
    {
        final String correlationKey;
        final CompletableFuture<T> future;
        
        PendingRequest(final String key) {
            this.future = new CompletableFuture<T>();
            this.correlationKey = key;
        }
    }
}
