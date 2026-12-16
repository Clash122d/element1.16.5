// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.provider;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.Protocol1_12_2To1_13;
import com.viaversion.viaversion.api.Via;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.CommandBlockHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.SpawnerHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.SkullHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.BannerHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.BedHandler;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.provider.blockentities.FlowerPotHandler;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.viaversion.api.platform.providers.Provider;

public class BlockEntityProvider implements Provider
{
    private final Map<String, BlockEntityHandler> handlers;
    
    public BlockEntityProvider() {
        (this.handlers = new HashMap<String, BlockEntityHandler>()).put("minecraft:flower_pot", new FlowerPotHandler());
        this.handlers.put("minecraft:bed", new BedHandler());
        this.handlers.put("minecraft:banner", new BannerHandler());
        this.handlers.put("minecraft:skull", new SkullHandler());
        this.handlers.put("minecraft:mob_spawner", new SpawnerHandler());
        this.handlers.put("minecraft:command_block", new CommandBlockHandler());
        final BlockEntityHandler customNameHandler = (user, tag) -> {
            final StringTag name = tag.getStringTag("CustomName");
            if (name != null) {
                name.setValue(ComponentUtil.legacyToJsonString(name.getValue()));
            }
            return -1;
        };
        this.handlers.put("minecraft:chest", customNameHandler);
        this.handlers.put("minecraft:dispenser", customNameHandler);
        this.handlers.put("minecraft:dropper", customNameHandler);
        this.handlers.put("minecraft:enchanting_table", customNameHandler);
        this.handlers.put("minecraft:furnace", customNameHandler);
        this.handlers.put("minecraft:hopper", customNameHandler);
        this.handlers.put("minecraft:shulker_box", customNameHandler);
    }
    
    public int transform(final UserConnection user, final BlockPosition position, final CompoundTag tag, final boolean sendUpdate) {
        final StringTag idTag = tag.getStringTag("id");
        if (idTag == null) {
            return -1;
        }
        final BlockEntityHandler handler = this.handlers.get(idTag.getValue());
        if (handler == null) {
            if (Via.getManager().isDebug()) {
                Protocol1_12_2To1_13.LOGGER.warning("Unhandled BlockEntity " + idTag.getValue() + " full tag: " + tag);
            }
            return -1;
        }
        final int newBlock = handler.transform(user, tag);
        if (sendUpdate && newBlock != -1) {
            this.sendBlockChange(user, position, newBlock);
        }
        return newBlock;
    }
    
    private void sendBlockChange(final UserConnection user, final BlockPosition position, final int blockId) {
        final PacketWrapper wrapper = PacketWrapper.create(ClientboundPackets1_13.BLOCK_UPDATE, null, user);
        wrapper.write(Types.BLOCK_POSITION1_8, position);
        wrapper.write(Types.VAR_INT, blockId);
        wrapper.send(Protocol1_12_2To1_13.class);
    }
    
    @FunctionalInterface
    public interface BlockEntityHandler
    {
        int transform(final UserConnection p0, final CompoundTag p1);
    }
}
