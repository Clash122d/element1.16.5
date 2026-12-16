// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.base.v1_7;

import io.netty.util.concurrent.Future;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.protocols.base.packet.BasePacketTypesProvider;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import io.netty.channel.ChannelFuture;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.connection.ProtocolInfo;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.util.ChatColorUtil;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.protocols.base.ServerboundLoginPackets;
import com.viaversion.viaversion.protocols.base.packet.BaseServerboundPacket;
import com.viaversion.viaversion.protocols.base.packet.BaseClientboundPacket;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class ServerboundBaseProtocol1_7 extends AbstractProtocol<BaseClientboundPacket, BaseClientboundPacket, BaseServerboundPacket, BaseServerboundPacket>
{
    public ServerboundBaseProtocol1_7() {
        super(BaseClientboundPacket.class, BaseClientboundPacket.class, BaseServerboundPacket.class, BaseServerboundPacket.class);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<CU, CM, SM, ServerboundLoginPackets>)this).registerServerbound(ServerboundLoginPackets.LOGIN_ACKNOWLEDGED, wrapper -> {
            final ProtocolInfo info = wrapper.user().getProtocolInfo();
            info.setState(State.CONFIGURATION);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundLoginPackets>)this).registerServerbound(ServerboundLoginPackets.HELLO, wrapper -> {
            final UserConnection user = wrapper.user();
            final ProtocolVersion protocol = user.getProtocolInfo().protocolVersion();
            if (Via.getConfig().blockedProtocolVersions().contains(protocol)) {
                if (user.getChannel().isOpen() && user.shouldApplyBlockProtocol()) {
                    wrapper.cancel();
                    final String disconnectMessage = ChatColorUtil.translateAlternateColorCodes(Via.getConfig().getBlockedDisconnectMsg());
                    final PacketWrapper disconnectPacket = PacketWrapper.create(ClientboundLoginPackets.LOGIN_DISCONNECT, user);
                    final JsonObject object = ComponentUtil.plainToJson(disconnectMessage);
                    if (protocol.olderThanOrEqualTo(ProtocolVersion.v1_8)) {
                        disconnectPacket.write(Types.STRING, object.toString());
                    }
                    else {
                        disconnectPacket.write(Types.COMPONENT, object);
                    }
                    final ChannelFuture future = disconnectPacket.sendFutureRaw();
                    future.addListener(f -> user.getChannel().close());
                }
            }
        });
    }
    
    @Override
    public boolean isBaseProtocol() {
        return true;
    }
    
    @Override
    protected PacketTypesProvider<BaseClientboundPacket, BaseClientboundPacket, BaseServerboundPacket, BaseServerboundPacket> createPacketTypesProvider() {
        return BasePacketTypesProvider.INSTANCE;
    }
}
