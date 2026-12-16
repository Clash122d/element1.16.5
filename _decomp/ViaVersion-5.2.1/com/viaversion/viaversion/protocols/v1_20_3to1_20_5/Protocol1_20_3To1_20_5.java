// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.rewriter.ParticleRewriter;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundConfigurationPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundConfigurationPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPackets1_20_5;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.rewriter.ComponentRewriter;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.ArmorTrimStorage;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_20_5;
import java.util.BitSet;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundConfigurationPackets1_20_5;
import com.viaversion.viaversion.protocols.base.ServerboundLoginPackets;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter.CommandRewriter1_19_4;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import java.util.UUID;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPackets1_20_3;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPackets1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.storage.AcknowledgedMessagesStorage;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundConfigurationPackets1_20_3;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPackets1_20_3;
import com.viaversion.viaversion.api.type.types.version.Types1_20_5;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter.ComponentRewriter1_20_5;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter.ParticleRewriter1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter.BlockItemPacketRewriter1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.rewriter.EntityPacketRewriter1_20_5;
import com.viaversion.viaversion.util.ProtocolLogger;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data.MappingData1_20_5;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ServerboundPacket1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPacket1_20_3;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPacket1_20_5;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPacket1_20_3;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_20_3To1_20_5 extends AbstractProtocol<ClientboundPacket1_20_3, ClientboundPacket1_20_5, ServerboundPacket1_20_3, ServerboundPacket1_20_5>
{
    public static final MappingData1_20_5 MAPPINGS;
    public static final ProtocolLogger LOGGER;
    public static boolean strictErrorHandling;
    private final EntityPacketRewriter1_20_5 entityRewriter;
    private final BlockItemPacketRewriter1_20_5 itemRewriter;
    private final ParticleRewriter1_20_5 particleRewriter;
    private final TagRewriter<ClientboundPacket1_20_3> tagRewriter;
    private final ComponentRewriter1_20_5<ClientboundPacket1_20_3> componentRewriter;
    
    public Protocol1_20_3To1_20_5() {
        super(ClientboundPacket1_20_3.class, ClientboundPacket1_20_5.class, ServerboundPacket1_20_3.class, ServerboundPacket1_20_5.class);
        this.entityRewriter = new EntityPacketRewriter1_20_5(this);
        this.itemRewriter = new BlockItemPacketRewriter1_20_5(this);
        this.particleRewriter = new ParticleRewriter1_20_5(this);
        this.tagRewriter = new TagRewriter<ClientboundPacket1_20_3>(this);
        this.componentRewriter = new ComponentRewriter1_20_5<ClientboundPacket1_20_3>(this, Types1_20_5.STRUCTURED_DATA);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        this.tagRewriter.registerGeneric(ClientboundPackets1_20_3.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_20_3.UPDATE_TAGS);
        final SoundRewriter<ClientboundPacket1_20_3> soundRewriter = new SoundRewriter<ClientboundPacket1_20_3>(this);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_20_3.SOUND);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_20_3.SOUND_ENTITY);
        new StatisticsRewriter<ClientboundPackets1_20_3>((Protocol<ClientboundPackets1_20_3, ?, ?, ?>)this).register(ClientboundPackets1_20_3.AWARD_STATS);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.SYSTEM_CHAT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.DISGUISED_CHAT);
        this.componentRewriter.registerPlayerCombatKill1_20(ClientboundPackets1_20_3.PLAYER_COMBAT_KILL);
        this.componentRewriter.registerOpenScreen(ClientboundPackets1_20_3.OPEN_SCREEN);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.SET_ACTION_BAR_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.SET_TITLE_TEXT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.SET_SUBTITLE_TEXT);
        this.componentRewriter.registerBossEvent(ClientboundPackets1_20_3.BOSS_EVENT);
        this.componentRewriter.registerComponentPacket(ClientboundPackets1_20_3.DISCONNECT);
        this.componentRewriter.registerTabList(ClientboundPackets1_20_3.TAB_LIST);
        this.componentRewriter.registerPlayerInfoUpdate1_20_3(ClientboundPackets1_20_3.PLAYER_INFO_UPDATE);
        this.componentRewriter.registerPing();
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.HELLO, wrapper -> {
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
            wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
            wrapper.write(Types.BOOLEAN, true);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_3.SERVER_DATA, wrapper -> {
            wrapper.passthrough(Types.TAG);
            wrapper.passthrough(Types.OPTIONAL_BYTE_ARRAY_PRIMITIVE);
            final boolean enforcesSecureChat = wrapper.read((Type<Boolean>)Types.BOOLEAN);
            final AcknowledgedMessagesStorage storage = wrapper.user().get(AcknowledgedMessagesStorage.class);
            storage.setSecureChatEnforced(enforcesSecureChat);
            if (enforcesSecureChat) {
                storage.sendQueuedChatSession(wrapper);
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).registerServerbound(ServerboundPackets1_20_5.CHAT, wrapper -> {
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough((Type<Object>)Types.LONG);
            final AcknowledgedMessagesStorage storage2 = wrapper.user().get(AcknowledgedMessagesStorage.class);
            final long salt = wrapper.read((Type<Long>)Types.LONG);
            final byte[] signature = wrapper.read((Type<byte[]>)Types.OPTIONAL_SIGNATURE_BYTES);
            if (storage2.isSecureChatEnforced()) {
                wrapper.write(Types.LONG, salt);
                wrapper.write(Types.OPTIONAL_SIGNATURE_BYTES, signature);
            }
            else {
                wrapper.write(Types.LONG, 0L);
                wrapper.write((Type<Object>)Types.OPTIONAL_SIGNATURE_BYTES, null);
            }
            this.fixChatAck(wrapper, storage2);
            return;
        });
        ((Protocol<CU, CM, ServerboundPackets1_20_3, ServerboundPackets1_20_5>)this).registerServerbound(ServerboundPackets1_20_5.CHAT_COMMAND_SIGNED, ServerboundPackets1_20_3.CHAT_COMMAND, wrapper -> {
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough((Type<Object>)Types.LONG);
            final AcknowledgedMessagesStorage storage3 = wrapper.user().get(AcknowledgedMessagesStorage.class);
            final long salt2 = wrapper.read((Type<Long>)Types.LONG);
            final int signatures = wrapper.read((Type<Integer>)Types.VAR_INT);
            if (storage3.isSecureChatEnforced()) {
                wrapper.write(Types.LONG, salt2);
                wrapper.write(Types.VAR_INT, signatures);
                for (int i = 0; i < signatures; ++i) {
                    wrapper.passthrough(Types.STRING);
                    wrapper.passthrough((Type<Object>)Types.SIGNATURE_BYTES);
                }
            }
            else {
                wrapper.write(Types.LONG, 0L);
                wrapper.write(Types.VAR_INT, 0);
                for (int j = 0; j < signatures; ++j) {
                    wrapper.read(Types.STRING);
                    wrapper.read((Type<Object>)Types.SIGNATURE_BYTES);
                }
            }
            this.fixChatAck(wrapper, storage3);
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).registerServerbound(ServerboundPackets1_20_5.CHAT_ACK, wrapper -> {
            final int offset = wrapper.read((Type<Integer>)Types.VAR_INT);
            final int fixedOffset = wrapper.user().get(AcknowledgedMessagesStorage.class).accumulateAckCount(offset);
            if (fixedOffset > 0) {
                wrapper.write(Types.VAR_INT, fixedOffset);
            }
            else {
                wrapper.cancel();
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).registerServerbound(ServerboundPackets1_20_5.CHAT_COMMAND, wrapper -> {
            wrapper.passthrough(Types.STRING);
            wrapper.write(Types.LONG, System.currentTimeMillis());
            wrapper.write(Types.LONG, 0L);
            wrapper.write(Types.VAR_INT, 0);
            this.writeSpoofedChatAck(wrapper, wrapper.user().get(AcknowledgedMessagesStorage.class));
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).registerServerbound(ServerboundPackets1_20_5.CHAT_SESSION_UPDATE, wrapper -> {
            final AcknowledgedMessagesStorage storage4 = wrapper.user().get(AcknowledgedMessagesStorage.class);
            if (storage4.secureChatEnforced() != null && storage4.secureChatEnforced()) {
                return;
            }
            else {
                final UUID sessionId = wrapper.read(Types.UUID);
                final ProfileKey profileKey = wrapper.read(Types.PROFILE_KEY);
                storage4.queueChatSession(sessionId, profileKey);
                wrapper.cancel();
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_3, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_3.START_CONFIGURATION, wrapper -> wrapper.user().put(new AcknowledgedMessagesStorage()));
        new CommandRewriter1_19_4<ClientboundPackets1_20_3>((Protocol<ClientboundPackets1_20_3, ?, ?, ?>)this).registerDeclareCommands1_19(ClientboundPackets1_20_3.COMMANDS);
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.LOGIN_FINISHED, wrapper -> {
            wrapper.passthrough(Types.UUID);
            wrapper.passthrough(Types.STRING);
            for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < properties; ++k) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
            }
            wrapper.write(Types.BOOLEAN, Protocol1_20_3To1_20_5.strictErrorHandling);
            return;
        });
        this.cancelServerbound(State.LOGIN, ServerboundLoginPackets.COOKIE_RESPONSE.getId());
        ((AbstractProtocol<CU, CM, SM, ServerboundConfigurationPackets1_20_5>)this).cancelServerbound(ServerboundConfigurationPackets1_20_5.COOKIE_RESPONSE);
        ((AbstractProtocol<CU, CM, SM, ServerboundConfigurationPackets1_20_5>)this).cancelServerbound(ServerboundConfigurationPackets1_20_5.SELECT_KNOWN_PACKS);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).cancelServerbound(ServerboundPackets1_20_5.COOKIE_RESPONSE);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_5>)this).cancelServerbound(ServerboundPackets1_20_5.DEBUG_SAMPLE_SUBSCRIPTION);
    }
    
    private void fixChatAck(final PacketWrapper wrapper, final AcknowledgedMessagesStorage storage) {
        final int offset = wrapper.read((Type<Integer>)Types.VAR_INT);
        final BitSet acknowledged = wrapper.read((Type<BitSet>)Types.ACKNOWLEDGED_BIT_SET);
        final int fixedOffset = storage.updateFromMessage(offset, acknowledged);
        wrapper.write(Types.VAR_INT, fixedOffset);
        wrapper.write(Types.ACKNOWLEDGED_BIT_SET, acknowledged);
    }
    
    private void writeSpoofedChatAck(final PacketWrapper wrapper, final AcknowledgedMessagesStorage storage) {
        wrapper.write(Types.VAR_INT, 0);
        wrapper.write(Types.ACKNOWLEDGED_BIT_SET, storage.createSpoofedAck());
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_20_5.initialize(this);
        Types1_20_5.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("dust_pillar", ParticleType.Readers.BLOCK).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.item(Types1_20_5.ITEM)).reader("vibration", ParticleType.Readers.VIBRATION1_20_3).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK).reader("entity_effect", ParticleType.Readers.COLOR);
        Types1_20_5.STRUCTURED_DATA.filler(this).add(StructuredDataKey.CUSTOM_DATA).add(StructuredDataKey.MAX_STACK_SIZE).add(StructuredDataKey.MAX_DAMAGE).add(StructuredDataKey.DAMAGE).add(StructuredDataKey.UNBREAKABLE).add(StructuredDataKey.RARITY).add(StructuredDataKey.HIDE_TOOLTIP).add(StructuredDataKey.FOOD1_20_5).add(StructuredDataKey.FIRE_RESISTANT).add(StructuredDataKey.CUSTOM_NAME).add(StructuredDataKey.LORE).add(StructuredDataKey.ENCHANTMENTS).add(StructuredDataKey.CAN_PLACE_ON).add(StructuredDataKey.CAN_BREAK).add(StructuredDataKey.ATTRIBUTE_MODIFIERS1_20_5).add(StructuredDataKey.CUSTOM_MODEL_DATA1_20_5).add(StructuredDataKey.HIDE_ADDITIONAL_TOOLTIP).add(StructuredDataKey.REPAIR_COST).add(StructuredDataKey.CREATIVE_SLOT_LOCK).add(StructuredDataKey.ENCHANTMENT_GLINT_OVERRIDE).add(StructuredDataKey.INTANGIBLE_PROJECTILE).add(StructuredDataKey.STORED_ENCHANTMENTS).add(StructuredDataKey.DYED_COLOR).add(StructuredDataKey.MAP_COLOR).add(StructuredDataKey.MAP_ID).add(StructuredDataKey.MAP_DECORATIONS).add(StructuredDataKey.MAP_POST_PROCESSING).add(StructuredDataKey.CHARGED_PROJECTILES1_20_5).add(StructuredDataKey.BUNDLE_CONTENTS1_20_5).add(StructuredDataKey.POTION_CONTENTS1_20_5).add(StructuredDataKey.SUSPICIOUS_STEW_EFFECTS).add(StructuredDataKey.WRITABLE_BOOK_CONTENT).add(StructuredDataKey.WRITTEN_BOOK_CONTENT).add(StructuredDataKey.TRIM1_20_5).add(StructuredDataKey.DEBUG_STICK_STATE).add(StructuredDataKey.ENTITY_DATA).add(StructuredDataKey.BUCKET_ENTITY_DATA).add(StructuredDataKey.BLOCK_ENTITY_DATA).add(StructuredDataKey.INSTRUMENT1_20_5).add(StructuredDataKey.RECIPES).add(StructuredDataKey.LODESTONE_TRACKER).add(StructuredDataKey.FIREWORK_EXPLOSION).add(StructuredDataKey.FIREWORKS).add(StructuredDataKey.PROFILE).add(StructuredDataKey.NOTE_BLOCK_SOUND).add(StructuredDataKey.BANNER_PATTERNS).add(StructuredDataKey.BASE_COLOR).add(StructuredDataKey.POT_DECORATIONS).add(StructuredDataKey.CONTAINER1_20_5).add(StructuredDataKey.BLOCK_STATE).add(StructuredDataKey.BEES).add(StructuredDataKey.LOCK).add(StructuredDataKey.CONTAINER_LOOT).add(StructuredDataKey.TOOL).add(StructuredDataKey.ITEM_NAME).add(StructuredDataKey.OMINOUS_BOTTLE_AMPLIFIER);
        this.tagRewriter.renameTag(RegistryType.ITEM, "minecraft:axolotl_tempt_items", "minecraft:axolotl_food");
        this.tagRewriter.removeTag(RegistryType.ITEM, "minecraft:tools");
        this.tagRewriter.addEmptyTags(RegistryType.BLOCK, "minecraft:badlands_terracotta");
        this.tagRewriter.addEmptyTags(RegistryType.ITEM, "minecraft:enchantable/mace");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_20_5.PLAYER));
        connection.put(new AcknowledgedMessagesStorage());
        connection.put(new ArmorTrimStorage());
    }
    
    @Override
    public MappingData1_20_5 getMappingData() {
        return Protocol1_20_3To1_20_5.MAPPINGS;
    }
    
    @Override
    public ProtocolLogger getLogger() {
        return Protocol1_20_3To1_20_5.LOGGER;
    }
    
    @Override
    public EntityPacketRewriter1_20_5 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public BlockItemPacketRewriter1_20_5 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter1_20_5 getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPacket1_20_3> getTagRewriter() {
        return this.tagRewriter;
    }
    
    @Override
    public ComponentRewriter<ClientboundPacket1_20_3> getComponentRewriter() {
        return this.componentRewriter;
    }
    
    @Override
    protected PacketTypesProvider<ClientboundPacket1_20_3, ClientboundPacket1_20_5, ServerboundPacket1_20_3, ServerboundPacket1_20_5> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_20_3, ClientboundPacket1_20_5, ServerboundPacket1_20_3, ServerboundPacket1_20_5>((Map<State, PacketTypeMap<ClientboundPacket1_20_3>>)ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_20_3.class, ClientboundConfigurationPackets1_20_3.class), (Map<State, PacketTypeMap<ClientboundPacket1_20_5>>)ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_20_5.class, ClientboundConfigurationPackets1_20_5.class), (Map<State, PacketTypeMap<ServerboundPacket1_20_3>>)ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_20_3.class, ServerboundConfigurationPackets1_20_2.class), (Map<State, PacketTypeMap<ServerboundPacket1_20_5>>)ProtocolUtil.packetTypeMap((Class<SU>)this.unmappedServerboundPacketType, ServerboundPackets1_20_5.class, ServerboundConfigurationPackets1_20_5.class));
    }
    
    static {
        MAPPINGS = new MappingData1_20_5();
        LOGGER = new ProtocolLogger(Protocol1_20_3To1_20_5.class);
        Protocol1_20_3To1_20_5.strictErrorHandling = System.getProperty("viaversion.strict-error-handling1_20_5", "true").equalsIgnoreCase("true");
    }
}
