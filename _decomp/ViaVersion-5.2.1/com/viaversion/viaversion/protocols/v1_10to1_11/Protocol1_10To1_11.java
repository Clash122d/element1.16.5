// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_10to1_11;

import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.protocols.v1_10to1_11.storage.EntityTracker1_11;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.nbt.tag.StringTag;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.PotionColorMappings1_11;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.BlockEntityMappings1_11;
import com.viaversion.viaversion.protocols.v1_10to1_11.data.EntityMappings1_11;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.type.types.chunk.ChunkType1_9_3;
import com.viaversion.viaversion.api.minecraft.chunks.Chunk;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_10to1_11.rewriter.ItemPacketRewriter1_11;
import com.viaversion.viaversion.protocols.v1_10to1_11.rewriter.EntityPacketRewriter1_11;
import com.viaversion.viaversion.api.protocol.remapper.ValueTransformer;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ServerboundPackets1_9_3;
import com.viaversion.viaversion.protocols.v1_9_1to1_9_3.packet.ClientboundPackets1_9_3;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_10To1_11 extends AbstractProtocol<ClientboundPackets1_9_3, ClientboundPackets1_9_3, ServerboundPackets1_9_3, ServerboundPackets1_9_3>
{
    private static final ValueTransformer<Float, Short> toOldByte;
    private final EntityPacketRewriter1_11 entityRewriter;
    private final ItemPacketRewriter1_11 itemRewriter;
    
    public Protocol1_10To1_11() {
        super(ClientboundPackets1_9_3.class, ClientboundPackets1_9_3.class, ServerboundPackets1_9_3.class, ServerboundPackets1_9_3.class);
        this.entityRewriter = new EntityPacketRewriter1_11(this);
        this.itemRewriter = new ItemPacketRewriter1_11(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        new SoundRewriter<ClientboundPackets1_9_3>(this, this::getNewSoundId).registerSound(ClientboundPackets1_9_3.SOUND);
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.SET_TITLES, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> {
                    final int action = wrapper.get((Type<Integer>)Types.VAR_INT, 0);
                    if (action >= 2) {
                        wrapper.set(Types.VAR_INT, 0, action + 1);
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.BLOCK_EVENT, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(actionWrapper -> {
                    if (Via.getConfig().isPistonAnimationPatch()) {
                        final int id = actionWrapper.get((Type<Integer>)Types.VAR_INT, 0);
                        if (id == 33 || id == 29) {
                            actionWrapper.cancel();
                        }
                    }
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.LEVEL_CHUNK, wrapper -> {
            final ClientWorld clientWorld = wrapper.user().getClientWorld(Protocol1_10To1_11.class);
            final Chunk chunk = wrapper.passthrough((Type<Chunk>)ChunkType1_9_3.forEnvironment(clientWorld.getEnvironment()));
            if (chunk.getBlockEntities() == null) {
                return;
            }
            else {
                chunk.getBlockEntities().iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final CompoundTag tag = iterator.next();
                    final StringTag idTag = tag.getStringTag("id");
                    if (idTag == null) {
                        continue;
                    }
                    else {
                        final String identifier = idTag.getValue();
                        if (identifier.equals("MobSpawner")) {
                            EntityMappings1_11.toClientSpawner(tag);
                        }
                        idTag.setValue(BlockEntityMappings1_11.toNewIdentifier(identifier));
                    }
                }
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_9_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_9_3.LEVEL_EVENT, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(packetWrapper -> {
                    final int effectID = packetWrapper.get((Type<Integer>)Types.INT, 0);
                    if (effectID == 2002) {
                        final int data = packetWrapper.get((Type<Integer>)Types.INT, 1);
                        boolean isInstant = false;
                        final PotionColorMappings1_11.PotionData newData = PotionColorMappings1_11.getNewData(data);
                        int data2;
                        if (newData == null) {
                            Protocol1_10To1_11.this.getLogger().warning("Received unknown potion data: " + data);
                            data2 = 0;
                        }
                        else {
                            data2 = newData.data();
                            isInstant = newData.instant();
                        }
                        if (isInstant) {
                            packetWrapper.set(Types.INT, 0, 2007);
                        }
                        packetWrapper.set(Types.INT, 1, data2);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9_3>)this).registerServerbound(ServerboundPackets1_9_3.USE_ITEM_ON, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_8);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.FLOAT, Protocol1_10To1_11.toOldByte);
                this.map(Types.FLOAT, Protocol1_10To1_11.toOldByte);
                this.map(Types.FLOAT, Protocol1_10To1_11.toOldByte);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_9_3>)this).registerServerbound(ServerboundPackets1_9_3.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String msg = wrapper.get(Types.STRING, 0);
                    if (msg.length() > 100) {
                        wrapper.set(Types.STRING, 0, msg.substring(0, 100));
                    }
                });
            }
        });
    }
    
    private int getNewSoundId(int id) {
        if (id == 196) {
            return -1;
        }
        if (id >= 85) {
            id += 2;
        }
        if (id >= 176) {
            ++id;
        }
        if (id >= 197) {
            id += 8;
        }
        if (id >= 207) {
            --id;
        }
        if (id >= 279) {
            id += 9;
        }
        if (id >= 296) {
            ++id;
        }
        if (id >= 390) {
            id += 4;
        }
        if (id >= 400) {
            id += 3;
        }
        if (id >= 450) {
            ++id;
        }
        if (id >= 455) {
            ++id;
        }
        if (id >= 470) {
            ++id;
        }
        return id;
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTracker1_11(userConnection));
        userConnection.addClientWorld(this.getClass(), new ClientWorld());
    }
    
    @Override
    public EntityPacketRewriter1_11 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_11 getItemRewriter() {
        return this.itemRewriter;
    }
    
    static {
        toOldByte = new ValueTransformer<Float, Short>() {
            @Override
            public Short transform(final PacketWrapper wrapper, final Float inputValue) {
                return (short)(inputValue * 16.0f);
            }
        };
    }
}
