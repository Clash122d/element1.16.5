// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_5to1_21.rewriter;

import com.viaversion.viaversion.util.SerializerVersion;
import java.util.UUID;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.viaversion.util.UUIDUtil;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.util.Key;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.Protocol1_20_5To1_21;
import com.viaversion.viaversion.protocols.v1_20_3to1_20_5.packet.ClientboundPacket1_20_5;
import com.viaversion.viaversion.rewriter.ComponentRewriter;

public final class ComponentRewriter1_21 extends ComponentRewriter<ClientboundPacket1_20_5>
{
    public ComponentRewriter1_21(final Protocol1_20_5To1_21 protocol) {
        super(protocol, ReadType.NBT);
    }
    
    @Override
    protected void handleShowItem(final UserConnection connection, final CompoundTag itemTag, CompoundTag componentsTag) {
        super.handleShowItem(connection, itemTag, componentsTag);
        final String identifier = Key.stripMinecraftNamespace(itemTag.getString("id"));
        if (identifier.equals("trident") || identifier.equals("piglin_banner_pattern")) {
            if (componentsTag == null) {
                itemTag.put("components", componentsTag = new CompoundTag());
            }
            if (!TagUtil.containsNamespaced(componentsTag, "rarity")) {
                componentsTag.put("minecraft:rarity", new StringTag("common"));
            }
        }
        if (componentsTag == null) {
            return;
        }
        final CompoundTag attributeModifiers = TagUtil.getNamespacedCompoundTag(componentsTag, "attribute_modifiers");
        if (attributeModifiers == null) {
            return;
        }
        final ListTag<CompoundTag> modifiers = attributeModifiers.getListTag("modifiers", CompoundTag.class);
        for (final CompoundTag modifier : modifiers) {
            final String name = modifier.getString("name");
            final UUID uuid = UUIDUtil.fromIntArray(modifier.getIntArrayTag("uuid").getValue());
            final String id = Protocol1_20_5To1_21.mapAttributeUUID(uuid, name);
            modifier.putString("id", id);
        }
    }
    
    @Override
    protected SerializerVersion inputSerializerVersion() {
        return SerializerVersion.V1_20_5;
    }
}
