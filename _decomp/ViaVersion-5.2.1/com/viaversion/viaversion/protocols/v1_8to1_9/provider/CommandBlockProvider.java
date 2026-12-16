// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_8to1_9.provider;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_8to1_9.Protocol1_8To1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.EntityTracker1_9;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_8to1_9.storage.CommandBlockStorage;
import java.util.Optional;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.Provider;

public class CommandBlockProvider implements Provider
{
    public void addOrUpdateBlock(final UserConnection user, final BlockPosition position, final CompoundTag tag) {
        this.checkPermission(user);
        this.getStorage(user).addOrUpdateBlock(position, tag);
    }
    
    public Optional<CompoundTag> get(final UserConnection user, final BlockPosition position) {
        this.checkPermission(user);
        return this.getStorage(user).getCommandBlock(position);
    }
    
    public void unloadChunk(final UserConnection user, final int x, final int z) {
        this.checkPermission(user);
        this.getStorage(user).unloadChunk(x, z);
    }
    
    private CommandBlockStorage getStorage(final UserConnection connection) {
        return connection.get(CommandBlockStorage.class);
    }
    
    public void sendPermission(final UserConnection user) {
        final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_9.ENTITY_EVENT, null, user);
        final EntityTracker1_9 tracker = user.getEntityTracker(Protocol1_8To1_9.class);
        wrapper.write(Types.INT, tracker.getProvidedEntityId());
        wrapper.write(Types.BYTE, (Byte)28);
        wrapper.scheduleSend(Protocol1_8To1_9.class);
        user.get(CommandBlockStorage.class).setPermissions(true);
    }
    
    private void checkPermission(final UserConnection user) {
        final CommandBlockStorage storage = this.getStorage(user);
        if (!storage.isPermissions()) {
            this.sendPermission(user);
        }
    }
    
    public void unloadChunks(final UserConnection userConnection) {
        this.getStorage(userConnection).unloadChunks();
    }
}
