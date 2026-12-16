// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19to1_19_1;

import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.libs.mcstructs.text.components.TranslationComponent;
import com.viaversion.viaversion.util.SerializerVersion;
import com.google.common.base.Preconditions;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;
import java.util.ArrayList;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.ByteTag;
import java.util.Map;
import com.viaversion.viaversion.libs.mcstructs.core.TextFormatting;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;
import com.viaversion.viaversion.util.CipherUtil;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.storage.NonceStorage1_19_1;
import com.viaversion.viaversion.api.minecraft.ProfileKey;
import com.viaversion.viaversion.protocols.base.ServerboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.data.ChatRegistry1_19_1;
import com.viaversion.viaversion.util.TagUtil;
import java.util.Iterator;
import java.util.List;
import com.viaversion.viaversion.util.Pair;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.api.minecraft.signature.SignableCommandArgumentsProvider;
import java.util.UUID;
import java.security.SignatureException;
import com.viaversion.viaversion.api.minecraft.signature.model.DecoratableMessage;
import com.viaversion.viaversion.api.minecraft.signature.model.MessageMetadata;
import com.viaversion.viaversion.api.minecraft.signature.storage.ChatSession1_19_0;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.data.ChatDecorationResult;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.storage.ChatTypeStorage;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.util.ProtocolLogger;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ServerboundPackets1_19_1;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ServerboundPackets1_19;
import com.viaversion.viaversion.protocols.v1_19to1_19_1.packet.ClientboundPackets1_19_1;
import com.viaversion.viaversion.protocols.v1_18_2to1_19.packet.ClientboundPackets1_19;
import com.viaversion.viaversion.api.protocol.AbstractProtocol;

public final class Protocol1_19To1_19_1 extends AbstractProtocol<ClientboundPackets1_19, ClientboundPackets1_19_1, ServerboundPackets1_19, ServerboundPackets1_19_1>
{
    public static final ProtocolLogger LOGGER;
    
    public Protocol1_19To1_19_1() {
        super(ClientboundPackets1_19.class, ClientboundPackets1_19_1.class, ServerboundPackets1_19.class, ServerboundPackets1_19_1.class);
    }
    
    @Override
    protected void registerPackets() {
        ((AbstractProtocol<ClientboundPackets1_19, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19.SYSTEM_CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.COMPONENT);
                this.handler(wrapper -> {
                    final int type = wrapper.read((Type<Integer>)Types.VAR_INT);
                    final boolean overlay = type == 2;
                    wrapper.write(Types.BOOLEAN, overlay);
                });
            }
        });
        ((Protocol<ClientboundPackets1_19, ClientboundPackets1_19_1, SM, SU>)this).registerClientbound(ClientboundPackets1_19.PLAYER_CHAT, ClientboundPackets1_19_1.SYSTEM_CHAT, new PacketHandlers() {
            public void register() {
                this.handler(wrapper -> {
                    final JsonElement signedContent = wrapper.read(Types.COMPONENT);
                    final JsonElement unsignedContent = wrapper.read(Types.OPTIONAL_COMPONENT);
                    final int chatTypeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                    wrapper.read(Types.UUID);
                    final JsonElement senderName = wrapper.read(Types.COMPONENT);
                    final JsonElement teamName = wrapper.read(Types.OPTIONAL_COMPONENT);
                    final CompoundTag chatType = wrapper.user().get(ChatTypeStorage.class).chatType(chatTypeId);
                    final ChatDecorationResult decorationResult = Protocol1_19To1_19_1.decorateChatMessage(chatType, chatTypeId, senderName, teamName, (unsignedContent != null) ? unsignedContent : signedContent);
                    if (decorationResult == null) {
                        wrapper.cancel();
                        return;
                    }
                    else {
                        wrapper.write(Types.COMPONENT, decorationResult.content());
                        wrapper.write(Types.BOOLEAN, decorationResult.overlay());
                        return;
                    }
                });
                this.read(Types.LONG);
                this.read(Types.LONG);
                this.read(Types.BYTE_ARRAY_PRIMITIVE);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_1>)this).registerServerbound(ServerboundPackets1_19_1.CHAT, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.LONG);
                this.map(Types.BYTE_ARRAY_PRIMITIVE);
                this.map((Type<Object>)Types.BOOLEAN);
                this.handler(wrapper -> {
                    final ChatSession1_19_0 chatSession = wrapper.user().get(ChatSession1_19_0.class);
                    if (chatSession != null) {
                        final UUID sender = wrapper.user().getProtocolInfo().getUuid();
                        final String message = wrapper.get(Types.STRING, 0);
                        final long timestamp = wrapper.get((Type<Long>)Types.LONG, 0);
                        final long salt = wrapper.get((Type<Long>)Types.LONG, 1);
                        final MessageMetadata metadata = new MessageMetadata(sender, timestamp, salt);
                        final DecoratableMessage decoratableMessage = new DecoratableMessage(message);
                        byte[] signature;
                        try {
                            signature = chatSession.signChatMessage(metadata, decoratableMessage);
                        }
                        catch (final SignatureException e) {
                            throw new RuntimeException(e);
                        }
                        wrapper.set(Types.BYTE_ARRAY_PRIMITIVE, 0, signature);
                        wrapper.set(Types.BOOLEAN, 0, decoratableMessage.isDecorated());
                    }
                    return;
                });
                this.read(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY);
                this.read(Types.OPTIONAL_PLAYER_MESSAGE_SIGNATURE);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_1>)this).registerServerbound(ServerboundPackets1_19_1.CHAT_COMMAND, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.map((Type<Object>)Types.LONG);
                this.map((Type<Object>)Types.LONG);
                this.handler(wrapper -> {
                    final ChatSession1_19_0 chatSession = wrapper.user().get(ChatSession1_19_0.class);
                    final SignableCommandArgumentsProvider argumentsProvider = Via.getManager().getProviders().get(SignableCommandArgumentsProvider.class);
                    for (int signatures = wrapper.read((Type<Integer>)Types.VAR_INT), i = 0; i < signatures; ++i) {
                        wrapper.read(Types.STRING);
                        wrapper.read(Types.BYTE_ARRAY_PRIMITIVE);
                    }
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
                                signature = chatSession.signChatMessage(metadata, decoratableMessage);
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
                    return;
                });
                this.map((Type<Object>)Types.BOOLEAN);
                this.read(Types.PLAYER_MESSAGE_SIGNATURE_ARRAY);
                this.read(Types.OPTIONAL_PLAYER_MESSAGE_SIGNATURE);
            }
        });
        ((AbstractProtocol<CU, CM, SM, ServerboundPackets1_19_1>)this).cancelServerbound(ServerboundPackets1_19_1.CHAT_ACK);
        ((AbstractProtocol<ClientboundPackets1_19, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19.LOGIN, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.INT);
                this.map((Type<Object>)Types.BOOLEAN);
                this.map((Type<Object>)Types.BYTE);
                this.map((Type<Object>)Types.BYTE);
                this.map(Types.STRING_ARRAY);
                this.handler(wrapper -> {
                    final ChatTypeStorage chatTypeStorage = wrapper.user().get(ChatTypeStorage.class);
                    chatTypeStorage.clear();
                    final CompoundTag registry = wrapper.passthrough(Types.NAMED_COMPOUND_TAG);
                    final ListTag<CompoundTag> chatTypes = TagUtil.removeRegistryEntries(registry, "chat_type");
                    chatTypes.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final CompoundTag chatType = iterator.next();
                        final NumberTag idTag = chatType.getNumberTag("id");
                        chatTypeStorage.addChatType(idTag.asInt(), chatType);
                    }
                    registry.put("minecraft:chat_type", ChatRegistry1_19_1.chatRegistry());
                });
            }
        });
        ((AbstractProtocol<ClientboundPackets1_19, CM, SM, SU>)this).registerClientbound(ClientboundPackets1_19.SERVER_DATA, new PacketHandlers() {
            public void register() {
                this.map(Types.OPTIONAL_COMPONENT);
                this.map(Types.OPTIONAL_STRING);
                this.map((Type<Object>)Types.BOOLEAN);
                this.create(Types.BOOLEAN, Via.getConfig().enforceSecureChat());
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final ProfileKey profileKey = wrapper.read(Types.OPTIONAL_PROFILE_KEY);
                    final ChatSession1_19_0 chatSession = wrapper.user().get(ChatSession1_19_0.class);
                    wrapper.write(Types.OPTIONAL_PROFILE_KEY, (chatSession == null) ? null : chatSession.getProfileKey());
                    if (profileKey == null || chatSession != null) {
                        wrapper.user().put(new NonceStorage1_19_1(null));
                    }
                    return;
                });
                this.read(Types.OPTIONAL_UUID);
            }
        });
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.HELLO, new PacketHandlers() {
            public void register() {
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    if (!wrapper.user().has(NonceStorage1_19_1.class)) {
                        final byte[] publicKey = wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
                        final byte[] nonce = wrapper.passthrough(Types.BYTE_ARRAY_PRIMITIVE);
                        wrapper.user().put(new NonceStorage1_19_1(CipherUtil.encryptNonce(publicKey, nonce)));
                    }
                });
            }
        });
        this.registerServerbound(State.LOGIN, ServerboundLoginPackets.ENCRYPTION_KEY, new PacketHandlers() {
            public void register() {
                this.map(Types.BYTE_ARRAY_PRIMITIVE);
                this.handler(wrapper -> {
                    final NonceStorage1_19_1 nonceStorage = wrapper.user().remove(NonceStorage1_19_1.class);
                    if (nonceStorage.nonce() != null) {
                        final boolean isNonce = wrapper.read((Type<Boolean>)Types.BOOLEAN);
                        wrapper.write(Types.BOOLEAN, true);
                        if (!isNonce) {
                            wrapper.read((Type<Object>)Types.LONG);
                            wrapper.read(Types.BYTE_ARRAY_PRIMITIVE);
                            wrapper.write(Types.BYTE_ARRAY_PRIMITIVE, nonceStorage.nonce());
                        }
                    }
                });
            }
        });
        this.registerClientbound(State.LOGIN, ClientboundLoginPackets.CUSTOM_QUERY, new PacketHandlers() {
            public void register() {
                this.map((Type<Object>)Types.VAR_INT);
                this.map(Types.STRING);
                this.handler(wrapper -> {
                    final String identifier = wrapper.get(Types.STRING, 0);
                    if (identifier.equals("velocity:player_info")) {
                        final byte[] data = wrapper.passthrough(Types.REMAINING_BYTES);
                        if (data.length == 1 && data[0] > 1) {
                            data[0] = 1;
                        }
                        else if (data.length == 0) {
                            final byte[] data2 = { 1 };
                            wrapper.set(Types.REMAINING_BYTES, 0, data2);
                        }
                        else {
                            Protocol1_19To1_19_1.LOGGER.warning("Received unexpected data in velocity:player_info (length=" + data.length);
                        }
                    }
                });
            }
        });
    }
    
    @Override
    public void init(final UserConnection connection) {
        connection.put(new ChatTypeStorage());
    }
    
    @Override
    public ProtocolLogger getLogger() {
        return Protocol1_19To1_19_1.LOGGER;
    }
    
    public static ChatDecorationResult decorateChatMessage(final CompoundTag chatType, final int chatTypeId, final JsonElement senderName, final JsonElement teamName, final JsonElement message) {
        if (chatType == null) {
            Protocol1_19To1_19_1.LOGGER.warning("Chat message has unknown chat type id " + chatTypeId + ". Message: " + message);
            return null;
        }
        CompoundTag chatData = chatType.getCompoundTag("element").getCompoundTag("chat");
        boolean overlay = false;
        if (chatData == null) {
            chatData = chatType.getCompoundTag("element").getCompoundTag("overlay");
            if (chatData == null) {
                return null;
            }
            overlay = true;
        }
        final CompoundTag decoration = chatData.getCompoundTag("decoration");
        if (decoration == null) {
            return new ChatDecorationResult(message, overlay);
        }
        return new ChatDecorationResult(translatabaleComponentFromTag(decoration, senderName, teamName, message), overlay);
    }
    
    public static JsonElement translatabaleComponentFromTag(final CompoundTag tag, final JsonElement senderName, final JsonElement targetName, final JsonElement message) {
        final String translationKey = tag.getStringTag("translation_key").getValue();
        final Style style = new Style();
        final CompoundTag styleTag = tag.getCompoundTag("style");
        if (styleTag != null) {
            final StringTag color = styleTag.getStringTag("color");
            if (color != null) {
                final TextFormatting textColor = TextFormatting.getByName(color.getValue());
                if (textColor != null) {
                    style.setFormatting(textColor);
                }
            }
            for (final Map.Entry<String, TextFormatting> entry : TextFormatting.FORMATTINGS.entrySet()) {
                final NumberTag formattingTag = styleTag.getNumberTag(entry.getKey());
                if (!(formattingTag instanceof ByteTag)) {
                    continue;
                }
                final boolean value = formattingTag.asBoolean();
                final TextFormatting formatting = entry.getValue();
                if (formatting == TextFormatting.OBFUSCATED) {
                    style.setObfuscated(value);
                }
                else if (formatting == TextFormatting.BOLD) {
                    style.setBold(value);
                }
                else if (formatting == TextFormatting.STRIKETHROUGH) {
                    style.setStrikethrough(value);
                }
                else if (formatting == TextFormatting.UNDERLINE) {
                    style.setUnderlined(value);
                }
                else {
                    if (formatting != TextFormatting.ITALIC) {
                        continue;
                    }
                    style.setItalic(value);
                }
            }
        }
        final ListTag<StringTag> parameters = tag.getListTag("parameters", StringTag.class);
        final List<ATextComponent> arguments = new ArrayList<ATextComponent>();
        if (parameters != null) {
            for (StringTag element : parameters) {
                JsonElement argument = null;
                final String value2 = element.getValue();
                switch (value2) {
                    case "sender": {
                        argument = senderName;
                        break;
                    }
                    case "content": {
                        argument = message;
                        break;
                    }
                    case "team_name":
                    case "target": {
                        Preconditions.checkNotNull((Object)targetName, (Object)"Team name is null");
                        argument = targetName;
                        break;
                    }
                    default: {
                        Protocol1_19To1_19_1.LOGGER.warning("Unknown parameter for chat decoration: " + element.getValue());
                        break;
                    }
                }
                if (argument != null) {
                    arguments.add(SerializerVersion.V1_18.toComponent(argument));
                }
            }
        }
        return SerializerVersion.V1_18.toJson(new TranslationComponent(translationKey, arguments));
    }
    
    static {
        LOGGER = new ProtocolLogger(Protocol1_19To1_19_1.class);
    }
}
