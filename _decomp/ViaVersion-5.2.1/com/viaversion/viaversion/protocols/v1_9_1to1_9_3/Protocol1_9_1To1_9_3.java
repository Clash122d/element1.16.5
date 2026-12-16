// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_9_1to1_9_3;

import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import java.util.List;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.minecraft.chunks.ChunkSection;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.data.FakeTileEntities1_9_1;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_3;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_1;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.nbt.tag.IntTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.BlockPosition;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ServerboundPackets1_9_3;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ServerboundPackets1_9;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.protocols.v1_8to1_9.packet.ClientboundPackets1_9;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_9_1To1_9_3 extends AbstractProtocol<ClientboundPackets1_9, ClientboundPackets1_9_3, ServerboundPackets1_9, ServerboundPackets1_9_3>
{
    public static final ValueTransformer<Short, Short> ADJUST_PITCH;
    
    public Protocol1_9_1To1_9_3() {
        super(ClientboundPackets1_9.class, ClientboundPackets1_9_3.class, ServerboundPackets1_9.class, ServerboundPackets1_9_3.class);
    }
    
    @Override
    protected void registerPackets() {
        ((Protocol<ClientboundPackets1_9, ClientboundPackets1_9_3, SM, SU>)this).registerClientbound(ClientboundPackets1_9.UPDATE_SIGN, null, wrapper -> {
            final BlockPosition position = wrapper.read(Types.BLOCK_POSITION1_8);
            final JsonElement[] lines = new JsonElement[4];
            for (int i = 0; i < 4; ++i) {
                lines[i] = wrapper.read(Types.COMPONENT);
            }
            wrapper.clearInputBuffer();
            wrapper.setPacketType(ClientboundPackets1_9_3.BLOCK_ENTITY_DATA);
            wrapper.write(Types.BLOCK_POSITION1_8, position);
            wrapper.write(Types.UNSIGNED_BYTE, (Short)9);
            final CompoundTag tag = new CompoundTag();
            tag.put("id", new StringTag("Sign"));
            tag.put("x", new IntTag(position.x()));
            tag.put("y", new IntTag(position.y()));
            tag.put("z", new IntTag(position.z()));
            for (int j = 0; j < lines.length; ++j) {
                tag.put("Text" + (j + 1), (Tag)new StringTag(lines[j].toString()));
            }
            wrapper.write(Types.NAMED_COMPOUND_TAG, tag);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_1To1_9_3.class);
            final Chunk chunk = wrapper.read((Type<Chunk>)ChunkType1_9_1.forEnvironment(clientWorld.getEnvironment()));
            wrapper.write(ChunkType1_9_3.forEnvironment(clientWorld.getEnvironment()), chunk);
            final List<CompoundTag> tags = chunk.getBlockEntities();
            for (int s = 0; s < chunk.getSections().length; ++s) {
                final ChunkSection section = chunk.getSections()[s];
                if (section != null) {
                    final DataPalette blocks = section.palette(PaletteType.BLOCKS);
                    for (int idx = 0; idx < 4096; ++idx) {
                        final int id = blocks.idAt(idx) >> 4;
                        if (FakeTileEntities1_9_1.isTileEntity(id)) {
                            tags.add(FakeTileEntities1_9_1.createTileEntity(ChunkSection.xFromIndex(idx) + (chunk.getX() << 4), ChunkSection.yFromIndex(idx) + (s << 4), ChunkSection.zFromIndex(idx) + (chunk.getZ() << 4), id));
                        }
                    }
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_1To1_9_3.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 1);
                    clientWorld.setEnvironment(dimensionId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.RESPAWN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.handler(wrapper -> {
                    final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_9_1To1_9_3.class);
                    final int dimensionId = wrapper.get((Type<Integer>)Types.INT, 0);
                    clientWorld.setEnvironment(dimensionId);
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9.SOUND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map(Protocol1_9_1To1_9_3.ADJUST_PITCH);
            }
        });
    }
    
    @Override
    public void init(final UserConnection user) {
        user.addClientWorld(this.getClass(), new ClientWorld());
    }
    
    static {
        ADJUST_PITCH = new ValueTransformer<Short, Short>((Type)Types.UNSIGNED_BYTE) {
            @Override
            public Short transform(final PacketWrapper wrapper, final Short inputValue) {
                return (short)Math.round(inputValue / 63.5f * 63.0f);
            }
        };
    }
}
