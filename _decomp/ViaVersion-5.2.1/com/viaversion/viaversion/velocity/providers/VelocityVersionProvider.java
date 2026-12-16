// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.velocity.providers;

import java.util.stream.IntStream;
import java.util.Arrays;
import com.viaversion.viaversion.VelocityPlugin;
import com.viaversion.viaversion.velocity.platform.VelocityViaInjector;
import java.util.function.ToIntFunction;
import io.netty.channel.ChannelHandler;
import com.velocitypowered.api.proxy.ServerConnection;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.api.connection.UserConnection;
import org.jetbrains.annotations.Nullable;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import java.lang.reflect.Method;
import com.viaversion.viaversion.api.protocol.version.VersionProvider;

public class VelocityVersionProvider implements VersionProvider
{
    private static final Method GET_ASSOCIATION;
    
    @Nullable
    private static Method getAssociationMethod() {
        try {
            return Class.forName("com.velocitypowered.proxy.connection.MinecraftConnection").getMethod("getAssociation", (Class<?>[])new Class[0]);
        }
        catch (final NoSuchMethodException | ClassNotFoundException e) {
            Via.getPlatform().getLogger().log(Level.SEVERE, "Failed to get association method from Velocity, please report this issue on our GitHub.", e);
            return null;
        }
    }
    
    @Override
    public ProtocolVersion getClosestServerProtocol(final UserConnection user) throws Exception {
        return user.isClientSide() ? this.getBackProtocol(user) : this.getFrontProtocol(user);
    }
    
    private ProtocolVersion getBackProtocol(final UserConnection user) throws Exception {
        final ChannelHandler mcHandler = user.getChannel().pipeline().get("handler");
        final ServerConnection serverConnection = (ServerConnection)VelocityVersionProvider.GET_ASSOCIATION.invoke(mcHandler, new Object[0]);
        return Via.proxyPlatform().protocolDetectorService().serverProtocolVersion(serverConnection.getServerInfo().getName());
    }
    
    private ProtocolVersion getFrontProtocol(final UserConnection user) throws Exception {
        final ProtocolVersion playerVersion = user.getProtocolInfo().protocolVersion();
        IntStream versions = com.velocitypowered.api.network.ProtocolVersion.SUPPORTED_VERSIONS.stream().mapToInt(com.velocitypowered.api.network.ProtocolVersion::getProtocol);
        if (VelocityViaInjector.GET_PLAYER_INFO_FORWARDING_MODE != null && ((Enum)VelocityViaInjector.GET_PLAYER_INFO_FORWARDING_MODE.invoke(VelocityPlugin.PROXY.getConfiguration(), new Object[0])).name().equals("MODERN")) {
            versions = versions.filter(ver -> ver >= ProtocolVersion.v1_13.getVersion());
        }
        final int[] compatibleProtocols = versions.toArray();
        if (Arrays.binarySearch(compatibleProtocols, playerVersion.getVersion()) >= 0) {
            return playerVersion;
        }
        if (playerVersion.getVersion() < compatibleProtocols[0]) {
            return ProtocolVersion.getProtocol(compatibleProtocols[0]);
        }
        for (int i = compatibleProtocols.length - 1; i >= 0; --i) {
            final int protocol = compatibleProtocols[i];
            if (playerVersion.getVersion() > protocol && ProtocolVersion.isRegistered(protocol)) {
                return ProtocolVersion.getProtocol(protocol);
            }
        }
        Via.getPlatform().getLogger().severe("Panic, no protocol id found for " + playerVersion);
        return playerVersion;
    }
    
    static {
        GET_ASSOCIATION = getAssociationMethod();
    }
}
