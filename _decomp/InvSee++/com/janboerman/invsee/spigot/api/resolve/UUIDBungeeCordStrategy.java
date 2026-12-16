// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.resolve;

import com.janboerman.invsee.utils.UUIDHelper;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.io.IOException;
import java.util.logging.Level;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.CancellationException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import com.janboerman.invsee.spigot.internal.CompletedEmpty;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.Messenger;
import org.bukkit.Server;
import java.util.Objects;
import java.util.Collections;
import com.janboerman.invsee.utils.CaseInsensitiveMap;
import java.util.UUID;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.Map;
import com.janboerman.invsee.spigot.api.Scheduler;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.messaging.PluginMessageListener;

public class UUIDBungeeCordStrategy implements UUIDResolveStrategy, PluginMessageListener
{
    private static final String BUNGEECORD_CHANNEL = "BungeeCord";
    private static final String UUIDOther_SUBCHANNEL = "UUIDOther";
    private final Plugin plugin;
    private final Scheduler scheduler;
    private final Map<String, CompletableFuture<Optional<UUID>>> futureMap;
    
    public UUIDBungeeCordStrategy(final Plugin plugin, final Scheduler scheduler) {
        this.futureMap = Collections.synchronizedMap((Map<String, CompletableFuture<Optional<UUID>>>)new CaseInsensitiveMap());
        this.plugin = Objects.requireNonNull(plugin);
        this.scheduler = Objects.requireNonNull(scheduler);
        final Server server = plugin.getServer();
        final Messenger messenger = server.getMessenger();
        messenger.registerIncomingPluginChannel(plugin, "BungeeCord", (PluginMessageListener)this);
        messenger.registerOutgoingPluginChannel(plugin, "BungeeCord");
    }
    
    @Override
    public CompletableFuture<Optional<UUID>> resolveUniqueId(final String userName) {
        final Server server = this.plugin.getServer();
        Player player = null;
        final Iterator iterator = server.getOnlinePlayers().iterator();
        if (iterator.hasNext()) {
            final Player p = player = (Player)iterator.next();
        }
        if (player == null) {
            return CompletedEmpty.the();
        }
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF("UUIDOther");
            dataOutputStream.writeUTF(userName);
            dataOutputStream.close();
            final byte[] pluginMessage = byteArrayOutputStream.toByteArray();
            player.sendPluginMessage(this.plugin, "BungeeCord", pluginMessage);
            final CompletableFuture<Optional<UUID>> _future = new CompletableFuture<Optional<UUID>>();
            this.scheduler.executeLaterAsync(() -> _future.cancel(true), 100L);
            final CompletableFuture<Optional<UUID>> future = _future.exceptionally(throwable -> {
                if (!(throwable instanceof CancellationException) && !(throwable instanceof TimeoutException)) {
                    this.plugin.getLogger().log(Level.WARNING, "Could not request " + userName + "'s UUID from BungeeCord", throwable);
                }
                this.futureMap.remove(userName);
                return Optional.empty();
            });
            this.futureMap.put(userName, future);
            return future;
        }
        catch (final IOException e) {
            return CompletedEmpty.the();
        }
    }
    
    public void onPluginMessageReceived(final String channel, final Player player, final byte[] message) {
        if ("BungeeCord".equals(channel)) {
            final DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(message));
            try {
                final String subChannel = dataInputStream.readUTF();
                if ("UUIDOther".equals(subChannel)) {
                    final String userName = dataInputStream.readUTF();
                    final String uuid = dataInputStream.readUTF();
                    final CompletableFuture<Optional<UUID>> future = this.futureMap.remove(userName);
                    if (future != null) {
                        future.complete(Optional.of(UUIDHelper.dashed(uuid)));
                    }
                }
            }
            catch (final IOException ex) {}
            finally {
                try {
                    dataInputStream.close();
                }
                catch (final IOException ex2) {}
            }
        }
    }
}
