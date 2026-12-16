// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_1to1_19_3;

import com.viaversion.viaversion.api.data.MappingDataBase;
import com.viaversion.viaversion.api.rewriter.EntityRewriter;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.data.entity.EntityTracker;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import com.viaversion.viaversion.data.entity.EntityTrackerBase;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import com.viaversion.viaversion.api.minecraft.entities.EntityTypes1_19_3;
import com.viaversion.viaversion.api.type.types.misc.ParticleType;
import com.viaversion.viaversion.api.type.types.version.Types1_19_3;
import com.viaversion.viaversion.api.minecraft.signature.util.DataConsumer;
import com.google.common.primitives.Longs;
import java.util.concurrent.ThreadLocalRandom;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.protocols.base.ServerboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.storage.NonceStorage1_19_3;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import java.util.Iterator;
import java.util.List;
import java.security.SignatureException;
import com.viaversion.viaversion.api.minecraft.signature.model.DecoratableMessage;
import com.viaversion.viaversion.api.minecraft.signature.model.MessageMetadata;
import com.viaversion.viaversion.util.Pair;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.signature.SignableCommandArgumentsProvider;
import com.viaversion.viaversion.api.minecraft.signature.storage.ChatSession1_19_1;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.protocol.packet.PacketType;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.storage.ReceivedMessagesStorage;
import com.viaversion.viaversion.api.minecraft.PlayerMessageSignature;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.rewriter.CommandRewriter;
import com.viaversion.viaversion.rewriter.StatisticsRewriter;
import com.viaversion.viaversion.api.minecraft.SoundEvent;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.TagRewriter;
import com.viaversion.viaversion.rewriter.ParticleRewriter;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.rewriter.ItemPacketRewriter1_19_3;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.rewriter.EntityPacketRewriter1_19_3;
import java.util.UUID;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ServerboundPackets1_19_3;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ServerboundPackets1_19_1;
import com.viaversion.viaversion.protocols.v1_19_1to1_19_3.packet.ClientboundPackets1_19_3;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ClientboundPackets1_19_1;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_19_1To1_19_3 extends AbstractProtocol<ClientboundPackets1_19_1, ClientboundPackets1_19_3, ServerboundPackets1_19_1, ServerboundPackets1_19_3>
{
    public static final MappingData MAPPINGS;
    private static final UUID ZERO_UUID;
    private static final byte[] EMPTY_BYTES;
    private final EntityPacketRewriter1_19_3 entityRewriter;
    private final ItemPacketRewriter1_19_3 itemRewriter;
    private final ParticleRewriter<ClientboundPackets1_19_1> particleRewriter;
    private final TagRewriter<ClientboundPackets1_19_1> tagRewriter;
    
    public Protocol1_19_1To1_19_3() {
        super(ClientboundPackets1_19_1.class, ClientboundPackets1_19_3.class, ServerboundPackets1_19_1.class, ServerboundPackets1_19_3.class);
        this.entityRewriter = new EntityPacketRewriter1_19_3(this);
        this.itemRewriter = new ItemPacketRewriter1_19_3(this);
        this.particleRewriter = new ParticleRewriter<ClientboundPackets1_19_1>(this);
        this.tagRewriter = new TagRewriter<ClientboundPackets1_19_1>(this);
    }
    
    @Override
    protected void registerPackets() {
        this.tagRewriter.registerGeneric(ClientboundPackets1_19_1.UPDATE_TAGS);
        this.particleRewriter.registerLevelParticles1_19(ClientboundPackets1_19_1.LEVEL_PARTICLES);
        this.entityRewriter.register();
        this.itemRewriter.register();
        final PacketHandler soundHandler = wrapper -> {
            final int soundId = wrapper.read((Type<Integer>)Types.VAR_INT);
            final int soundId2 = Protocol1_19_1To1_19_3.MAPPINGS.getSoundMappings().getNewId(soundId);
            if (soundId2 == -1) {
                wrapper.cancel();
                return;
            }
            else {
                wrapper.write((Type<Object>)Types.SOUND_EVENT, Holder.of(soundId2));
                return;
            }
        };
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19_1.SOUND_ENTITY, soundHandler);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19_1.SOUND, soundHandler);
        ((Protocol<ClientboundPackets1_19_1, ClientboundPackets1_19_3, SM, SU>)this).registerClientbound(ClientboundPackets1_19_1.CUSTOM_SOUND, ClientboundPackets1_19_3.SOUND, wrapper -> {
            final String soundIdentifier = wrapper.read(Types.STRING);
            wrapper.write((Type<Holder<SoundEvent>>)Types.SOUND_EVENT, Holder.of(new SoundEvent(soundIdentifier, null)));
            return;
        });
        new StatisticsRewriter<ClientboundPackets1_19_1>(this).register(ClientboundPackets1_19_1.AWARD_STATS);
        final CommandRewriter<ClientboundPackets1_19_1> commandRewriter = new CommandRewriter<ClientboundPackets1_19_1>(this) {
            @Override
            public void handleArgument(final PacketWrapper wrapper, final String argumentType) {
                switch (argumentType) {
                    case "minecraft:item_enchantment": {
                        wrapper.write(Types.STRING, "minecraft:enchantment");
                        break;
                    }
                    case "minecraft:mob_effect": {
                        wrapper.write(Types.STRING, "minecraft:mob_effect");
                        break;
                    }
                    case "minecraft:entity_summon": {
                        wrapper.write(Types.STRING, "minecraft:entity_type");
                        break;
                    }
                    default: {
                        super.handleArgument(wrapper, argumentType);
                        break;
                    }
                }
            }
            
            @Override
            public String handleArgumentType(final String argumentType) {
                return switch (argumentType) {
                    case "minecraft:resource" -> "minecraft:resource_key";
                    case "minecraft:resource_or_tag" -> "minecraft:resource_or_tag_key";
                    case "minecraft:entity_summon",  "minecraft:item_enchantment",  
                         "minecraft:mob_effect" -> "minecraft:resource";
                    default -> argumentType;
                };
            }
        };
        commandRewriter.registerDeclareCommands1_19(ClientboundPackets1_19_1.COMMANDS);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19_1.SERVER_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.OPTIONAL_COMPONENT);
                this.map(Types.OPTIONAL_STRING);
                this.read(Types.BOOLEAN);
            }
        });
        ((Protocol<ClientboundPackets1_19_1, ClientboundPackets1_19_3, SM, SU>)this).registerClientbound(ClientboundPackets1_19_1.PLAYER_CHAT, ClientboundPackets1_19_3.DISGUISED_CHAT, new PacketHandlers() {
            public void register() {
                this.read(Types.OPTIONAL_BYTE_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    final PlayerMessageSignature signature = wrapper.read(Types.PLAYER_MESSAGE_SIGNATURE);
                    if (!signature.uuid().equals(Protocol1_19_1To1_19_3.ZERO_UUID) && signature.signatureBytes().length != 0) {
                        final ReceivedMessagesStorage messagesStorage = wrapper.user().get(ReceivedMessagesStorage.class);
                        messagesStorage.add(signature);
                        if (messagesStorage.tickUnacknowledged() > 64) {
                            messagesStorage.resetUnacknowledgedCount();
                            final PacketWrapper chatAckPacket = wrapper.create(ServerboundPackets1_19_1.CHAT_ACK);
                            chatAckPacket.write(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY, messagesStorage.lastSignatures());
                            chatAckPacket.write(Types.OPTIONAL_PLAYER_MESSAGE_SIGNATURE, null);
                            chatAckPacket.sendToServer(Protocol1_19_1To1_19_3.class);
                        }
                    }
                    final String plainMessage = wrapper.read(Types.STRING);
                    JsonElement decoratedMessage = wrapper.read(Types.OPTIONAL_COMPONENT);
                    wrapper.read((Type<Object>)Types.LONG);
                    wrapper.read((Type<Object>)Types.LONG);
                    wrapper.read(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY);
                    final JsonElement unsignedMessage = wrapper.read(Types.OPTIONAL_COMPONENT);
                    if (unsignedMessage != null) {
                        decoratedMessage = unsignedMessage;
                    }
                    if (decoratedMessage == null) {
                        decoratedMessage = ComponentUtil.plainToJson(plainMessage);
                    }
                    final int filterMaskType = wrapper.read((Type<Integer>)Types.VAR_INT);
                    if (filterMaskType == 2) {
                        wrapper.read(Types.LONG_ARRAY_PRIMITIVE);
                    }
                    wrapper.write(Types.COMPONENT, decoratedMessage);
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_3>)this).registerServerbound(ServerboundPackets1_19_3.CHAT_COMMAND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.LONG);
                this.handler(wrapper -> {
                    final ChatSession1_19_1 chatSession = wrapper.user().get(ChatSession1_19_1.class);
                    final ReceivedMessagesStorage messagesStorage = wrapper.user().get(ReceivedMessagesStorage.class);
                    for (int signatures = wrapper.read((Type<Integer>)Types.VAR_INT), i = 0; i < signatures; ++i) {
                        wrapper.read(Types.STRING);
                        wrapper.read((Type<Object>)Types.SIGNATURE_BYTES);
                    }
                    final SignableCommandArgumentsProvider argumentsProvider = Via.getManager().getProviders().get(SignableCommandArgumentsProvider.class);
                    if (chatSession != null && argumentsProvider != null) {
                        final UUID sender = wrapper.user().getProtocolInfo().getUuid();
                        final String message = wrapper.get(Types.STRING, 0);
                        final long timestamp = wrapper.get((Type<Long>)Types.LONG, 0);
                        final long salt = wrapper.get((Type<Long>)Types.LONG, 1);
                        final List<Pair<String, String>> arguments = argumentsProvider.getSignableArguments(message);
                        wrapper.write(Types.VAR_INT, arguments.size());
                        arguments.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final Pair<String, String> argument = iterator.next();
                            final MessageMetadata metadata = new MessageMetadata(sender, timestamp, salt);
                            final DecoratableMessage decoratableMessage = new DecoratableMessage(argument.value());
                            byte[] signature;
                            try {
                                signature = chatSession.signChatMessage(metadata, decoratableMessage, messagesStorage.lastSignatures());
                            }
                            catch (final SignatureException e) {
                                throw new RuntimeException(e);
                            }
                            wrapper.write(Types.STRING, argument.key());
                            wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, signature);
                        }
                    }
                    else {
                        wrapper.write(Types.VAR_INT, 0);
                    }
                    wrapper.write(Types.BOOLEAN, false);
                    messagesStorage.resetUnacknowledgedCount();
                    wrapper.write(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY, messagesStorage.lastSignatures());
                    wrapper.write(Types.OPTIONAL_PLAYER_MESSAGE_SIGNATURE, null);
                    return;
                });
                this.read(Types.VAR_INT);
                this.read(Types.ACKNOWLEDGED_BIT_SET);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_3>)this).registerServerbound(ServerboundPackets1_19_3.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.LONG);
                this.read(Types.OPTIONAL_SIGNATURE_BYTES);
                this.handler(wrapper -> {
                    final ChatSession1_19_1 chatSession = wrapper.user().get(ChatSession1_19_1.class);
                    final ReceivedMessagesStorage messagesStorage = wrapper.user().get(ReceivedMessagesStorage.class);
                    if (chatSession != null) {
                        final UUID sender = wrapper.user().getProtocolInfo().getUuid();
                        final String message = wrapper.get(Types.STRING, 0);
                        final long timestamp = wrapper.get((Type<Long>)Types.LONG, 0);
                        final long salt = wrapper.get((Type<Long>)Types.LONG, 1);
                        final MessageMetadata metadata = new MessageMetadata(sender, timestamp, salt);
                        final DecoratableMessage decoratableMessage = new DecoratableMessage(message);
                        byte[] signature;
                        try {
                            signature = chatSession.signChatMessage(metadata, decoratableMessage, messagesStorage.lastSignatures());
                        }
                        catch (final SignatureException e) {
                            throw new RuntimeException(e);
                        }
                        wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, signature);
                        wrapper.write(Types.BOOLEAN, decoratableMessage.isDecorated());
                    }
                    else {
                        wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, Protocol1_19_1To1_19_3.EMPTY_BYTES);
                        wrapper.write(Types.BOOLEAN, false);
                    }
                    messagesStorage.resetUnacknowledgedCount();
                    wrapper.write(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY, messagesStorage.lastSignatures());
                    wrapper.write(Types.OPTIONAL_PLAYER_MESSAGE_SIGNATURE, null);
                    return;
                });
                this.read(Types.VAR_INT);
                this.read(Types.ACKNOWLEDGED_BIT_SET);
            }
        });
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map(Types.BYTE_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    if (wrapper.user().has(ChatSession1_19_1.class)) {
                        wrapper.user().put(new NonceStorage1_19_3(wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE)));
                    }
                });
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final ChatSession1_19_1 chatSession = wrapper.user().get(ChatSession1_19_1.class);
                    wrapper.write(Types.OPTIONAL_PROFILE_KEY, (chatSession == null) ? null : chatSession.getProfileKey());
                    return;
                });
                this.map(Types.OPTIONAL_UUID);
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.ENCRYPTION_KEY, new PacketHandlers() {
            public void register() {
                this.map(Types.BYTE_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    final ChatSession1_19_1 chatSession = wrapper.user().get(ChatSession1_19_1.class);
                    final byte[] verifyToken = wrapper.read(Types.BYTE_ARRAY_PRIMITIVE);
                    wrapper.write(Types.BOOLEAN, chatSession == null);
                    if (chatSession != null) {
                        final long salt = ThreadLocalRandom.current().nextLong();
                        byte[] signature;
                        try {
                            signature = chatSession.sign(signer -> {
                                signer.accept(wrapper.user().remove(NonceStorage1_19_3.class).nonce());
                                signer.accept(Longs.toByteArray(salt));
                                return;
                            });
                        }
                        catch (final SignatureException e) {
                            throw new RuntimeException(e);
                        }
                        wrapper.write(Types.LONG, salt);
                        wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, signature);
                    }
                    else {
                        wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, verifyToken);
                    }
                });
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_3>)this).cancelServerbound(ServerboundPackets1_19_3.CHAT_SESSION_UPDATE);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).cancelClientbound(ClientboundPackets1_19_1.DELETE_CHAT);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).cancelClientbound(ClientboundPackets1_19_1.PLAYER_CHAT_HEADER);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).cancelClientbound(ClientboundPackets1_19_1.CHAT_PREVIEW);
        ((AbstractProtocol<ClientboundPackets1_19_1, CM, SM, SU>)this).cancelClientbound(ClientboundPackets1_19_1.SET_DISPLAY_CHAT_PREVIEW);
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_3>)this).cancelServerbound(ServerboundPackets1_19_3.CHAT_ACK);
    }
    
    @Override
    protected void onMappingDataLoaded() {
        Types1_19_3.PARTICLE.filler(this).reader("block", ParticleType.Readers.BLOCK).reader("block_marker", ParticleType.Readers.BLOCK).reader("dust", ParticleType.Readers.DUST).reader("falling_dust", ParticleType.Readers.BLOCK).reader("dust_color_transition", ParticleType.Readers.DUST_TRANSITION).reader("item", ParticleType.Readers.ITEM1_13_2).reader("vibration", ParticleType.Readers.VIBRATION1_19).reader("sculk_charge", ParticleType.Readers.SCULK_CHARGE).reader("shriek", ParticleType.Readers.SHRIEK);
        EntityTypes1_19_3.initialize(this);
        this.tagRewriter.removeTag(RegistryType.ITEM, "minecraft:overworld_natural_logs");
        this.tagRewriter.removeTag(RegistryType.BLOCK, "minecraft:non_flammable_wood");
        super.onMappingDataLoaded();
    }
    
    @Override
    public void init(final UserConnection user) {
        user.put(new ReceivedMessagesStorage());
        this.addEntityTracker(user, new EntityTrackerBase(user, EntityTypes1_19_3.PLAYER));
    }
    
    @Override
    public MappingData getMappingData() {
        return Protocol1_19_1To1_19_3.MAPPINGS;
    }
    
    @Override
    public EntityPacketRewriter1_19_3 getEntityRewriter() {
        return this.entityRewriter;
    }
    
    @Override
    public ItemPacketRewriter1_19_3 getItemRewriter() {
        return this.itemRewriter;
    }
    
    @Override
    public ParticleRewriter<ClientboundPackets1_19_1> getParticleRewriter() {
        return this.particleRewriter;
    }
    
    @Override
    public TagRewriter<ClientboundPackets1_19_1> getTagRewriter() {
        return this.tagRewriter;
    }
    
    static {
        MAPPINGS = new MappingDataBase("1.19", "1.19.3");
        ZERO_UUID = new UUID(0L, 0L);
        EMPTY_BYTES = new byte[0];
    }
}
