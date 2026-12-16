// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.util.player;

import org.bukkit.OfflinePlayer;
import org.bukkit.Bukkit;
import org.by1337.bauction.network.impl.PacketGiveMoneyResponse;
import org.jetbrains.annotations.Nullable;
import org.by1337.bauction.network.Packet;
import org.by1337.bauction.network.impl.PacketGiveMoneyRequest;
import java.util.UUID;
import org.by1337.bauction.network.PacketType;
import org.by1337.bauction.Main;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.by1337.bauction.network.WaitNotifyCallBack;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.by1337.bauction.db.kernel.MysqlDb;
import org.by1337.bauction.network.PacketConnection;

public class MoneyGiver
{
    private final PacketConnection connection;
    private final MysqlDb mysqlDb;
    private final String currentServer;
    private final AtomicInteger counter;
    private final Map<Integer, WaitNotifyCallBack<Status>> waiters;
    private final ExecutorService executor;
    
    public MoneyGiver(final MysqlDb mysqlDb) {
        this.counter = new AtomicInteger();
        this.waiters = new ConcurrentHashMap<Integer, WaitNotifyCallBack<Status>>();
        this.executor = new ThreadPoolExecutor(10, 100, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue<Runnable>());
        this.mysqlDb = mysqlDb;
        this.connection = mysqlDb.getPacketConnection();
        this.currentServer = Main.getServerId();
        this.connection.register("money_giver", PacketType.GIVE_MONEY_RESPONSE, this::giveResponse);
        this.connection.register("money_giver", PacketType.GIVE_MONEY_REQUEST, this::giveRequest);
    }
    
    public void give(final Double count, final UUID player, final String toServer) {
        this.executor.execute(() -> this.give0(count, player, toServer));
    }
    
    private void give0(final Double count, final UUID player, final String toServer) {
        if (this.connection.hasConnection()) {
            final int id = this.counter.getAndIncrement();
            final PacketGiveMoneyRequest packet = new PacketGiveMoneyRequest(this.currentServer, toServer, player, count, id);
            this.connection.saveSend(packet);
            final WaitNotifyCallBack<Status> callBack = new WaitNotifyCallBack<Status>() {
                @Override
                protected void back0(@Nullable final Status value) {
                    if (value != Status.OK) {
                        MoneyGiver.this.mysqlDb.addSqlToQueue("INSERT INTO give_money (server, uuid, count) VALUES('%s', '%s', %s)", toServer, player, count);
                    }
                }
            };
            this.waiters.put(id, callBack);
            try {
                callBack.wait_(2500L);
                if (this.waiters.remove(id) != null) {
                    this.mysqlDb.addSqlToQueue("INSERT INTO give_money (server, uuid, count) VALUES('%s', '%s', %s)", toServer, player, count);
                }
            }
            catch (final Exception e) {
                Main.getMessage().error((Throwable)e);
            }
        }
        else {
            this.mysqlDb.addSqlToQueue("INSERT INTO give_money (server, uuid, count) VALUES('%s', '%s', %s)", toServer, player, count);
        }
    }
    
    private PacketGiveMoneyResponse giveResponse(final PacketGiveMoneyResponse packet) {
        if (packet.getTo().equals(this.currentServer)) {
            final WaitNotifyCallBack<Status> callBack = this.waiters.remove(packet.getId());
            if (callBack != null) {
                callBack.back(Status.OK);
            }
            else {
                Main.getMessage().error("bad packet: " + String.valueOf(packet));
            }
        }
        return null;
    }
    
    private PacketGiveMoneyRequest giveRequest(final PacketGiveMoneyRequest packet) {
        if (packet.getTo().equals(this.currentServer)) {
            final OfflinePlayer offlinePlayer = Bukkit.getOfflinePlayer(packet.getPlayer());
            Main.getEcon().depositPlayer(offlinePlayer, packet.getCount());
            this.connection.saveSend(new PacketGiveMoneyResponse(packet.getFrom(), packet.getId()));
        }
        return null;
    }
    
    public void close() {
        this.executor.shutdown();
    }
    
    enum Status
    {
        OK, 
        ERROR;
    }
}
