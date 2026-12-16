// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import java.util.List;
import org.by1337.bauction.network.PacketConnection;
import org.by1337.bauction.network.Packet;
import org.by1337.bauction.network.impl.PacketPingRequest;
import org.by1337.bauction.network.CallBack;
import org.by1337.bauction.network.PacketType;
import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.network.impl.PacketPingResponse;
import org.by1337.bauction.network.WaitNotifyCallBack;
import java.util.concurrent.atomic.AtomicInteger;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentSetList;
import org.by1337.bauction.Main;
import org.by1337.bauction.db.kernel.MysqlDb;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class PingCmd extends Command<CommandSender>
{
    public PingCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.admin.debug.ping"));
        this.requires((Requires)new RequiresPermission("bauc.admin.ping"));
        this.requires(sender -> Main.getStorage() instanceof MysqlDb);
        this.argument((Argument)new ArgumentSetList("server", () -> ((MysqlDb)Main.getStorage()).getPacketConnection().getServerList()));
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) {
        new Thread(() -> {
            final String server = (String)args.getOrDefault((Object)"server", (Object)"any");
            final PacketConnection connection = ((MysqlDb)Main.getStorage()).getPacketConnection();
            if (!connection.hasConnection()) {
                Main.getMessage().sendMsg(sender, "&cHas no connection!");
            }
            else {
                Main.getMessage().sendMsg(sender, "&fInit...");
                connection.pining();
                final int servers = server.equals("any") ? 1 : connection.getServerList().size();
                final AtomicInteger response = new AtomicInteger();
                final WaitNotifyCallBack<PacketPingResponse> callBack = new WaitNotifyCallBack<PacketPingResponse>() {
                    final /* synthetic */ CommandSender val$sender;
                    final /* synthetic */ AtomicInteger val$response;
                    
                    @Override
                    protected void back0(@Nullable final PacketPingResponse packet) {
                        if (packet.getTo().equals(Main.getServerId())) {
                            Main.getMessage().sendMsg(this.val$sender, "&aPing '%s' %s ms.", new Object[] { packet.getFrom(), packet.getPing() });
                            this.val$response.getAndIncrement();
                        }
                    }
                };
                connection.registerCallBack(PacketType.PING_RESPONSE, callBack);
                int lost = 0;
                for (int i = 1; i <= 5; ++i) {
                    final int last = response.get();
                    Main.getMessage().sendMsg(sender, "&7Start pinging server %s... trying %s", new Object[] { server, i });
                    final PacketPingRequest packet = new PacketPingRequest(Main.getServerId(), server);
                    connection.saveSend(packet);
                    for (int i2 = 0; i2 < servers; ++i2) {
                        try {
                            callBack.wait_(2000L);
                        }
                        catch (final Exception ex) {}
                    }
                    if (last - response.get() == 0) {
                        Main.getMessage().sendMsg(sender, "&cLost...");
                        ++lost;
                    }
                }
                connection.unregisterCallBack(PacketType.PING_RESPONSE, callBack);
                Main.getMessage().sendMsg(sender, "&7finish. Lost %s", new Object[] { lost });
            }
        }).start();
    }
}
