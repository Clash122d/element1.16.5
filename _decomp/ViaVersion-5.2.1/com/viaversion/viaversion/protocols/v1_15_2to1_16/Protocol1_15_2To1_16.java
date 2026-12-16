// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_15_2to1_16;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.rewriter.ComponentRewriter;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.storage.InventoryTracker1_16;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.platform.providers.ViaProviders;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_16;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_16;
import java.util.Iterator;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.provider.PlayerAbilitiesProvider;
import java.util.List;
import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.nio.charset.StandardCharsets;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.rewriter.SoundRewriter;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.util.GsonUtil;
import com.viaversion.viaversion.libs.gson.JsonObject;
import com.viaversion.viaversion.protocols.base.ClientboundStatusPackets;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter.WorldPacketRewriter1_16;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter.ComponentRewriter1_16;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter.ItemPacketRewriter1_16;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.rewriter.EntityPacketRewriter1_16;
import com.viaversion.viaversion.api.data.MappingData;
import java.util.UUID;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ServerboundPackets1_16;
import com.viaversion.viaversion.protocols.v1_13_2to1_14.packet.ServerboundPackets1_14;
import com.viaversion.viaversion.protocols.v1_15_2to1_16.packet.ClientboundPackets1_16;
import com.viaversion.viaversion.protocols.v1_14_4to1_15.packet.ClientboundPackets1_15;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public class Protocol1_15_2To1_16 extends AbstractProtocol<ClientboundPackets1_15, ClientboundPackets1_16, ServerboundPackets1_14, ServerboundPackets1_16>
{
    private static final UUID ZERO_UUID;
    public static final MappingData MAPPINGS;
    private final EntityPacketRewriter1_16 entityRewriter;
    private final ItemPacketRewriter1_16 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_15> particleRewriter;
    private final ComponentRewriter1_16 componentRewriter;
    private final TagRewriter<ClientboundPackets1_15> tagRewriter;
    
    public Protocol1_15_2To1_16() {
        super(ClientboundPackets1_15.class, ClientboundPackets1_16.class, ServerboundPackets1_14.class, ServerboundPackets1_16.class);
        this.entityRewriter = new EntityPacketRewriter1_16(this);
        this.itemRewriter = new ItemPacketRewriter1_16(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_15>(this);
        this.componentRewriter = new ComponentRewriter1_16(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_15>(this);
    }
    
    @Override
    protected void registerPackets() {
        super.registerPackets();
        WorldPacketRewriter1_16.register(this);
        this.tagRewriter.register(ClientboundPackets1_15.UPDATE_TAGS, RegistryType.ENTITY);
        this.particleRewriter.registerLevelParticles1_13(ClientboundPackets1_15.LEVEL_PARTICLES, Types.DOUBLE);
        new StatisticsRewriter<ClientboundPackets1_15>(this).register(ClientboundPackets1_15.AWARD_STATS);
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.LOGIN_FINISHED, wrapper -> {
            final UUID uuid = UUID.fromString(wrapper.read(Types.STRING));
            wrapper.write(Types.UUID, uuid);
            return;
        });
        this.registerClientbound(State.STATUS, ClientboundStatusPackets.STATUS_RESPONSE, wrapper -> {
            final String original = wrapper.passthrough(Types.STRING);
            final JsonObject object = GsonUtil.getGson().fromJson(original, JsonObject.class);
            final JsonObject players = object.getAsJsonObject("players");
            if (players == null) {
                return;
            }
            else {
                final JsonArray sample = players.getAsJsonArray("sample");
                if (sample == null) {
                    return;
                }
                else {
                    final JsonArray splitSamples = new JsonArray();
                    sample.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final JsonElement element = iterator.next();
                        final JsonObject playerInfo = element.getAsJsonObject();
                        final String name = playerInfo.getAsJsonPrimitive("name").getAsString();
                        if (name.indexOf(10) == -1) {
                            splitSamples.add(playerInfo);
                        }
                        else {
                            final String id = playerInfo.getAsJsonPrimitive("id").getAsString();
                            name.split("\n");
                            final String[] array;
                            int i = 0;
                            for (int length = array.length; i < length; ++i) {
                                final String s = array[i];
                                final JsonObject newSample = new JsonObject();
                                newSample.addProperty("name", s);
                                newSample.addProperty("id", id);
                                splitSamples.add(newSample);
                            }
                        }
                    }
                    if (splitSamples.size() != sample.size()) {
                        players.add("sample", splitSamples);
                        wrapper.set(Types.STRING, 0, object.toString());
                    }
                    return;
                }
            }
        });
        ((AbstractProtocol<ClientboundPackets1_15, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_15.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.COMPONENT);
                this.map((Type<Object>)Types.BYTE);
                this.handler(wrapper -> {
                    Protocol1_15_2To1_16.this.componentRewriter.processText(wrapper.user(), wrapper.get(Types.COMPONENT, 0));
                    wrapper.write(Types.UUID, Protocol1_15_2To1_16.ZERO_UUID);
                });
            }
        });
        this.componentRewriter.registerBossEvent(ClientboundPackets1_15.BOSS_EVENT);
        this.componentRewriter.registerTitle(ClientboundPackets1_15.SET_TITLES);
        this.componentRewriter.registerPlayerCombat(ClientboundPackets1_15.PLAYER_COMBAT);
        final SoundRewriter<ClientboundPackets1_15> soundRewriter = new SoundRewriter<ClientboundPackets1_15>(this);
        soundRewriter.registerSound(ClientboundPackets1_15.SOUND);
        soundRewriter.registerSound(ClientboundPackets1_15.SOUND_ENTITY);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this).registerServerbound(ServerboundPackets1_16.INTERACT, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final int action = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (action == 0 || action == 2) {
                if (action == 2) {
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
            }
            wrapper.read((Type<Object>)Types.BOOLEAN);
            return;
        });
        if (Via.getConfig().isIgnoreLong1_16ChannelNames()) {
            ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this).registerServerbound(ServerboundPackets1_16.CUSTOM_PAYLOAD, new PacketHandlers() {
                public void register() {
                    this.map(Types.STRING);
                    this.handler(wrapper -> {
                        final String channel = wrapper.get(Types.STRING, 0);
                        final String namespacedChannel = Key.namespaced(channel);
                        if (channel.length() > 32) {
                            if (Via.getManager().isDebug()) {
                                Protocol1_15_2To1_16.this.getLogger().warning("Ignoring serverbound plugin channel, as it is longer than 32 characters: " + channel);
                            }
                            wrapper.cancel();
                        }
                        else if (namespacedChannel.equals("minecraft:register") || namespacedChannel.equals("minecraft:unregister")) {
                            final String[] channels = new String(wrapper.read(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA), StandardCharsets.UTF_8).split("\u0000");
                            final ArrayList checkedChannels = new ArrayList<String>(channels.length);
                            final String[] array;
                            int i = 0;
                            for (int length = array.length; i < length; ++i) {
                                final String registeredChannel = array[i];
                                if (registeredChannel.length() > 32) {
                                    if (Via.getManager().isDebug()) {
                                        Protocol1_15_2To1_16.this.getLogger().warning("Ignoring serverbound plugin channel register of '" + registeredChannel + "', as it is longer than 32 characters");
                                    }
                                }
                                else {
                                    checkedChannels.add(registeredChannel);
                                }
                            }
                            if (checkedChannels.isEmpty()) {
                                wrapper.cancel();
                            }
                            else {
                                wrapper.write(Types.SERVERBOUND_CUSTOM_PAYLOAD_DATA, Joiner.on('\0').join((Iterable)checkedChannels).getBytes(StandardCharsets.UTF_8));
                            }
                        }
                    });
                }
            });
        }
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this).registerServerbound(ServerboundPackets1_16.PLAYER_ABILITIES, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BYTE);
            final PlayerAbilitiesProvider playerAbilities = Via.getManager().getProviders().get(PlayerAbilitiesProvider.class);
            wrapper.write(Types.FLOAT, playerAbilities.getFlyingSpeed(wrapper.user()));
            wrapper.write(Types.FLOAT, playerAbilities.getWalkingSpeed(wrapper.user()));
            return;
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this).cancelServerbound(ServerboundPackets1_16.JIGSAW_GENERATE);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_16>)this).cancelServerbound(ServerboundPackets1_16.SET_JIGSAW_BLOCK);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        EntityTypes1_16.initialize(this);
        Types1_16.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("item", ParticleType.Readers.ITEM1_13_2);
        this.tagRewriter.addEmptyTags(RegistryType.ITEM, "minecraft:crimson_stems", "minecraft:non_flammable_wood", "minecraft:piglin_loved", "minecraft:piglin_repellents", "minecraft:soul_fire_base_blocks", "minecraft:warped_stems");
        this.tagRewriter.addEmptyTags(RegistryType.BLOCK, "minecraft:crimson_stems", "minecraft:guarded_by_piglins", "minecraft:hoglin_repellents", "minecraft:non_flammable_wood", "minecraft:nylium", "minecraft:piglin_repellents", "minecraft:soul_fire_base_blocks", "minecraft:soul_speed_blocks", "minecraft:strider_warm_blocks", "minecraft:warped_stems");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void register(final ViaProviders providers) {
        providers.register(PlayerAbilitiesProvider.class, new PlayerAbilitiesProvider());
    }
    
    @Override
    public void init(final UserConnection userConnection) {
        userConnection.addEntityTracker(this.getClass(), new EntityTrackerBase(userConnection, EntityTypes1_16.PLAYER));
        userConnection.put(new InventoryTracker1_16());
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_15_2To1_16.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_16 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_16 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_15> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public ComponentRewriter1_16 getComponentRewriter() {
        return this.componentRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_15> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        ZERO_UUID = new UUID(0L, 0L);
        MAPPINGS = new MappingDataBase("1.15", "1.16");
    }
}
