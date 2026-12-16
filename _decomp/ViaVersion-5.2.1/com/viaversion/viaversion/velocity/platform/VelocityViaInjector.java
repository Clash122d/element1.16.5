// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.velocity.platform;

import com.viaversion.viaversion.libs.gson.JsonObject;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import com.viaversion.viaversion.libs.fastutil.objects.ObjectLinkedOpenHashSet;
import java.util.SortedSet;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.velocity.handlers.VelocityChannelInitializer;
import com.viaversion.viaversion.util.ReflectionUtil;
import com.viaversion.viaversion.VelocityPlugin;
import io.netty.channel.ChannelInitializer;
import org.jetbrains.annotations.Nullable;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import java.lang.reflect.Method;
import com.viaversion.viaversion.api.platform.ViaInjector;

public class VelocityViaInjector implements ViaInjector
{
    public static final Method GET_PLAYER_INFO_FORWARDING_MODE;
    
    @Nullable
    private static Method getPlayerInfoForwardingModeMethod() {
        try {
            return Class.forName("com.velocitypowered.proxy.config.VelocityConfiguration").getMethod("getPlayerInfoForwardingMode", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException | ClassNotFoundException e) {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Failed to get getPlayerInfoForwardingMode method from Velocity, please report this issue on our GitHub.", e);
            return null;
        }
    }
    
    private ChannelInitializer getInitializer() throws Exception {
        final Object connectionManager = ReflectionUtil.get(VelocityPlugin.PROXY, "cm", Object.class);
        final Object channelInitializerHolder = ReflectionUtil.invoke(connectionManager, "getServerChannelInitializer");
        return (ChannelInitializer)ReflectionUtil.invoke(channelInitializerHolder, "get");
    }
    
    private ChannelInitializer getBackendInitializer() throws Exception {
        final Object connectionManager = ReflectionUtil.get(VelocityPlugin.PROXY, "cm", Object.class);
        final Object channelInitializerHolder = ReflectionUtil.invoke(connectionManager, "getBackendChannelInitializer");
        return (ChannelInitializer)ReflectionUtil.invoke(channelInitializerHolder, "get");
    }
    
    @Override
    public void inject() throws Exception {
        Via.getPlatform().getLogger().info("Replacing channel initializers; you can safely ignore the following two warnings.");
        final Object connectionManager = ReflectionUtil.get(VelocityPlugin.PROXY, "cm", Object.class);
        final Object channelInitializerHolder = ReflectionUtil.invoke(connectionManager, "getServerChannelInitializer");
        final ChannelInitializer originalInitializer = this.getInitializer();
        channelInitializerHolder.getClass().getMethod("set", ChannelInitializer.class).invoke(channelInitializerHolder, new VelocityChannelInitializer((ChannelInitializer<?>)originalInitializer, false));
        final Object backendInitializerHolder = ReflectionUtil.invoke(connectionManager, "getBackendChannelInitializer");
        final ChannelInitializer backendInitializer = this.getBackendInitializer();
        backendInitializerHolder.getClass().getMethod("set", ChannelInitializer.class).invoke(backendInitializerHolder, new VelocityChannelInitializer((ChannelInitializer<?>)backendInitializer, true));
    }
    
    @Override
    public void uninject() {
        Via.getPlatform().getLogger().severe("ViaVersion cannot remove itself from Velocity without a reboot!");
    }
    
    @Override
    public ProtocolVersion getServerProtocolVersion() {
        return ProtocolVersion.getProtocol(getLowestSupportedProtocolVersion());
    }
    
    @Override
    public SortedSet<ProtocolVersion> getServerProtocolVersions() {
        final int lowestSupportedProtocolVersion = getLowestSupportedProtocolVersion();
        final SortedSet<ProtocolVersion> set = new ObjectLinkedOpenHashSet<ProtocolVersion>();
        for (final com.velocitypowered.api.network.ProtocolVersion version : com.velocitypowered.api.network.ProtocolVersion.SUPPORTED_VERSIONS) {
            if (version.getProtocol() >= lowestSupportedProtocolVersion) {
                set.add(ProtocolVersion.getProtocol(version.getProtocol()));
            }
        }
        return set;
    }
    
    public static int getLowestSupportedProtocolVersion() {
        try {
            if (VelocityViaInjector.GET_PLAYER_INFO_FORWARDING_MODE != null && ((Enum)VelocityViaInjector.GET_PLAYER_INFO_FORWARDING_MODE.invoke(VelocityPlugin.PROXY.getConfiguration(), new Object[0])).name().equals("MODERN")) {
                return ProtocolVersion.v1_13.getVersion();
            }
        }
        catch (final IllegalAccessException | InvocationTargetException ex) {}
        return com.velocitypowered.api.network.ProtocolVersion.MINIMUM_VERSION.getProtocol();
    }
    
    @Override
    public JsonObject getDump() {
        final JsonObject data = new JsonObject();
        try {
            data.addProperty("currentInitializer", this.getInitializer().getClass().getName());
        }
        catch (final Exception ex) {}
        return data;
    }
    
    static {
        GET_PLAYER_INFO_FORWARDING_MODE = getPlayerInfoForwardingModeMethod();
    }
}
