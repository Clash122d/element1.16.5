// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_13_2to1_14;

import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.minecraft.ClientWorld;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.storage.EntityTracker1_14;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.types.version.Types1_14;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_13_2;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_14;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.rewriter.CommandRewriter;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.ComponentRewriter1_14;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.PlayerPacketRewriter1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.WorldPacketRewriter1_14;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.ItemPacketRewriter1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.rewriter.EntityPacketRewriter1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.data.MappingData1_14;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ServerboundPackets1_13;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ClientboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_12_2to1_13.packet.ClientboundPackets1_13;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_13_2To1_14 extends AbstractProtocol<ClientboundPackets1_13, ClientboundPackets1_14, ServerboundPackets1_13, ServerboundPackets1_14>
{
    public static final MappingData1_14 MAPPINGS;
    private final EntityPacketRewriter1_14 entityRewriter;
    private final ItemPacketRewriter1_14 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_13> particleRewriter;
    private final TagRewriter<ClientboundPackets1_13> tagRewriter;
    
    public Protocol1_13_2To1_14() {
        super(ClientboundPackets1_13.class, ClientboundPackets1_14.class, ServerboundPackets1_13.class, ServerboundPackets1_14.class);
        this.entityRewriter = new EntityPacketRewriter1_14(this);
        this.itemRewriter = new ItemPacketRewriter1_14(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_13>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_13>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        WorldPacketRewriter1_14.register(this);
        PlayerPacketRewriter1_14.register(this);
        new SoundRewriter<ClientboundPackets1_13>(this).registerSound(ClientboundPackets1_13.SOUND);
        new StatisticsRewriter<ClientboundPackets1_13>(this).register(ClientboundPackets1_13.AWARD_STATS);
        this.particleRewriter.registerLevelParticles1_13(ClientboundPackets1_13.LEVEL_PARTICLES, Types.FLOAT);
        final ComponentRewriter<ClientboundPackets1_13> componentRewriter = new ComponentRewriter1_14<ClientboundPackets1_13>(this);
        componentRewriter.registerComponentPacket(ClientboundPackets1_13.CHAT);
        final CommandRewriter<ClientboundPackets1_13> commandRewriter = new CommandRewriter<ClientboundPackets1_13>(this) {
            @Override
            public String handleArgumentType(final String argumentType) {
                if (argumentType.equals("minecraft:nbt")) {
                    return "minecraft:nbt_compound_tag";
                }
                return super.handleArgumentType(argumentType);
            }
        };
        commandRewriter.registerDeclareCommands(ClientboundPackets1_13.COMMANDS);
        ((AbstractProtocol<ClientboundPackets1_13, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_13.UPDATE_TAGS, new PacketHandlers() {
            @Override
            protected void register() {
                this.handler(Protocol1_13_2To1_14.this.tagRewriter.getHandler(RegistryType.FLUID));
                this.handler(wrapper -> Protocol1_13_2To1_14.this.tagRewriter.appendNewTags(wrapper, RegistryType.ENTITY));
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)this).cancelServerbound(ServerboundPackets1_14.CHANGE_DIFFICULTY);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)this).cancelServerbound(ServerboundPackets1_14.LOCK_DIFFICULTY);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)this).cancelServerbound(ServerboundPackets1_14.SET_JIGSAW_BLOCK);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        WorldPacketRewriter1_14.air = Protocol1_13_2To1_14.MAPPINGS.getBlockStateMappings().getNewId(0);
        WorldPacketRewriter1_14.voidAir = Protocol1_13_2To1_14.MAPPINGS.getBlockStateMappings().getNewId(8591);
        WorldPacketRewriter1_14.caveAir = Protocol1_13_2To1_14.MAPPINGS.getBlockStateMappings().getNewId(8592);
        EntityTypes1_14.initialize(this);
        Types1_13_2.PARTICLE.filler(this, false).reader("block", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("item", ParticleType.Readers.ITEM1_13_2);
        Types1_14.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("item", ParticleType.Readers.ITEM1_13_2);
        this.tagRewriter.addEmptyTag(RegistryType.BLOCK, "bamboo_plantable_on");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTracker1_14(userConnection));
        userConnection.addClientWorld(this.getClass(), new ClientWorld());
    }
    
    @Override
    public MappingData1_14 getMappingData() {
        return Protocol1_13_2To1_14.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_14 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_14 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_13> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_13> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingData1_14();
    }
}
