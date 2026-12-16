// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_1to1_16_2;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_16_2;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter.WorldPacketRewriter1_16_2;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter.ItemPacketRewriter1_16_2;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.rewriter.EntityPacketRewriter1_16_2;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.data.MappingData1_16_2;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ServerboundPackets1_16_2;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ServerboundPackets1_16;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_16_1To1_16_2 extends AbstractProtocol<ClientboundPackets1_16, ClientboundPackets1_16_2, ServerboundPackets1_16, ServerboundPackets1_16_2>
{
    public static final MappingData1_16_2 MAPPINGS;
    private final EntityPacketRewriter1_16_2 entityRewriter;
    private final ItemPacketRewriter1_16_2 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_16> particleRewriter;
    private final TagRewriter<ClientboundPackets1_16> tagRewriter;
    
    public Protocol1_16_1To1_16_2() {
        super(ClientboundPackets1_16.class, ClientboundPackets1_16_2.class, ServerboundPackets1_16.class, ServerboundPackets1_16_2.class);
        this.entityRewriter = new EntityPacketRewriter1_16_2(this);
        this.itemRewriter = new ItemPacketRewriter1_16_2(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_16>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_16>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        WorldPacketRewriter1_16_2.register(this);
        this.tagRewriter.register(ClientboundPackets1_16.UPDATE_TAGS, RegistryType.ENTITY);
        this.particleRewriter.registerLevelParticles1_13(ClientboundPackets1_16.LEVEL_PARTICLES, Types.DOUBLE);
        new StatisticsRewriter<ClientboundPackets1_16>(this).register(ClientboundPackets1_16.AWARD_STATS);
        final SoundRewriter<ClientboundPackets1_16> soundRewriter = new SoundRewriter<ClientboundPackets1_16>(this);
        soundRewriter.registerSound(ClientboundPackets1_16.SOUND);
        soundRewriter.registerSound(ClientboundPackets1_16.SOUND_ENTITY);
        ((Protocol<CU, CM, ServerboundPackets1_16, ServerboundPackets1_16_2>)this).registerServerbound(ServerboundPackets1_16_2.RECIPE_BOOK_CHANGE_SETTINGS, ServerboundPackets1_16.RECIPE_BOOK_UPDATE, wrapper -> {
            final int recipeType = wrapper.read((Type<Integer>)Types.VAR_INT);
            final boolean open = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            final boolean filter = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            wrapper.write(Types.VAR_INT, 1);
            wrapper.write(Types.BOOLEAN, recipeType == 0 && open);
            wrapper.write(Types.BOOLEAN, filter);
            wrapper.write(Types.BOOLEAN, recipeType == 1 && open);
            wrapper.write(Types.BOOLEAN, filter);
            wrapper.write(Types.BOOLEAN, recipeType == 2 && open);
            wrapper.write(Types.BOOLEAN, filter);
            wrapper.write(Types.BOOLEAN, recipeType == 3 && open);
            wrapper.write(Types.BOOLEAN, filter);
            return;
        });
        ((Protocol<CU, CM, ServerboundPackets1_16, ServerboundPackets1_16_2>)this).registerServerbound(ServerboundPackets1_16_2.RECIPE_BOOK_SEEN_RECIPE, ServerboundPackets1_16.RECIPE_BOOK_UPDATE, wrapper -> {
            final String recipe = wrapper.read(Types.STRING);
            wrapper.write(Types.VAR_INT, 0);
            wrapper.write(Types.STRING, recipe);
        });
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_16_2.initialize(this);
        this.tagRewriter.removeTag(RegistryType.ITEM, "minecraft:furnace_materials");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTrackerBase(userConnection, EntityTypes1_16_2.PLAYER));
    }
    
    @Override
    public MappingData1_16_2 getMappingData() {
        return Protocol1_16_1To1_16_2.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_16_2 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_16_2 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_16> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_16> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingData1_16_2();
    }
}
