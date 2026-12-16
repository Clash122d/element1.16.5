// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_14_4to1_15;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_15;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.rewriter.WorldPacketRewriter1_15;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.rewriter.ItemPacketRewriter1_15;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.rewriter.EntityPacketRewriter1_15;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import com.viaversion.viaversion.protocols.v1_14_3to1_14_4.packet.ClientboundPackets1_14_4;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_14_4To1_15 extends AbstractProtocol<ClientboundPackets1_14_4, ClientboundPackets1_15, ServerboundPackets1_14, ServerboundPackets1_14>
{
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_15 entityRewriter;
    private final ItemPacketRewriter1_15 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_14_4> particleRewriter;
    private final TagRewriter<ClientboundPackets1_14_4> tagRewriter;
    
    public Protocol1_14_4To1_15() {
        super(ClientboundPackets1_14_4.class, ClientboundPackets1_15.class, ServerboundPackets1_14.class, ServerboundPackets1_14.class);
        this.entityRewriter = new EntityPacketRewriter1_15(this);
        this.itemRewriter = new ItemPacketRewriter1_15(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_14_4>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_14_4>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        WorldPacketRewriter1_15.register(this);
        final SoundRewriter<ClientboundPackets1_14_4> soundRewriter = new SoundRewriter<ClientboundPackets1_14_4>(this);
        soundRewriter.registerSound(ClientboundPackets1_14_4.SOUND_ENTITY);
        soundRewriter.registerSound(ClientboundPackets1_14_4.SOUND);
        new StatisticsRewriter<ClientboundPackets1_14_4>(this).register(ClientboundPackets1_14_4.AWARD_STATS);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_14>)this).registerServerbound(ServerboundPackets1_14.EDIT_BOOK, wrapper -> this.itemRewriter.handleItemToServer(wrapper.user(), wrapper.passthrough(Types.ITEM1_13_2)));
        this.tagRewriter.register(ClientboundPackets1_14_4.UPDATE_TAGS, RegistryType.ENTITY);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_15.initialize(this);
        this.tagRewriter.removeTag(RegistryType.BLOCK, "minecraft:dirt_like");
        this.tagRewriter.addEmptyTag(RegistryType.ITEM, "minecraft:lectern_books");
        this.tagRewriter.addEmptyTags(RegistryType.BLOCK, "minecraft:bee_growables", "minecraft:beehives");
        this.tagRewriter.addEmptyTag(RegistryType.ENTITY, "minecraft:beehive_inhabitors");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_15.PLAYER));
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_14_4To1_15.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_15 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_15 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_14_4> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_14_4> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.14", "1.15");
    }
}
