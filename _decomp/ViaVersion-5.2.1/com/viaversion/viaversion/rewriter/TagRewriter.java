// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.data.MappingData;
import java.util.Objects;
import com.viaversion.viaversion.libs.fastutil.ints.IntList;
import com.viaversion.viaversion.libs.fastutil.ints.IntArrayList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.EnumSet;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.api.minecraft.entities.EntityType;
import java.util.HashMap;
import com.viaversion.viaversion.util.Key;
import java.util.Collection;
import java.util.HashSet;
import java.util.EnumMap;
import com.viaversion.viaversion.api.protocol.Protocol;
import java.util.Set;
import com.viaversion.viaversion.api.minecraft.TagData;
import java.util.List;
import com.viaversion.viaversion.api.minecraft.RegistryType;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class TagRewriter<C extends ClientboundPacketType> implements com.viaversion.viaversion.api.rewriter.TagRewriter
{
    private static final int[] EMPTY_ARRAY;
    private final Map<RegistryType, List<TagData>> toAdd;
    private final Map<RegistryType, Map<String, String>> toRename;
    private final Map<RegistryType, Set<String>> toRemove;
    private final Set<String> toRemoveRegistries;
    private final Protocol<C, ?, ?, ?> protocol;
    
    public TagRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.toAdd = new EnumMap<RegistryType, List<TagData>>(RegistryType.class);
        this.toRename = new EnumMap<RegistryType, Map<String, String>>(RegistryType.class);
        this.toRemove = new EnumMap<RegistryType, Set<String>>(RegistryType.class);
        this.toRemoveRegistries = new HashSet<String>();
        this.protocol = protocol;
    }
    
    @Override
    public void onMappingDataLoaded() {
        if (this.protocol.getMappingData() == null) {
            return;
        }
        for (final RegistryType type : RegistryType.getValues()) {
            final List<TagData> tags = this.protocol.getMappingData().getTags(type);
            if (tags != null) {
                this.getOrComputeNewTags(type).addAll(tags);
            }
        }
    }
    
    @Override
    public void removeTags(final String registryKey) {
        this.toRemoveRegistries.add(Key.stripMinecraftNamespace(registryKey));
    }
    
    @Override
    public void removeTag(final RegistryType type, final String tagId) {
        this.toRemove.computeIfAbsent(type, t -> new HashSet()).add(Key.stripMinecraftNamespace(tagId));
    }
    
    @Override
    public void renameTag(final RegistryType type, final String tagId, final String renameTo) {
        this.toRename.computeIfAbsent(type, t -> new HashMap()).put(Key.stripMinecraftNamespace(tagId), renameTo);
    }
    
    @Override
    public void addEmptyTag(final RegistryType tagType, final String tagId) {
        this.getOrComputeNewTags(tagType).add(new TagData(tagId, TagRewriter.EMPTY_ARRAY));
    }
    
    @Override
    public void addEmptyTags(final RegistryType tagType, final String... tagIds) {
        final List<TagData> tagList = this.getOrComputeNewTags(tagType);
        for (final String id : tagIds) {
            tagList.add(new TagData(id, TagRewriter.EMPTY_ARRAY));
        }
    }
    
    @Override
    public void addEntityTag(final String tagId, final EntityType... entities) {
        final int[] ids = new int[entities.length];
        for (int i = 0; i < entities.length; ++i) {
            ids[i] = entities[i].getId();
        }
        this.addTagRaw(RegistryType.ENTITY, tagId, ids);
    }
    
    @Override
    public void addTag(final RegistryType tagType, final String tagId, final int... unmappedIds) {
        final List<TagData> newTags = this.getOrComputeNewTags(tagType);
        final IdRewriteFunction rewriteFunction = this.getRewriter(tagType);
        if (rewriteFunction != null) {
            for (int i = 0; i < unmappedIds.length; ++i) {
                final int unmappedId = unmappedIds[i];
                unmappedIds[i] = rewriteFunction.rewrite(unmappedId);
            }
        }
        newTags.add(new TagData(tagId, unmappedIds));
    }
    
    @Override
    public void addTagRaw(final RegistryType tagType, final String tagId, final int... ids) {
        this.getOrComputeNewTags(tagType).add(new TagData(tagId, ids));
    }
    
    public void register(final C packetType, final RegistryType readUntilType) {
        this.protocol.registerClientbound(packetType, this.getHandler(readUntilType));
    }
    
    public void registerGeneric(final C packetType) {
        this.protocol.registerClientbound(packetType, this::handleGeneric);
    }
    
    public PacketHandler getHandler(final RegistryType readUntilType) {
        return wrapper -> {
            RegistryType.getValues();
            final RegistryType[] array;
            final int length = array.length;
            int i = 0;
            while (i < length) {
                final RegistryType type = array[i];
                this.handle(wrapper, type);
                if (type == readUntilType) {
                    break;
                }
                else {
                    ++i;
                }
            }
        };
    }
    
    public void handleGeneric(final PacketWrapper wrapper) {
        int finalLength;
        final int length = finalLength = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        final Set<RegistryType> readTypes = EnumSet.noneOf(RegistryType.class);
        for (int i = 0; i < length; ++i) {
            final String registryKey = wrapper.read(Types.STRING);
            final String strippedKey = Key.stripMinecraftNamespace(registryKey);
            if (this.toRemoveRegistries.contains(strippedKey)) {
                --finalLength;
                for (int tagsSize = wrapper.read((Type<Integer>)Types.VAR_INT), j = 0; j < tagsSize; ++j) {
                    wrapper.read(Types.STRING);
                    wrapper.read(Types.VAR_INT_ARRAY_PRIMITIVE);
                }
            }
            else {
                wrapper.write(Types.STRING, registryKey);
                final RegistryType type = RegistryType.getByKey(strippedKey);
                if (type != null) {
                    this.handle(wrapper, type);
                    readTypes.add(type);
                }
                else {
                    this.handle(wrapper, null, null, null, null);
                }
            }
        }
        for (final Map.Entry<RegistryType, List<TagData>> entry : this.toAdd.entrySet()) {
            if (readTypes.contains(entry.getKey())) {
                continue;
            }
            wrapper.write(Types.STRING, entry.getKey().resourceLocation());
            this.appendNewTags(wrapper, entry.getKey());
            ++finalLength;
        }
        if (length != finalLength) {
            wrapper.set(Types.VAR_INT, 0, finalLength);
        }
    }
    
    public void handle(final PacketWrapper wrapper, final String registryKey) {
        final RegistryType type = RegistryType.getByKey(registryKey);
        if (type != null) {
            this.handle(wrapper, type);
        }
        else {
            this.handle(wrapper, null, null, null, null);
        }
    }
    
    public void handle(final PacketWrapper wrapper, final RegistryType registryType) {
        this.handle(wrapper, this.getRewriter(registryType), this.getNewTags(registryType), this.toRename.get(registryType), this.toRemove.get(registryType));
    }
    
    protected void handle(final PacketWrapper wrapper, final IdRewriteFunction rewriteFunction, final List<TagData> newTags, final Map<String, String> tagsToRename, final Set<String> tagsToRemove) {
        final int tagsSize = wrapper.read((Type<Integer>)Types.VAR_INT);
        final List<TagData> tags = new ArrayList<TagData>((newTags != null) ? (tagsSize + newTags.size()) : tagsSize);
        final Set<String> currentTags = new HashSet<String>(tagsSize);
        for (int i = 0; i < tagsSize; ++i) {
            String key = wrapper.read(Types.STRING);
            if (tagsToRename != null) {
                final String renamedKey = tagsToRename.get(Key.stripMinecraftNamespace(key));
                if (renamedKey != null) {
                    key = renamedKey;
                }
            }
            int[] ids = wrapper.read(Types.VAR_INT_ARRAY_PRIMITIVE);
            if (rewriteFunction != null) {
                final IntList idList = new IntArrayList(ids.length);
                for (final int id : ids) {
                    final int mappedId = rewriteFunction.rewrite(id);
                    if (mappedId != -1) {
                        idList.add(mappedId);
                    }
                }
                ids = idList.toArray(TagRewriter.EMPTY_ARRAY);
            }
            tags.add(new TagData(key, ids));
            currentTags.add(Key.stripMinecraftNamespace(key));
        }
        if (tagsToRemove != null) {
            final TagData tag;
            tags.removeIf(tag -> tagsToRemove.contains(Key.stripMinecraftNamespace(tag.identifier())));
        }
        if (newTags != null) {
            for (final TagData tag : newTags) {
                if (!currentTags.contains(Key.stripMinecraftNamespace(tag.identifier()))) {
                    tags.add(tag);
                }
            }
        }
        wrapper.write(Types.VAR_INT, tags.size());
        final Iterator<TagData> iterator2 = tags.iterator();
        while (iterator2.hasNext()) {
            final TagData tag = iterator2.next();
            wrapper.write(Types.STRING, tag.identifier());
            wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, tag.entries());
        }
    }
    
    public void appendNewTags(final PacketWrapper wrapper, final RegistryType type) {
        final List<TagData> newTags = this.getNewTags(type);
        if (newTags != null) {
            wrapper.write(Types.VAR_INT, newTags.size());
            for (final TagData tag : newTags) {
                wrapper.write(Types.STRING, tag.identifier());
                wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, tag.entries().clone());
            }
        }
        else {
            wrapper.write(Types.VAR_INT, 0);
        }
    }
    
    @Override
    public List<TagData> getNewTags(final RegistryType tagType) {
        return this.toAdd.get(tagType);
    }
    
    @Override
    public List<TagData> getOrComputeNewTags(final RegistryType tagType) {
        return this.toAdd.computeIfAbsent(tagType, type -> new ArrayList());
    }
    
    public IdRewriteFunction getRewriter(final RegistryType tagType) {
        final MappingData mappingData = this.protocol.getMappingData();
        return switch (tagType) {
            default -> throw new IncompatibleClassChangeError();
            case BLOCK -> {
                if (mappingData != null && mappingData.getBlockMappings() != null) {
                    final MappingData obj = mappingData;
                    Objects.requireNonNull(obj);
                    yield obj::getNewBlockId;
                }
                yield null;
            }
            case ITEM -> {
                if (mappingData != null && mappingData.getItemMappings() != null) {
                    final MappingData obj2 = mappingData;
                    Objects.requireNonNull(obj2);
                    yield obj2::getNewItemId;
                }
                yield null;
            }
            case ENTITY -> (this.protocol.getEntityRewriter() != null) ? (id -> this.protocol.getEntityRewriter().newEntityId(id)) : null;
            case ENCHANTMENT -> (mappingData != null && mappingData.getEnchantmentMappings() != null) ? (id -> mappingData.getEnchantmentMappings().getNewId(id)) : null;
            case FLUID,  GAME_EVENT -> null;
        };
    }
    
    static {
        EMPTY_ARRAY = new int[0];
    }
}
