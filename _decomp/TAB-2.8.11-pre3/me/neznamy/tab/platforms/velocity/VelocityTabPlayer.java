// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.velocity;

import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.ProtocolVersion;
import java.nio.charset.StandardCharsets;
import io.netty.channel.Channel;
import com.velocitypowered.api.proxy.ServerConnection;
import java.util.UUID;
import com.velocitypowered.api.proxy.Player;
import me.neznamy.tab.shared.ITabPlayer;

public class VelocityTabPlayer extends ITabPlayer
{
    private Player player;
    private UUID offlineId;
    
    public VelocityTabPlayer(final Player p) throws Exception {
        this.player = p;
        if (p.getCurrentServer().isPresent()) {
            this.world = p.getCurrentServer().get().getServerInfo().getName();
        }
        else {
            this.world = "<null>";
        }
        final Object minecraftConnection = this.player.getClass().getMethod("getConnection", (Class<?>[])new Class[0]).invoke(this.player, new Object[0]);
        this.channel = (Channel)minecraftConnection.getClass().getMethod("getChannel", (Class<?>[])new Class[0]).invoke(minecraftConnection, new Object[0]);
        this.name = p.getUsername();
        this.uniqueId = p.getUniqueId();
        this.offlineId = UUID.nameUUIDFromBytes(("OfflinePlayer:" + this.name).getBytes(StandardCharsets.UTF_8));
        this.version = ProtocolVersion.fromNetworkId(this.player.getProtocolVersion().getProtocol());
        this.init();
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.player.hasPermission(permission);
    }
    
    @Override
    public long getPing() {
        return this.player.getPing();
    }
    
    @Override
    public void sendPacket(final Object nmsPacket) {
        if (nmsPacket != null && this.player.isActive()) {
            this.channel.writeAndFlush(nmsPacket, this.channel.voidPromise());
        }
    }
    
    @Override
    public void sendPacket(final Object nmsPacket, final TabFeature feature) {
        if (nmsPacket != null && this.player.isActive()) {
            this.channel.writeAndFlush(nmsPacket, this.channel.voidPromise());
            TAB.getInstance().getCPUManager().packetSent(feature);
        }
    }
    
    @Override
    public Object getSkin() {
        return this.player.getGameProfile().getProperties();
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    @Override
    public UUID getTablistUUID() {
        return TAB.getInstance().getConfiguration().config.getBoolean("use-online-uuid-in-tablist", true) ? this.uniqueId : this.offlineId;
    }
    
    @Override
    public boolean isDisguised() {
        Main.plm.requestAttribute(this, "disguised");
        return this.attributes.containsKey("disguised") && Boolean.parseBoolean(this.attributes.get("disguised"));
    }
    
    @Override
    public boolean hasInvisibilityPotion() {
        Main.plm.requestAttribute(this, "invisible");
        return this.attributes.containsKey("invisible") && Boolean.parseBoolean(this.attributes.get("invisible"));
    }
}
