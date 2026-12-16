// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.util.ComponentUtil;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.libs.gson.JsonObject;
import java.util.Iterator;
import com.viaversion.viaversion.libs.gson.JsonArray;
import com.viaversion.viaversion.libs.gson.JsonSyntaxException;
import com.viaversion.viaversion.libs.gson.JsonPrimitive;
import com.viaversion.viaversion.api.Via;
import com.viaversion.viaversion.libs.gson.JsonParser;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.nbt.tag.Tag;
import java.util.BitSet;
import com.viaversion.viaversion.protocols.base.ClientboundLoginPackets;
import com.viaversion.viaversion.api.protocol.packet.State;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class ComponentRewriter<C extends ClientboundPacketType> implements com.viaversion.viaversion.api.rewriter.ComponentRewriter
{
    protected final Protocol<C, ?, ?, ?> protocol;
    protected final ReadType type;
    
    public ComponentRewriter(final Protocol<C, ?, ?, ?> protocol, final ReadType type) {
        this.protocol = protocol;
        this.type = type;
    }
    
    public void registerComponentPacket(final C packetType) {
        this.protocol.registerClientbound(packetType, this::passthroughAndProcess);
    }
    
    public void registerBossEvent(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough(Types.UUID);
            final int action = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (action == 0 || action == 3) {
                this.passthroughAndProcess(wrapper);
            }
        });
    }
    
    public void registerPlayerCombat(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            if (wrapper.passthrough((Type<Integer>)Types.VAR_INT) == 2) {
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT));
            }
        });
    }
    
    public void registerTitle(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final int action = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
            if (action >= 0 && action <= 2) {
                this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT));
            }
        });
    }
    
    public void registerPing() {
        this.protocol.registerClientbound(State.LOGIN, ClientboundLoginPackets.LOGIN_DISCONNECT, wrapper -> this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT)));
    }
    
    public void registerLegacyOpenWindow(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            wrapper.passthrough(Types.STRING);
            this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT));
        });
    }
    
    public void registerOpenScreen(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.passthroughAndProcess(wrapper);
        });
    }
    
    public void registerTabList(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            this.passthroughAndProcess(wrapper);
            this.passthroughAndProcess(wrapper);
        });
    }
    
    public void registerPlayerInfoUpdate1_20_3(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final BitSet actions = wrapper.passthrough((Type<BitSet>)Types.PROFILE_ACTIONS_ENUM1_19_3);
            if (!(!actions.get(5))) {
                for (int entries = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < entries; ++i) {
                    wrapper.passthrough(Types.UUID);
                    if (actions.get(0)) {
                        wrapper.passthrough(Types.STRING);
                        for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < properties; ++j) {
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
                    this.processTag(wrapper.user(), wrapper.passthrough(Types.OPTIONAL_TAG));
                }
            }
        });
    }
    
    public void registerPlayerInfoUpdate1_21_4(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            final BitSet actions = wrapper.passthrough((Type<BitSet>)Types.PROFILE_ACTIONS_ENUM1_21_4);
            if (!(!actions.get(5))) {
                for (int entries = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < entries; ++i) {
                    wrapper.passthrough(Types.UUID);
                    if (actions.get(0)) {
                        wrapper.passthrough(Types.STRING);
                        for (int properties = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < properties; ++j) {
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
                    this.processTag(wrapper.user(), wrapper.passthrough(Types.OPTIONAL_TAG));
                    if (actions.get(6)) {
                        wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    }
                    if (actions.get(7)) {
                        wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                    }
                }
            }
        });
    }
    
    public void registerPlayerCombatKill(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.INT);
            this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT));
        });
    }
    
    public void registerPlayerCombatKill1_20(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.passthroughAndProcess(wrapper);
        });
    }
    
    public void passthroughAndProcess(final PacketWrapper wrapper) {
        switch (this.type) {
            case JSON: {
                this.processText(wrapper.user(), wrapper.passthrough(Types.COMPONENT));
                break;
            }
            case NBT: {
                this.processTag(wrapper.user(), wrapper.passthrough(Types.TAG));
                break;
            }
        }
    }
    
    public JsonElement processText(final UserConnection connection, final String value) {
        try {
            final JsonElement root = JsonParser.parseString(value);
            this.processText(connection, root);
            return root;
        }
        catch (final JsonSyntaxException e) {
            if (Via.getManager().isDebug()) {
                this.protocol.getLogger().severe("Error when trying to parse json: " + value);
                throw e;
            }
            return new JsonPrimitive(value);
        }
    }
    
    @Override
    public void processText(final UserConnection connection, final JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return;
        }
        if (element.isJsonArray()) {
            this.processJsonArray(connection, element.getAsJsonArray());
        }
        else if (element.isJsonObject()) {
            this.processJsonObject(connection, element.getAsJsonObject());
        }
    }
    
    protected void processJsonArray(final UserConnection connection, final JsonArray array) {
        for (final JsonElement jsonElement : array) {
            this.processText(connection, jsonElement);
        }
    }
    
    protected void processJsonObject(final UserConnection connection, final JsonObject object) {
        final JsonElement translate = object.get("translate");
        if (translate != null && translate.isJsonPrimitive()) {
            this.handleTranslate(object, translate.getAsString());
            final JsonElement with = object.get("with");
            if (with != null && with.isJsonArray()) {
                this.processJsonArray(connection, with.getAsJsonArray());
            }
        }
        final JsonElement extra = object.get("extra");
        if (extra != null && extra.isJsonArray()) {
            this.processJsonArray(connection, extra.getAsJsonArray());
        }
        final JsonElement hoverEvent = object.get("hoverEvent");
        if (hoverEvent != null && hoverEvent.isJsonObject()) {
            this.handleHoverEvent(connection, hoverEvent.getAsJsonObject());
        }
    }
    
    protected void handleTranslate(final JsonObject object, final String translate) {
    }
    
    protected void handleHoverEvent(final UserConnection connection, final JsonObject hoverEvent) {
        final JsonPrimitive actionElement = hoverEvent.getAsJsonPrimitive("action");
        if (!actionElement.isString()) {
            return;
        }
        final String action = actionElement.getAsString();
        if (action.equals("show_text")) {
            final JsonElement value = hoverEvent.get("value");
            this.processText(connection, (value != null) ? value : hoverEvent.get("contents"));
        }
        else if (action.equals("show_entity")) {
            final JsonElement contents = hoverEvent.get("contents");
            if (contents != null && contents.isJsonObject()) {
                this.processText(connection, contents.getAsJsonObject().get("name"));
            }
        }
    }
    
    @Override
    public void processTag(final UserConnection connection, final Tag tag) {
        if (tag == null) {
            return;
        }
        if (tag instanceof ListTag) {
            this.processListTag(connection, (ListTag<?>)tag);
        }
        else if (tag instanceof final CompoundTag compoundTag) {
            this.processCompoundTag(connection, compoundTag);
        }
    }
    
    private void processListTag(final UserConnection connection, final ListTag<?> tag) {
        for (final Tag entry : tag) {
            this.processTag(connection, entry);
        }
    }
    
    protected void processCompoundTag(final UserConnection connection, final CompoundTag tag) {
        final StringTag translate = tag.getStringTag("translate");
        if (translate != null) {
            this.handleTranslate(connection, tag, translate);
            final ListTag<?> with = tag.getListTag("with");
            if (with != null) {
                this.processListTag(connection, with);
            }
        }
        final ListTag<?> extra = tag.getListTag("extra");
        if (extra != null) {
            this.processListTag(connection, extra);
        }
        final CompoundTag hoverEvent = tag.getCompoundTag("hoverEvent");
        if (hoverEvent != null) {
            this.handleHoverEvent(connection, hoverEvent);
        }
    }
    
    protected void handleTranslate(final UserConnection connection, final CompoundTag parentTag, final StringTag translateTag) {
    }
    
    protected void handleHoverEvent(final UserConnection connection, final CompoundTag hoverEventTag) {
        final StringTag actionTag = hoverEventTag.getStringTag("action");
        if (actionTag == null) {
            return;
        }
        final String action = actionTag.getValue();
        if (action.equals("show_text")) {
            final Tag value = hoverEventTag.get("value");
            this.processTag(connection, (value != null) ? value : hoverEventTag.get("contents"));
        }
        else if (action.equals("show_entity")) {
            this.convertLegacyEntityContents(hoverEventTag);
            final CompoundTag contents = hoverEventTag.getCompoundTag("contents");
            if (contents != null) {
                this.processTag(connection, contents.get("name"));
                final StringTag typeTag = contents.getStringTag("type");
                if (typeTag != null && this.protocol.getEntityRewriter() != null) {
                    typeTag.setValue(this.protocol.getEntityRewriter().mappedEntityIdentifier(typeTag.getValue()));
                }
            }
        }
        else if (action.equals("show_item")) {
            this.convertLegacyItemContents(hoverEventTag);
            final CompoundTag contentsTag = hoverEventTag.getCompoundTag("contents");
            if (contentsTag == null) {
                return;
            }
            final CompoundTag componentsTag = contentsTag.getCompoundTag("components");
            this.handleShowItem(connection, contentsTag, componentsTag);
            if (componentsTag != null) {
                final CompoundTag useRemainder = TagUtil.getNamespacedCompoundTag(componentsTag, "use_remainder");
                if (useRemainder != null) {
                    this.handleShowItem(connection, useRemainder);
                }
                this.handleContainerContents(connection, componentsTag);
                if (this.inputSerializerVersion() != null) {
                    this.handleWrittenBookContents(connection, componentsTag);
                }
                this.handleItemArrayContents(connection, componentsTag, "bundle_contents");
                this.handleItemArrayContents(connection, componentsTag, "charged_projectiles");
            }
        }
    }
    
    protected final void handleShowItem(final UserConnection connection, final CompoundTag itemTag) {
        this.handleShowItem(connection, itemTag, itemTag.getCompoundTag("components"));
    }
    
    protected void handleShowItem(final UserConnection connection, final CompoundTag itemTag, final CompoundTag componentsTag) {
        final StringTag idTag = itemTag.getStringTag("id");
        final String mappedId = this.protocol.getMappingData().getFullItemMappings().mappedIdentifier(idTag.getValue());
        if (mappedId != null) {
            idTag.setValue(mappedId);
        }
    }
    
    protected void handleContainerContents(final UserConnection connection, final CompoundTag tag) {
        final ListTag<CompoundTag> container = TagUtil.getNamespacedCompoundTagList(tag, "minecraft:container");
        if (container == null) {
            return;
        }
        for (final CompoundTag entryTag : container) {
            this.handleShowItem(connection, entryTag.getCompoundTag("item"));
        }
    }
    
    protected void handleWrittenBookContents(final UserConnection connection, final CompoundTag tag) {
        final CompoundTag book = TagUtil.getNamespacedCompoundTag(tag, "minecraft:written_book_content");
        if (book == null) {
            return;
        }
        final ListTag<CompoundTag> pagesTag = book.getListTag("pages", CompoundTag.class);
        if (pagesTag == null) {
            return;
        }
        for (final CompoundTag compoundTag : pagesTag) {
            final StringTag raw = compoundTag.getStringTag("raw");
            this.processJsonString(connection, raw);
            final StringTag filtered = compoundTag.getStringTag("filtered");
            this.processJsonString(connection, filtered);
        }
    }
    
    private void processJsonString(final UserConnection connection, final StringTag tag) {
        if (tag == null) {
            return;
        }
        final SerializerVersion input = this.inputSerializerVersion();
        final SerializerVersion output = this.outputSerializerVersion();
        final Tag asTag = input.toTag(input.toComponent(tag.getValue()));
        this.processTag(connection, asTag);
        tag.setValue(output.toString(output.toComponent(asTag)));
    }
    
    protected void handleItemArrayContents(final UserConnection connection, final CompoundTag tag, final String key) {
        final ListTag<CompoundTag> container = TagUtil.getNamespacedCompoundTagList(tag, key);
        if (container == null) {
            return;
        }
        for (final CompoundTag itemTag : container) {
            this.handleShowItem(connection, itemTag, itemTag.getCompoundTag("components"));
        }
    }
    
    protected SerializerVersion inputSerializerVersion() {
        return null;
    }
    
    protected SerializerVersion outputSerializerVersion() {
        return this.inputSerializerVersion();
    }
    
    private void convertLegacyEntityContents(final CompoundTag hoverEvent) {
        if (this.inputSerializerVersion() == null) {
            return;
        }
        final Tag valueTag = hoverEvent.remove("value");
        if (valueTag != null) {
            final CompoundTag tag = ComponentUtil.deserializeShowItem(valueTag, this.inputSerializerVersion());
            final CompoundTag contentsTag = new CompoundTag();
            contentsTag.put("type", tag.getStringTag("type"));
            contentsTag.put("id", tag.getStringTag("id"));
            contentsTag.put("name", this.outputSerializerVersion().toTag(this.outputSerializerVersion().toComponent(tag.getString("name"))));
            hoverEvent.put("contents", contentsTag);
        }
    }
    
    private void convertLegacyItemContents(final CompoundTag hoverEvent) {
        if (this.inputSerializerVersion() == null) {
            return;
        }
        final Tag valueTag = hoverEvent.remove("value");
        if (valueTag != null) {
            final CompoundTag tag = ComponentUtil.deserializeShowItem(valueTag, this.inputSerializerVersion());
            final CompoundTag contentsTag = new CompoundTag();
            contentsTag.put("id", tag.getStringTag("id"));
            contentsTag.put("count", tag.getIntTag("count"));
            if (tag.get("tag") instanceof CompoundTag) {
                contentsTag.putString("tag", this.outputSerializerVersion().toSNBT(tag.getCompoundTag("tag")));
            }
            hoverEvent.put("contents", contentsTag);
        }
    }
    
    public enum ReadType
    {
        JSON, 
        NBT;
    }
}
