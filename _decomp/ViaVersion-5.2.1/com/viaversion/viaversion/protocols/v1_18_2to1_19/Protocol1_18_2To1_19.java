// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_18_2to1_19;

import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.storage.SequenceStorage;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.storage.DimensionRegistryStorage;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.provider.AckSequenceProvider;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_19;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.protocols.base.ServerboundLoginPackets;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.storage.NonceStorage1_19;
import com.viaversion.viaversion.util.CipherUtil;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.rewriter.CommandRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter.WorldPacketRewriter1_19;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter.ItemPacketRewriter1_19;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.rewriter.EntityPacketRewriter1_19;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.data.MappingData1_19;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_16_4to1_17.packet.ServerboundPackets1_17;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ClientboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_17_1to1_18.packet.ClientboundPackets1_18;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_18_2To1_19 extends AbstractProtocol<ClientboundPackets1_18, ClientboundPackets1_19, ServerboundPackets1_17, ServerboundPackets1_19>
{
    public static final MappingData1_19 MAPPINGS;
    private final EntityPacketRewriter1_19 entityRewriter;
    private final ItemPacketRewriter1_19 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_18> particleRewriter;
    private final TagRewriter<ClientboundPackets1_18> tagRewriter;
    
    public Protocol1_18_2To1_19() {
        super(ClientboundPackets1_18.class, ClientboundPackets1_19.class, ServerboundPackets1_17.class, ServerboundPackets1_19.class);
        this.entityRewriter = new EntityPacketRewriter1_19(this);
        this.itemRewriter = new ItemPacketRewriter1_19(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_18>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_18>(this);
    }
    
    public static boolean isTextComponentNull(final JsonElement element) {
        return element == null || element.isJsonNull() || (element.isJsonArray() && element.getAsJsonArray().isEmpty());
    }
    
    public static JsonElement mapTextComponentIfNull(final JsonElement component) {
        if (!isTextComponentNull(component)) {
            return component;
        }
        return ComponentUtil.emptyJsonComponent();
    }
    
    @Override
    protected void registerPackets() {
        this.tagRewriter.registerGeneric(ClientboundPackets1_18.UPDATE_TAGS);
        this.entityRewriter.register();
        this.itemRewriter.register();
        WorldPacketRewriter1_19.register(this);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).cancelClientbound(ClientboundPackets1_18.ADD_VIBRATION_SIGNAL);
        final SoundRewriter<ClientboundPackets1_18> soundRewriter = new SoundRewriter<ClientboundPackets1_18>(this);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SOUND, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> wrapper.write(Types.LONG, Protocol1_18_2To1_19.randomLong()));
                this.handler(soundRewriter.getSoundHandler());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SOUND_ENTITY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> wrapper.write(Types.LONG, Protocol1_18_2To1_19.randomLong()));
                this.handler(soundRewriter.getSoundHandler());
            }
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.CUSTOM_SOUND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.VAR_INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.FLOAT);
                this.map((Type<Object>)Types.FLOAT);
                this.handler(wrapper -> wrapper.write(Types.LONG, Protocol1_18_2To1_19.randomLong()));
            }
        });
        new StatisticsRewriter<ClientboundPackets1_18>(this).register(ClientboundPackets1_18.AWARD_STATS);
        final PacketHandler singleNullTextComponentMapper = wrapper -> wrapper.write(Types.COMPONENT, mapTextComponentIfNull(wrapper.read(Types.COMPONENT)));
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SET_TITLE_TEXT, singleNullTextComponentMapper);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SET_SUBTITLE_TEXT, singleNullTextComponentMapper);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SET_ACTION_BAR_TEXT, singleNullTextComponentMapper);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SET_OBJECTIVE, wrapper -> {
            wrapper.passthrough(Types.STRING);
            final byte action = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if (action == 0 || action == 2) {
                wrapper.write(Types.COMPONENT, mapTextComponentIfNull(wrapper.read(Types.COMPONENT)));
            }
            return;
        });
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.SET_PLAYER_TEAM, wrapper -> {
            wrapper.passthrough(Types.STRING);
            final byte action2 = wrapper.passthrough((Type<Byte>)Types.BYTE);
            if (action2 == 0 || action2 == 2) {
                wrapper.write(Types.COMPONENT, mapTextComponentIfNull(wrapper.read(Types.COMPONENT)));
                wrapper.passthrough((Type<Object>)Types.BYTE);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                wrapper.write(Types.COMPONENT, mapTextComponentIfNull(wrapper.read(Types.COMPONENT)));
                wrapper.write(Types.COMPONENT, mapTextComponentIfNull(wrapper.read(Types.COMPONENT)));
            }
            return;
        });
        final CommandRewriter<ClientboundPackets1_18> commandRewriter = new CommandRewriter<ClientboundPackets1_18>(this);
        ((AbstractProtocol<ClientboundPackets1_18, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_18.COMMANDS, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final byte flags = wrapper.passthrough((Type<Byte>)Types.BYTE);
                wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE);
                if ((flags & 0x8) != 0x0) {
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                }
                final int nodeType = flags & 0x3;
                if (nodeType == 1 || nodeType == 2) {
                    wrapper.passthrough(Types.STRING);
                }
                if (nodeType == 2) {
                    final String argumentType = wrapper.read(Types.STRING);
                    final int argumentTypeId = Protocol1_18_2To1_19.MAPPINGS.getArgumentTypeMappings().mappedId(argumentType);
                    if (argumentTypeId == -1) {
                        this.getLogger().warning("Unknown command argument type: " + argumentType);
                    }
                    wrapper.write(Types.VAR_INT, argumentTypeId);
                    commandRewriter.handleArgument(wrapper, argumentType);
                    if ((flags & 0x10) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                }
            }
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            return;
        });
        ((Protocol<ClientboundPackets1_18, ClientboundPackets1_19, SM, SU>)this).registerClientbound(ClientboundPackets1_18.CHAT, ClientboundPackets1_19.SYSTEM_CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.COMPONENT);
                this.handler(wrapper -> {
                    final int type = wrapper.read((Type<Byte>)Types.BYTE);
                    wrapper.write(Types.VAR_INT, (type == 0) ? 1 : type);
                    return;
                });
                this.read(Types.UUID);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)this).registerServerbound(ServerboundPackets1_19.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.read(Types.LONG);
                this.read(Types.LONG);
                this.read(Types.BYTE_ARRAY_PRIMITIVE);
                this.read(Types.BOOLEAN);
            }
        });
        ((Protocol<CU, CM, ServerboundPackets1_17, ServerboundPackets1_19>)this).registerServerbound(ServerboundPackets1_19.CHAT_COMMAND, ServerboundPackets1_17.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.read(Types.LONG);
                this.read(Types.LONG);
                this.handler(wrapper -> {
                    final String command = wrapper.get(Types.STRING, 0);
                    wrapper.set(Types.STRING, 0, "/" + command);
                    for (int signatures = wrapper.read((Type<Integer>)Types.VAR_INT), i = 0; i < signatures; ++i) {
                        wrapper.read(Types.STRING);
                        wrapper.read(Types.BYTE_ARRAY_PRIMITIVE);
                    }
                    return;
                });
                this.read(Types.BOOLEAN);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19>)this).cancelServerbound(ServerboundPackets1_19.CHAT_PREVIEW);
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.LOGIN_FINISHED, new PacketHandlers() {
            public void register() {
                this.map(Types.UUID);
                this.map(Types.STRING);
                this.create(Types.VAR_INT, 0);
            }
        });
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final byte[] publicKey = wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
                    final byte[] nonce = wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
                    wrapper.user().put(new NonceStorage1_19(CipherUtil.encryptNonce(publicKey, nonce)));
                });
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.read(Types.OPTIONAL_PROFILE_KEY);
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.ENCRYPTION_KEY, new PacketHandlers() {
            public void register() {
                this.map(Types.BYTE_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    if (wrapper.read((Type<Boolean>)Types.BOOLEAN)) {
                        wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
                    }
                    else {
                        final NonceStorage1_19 nonceStorage = wrapper.user().remove(NonceStorage1_19.class);
                        if (nonceStorage == null) {
                            throw new IllegalArgumentException("Server sent nonce is missing");
                        }
                        else {
                            wrapper.read((Type<Object>)Types.LONG);
                            wrapper.read(Types.BYTE_ARRAY_PRIMITIVE);
                            wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, nonceStorage.nonce());
                        }
                    }
                });
            }
        });
    }
    
    private static long randomLong() {
        return ThreadLocalRandom.current().nextLong();
    }
    
    @Override
    protected void onMappingDataLoaded() {
        Types1_19.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.ITEM1_13_2).reader("vibration", ParticleType.Readers.VIBRATION1_19).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK);
        EntityTypes1_19.initialize(this);
        this.tagRewriter.removeTag(RegistryType.ITEM, "minecraft:occludes_vibration_signals");
        this.tagRewriter.renameTag(RegistryType.ITEM, "minecraft:carpets", "minecraft:wool_carpets");
        this.tagRewriter.renameTag(RegistryType.BLOCK, "minecraft:carpets", "minecraft:wool_carpets");
        this.tagRewriter.renameTag(RegistryType.BLOCK, "minecraft:polar_bears_spawnable_on_in_frozen_ocean", "minecraft:polar_bears_spawnable_on_alternate");
        this.tagRewriter.addEmptyTags(RegistryType.ITEM, "minecraft:chest_boats", "minecraft:dampens_vibrations", "minecraft:mangrove_logs", "minecraft:overworld_natural_logs");
        this.tagRewriter.addEmptyTags(RegistryType.BLOCK, "minecraft:ancient_city_replaceable", "minecraft:convertable_to_mud", "minecraft:dampens_vibrations", "minecraft:frog_prefer_jump_to", "minecraft:frogs_spawnable_on", "minecraft:mangrove_logs", "minecraft:mangrove_logs_can_grow_through", "minecraft:mangrove_roots_can_grow_through", "minecraft:nether_carver_replaceables", "minecraft:overworld_carver_replaceables", "minecraft:overworld_natural_logs", "minecraft:sculk_replaceable", "minecraft:sculk_replaceable_world_gen", "minecraft:snaps_goat_horn");
        this.tagRewriter.addEmptyTag(RegistryType.ENTITY, "minecraft:frog_food");
        this.tagRewriter.addEmptyTags(RegistryType.GAME_EVENT, "minecraft:allay_can_listen", "minecraft:shrieker_can_listen", "minecraft:warden_can_listen");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void register(final ViaProviders providers) {
        providers.register(AckSequenceProvider.class, new AckSequenceProvider());
    }
    
    @Override
    public void init(final UserConnection user) {
        if (!user.has(DimensionRegistryStorage.class)) {
            user.put(new DimensionRegistryStorage());
        }
        user.put(new SequenceStorage());
        this.addEntityTracker(user, new EntityTrackerBase(user, EntityTypes1_19.PLAYER));
    }
    
    @Override
    public MappingData1_19 getMappingData() {
        return Protocol1_18_2To1_19.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_19 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_19 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_18> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_18> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingData1_19();
    }
}
