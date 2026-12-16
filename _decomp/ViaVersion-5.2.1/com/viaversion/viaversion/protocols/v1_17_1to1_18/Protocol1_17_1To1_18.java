// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_17_1to1_18;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.storage.ChunkLightStorage;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_17;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_18;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.rewriter.WorldPacketRewriter1_18;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.rewriter.ItemPacketRewriter1_18;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.rewriter.EntityPacketRewriter1_18;
import com.viaversion.viaversion.util.ProtocolLogger;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.packet.ClientboundPackets1_18;
import com.viaversion.viaversion.protocols.v1_17to1_17_1.packet.ClientboundPackets1_17_1;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_17_1To1_18 extends AbstractProtocol<ClientboundPackets1_17_1, ClientboundPackets1_18, ServerboundPackets1_17, ServerboundPackets1_17>
{
    public static final MappingData MAPPINGS;
    public static final ProtocolLogger LOGGER;
    private final EntityPacketRewriter1_18 entityRewriter;
    private final ItemPacketRewriter1_18 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_17_1> particleRewriter;
    private final TagRewriter<ClientboundPackets1_17_1> tagRewriter;
    
    public Protocol1_17_1To1_18() {
        super(ClientboundPackets1_17_1.class, ClientboundPackets1_18.class, ServerboundPackets1_17.class, ServerboundPackets1_17.class);
        this.entityRewriter = new EntityPacketRewriter1_18(this);
        this.itemRewriter = new ItemPacketRewriter1_18(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_17_1>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_17_1>(this);
    }
    
    @Override
    protected void registerPackets() {
        this.entityRewriter.register();
        this.itemRewriter.register();
        WorldPacketRewriter1_18.register(this);
        final SoundRewriter<ClientboundPackets1_17_1> soundRewriter = new SoundRewriter<ClientboundPackets1_17_1>(this);
        soundRewriter.registerSound(ClientboundPackets1_17_1.SOUND);
        soundRewriter.registerSound(ClientboundPackets1_17_1.SOUND_ENTITY);
        this.tagRewriter.registerGeneric(ClientboundPackets1_17_1.UPDATE_TAGS);
        new StatisticsRewriter<ClientboundPackets1_17_1>(this).register(ClientboundPackets1_17_1.AWARD_STATS);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this).registerServerbound(ServerboundPackets1_17.CLIENT_INFORMATION, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.read(Types.BOOLEAN);
            }
        });
    }
    
    @Override
    protected void onMappingDataLoaded() {
        Types1_18.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.ITEM1_13_2).reader("vibration", ParticleType.Readers.VIBRATION);
        this.tagRewriter.renameTag(RegistryType.BLOCK, "minecraft:lava_pool_stone_replaceables", "minecraft:lava_pool_stone_cannot_replace");
        super.onMappingDataLoaded();
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_17_1To1_18.MAPPINGS;
    }
    
    @Override
    public ProtocolLogger getLogger() {
        return Protocol1_17_1To1_18.LOGGER;
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_17.PLAYER));
        connection.put(new ChunkLightStorage());
    }
    
    @Override
    public EntityPacketRewriter1_18 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_18 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_17_1> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_17_1> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.17", "1.18");
        LOGGER = new ProtocolLogger(Protocol1_17_1To1_18.class);
    }
}
