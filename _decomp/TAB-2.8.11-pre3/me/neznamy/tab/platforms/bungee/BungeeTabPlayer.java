// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bungee;

import net.md_5.bungee.protocol.Protocol;
import me.neznamy.tab.api.TabPlayer;
import de.myzelyam.api.vanish.BungeeVanishAPI;
import net.md_5.bungee.api.ProxyServer;
import me.neznamy.tab.shared.ProtocolVersion;
import net.md_5.bungee.connection.LoginResult;
import net.md_5.bungee.connection.InitialHandler;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.cpu.TabFeature;
import net.md_5.bungee.protocol.DefinedPacket;
import net.md_5.bungee.netty.ChannelWrapper;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import me.neznamy.tab.shared.ITabPlayer;

public class BungeeTabPlayer extends ITabPlayer
{
    private static Field wrapperField;
    private static Object directionData;
    private static Method getId;
    private ProxiedPlayer player;
    
    public BungeeTabPlayer(final ProxiedPlayer p) throws Exception {
        this.player = p;
        if (p.getServer() != null) {
            this.world = p.getServer().getInfo().getName();
        }
        else {
            this.world = "-";
        }
        this.channel = ((ChannelWrapper)BungeeTabPlayer.wrapperField.get(this.player.getPendingConnection())).getHandle();
        this.uniqueId = p.getUniqueId();
        this.name = p.getName();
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
        if (nmsPacket != null && this.player.isConnected()) {
            this.player.unsafe().sendPacket((DefinedPacket)nmsPacket);
        }
    }
    
    @Override
    public void sendPacket(final Object nmsPacket, final TabFeature feature) {
        if (nmsPacket != null && this.player.isConnected()) {
            this.player.unsafe().sendPacket((DefinedPacket)nmsPacket);
            TAB.getInstance().getCPUManager().packetSent(feature);
        }
    }
    
    @Override
    public Object getSkin() {
        final LoginResult loginResult = ((InitialHandler)this.player.getPendingConnection()).getLoginProfile();
        if (loginResult == null || loginResult.getProperties() == null) {
            return new String[0][0];
        }
        final String[][] s = new String[loginResult.getProperties().length][3];
        for (int i = 0; i < loginResult.getProperties().length; ++i) {
            final LoginResult.Property pr = loginResult.getProperties()[i];
            s[i][0] = pr.getName();
            s[i][1] = pr.getValue();
            s[i][2] = pr.getSignature();
        }
        return s;
    }
    
    @Override
    public ProxiedPlayer getPlayer() {
        return this.player;
    }
    
    public int getPacketId(final Class<? extends DefinedPacket> clazz) {
        try {
            return (int)BungeeTabPlayer.getId.invoke(BungeeTabPlayer.directionData, clazz, this.player.getPendingConnection().getVersion());
        }
        catch (final Exception e) {
            TAB.getInstance().getErrorManager().printError("Failed to get packet id for packet " + clazz + " with client version " + this.player.getPendingConnection().getVersion(), e);
            return -1;
        }
    }
    
    @Override
    public ProtocolVersion getVersion() {
        return ProtocolVersion.fromNetworkId(this.player.getPendingConnection().getVersion());
    }
    
    @Override
    public boolean isVanished() {
        return ProxyServer.getInstance().getPluginManager().getPlugin("PremiumVanish") != null && BungeeVanishAPI.isInvisible(this.player);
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
    
    static {
        try {
            final Field f = Protocol.class.getDeclaredField("TO_CLIENT");
            f.setAccessible(true);
            BungeeTabPlayer.directionData = f.get(Protocol.GAME);
            (BungeeTabPlayer.getId = BungeeTabPlayer.directionData.getClass().getDeclaredMethod("getId", Class.class, Integer.TYPE)).setAccessible(true);
            (BungeeTabPlayer.wrapperField = InitialHandler.class.getDeclaredField("ch")).setAccessible(true);
        }
        catch (final Exception e) {
            TAB.getInstance().getErrorManager().criticalError("Failed to initialize fields for packet analysis", e);
        }
    }
}
