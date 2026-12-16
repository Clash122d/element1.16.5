// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_16_4to1_17;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_17;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_17;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter.WorldPacketRewriter1_17;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter.ItemPacketRewriter1_17;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.rewriter.EntityPacketRewriter1_17;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ServerboundPackets1_16_2;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ClientboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_16_1to1_16_2.packet.ClientboundPackets1_16_2;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_16_4To1_17 extends AbstractProtocol<ClientboundPackets1_16_2, ClientboundPackets1_17, ServerboundPackets1_16_2, ServerboundPackets1_17>
{
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_17 entityRewriter;
    private final ItemPacketRewriter1_17 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_16_2> particleRewriter;
    private final TagRewriter<ClientboundPackets1_16_2> tagRewriter;
    
    public Protocol1_16_4To1_17() {
        super(ClientboundPackets1_16_2.class, ClientboundPackets1_17.class, ServerboundPackets1_16_2.class, ServerboundPackets1_17.class);
        this.entityRewriter = new EntityPacketRewriter1_17(this);
        this.itemRewriter = new ItemPacketRewriter1_17(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_16_2>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_16_2>(this);
    }
    
    @Override
    protected void registerPackets() {
        this.entityRewriter.register();
        this.itemRewriter.register();
        WorldPacketRewriter1_17.register(this);
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.UPDATE_TAGS, wrapper -> {
            wrapper.write(Types.VAR_INT, 5);
            RegistryType.getValues();
            final RegistryType[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final RegistryType type = array[i];
                wrapper.write(Types.STRING, type.resourceLocation());
                this.tagRewriter.handle(wrapper, type);
                if (type == RegistryType.ENTITY) {
                    break;
                }
                else {
                    ++i;
                }
            }
            wrapper.write(Types.STRING, RegistryType.GAME_EVENT.resourceLocation());
            this.tagRewriter.appendNewTags(wrapper, RegistryType.GAME_EVENT);
            return;
        });
        new StatisticsRewriter<ClientboundPackets1_16_2>(this).register(ClientboundPackets1_16_2.AWARD_STATS);
        final SoundRewriter<ClientboundPackets1_16_2> soundRewriter = new SoundRewriter<ClientboundPackets1_16_2>(this);
        soundRewriter.registerSound(ClientboundPackets1_16_2.SOUND);
        soundRewriter.registerSound(ClientboundPackets1_16_2.SOUND_ENTITY);
        this.particleRewriter.registerLevelParticles1_13(ClientboundPackets1_16_2.LEVEL_PARTICLES, Types.DOUBLE);
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.RESOURCE_PACK, wrapper -> {
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.STRING);
            wrapper.write(Types.BOOLEAN, Via.getConfig().isForcedUse1_17ResourcePack());
            wrapper.write(Types.OPTIONAL_COMPONENT, Via.getConfig().get1_17ResourcePackPrompt());
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.MAP_ITEM_DATA, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.read((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            final int size = wrapper.read((Type<Integer>)Types.VAR_INT);
            if (size != 0) {
                wrapper.write(Types.BOOLEAN, true);
                wrapper.write(Types.VAR_INT, size);
            }
            else {
                wrapper.write(Types.BOOLEAN, false);
            }
            return;
        });
        ((Protocol<ClientboundPackets1_16_2, ClientboundPackets1_17, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.SET_TITLES, null, wrapper -> {
            final int type2 = wrapper.read((Type<Integer>)Types.VAR_INT);
            ClientboundPacketType packetType = null;
            switch (type2) {
                case 0: {
                    packetType = ClientboundPackets1_17.SET_TITLE_TEXT;
                    break;
                }
                case 1: {
                    packetType = ClientboundPackets1_17.SET_SUBTITLE_TEXT;
                    break;
                }
                case 2: {
                    packetType = ClientboundPackets1_17.SET_ACTION_BAR_TEXT;
                    break;
                }
                case 3: {
                    packetType = ClientboundPackets1_17.SET_TITLES_ANIMATION;
                    break;
                }
                case 4: {
                    packetType = ClientboundPackets1_17.CLEAR_TITLES;
                    wrapper.write(Types.BOOLEAN, false);
                    break;
                }
                case 5: {
                    packetType = ClientboundPackets1_17.CLEAR_TITLES;
                    wrapper.write(Types.BOOLEAN, true);
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Invalid title type received: " + type2);
                }
            }
            wrapper.setPacketType(packetType);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.EXPLODE, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> wrapper.write((Type<Object>)Types.VAR_INT, wrapper.read((Type<T>)Types.INT)));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_16_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_16_2.SET_DEFAULT_SPAWN_POSITION, new PacketHandlers() {
            public void register() {
                this.map(Types.BLOCK_POSITION1_14);
                this.handler(wrapper -> wrapper.write(Types.FLOAT, 0.0f));
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_17>)this).registerServerbound(ServerboundPackets1_17.CLIENT_INFORMATION, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.UNSIGNED_BYTE);
                this.map((Type<Object>)Types.VAR_INT);
                this.read(Types.BOOLEAN);
            }
        });
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_17.initialize(this);
        Types1_17.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.ITEM1_13_2).reader("vibration", ParticleType.Readers.VIBRATION);
        this.tagRewriter.addEmptyTags(RegistryType.ITEM, "minecraft:axolotl_tempt_items", "minecraft:candles", "minecraft:cluster_max_harvestables", "minecraft:copper_ores", "minecraft:freeze_immune_wearables", "minecraft:occludes_vibration_signals");
        this.tagRewriter.addEmptyTags(RegistryType.BLOCK, "minecraft:candle_cakes", "minecraft:candles", "minecraft:cave_vines", "minecraft:copper_ores", "minecraft:crystal_sound_blocks", "minecraft:deepslate_ore_replaceables", "minecraft:dripstone_replaceable_blocks", "minecraft:geode_invalid_blocks", "minecraft:lush_ground_replaceable", "minecraft:moss_replaceable", "minecraft:occludes_vibration_signals", "minecraft:small_dripleaf_placeable");
        this.tagRewriter.addEmptyTags(RegistryType.ENTITY, "minecraft:axolotl_always_hostiles", "minecraft:axolotl_hunt_targets", "minecraft:freeze_hurts_extra_types", "minecraft:freeze_immune_entity_types", "minecraft:powder_snow_walkable_mobs");
        this.tagRewriter.addEmptyTags(RegistryType.GAME_EVENT, "minecraft:ignore_vibrations_sneaking", "minecraft:vibrations");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection user) {
        this.addEntityTracker(user, new EntityTrackerBase(user, EntityTypes1_17.PLAYER));
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_16_4To1_17.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_17 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_17 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_16_2> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_16_2> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.16.2", "1.17");
    }
}
