// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.util.TagUtil;
import java.util.Iterator;
import com.viaversion.nbt.tag.ListTag;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.nbt.tag.StringTag;
import com.viaversion.viaversion.data.entity.DimensionDataImpl;
import com.viaversion.viaversion.api.data.entity.DimensionData;
import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.minecraft.RegistryEntry;
import java.util.List;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.function.Consumer;
import java.util.Map;

public class RegistryDataRewriter
{
    private final Map<String, Consumer<CompoundTag>> enchantmentEffectRewriters;
    private final Map<String, List<RegistryEntry>> toAdd;
    private final Protocol<?, ?, ?, ?> protocol;
    
    public RegistryDataRewriter(final Protocol<?, ?, ?, ?> protocol) {
        this.enchantmentEffectRewriters = new Object2ObjectArrayMap<String, Consumer<CompoundTag>>();
        this.toAdd = new Object2ObjectArrayMap<String, List<RegistryEntry>>();
        this.protocol = protocol;
    }
    
    public void handle(final PacketWrapper wrapper) {
        final String registryKey = wrapper.passthrough(Types.STRING);
        RegistryEntry[] entries = wrapper.read(Types.REGISTRY_ENTRY_ARRAY);
        entries = this.handle(wrapper.user(), registryKey, entries);
        wrapper.write(Types.REGISTRY_ENTRY_ARRAY, entries);
    }
    
    public RegistryEntry[] handle(final UserConnection connection, String key, RegistryEntry[] entries) {
        key = Key.stripMinecraftNamespace(key);
        if (key.equals("enchantment")) {
            this.updateEnchantments(entries);
        }
        else if (key.equals("trim_material")) {
            this.updateTrimMaterials(entries);
        }
        final List<RegistryEntry> toAdd = this.toAdd.get(key);
        if (toAdd != null) {
            final int length = entries.length;
            final int toAddLength = toAdd.size();
            entries = Arrays.copyOf(entries, length + toAddLength);
            for (int i = 0; i < toAddLength; ++i) {
                entries[length + i] = toAdd.get(i).copy();
            }
        }
        this.trackDimensionAndBiomes(connection, key, entries);
        return entries;
    }
    
    public void addEntries(final String registryKey, final RegistryEntry... entries) {
        this.toAdd.computeIfAbsent(Key.stripMinecraftNamespace(registryKey), $ -> new ArrayList()).addAll(List.of(entries));
    }
    
    public void addEnchantmentEffectRewriter(final String key, final Consumer<CompoundTag> rewriter) {
        this.enchantmentEffectRewriters.put(Key.stripMinecraftNamespace(key), rewriter);
    }
    
    public void trackDimensionAndBiomes(final UserConnection connection, final String registryKey, final RegistryEntry[] entries) {
        if (registryKey.equals("worldgen/biome")) {
            this.protocol.getEntityRewriter().tracker(connection).setBiomesSent(entries.length);
        }
        else if (registryKey.equals("dimension_type")) {
            final Map<String, DimensionData> dimensionDataMap = new HashMap<String, DimensionData>(entries.length);
            for (int i = 0; i < entries.length; ++i) {
                final RegistryEntry entry = entries[i];
                final String key = Key.stripMinecraftNamespace(entry.key());
                final DimensionData dimensionData = (entry.tag() != null) ? new DimensionDataImpl(i, (CompoundTag)entry.tag()) : DimensionDataImpl.withDefaultsFor(key, i);
                dimensionDataMap.put(key, dimensionData);
            }
            this.protocol.getEntityRewriter().tracker(connection).setDimensions(dimensionDataMap);
        }
    }
    
    public void updateEnchantments(final RegistryEntry[] entries) {
        for (final RegistryEntry entry : entries) {
            if (entry.tag() != null) {
                final CompoundTag tag = (CompoundTag)entry.tag();
                if (this.protocol.getMappingData().getFullItemMappings() != null) {
                    this.updateItemList(tag.getListTag("supported_items", StringTag.class));
                    this.updateItemList(tag.getListTag("primary_items", StringTag.class));
                }
                final CompoundTag effects = tag.getCompoundTag("effects");
                if (effects != null) {
                    for (final Map.Entry<String, Tag> effectEntry : effects.entrySet()) {
                        final CompoundTag value = effectEntry.getValue();
                        if (value instanceof CompoundTag) {
                            final CompoundTag compoundTag = value;
                            this.updateNestedEffect(compoundTag);
                        }
                        else {
                            final ListTag<?> value2 = effectEntry.getValue();
                            if (!(value2 instanceof ListTag)) {
                                continue;
                            }
                            final ListTag<?> listTag = value2;
                            if (listTag.getElementType() != CompoundTag.class) {
                                continue;
                            }
                            for (final Tag effectTag : listTag) {
                                this.updateNestedEffect((CompoundTag)effectTag);
                            }
                        }
                    }
                    this.updateAttributesFields(effects);
                }
            }
        }
    }
    
    public void updateTrimMaterials(final RegistryEntry[] entries) {
        if (this.protocol.getMappingData().getFullItemMappings() == null) {
            return;
        }
        for (final RegistryEntry entry : entries) {
            if (entry.tag() != null) {
                final StringTag ingredientTag = ((CompoundTag)entry.tag()).getStringTag("ingredient");
                final String mappedIngredient = this.protocol.getMappingData().getFullItemMappings().mappedIdentifier(ingredientTag.getValue());
                ingredientTag.setValue(mappedIngredient);
            }
        }
    }
    
    private void updateNestedEffect(final CompoundTag effectsTag) {
        final CompoundTag effect = effectsTag.getCompoundTag("effect");
        if (effect == null) {
            return;
        }
        this.runEffectRewriters(effect);
        final ListTag<CompoundTag> innerEffects = effect.getListTag("effects", CompoundTag.class);
        if (innerEffects == null) {
            return;
        }
        for (final CompoundTag innerEffect : innerEffects) {
            this.runEffectRewriters(innerEffect);
        }
    }
    
    private void updateAttributesFields(final CompoundTag effects) {
        if (!this.hasAttributeMappings()) {
            return;
        }
        final ListTag<CompoundTag> attributesList = TagUtil.getNamespacedCompoundTagList(effects, "attributes");
        if (attributesList == null) {
            return;
        }
        for (final CompoundTag attributeData : attributesList) {
            this.updateAttributeField(attributeData);
        }
    }
    
    private void runEffectRewriters(final CompoundTag effectTag) {
        String effect = effectTag.getString("type");
        if (effect == null) {
            return;
        }
        effect = Key.stripMinecraftNamespace(effect);
        this.updateAttributeField(effectTag);
        final Consumer<CompoundTag> rewriter = this.enchantmentEffectRewriters.get(effect);
        if (rewriter != null) {
            rewriter.accept(effectTag);
        }
    }
    
    private void updateAttributeField(final CompoundTag attributeData) {
        final StringTag attributeTag = attributeData.getStringTag("attribute");
        if (attributeTag == null) {
            return;
        }
        final FullMappings mappings = this.protocol.getMappingData().getAttributeMappings();
        final String attribute = Key.stripMinecraftNamespace(attributeTag.getValue());
        String mappedAttribute = mappings.mappedIdentifier(attribute);
        if (mappedAttribute == null) {
            mappedAttribute = mappings.mappedIdentifier(0);
        }
        attributeTag.setValue(mappedAttribute);
    }
    
    private boolean hasAttributeMappings() {
        return this.protocol.getMappingData() != null && this.protocol.getMappingData().getAttributeMappings() != null;
    }
    
    private void updateItemList(final ListTag<StringTag> listTag) {
        if (listTag == null) {
            return;
        }
        for (final StringTag tag : listTag) {
            this.updateItem(tag);
        }
    }
    
    private void updateItem(final StringTag tag) {
        final String mapped = this.protocol.getMappingData().getFullItemMappings().mappedIdentifier(tag.getValue());
        if (mapped != null) {
            tag.setValue(mapped);
        }
    }
}
