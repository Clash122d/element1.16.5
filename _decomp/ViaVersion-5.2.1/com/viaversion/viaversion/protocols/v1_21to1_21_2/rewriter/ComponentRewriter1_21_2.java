// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter;

import java.util.Map;
import java.util.Iterator;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.util.SerializerVersion;
import com.viaversion.nbt.tag.StringTag;
import java.util.List;
import com.viaversion.nbt.tag.ListTag;
import java.util.Collections;
import com.viaversion.nbt.tag.NumberTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.util.TagUtil;
import com.viaversion.nbt.tag.CompoundTag;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.protocols.v1_21to1_21_2.Protocol1_21To1_21_2;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.rewriter.ComponentRewriter;

public final class ComponentRewriter1_21_2 extends ComponentRewriter<ClientboundPacket1_21>
{
    public ComponentRewriter1_21_2(final Protocol1_21To1_21_2 protocol) {
        super(protocol, ReadType.NBT);
    }
    
    @Override
    protected void handleShowItem(final UserConnection connection, final CompoundTag itemTag, final CompoundTag componentsTag) {
        super.handleShowItem(connection, itemTag, componentsTag);
        if (componentsTag == null) {
            return;
        }
        convertAttributes(componentsTag, this.protocol.getMappingData().getAttributeMappings());
        final CompoundTag instrument = TagUtil.getNamespacedCompoundTag(componentsTag, "instrument");
        if (instrument != null) {
            instrument.putString("description", "");
        }
        final CompoundTag food = TagUtil.getNamespacedCompoundTag(componentsTag, "food");
        if (food != null) {
            final CompoundTag convertsTo = food.getCompoundTag("using_converts_to");
            if (convertsTo != null) {
                food.remove("using_converts_to");
                componentsTag.put("minecraft:use_remainder", convertsTo);
            }
            food.remove("eat_seconds");
            food.remove("effects");
        }
        final CompoundTag enchantments = TagUtil.getNamespacedCompoundTag(componentsTag, "enchantments");
        if (enchantments != null) {
            final CompoundTag levels = enchantments.getCompoundTag("levels");
            levels.entrySet().removeIf(entry -> entry.getValue().asInt() == 0);
        }
        TagUtil.removeNamespaced(componentsTag, "fire_resistant");
        TagUtil.removeNamespaced(componentsTag, "lock");
        final StringTag customName = TagUtil.getNamespacedStringTag(componentsTag, "custom_name");
        final StringTag itemName = TagUtil.getNamespacedStringTag(componentsTag, "item_name");
        if (customName != null || itemName == null) {
            return;
        }
        final int identifier = this.protocol.getMappingData().getFullItemMappings().mappedId(itemTag.getString("id"));
        if (identifier == 952 || identifier == 1147 || identifier == 1039 || identifier == 1203 || identifier == 1200 || identifier == 1204 || identifier == 1202) {
            final SerializerVersion input = this.inputSerializerVersion();
            final SerializerVersion output = this.outputSerializerVersion();
            final CompoundTag name = new CompoundTag();
            name.putBoolean("italic", false);
            name.putString("text", "");
            final Tag nameTag = input.toTag(input.toComponent(itemName.getValue()));
            name.put("extra", new ListTag<Object>(Collections.singletonList(nameTag)));
            componentsTag.put("minecraft:custom_name", new StringTag(output.toString(output.toComponent(name))));
        }
    }
    
    public static void convertAttributes(final CompoundTag componentsTag, final FullMappings mappings) {
        final CompoundTag attributeModifiers = TagUtil.getNamespacedCompoundTag(componentsTag, "attribute_modifiers");
        if (attributeModifiers == null) {
            return;
        }
        final ListTag<CompoundTag> modifiers = attributeModifiers.getListTag("modifiers", CompoundTag.class);
        final Iterator<CompoundTag> iterator = modifiers.iterator();
        while (iterator.hasNext()) {
            final CompoundTag modifier = iterator.next();
            final StringTag attribute = modifier.getStringTag("type");
            final String mappedAttribute = mappings.mappedIdentifier(attribute.getValue());
            if (mappedAttribute != null) {
                attribute.setValue(mappedAttribute);
            }
            else {
                iterator.remove();
            }
        }
    }
    
    @Override
    protected SerializerVersion inputSerializerVersion() {
        return SerializerVersion.V1_20_5;
    }
}
