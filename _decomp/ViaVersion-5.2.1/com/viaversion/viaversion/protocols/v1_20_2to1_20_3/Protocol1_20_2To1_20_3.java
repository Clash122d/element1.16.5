// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_2to1_20_3;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypeMap;
import com.viaversion.viaversion.api.protocol.packet.State;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.provider.SimplePacketTypesProvider;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundPackets1_20_2;
import com.viaversion.viaversion.util.ProtocolUtil;
import com.viaversion.viaversion.api.protocol.packet.provider.PacketTypesProvider;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_20_3;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_20_3;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.libs.gson.JsonElement;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundConfigurationPackets1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundConfigurationPackets1_20_2;
import java.util.BitSet;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.Via;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPackets1_20_3;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.protocols.v1_19_3to1_19_4.rewriter.CommandRewriter1_19_4;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundConfigurationPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPackets1_20_2;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPackets1_20_3;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter.EntityPacketRewriter1_20_3;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter.BlockItemPacketRewriter1_20_3;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ServerboundPacket1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ServerboundPacket1_20_2;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.packet.ClientboundPacket1_20_3;
import com.viaversion.viaversion.protocols.v1_20to1_20_2.packet.ClientboundPacket1_20_2;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_20_2To1_20_3 extends AbstractProtocol<ClientboundPacket1_20_2, ClientboundPacket1_20_3, ServerboundPacket1_20_2, ServerboundPacket1_20_3>
{
    public static final MappingData MAPPINGS;
    private final BlockItemPacketRewriter1_20_3 itemRewriter;
    private final ParticleRewriter<ClientboundPacket1_20_2> particleRewriter;
    private final EntityPacketRewriter1_20_3 entityRewriter;
    private final TagRewriter<ClientboundPacket1_20_2> tagRewriter;
    
    public Protocol1_20_2To1_20_3() {
        super(ClientboundPacket1_20_2.class, ClientboundPacket1_20_3.class, ServerboundPacket1_20_2.class, ServerboundPacket1_20_3.class);
        this.itemRewriter = new BlockItemPacketRewriter1_20_3(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPacket1_20_2>(this);
        this.entityRewriter = new EntityPacketRewriter1_20_3(this);
        this.tagRewriter = new TagRewriter<ClientboundPacket1_20_2>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_3>)this).cancelServerbound(ServerboundPackets1_20_3.CONTAINER_SLOT_STATE_CHANGED);
        this.tagRewriter.registerGeneric(ClientboundPackets1_20_2.UPDATE_TAGS);
        this.tagRewriter.registerGeneric(ClientboundConfigurationPackets1_20_2.UPDATE_TAGS);
        final SoundRewriter<ClientboundPacket1_20_2> soundRewriter = new SoundRewriter<ClientboundPacket1_20_2>(this);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_20_2.SOUND);
        soundRewriter.registerSound1_19_3(ClientboundPackets1_20_2.SOUND_ENTITY);
        new StatisticsRewriter<ClientboundPackets1_20_2>((Protocol<ClientboundPackets1_20_2, ?, ?, ?>)this).register(ClientboundPackets1_20_2.AWARD_STATS);
        new CommandRewriter1_19_4<ClientboundPackets1_20_2>((Protocol<ClientboundPackets1_20_2, ?, ?, ?>)this).registerDeclareCommands1_19(ClientboundPackets1_20_2.COMMANDS);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_SCORE, wrapper -> {
            wrapper.passthrough(Types.STRING);
            final int action = wrapper.read((Type<Integer>)Types.VAR_INT);
            final String objectiveName = wrapper.read(Types.STRING);
            if (action == 1) {
                wrapper.write(Types.OPTIONAL_STRING, objectiveName.isEmpty() ? null : objectiveName);
                wrapper.setPacketType(ClientboundPackets1_20_3.RESET_SCORE);
                return;
            }
            else {
                wrapper.write(Types.STRING, objectiveName);
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                wrapper.write(Types.OPTIONAL_TAG, null);
                wrapper.write(Types.BOOLEAN, false);
                return;
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_OBJECTIVE, wrapper -> {
            wrapper.passthrough(Types.STRING);
            final byte action2 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if (action2 == 0 || action2 == 2) {
                this.convertComponent(wrapper);
                final int render = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
                if (render == 0 && Via.getConfig().hideScoreboardNumbers()) {
                    wrapper.write(Types.BOOLEAN, true);
                    wrapper.write(Types.VAR_INT, 0);
                }
                else {
                    wrapper.write(Types.BOOLEAN, false);
                }
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_3>)this).registerServerbound(ServerboundPackets1_20_3.SET_JIGSAW_BLOCK, wrapper -> {
            wrapper.passthrough(Types.BLOCK_POSITION1_14);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough(Types.STRING);
            wrapper.read((Type<Object>)Types.VAR_INT);
            wrapper.read((Type<Object>)Types.VAR_INT);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.UPDATE_ADVANCEMENTS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    this.convertComponent(wrapper);
                    this.convertComponent(wrapper);
                    this.itemRewriter.handleItemToClient(wrapper.user(), wrapper.passthrough(Types.ITEM1_20_2));
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                for (int requirements = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array = 0; array < requirements; ++array) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.COMMAND_SUGGESTIONS, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int suggestions = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < suggestions; ++j) {
                wrapper.passthrough(Types.STRING);
                this.convertOptionalComponent(wrapper);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.MAP_ITEM_DATA, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                for (int icons = wrapper.passthrough((Type<Integer>)Types.VAR_INT), k = 0; k < icons; ++k) {
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    wrapper.passthrough((Type<Object>)Types.BYTE);
                    wrapper.passthrough((Type<Object>)Types.BYTE);
                    wrapper.passthrough((Type<Object>)Types.BYTE);
                    this.convertOptionalComponent(wrapper);
                }
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.BOSS_EVENT, wrapper -> {
            wrapper.passthrough(Types.UUID);
            final int action3 = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (action3 == 0 || action3 == 3) {
                this.convertComponent(wrapper);
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.PLAYER_CHAT, wrapper -> {
            wrapper.passthrough(Types.UUID);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.OPTIONAL_SIGNATURE_BYTES);
            wrapper.passthrough(Types.STRING);
            wrapper.passthrough((Type<Object>)Types.LONG);
            wrapper.passthrough((Type<Object>)Types.LONG);
            for (int lastSeen = wrapper.passthrough((Type<Integer>)Types.VAR_INT), l = 0; l < lastSeen; ++l) {
                final int index = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
                if (index == 0) {
                    wrapper.passthrough((Type<Object>)Types.SIGNATURE_BYTES);
                }
            }
            this.convertOptionalComponent(wrapper);
            final int filterMaskType = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (filterMaskType == 2) {
                wrapper.passthrough(Types.LONG_ARRAY_PRIMITIVE);
            }
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.convertComponent(wrapper);
            this.convertOptionalComponent(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_PLAYER_TEAM, wrapper -> {
            wrapper.passthrough(Types.STRING);
            final byte action4 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if (action4 == 0 || action4 == 2) {
                this.convertComponent(wrapper);
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                this.convertComponent(wrapper);
                this.convertComponent(wrapper);
            }
            return;
        });
        ((AbstractProtocol<ClientboundConfigurationPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundConfigurationPackets1_20_2.DISCONNECT, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.DISCONNECT, this::convertComponent);
        ((Protocol<ClientboundPackets1_20_2, ClientboundPackets1_20_3, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.RESOURCE_PACK, ClientboundPackets1_20_3.RESOURCE_PACK_PUSH, this.resourcePackHandler(ClientboundPackets1_20_3.RESOURCE_PACK_POP));
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SERVER_DATA, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_ACTION_BAR_TEXT, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_TITLE_TEXT, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SET_SUBTITLE_TEXT, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.DISGUISED_CHAT, wrapper -> {
            this.convertComponent(wrapper);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.convertComponent(wrapper);
            this.convertOptionalComponent(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.SYSTEM_CHAT, this::convertComponent);
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.OPEN_SCREEN, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final int containerTypeId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, Protocol1_20_2To1_20_3.MAPPINGS.getMenuMappings().getNewId(containerTypeId));
            this.convertComponent(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.TAB_LIST, wrapper -> {
            this.convertComponent(wrapper);
            this.convertComponent(wrapper);
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.PLAYER_COMBAT_KILL, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.handler(wrapper -> Protocol1_20_2To1_20_3.this.convertComponent(wrapper));
            }
        });
        ((AbstractProtocol<ClientboundPackets1_20_2, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_20_2.PLAYER_INFO_UPDATE, wrapper -> {
            final BitSet actions = wrapper.passthrough((Type<BitSet>)Types.PROFILE_ACTIONS_ENUM1_19_3);
            for (int entries = wrapper.passthrough((Type<Integer>)Types.VAR_INT), m = 0; m < entries; ++m) {
                wrapper.passthrough(Types.UUID);
                if (actions.get(0)) {
                    wrapper.passthrough(Types.STRING);
                    for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j2 = 0; j2 < properties; ++j2) {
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
                if (actions.get(5)) {
                    this.convertOptionalComponent(wrapper);
                }
            }
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_20_3>)this).registerServerbound(ServerboundPackets1_20_3.RESOURCE_PACK, this.resourcePackStatusHandler());
        ((AbstractProtocol<CU, CM, SM, ServerboundConfigurationPackets1_20_2>)this).registerServerbound(ServerboundConfigurationPackets1_20_2.RESOURCE_PACK, this.resourcePackStatusHandler());
        ((Protocol<ClientboundConfigurationPackets1_20_2, ClientboundConfigurationPackets1_20_3, SM, SU>)this).registerClientbound(ClientboundConfigurationPackets1_20_2.RESOURCE_PACK, ClientboundConfigurationPackets1_20_3.RESOURCE_PACK_PUSH, this.resourcePackHandler(ClientboundConfigurationPackets1_20_3.RESOURCE_PACK_POP));
    }
    
    private PacketHandler resourcePackStatusHandler() {
        return wrapper -> {
            wrapper.read(Types.UUID);
            final int action = wrapper.read((Type<Integer>)Types.VAR_INT);
            if (action == 4) {
                wrapper.cancel();
            }
            else if (action > 4) {
                wrapper.write(Types.VAR_INT, 2);
            }
            else {
                wrapper.write(Types.VAR_INT, action);
            }
        };
    }
    
    private PacketHandler resourcePackHandler(final ClientboundPacketType popType) {
        return wrapper -> {
            final PacketWrapper dropPacksPacket = wrapper.create(popType);
            dropPacksPacket.write(Types.OPTIONAL_UUID, null);
            dropPacksPacket.send(Protocol1_20_2To1_20_3.class);
            final String url = wrapper.read(Types.STRING);
            final String hash = wrapper.read(Types.STRING);
            wrapper.write(Types.UUID, UUID.nameUUIDFromBytes(url.getBytes(StandardCharsets.UTF_8)));
            wrapper.write(Types.STRING, url);
            wrapper.write(Types.STRING, hash);
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            this.convertOptionalComponent(wrapper);
        };
    }
    
    private void convertComponent(final PacketWrapper wrapper) {
        wrapper.write(Types.TAG, ComponentUtil.jsonToTag(wrapper.read(Types.COMPONENT)));
    }
    
    private void convertOptionalComponent(final PacketWrapper wrapper) {
        wrapper.write(Types.OPTIONAL_TAG, ComponentUtil.jsonToTag(wrapper.read(Types.OPTIONAL_COMPONENT)));
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_20_3.initialize(this);
        Types1_20_3.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.item(Types.ITEM1_20_2)).reader("vibration", ParticleType.Readers.VIBRATION1_20_3).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK);
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection connection) {
        this.addEntityTracker(connection, new EntityTrackerBase(connection, EntityTypes1_20_3.PLAYER));
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_20_2To1_20_3.MAPPINGS;
    }
    
    @Override
    public BlockItemPacketRewriter1_20_3 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPacket1_20_2> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public EntityPacketRewriter1_20_3 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPacket1_20_2> getTagRewriter() {
        return this.tagRewriter;
    }
    
    @Override
    protected PacketTypesProvider<ClientboundPacket1_20_2, ClientboundPacket1_20_3, ServerboundPacket1_20_2, ServerboundPacket1_20_3> createPacketTypesProvider() {
        return new SimplePacketTypesProvider<ClientboundPacket1_20_2, ClientboundPacket1_20_3, ServerboundPacket1_20_2, ServerboundPacket1_20_3>((Map<State, PacketTypeMap<ClientboundPacket1_20_2>>)ProtocolUtil.packetTypeMap(this.unmappedClientboundPacketType, ClientboundPackets1_20_2.class, ClientboundConfigurationPackets1_20_2.class), (Map<State, PacketTypeMap<ClientboundPacket1_20_3>>)ProtocolUtil.packetTypeMap(this.mappedClientboundPacketType, ClientboundPackets1_20_3.class, ClientboundConfigurationPackets1_20_3.class), (Map<State, PacketTypeMap<ServerboundPacket1_20_2>>)ProtocolUtil.packetTypeMap(this.mappedServerboundPacketType, ServerboundPackets1_20_2.class, ServerboundConfigurationPackets1_20_2.class), (Map<State, PacketTypeMap<ServerboundPacket1_20_3>>)ProtocolUtil.packetTypeMap((Class<SU>)this.unmappedServerboundPacketType, ServerboundPackets1_20_3.class, ServerboundConfigurationPackets1_20_2.class));
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.20.2", "1.20.3");
    }
}
