// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.rewriter.ParticleRewriter;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPackets1_21_2;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.rewriter.ComponentRewriter;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.ChunkLoadTracker;
import com.viaversion.viaversion.api.protocol.version.ProtocolVersion;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.GroundFlagTracker;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.EntityTracker1_21_2;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_21_2;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.PlayerPositionStorage;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.storage.BundleStateTracker;
import com.viaversion.nbt.tag.Tag;
import java.util.BitSet;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundConfigurationPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPackets1_21_2;
import com.viaversion.viaversion.rewriter.AttributeRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundConfigurationPackets1_21;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPackets1_21;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter.ComponentRewriter1_21_2;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter.ParticleRewriter1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter.BlockItemPacketRewriter1_21_2;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter.EntityPacketRewriter1_21_2;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ServerboundPacket1_21_2;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPacket1_20_5;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.packet.ClientboundPacket1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_21To1_21_2 extends AbstractProtocol<ClientboundPacket1_21, ClientboundPacket1_21_2, ServerboundPacket1_20_5, ServerboundPacket1_21_2>
{
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_21_2 entityRewriter;
    private final BlockItemPacketRewriter1_21_2 itemRewriter;
    private final ParticleRewriter1_21_2 particleRewriter;
    private final TagRewriter<ClientboundPacket1_21> tagRewriter;
    private final ComponentRewriter1_21_2 componentRewriter;
    private final SoundRewriter<ClientboundPacket1_21> soundRewriter;
    
    public Protocol1_21To1_21_2() {
        super(ClientboundPacket1_21.class, ClientboundPacket1_21_2.class, ServerboundPacket1_20_5.class, ServerboundPacket1_21_2.class);
        this.entityRewriter = new EntityPacketRewriter1_21_2(this);
        this.itemRewriter = new BlockItemPacketRewriter1_21_2(this);
        this.particleRewriter = new ParticleRewriter1_21_2(this);
        this.tagRewriter = new TagRewriter<ClientboundPacket1_21>(this);
        this.componentRewriter = new ComponentRewriter1_21_2(this);
        this.soundRewriter = new SoundRewriter<ClientboundPacket1_21>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        this.tagRewriter.registerGeneric(ClientboundPackets1_21.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_21.UPDATE_TAGS);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerOpenScreen(ClientboundPackets1_21.OPEN_SCREEN);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.SET_ACTION_BAR_TEXT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.SET_TITLE_TEXT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.SET_SUBTITLE_TEXT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerBossEvent(ClientboundPackets1_21.BOSS_EVENT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.DISCONNECT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerTabList(ClientboundPackets1_21.TAB_LIST);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerPlayerCombatKill1_20(ClientboundPackets1_21.PLAYER_COMBAT_KILL);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.SYSTEM_CHAT);
        ((com.viaversion.viaversion.rewriter.ComponentRewriter<ClientboundPackets1_21>)this.componentRewriter).registerComponentPacket(ClientboundPackets1_21.DISGUISED_CHAT);
        this.componentRewriter.registerPing();
        ((com.viaversion.viaversion.rewriter.ParticleRewriter<ClientboundPackets1_21>)this.particleRewriter).registerLevelParticles1_20_5(ClientboundPackets1_21.LEVEL_PARTICLES);
        this.soundRewriter.registerSound1_19_3(ClientboundPackets1_21.SOUND);
        this.soundRewriter.registerSound1_19_3(ClientboundPackets1_21.SOUND_ENTITY);
        new StatisticsRewriter<ClientboundPackets1_21>((Protocol<ClientboundPackets1_21, ?, ?, ?>)this).register(ClientboundPackets1_21.AWARD_STATS);
        new AttributeRewriter<ClientboundPackets1_21>((Protocol<ClientboundPackets1_21, ?, ?, ?>)this).register1_21(ClientboundPackets1_21.UPDATE_ATTRIBUTES);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this).registerServerbound(ServerboundPackets1_21_2.CLIENT_INFORMATION, this::clientInformation);
        ((AbstractProtocol<CU, CM, SM, ServerboundConfigurationPackets1_20_5>)this).registerServerbound(ServerboundConfigurationPackets1_20_5.CLIENT_INFORMATION, this::clientInformation);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this).cancelServerbound(ServerboundPackets1_21_2.BUNDLE_ITEM_SELECTED);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this).cancelServerbound(ServerboundPackets1_21_2.CLIENT_TICK_END);
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.LOGIN_FINISHED, wrapper -> {
            wrapper.passthrough(Types.UUID);
            wrapper.passthrough(Types.STRING);
            for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < properties; ++i) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
            }
            wrapper.read((Type<Object>)Types.BOOLEAN);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_21.SET_TIME, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.LONG);
            long dayTime = wrapper.read((Type<Long>)Types.LONG);
            boolean doDaylightCycle = true;
            if (dayTime < 0L) {
                dayTime = -dayTime;
                doDaylightCycle = false;
            }
            wrapper.write(Types.LONG, dayTime);
            wrapper.write(Types.BOOLEAN, doDaylightCycle);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_21.PLAYER_INFO_UPDATE, wrapper -> {
            final BitSet actions = wrapper.passthroughAndMap(Types.PROFILE_ACTIONS_ENUM1_19_3, (Type<BitSet>)Types.PROFILE_ACTIONS_ENUM1_21_2);
            if (!actions.get(5)) {
                return;
            }
            else {
                for (int entries = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < entries; ++j) {
                    wrapper.passthrough(Types.UUID);
                    if (actions.get(0)) {
                        wrapper.passthrough(Types.STRING);
                        for (int properties2 = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < properties2; ++k) {
                            wrapper.passthrough(Types.STRING);
                            wrapper.passthrough(Types.STRING);
                            wrapper.passthrough(Types.OPTIONAL_STRING);
                        }
                    }
                    if (actions.get(1) && wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                        wrapper.passthrough(Types.UUID);
                        wrapper.passthrough(Types.PROFILE_KEY);
                    }
                    if (actions.get(2)) {
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    }
                    if (actions.get(3)) {
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    }
                    if (actions.get(4)) {
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    }
                    this.componentRewriter.processTag(wrapper.user(), wrapper.passthrough(Types.OPTIONAL_TAG));
                }
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_21, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_21.BUNDLE_DELIMITER, wrapper -> wrapper.user().get(BundleStateTracker.class).toggleBundling());
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_21_2>)this).registerServerbound(ServerboundPackets1_21_2.PONG, wrapper -> {
            final int id = wrapper.passthrough((Type<Integer>)Types.INT);
            final PlayerPositionStorage playerPositionStorage = wrapper.user().get(PlayerPositionStorage.class);
            if (playerPositionStorage != null && playerPositionStorage.checkPong(id)) {
                wrapper.cancel();
            }
        });
    }
    
    private void clientInformation(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        wrapper.passthrough((Type<Object>)Types.BYTE);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
        wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
        wrapper.read((Type<Object>)Types.VAR_INT);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_21_2.initialize(this);
        Types1_21_2.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust_pillar", ParticleType.Readers.BLOCK).reader("falling_dust", ParticleType.Readers.BLOCK).reader("block_crumble", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST1_21_2).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION1_21_2).reader("vibration", ParticleType.Readers.VIBRATION1_20_3).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK).reader("entity_effect", ParticleType.Readers.COLOR).reader("trail", ParticleType.Readers.TRAIL1_21_2).reader("item", ParticleType.Readers.item(Types1_21_2.ITEM));
        Types1_21_2.STRUCTURED_DATA.filler(this).add(StructuredDataKey.CUSTOM_DATA, StructuredDataKey.MAX_STACK_SIZE, StructuredDataKey.MAX_DAMAGE, StructuredDataKey.UNBREAKABLE, StructuredDataKey.RARITY, StructuredDataKey.HIDE_TOOLTIP, StructuredDataKey.DAMAGE_RESISTANT, StructuredDataKey.CUSTOM_NAME, StructuredDataKey.LORE, StructuredDataKey.ENCHANTMENTS, StructuredDataKey.CAN_PLACE_ON, StructuredDataKey.CAN_BREAK, StructuredDataKey.CUSTOM_MODEL_DATA1_20_5, StructuredDataKey.HIDE_ADDITIONAL_TOOLTIP, StructuredDataKey.REPAIR_COST, StructuredDataKey.CREATIVE_SLOT_LOCK, StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE, StructuredDataKey.INTANGIBLE_PROJECTILE, StructuredDataKey.STORED_ENCHANTMENTS, StructuredDataKey.DYED_COLOR, StructuredDataKey.MAP_COLOR, StructuredDataKey.MAP_ID, StructuredDataKey.MAP_DECORATIONS, StructuredDataKey.MAP_POST_PROCESSING, StructuredDataKey.POTION_CONTENTS1_21_2, StructuredDataKey.SUSPICIOUS_STEW_EFFECTS, StructuredDataKey.WRITABLE_BOOK_CONTENT, StructuredDataKey.WRITTEN_BOOK_CONTENT, StructuredDataKey.TRIM1_21_2, StructuredDataKey.DEBUG_STICK_STATE, StructuredDataKey.ENTITY_DATA, StructuredDataKey.BUCKET_ENTITY_DATA, StructuredDataKey.BLOCK_ENTITY_DATA, StructuredDataKey.INSTRUMENT1_21_2, StructuredDataKey.RECIPES, StructuredDataKey.LODESTONE_TRACKER, StructuredDataKey.FIREWORK_EXPLOSION, StructuredDataKey.FIREWORKS, StructuredDataKey.PROFILE, StructuredDataKey.NOTE_BLOCK_SOUND, StructuredDataKey.BANNER_PATTERNS, StructuredDataKey.BASE_COLOR, StructuredDataKey.POT_DECORATIONS, StructuredDataKey.BLOCK_STATE, StructuredDataKey.BEES, StructuredDataKey.LOCK, StructuredDataKey.CONTAINER_LOOT, StructuredDataKey.TOOL, StructuredDataKey.ITEM_NAME, StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER, StructuredDataKey.FOOD1_21_2, StructuredDataKey.JUKEBOX_PLAYABLE, StructuredDataKey.ATTRIBUTE_MODIFIERS1_21, StructuredDataKey.REPAIRABLE, StructuredDataKey.ENCHANTABLE, StructuredDataKey.CONSUMABLE1_21_2, StructuredDataKey.USE_COOLDOWN, StructuredDataKey.DAMAGE, StructuredDataKey.EQUIPPABLE, StructuredDataKey.ITEM_MODEL, StructuredDataKey.GLIDER, StructuredDataKey.TOOLTIP_STYLE, StructuredDataKey.DEATH_PROTECTION, StructuredDataKey.CHARGED_PROJECTILES1_21_2, StructuredDataKey.BUNDLE_CONTENTS1_21_2, StructuredDataKey.CONTAINER1_21_2, StructuredDataKey.USE_REMAINDER1_21_2);
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTracker1_21_2(connection));
        connection.put(new BundleStateTracker());
        connection.put(new GroundFlagTracker());
        final ProtocolVersion protocolVersion = connection.getProtocolInfo().protocolVersion();
        if (protocolVersion.olderThan(ProtocolVersion.v1_21_4)) {
            connection.put(new PlayerPositionStorage());
        }
        if (protocolVersion.equals(ProtocolVersion.v1_21_2)) {
            connection.put(new ChunkLoadTracker());
        }
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_21To1_21_2.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_21_2 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public BlockItemPacketRewriter1_21_2 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter1_21_2 getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPacket1_21> getTagRewriter() {
        return this.tagRewriter;
    }
    
    @Override
    public ComponentRewriter getComponentRewriter() {
        return this.componentRewriter;
    }
    
    public SoundRewriter<ClientboundPacket1_21> getSoundRewriter() {
        return this.soundRewriter;
    }
    
    @Override
    protected PacketTypesProvider<ClientboundPacket1_21, ClientboundPacket1_21_2, ServerboundPacket1_20_5, ServerboundPacket1_21_2> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_21, ClientboundPacket1_21_2, ServerboundPacket1_20_5, ServerboundPacket1_21_2>((Map<State, PacketTypeMap<ClientboundPacket1_21>>)ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_21.class, ClientboundConfigurationPackets1_21.class), (Map<State, PacketTypeMap<ClientboundPacket1_21_2>>)ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_21_2.class, ClientboundConfigurationPackets1_21.class), (Map<State, PacketTypeMap<ServerboundPacket1_20_5>>)ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_20_5.class, ServerboundConfigurationPackets1_20_5.class), (Map<State, PacketTypeMap<ServerboundPacket1_21_2>>)ProtocolUtil.packetTypeMap((Class<SU>)this.unmappedServerboundPacketType, ServerboundPackets1_21_2.class, ServerboundConfigurationPackets1_20_5.class));
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.21", "1.21.2");
    }
}
