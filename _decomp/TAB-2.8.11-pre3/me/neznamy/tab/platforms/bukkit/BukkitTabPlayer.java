// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import java.lang.reflect.Method;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffectType;
import me.neznamy.tab.shared.cpu.TabFeature;
import io.netty.buffer.ByteBuf;
import us.myles.ViaVersion.api.Via;
import org.bukkit.Bukkit;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.platforms.bukkit.nms.NMSHook;
import io.netty.channel.Channel;
import org.bukkit.entity.Player;
import me.neznamy.tab.shared.ITabPlayer;

public class BukkitTabPlayer extends ITabPlayer
{
    private Player player;
    
    public BukkitTabPlayer(final Player p) {
        this.player = p;
        this.world = p.getWorld().getName();
        try {
            this.channel = (Channel)NMSHook.getChannel(this.player);
        }
        catch (final Exception e) {
            TAB.getInstance().getErrorManager().printError("Failed to get channel of " + p.getName(), e);
        }
        this.uniqueId = p.getUniqueId();
        this.name = p.getName();
        this.version = ProtocolVersion.fromNetworkId(this.getProtocolVersion());
        this.init();
    }
    
    private int getProtocolVersion() {
        if (Bukkit.getPluginManager().isPluginEnabled("ProtocolSupport")) {
            final int version = this.getProtocolVersionPS();
            if (version < ProtocolVersion.SERVER_VERSION.getNetworkId()) {
                return version;
            }
        }
        if (Bukkit.getPluginManager().isPluginEnabled("ViaVersion")) {
            return this.getProtocolVersionVia();
        }
        return ProtocolVersion.SERVER_VERSION.getNetworkId();
    }
    
    private int getProtocolVersionPS() {
        try {
            final Object protocolVersion = Class.forName("protocolsupport.api.ProtocolSupportAPI").getMethod("getProtocolVersion", Player.class).invoke(null, this.player);
            final int version = (int)protocolVersion.getClass().getMethod("getId", (Class<?>[])new Class[0]).invoke(protocolVersion, new Object[0]);
            TAB.getInstance().debug("ProtocolSupport returned protocol version " + version + " for " + this.getName());
            return version;
        }
        catch (final Throwable e) {
            return TAB.getInstance().getErrorManager().printError(ProtocolVersion.SERVER_VERSION.getNetworkId(), "Failed to get protocol version of " + this.getName() + " using ProtocolSupport", e);
        }
    }
    
    private int getProtocolVersionVia() {
        try {
            final int version = Via.getAPI().getPlayerVersion(this.uniqueId);
            TAB.getInstance().debug("ViaVersion returned protocol version " + version + " for " + this.getName());
            return version;
        }
        catch (final Throwable e) {
            return TAB.getInstance().getErrorManager().printError(ProtocolVersion.SERVER_VERSION.getNetworkId(), "Failed to get protocol version of " + this.getName() + " using ViaVersion", e);
        }
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return this.player.hasPermission(permission);
    }
    
    @Override
    public long getPing() {
        int ping;
        try {
            ping = NMSHook.getPing(this.player);
        }
        catch (final Exception e) {
            return -1L;
        }
        if (ping > 10000 || ping < 0) {
            ping = -1;
        }
        return ping;
    }
    
    @Override
    public void sendPacket(final Object nmsPacket) {
        if (nmsPacket == null || !this.player.isOnline()) {
            return;
        }
        try {
            if (Bukkit.getPluginManager().isPluginEnabled("ViaVersion") && nmsPacket instanceof ByteBuf) {
                Via.getAPI().sendRawPacket(this.uniqueId, (ByteBuf)nmsPacket);
                return;
            }
            NMSHook.sendPacket(this.player, nmsPacket);
        }
        catch (final Throwable e) {
            TAB.getInstance().getErrorManager().printError("An error occurred when sending " + nmsPacket.getClass().getSimpleName(), e);
        }
    }
    
    @Override
    public void sendPacket(final Object nmsPacket, final TabFeature feature) {
        this.sendPacket(nmsPacket);
        TAB.getInstance().getCPUManager().packetSent(feature);
    }
    
    @Override
    public boolean hasInvisibilityPotion() {
        return this.player.hasPotionEffect(PotionEffectType.INVISIBILITY);
    }
    
    @Override
    public boolean isDisguised() {
        return this.isDisguisedLD() || this.isDisguisediDis();
    }
    
    private boolean isDisguisedLD() {
        try {
            return Bukkit.getPluginManager().isPluginEnabled("LibsDisguises") && (boolean)Class.forName("me.libraryaddict.disguise.DisguiseAPI").getMethod("isDisguised", Entity.class).invoke(null, this.player);
        }
        catch (final Throwable e) {
            return TAB.getInstance().getErrorManager().printError(false, "Failed to check disguise status using LibsDisguises", e);
        }
    }
    
    private boolean isDisguisediDis() {
        try {
            if (!Bukkit.getPluginManager().isPluginEnabled("iDisguise")) {
                return false;
            }
            final RegisteredServiceProvider<?> provider = (RegisteredServiceProvider<?>)Bukkit.getServicesManager().getRegistration((Class)Class.forName("de.robingrether.idisguise.api.DisguiseAPI"));
            final Object iDisguise = provider.getProvider();
            final Method m = iDisguise.getClass().getMethod("isDisguised", Player.class);
            m.setAccessible(true);
            return (boolean)m.invoke(iDisguise, this.player);
        }
        catch (final Throwable e) {
            return TAB.getInstance().getErrorManager().printError(false, "Failed to check disguise status using iDisguise", e);
        }
    }
    
    @Override
    public Object getSkin() {
        try {
            return Class.forName("com.mojang.authlib.GameProfile").getMethod("getProperties", (Class<?>[])new Class[0]).invoke(NMSHook.nms.getProfile.invoke(NMSHook.nms.getHandle.invoke(this.player, new Object[0]), new Object[0]), new Object[0]);
        }
        catch (final Throwable e) {
            return TAB.getInstance().getErrorManager().printError((Object)null, "Failed to get skin of " + this.getName(), e);
        }
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
}
