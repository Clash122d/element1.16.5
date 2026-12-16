// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.api.minecraft.item.data.ArmorTrim;
import com.viaversion.viaversion.api.minecraft.item.data.PotDecorations;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.item.data.UseCooldown;
import com.viaversion.viaversion.api.minecraft.item.data.ToolProperties;
import com.viaversion.viaversion.api.minecraft.item.data.AdventureModePredicate;
import com.viaversion.viaversion.api.minecraft.item.data.JukeboxPlayable;
import com.viaversion.nbt.tag.CompoundTag;
import java.util.Iterator;
import com.viaversion.viaversion.api.minecraft.item.data.FilterableComponent;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntFunction;
import com.viaversion.viaversion.api.minecraft.data.StructuredData;
import java.util.Map;
import com.viaversion.viaversion.api.minecraft.item.data.WrittenBook;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_21_2;
import com.viaversion.viaversion.api.minecraft.Holder;
import com.viaversion.viaversion.api.minecraft.item.data.Instrument1_20_5;
import java.util.function.Function;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataKey;
import com.viaversion.viaversion.api.data.FullMappings;
import java.util.Objects;
import com.viaversion.viaversion.api.minecraft.data.StructuredDataContainer;
import com.viaversion.viaversion.api.data.MappingData;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class StructuredItemRewriter<C extends ClientboundPacketType, S extends ServerboundPacketType, T extends Protocol<C, ?, ?, S>> extends ItemRewriter<C, S, T>
{
    public static final String MARKER_KEY = "VV|custom_data";
    
    public StructuredItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType, final Type<Item> mappedItemType, final Type<Item[]> mappedItemArrayType, final Type<Item> itemCostType, final Type<Item> optionalItemCostType, final Type<Item> mappedItemCostType, final Type<Item> mappedOptionalItemCostType) {
        super(protocol, itemType, itemArrayType, mappedItemType, mappedItemArrayType, itemCostType, optionalItemCostType, mappedItemCostType, mappedOptionalItemCostType);
    }
    
    public StructuredItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType, final Type<Item> mappedItemType, final Type<Item[]> mappedItemArrayType) {
        super(protocol, itemType, itemArrayType, mappedItemType, mappedItemArrayType);
    }
    
    public StructuredItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType) {
        super(protocol, itemType, itemArrayType, itemType, itemArrayType);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        final MappingData mappingData = this.protocol.getMappingData();
        if (mappingData != null && mappingData.getItemMappings() != null) {
            item.setIdentifier(mappingData.getNewItemId(item.identifier()));
        }
        this.updateItemDataComponentTypeIds(item.dataContainer(), true);
        this.updateItemDataComponents(connection, item, true);
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item.isEmpty()) {
            return item;
        }
        final MappingData mappingData = this.protocol.getMappingData();
        if (mappingData != null && mappingData.getItemMappings() != null) {
            item.setIdentifier(mappingData.getOldItemId(item.identifier()));
        }
        this.updateItemDataComponentTypeIds(item.dataContainer(), false);
        this.updateItemDataComponents(connection, item, false);
        this.restoreTextComponents(item);
        return item;
    }
    
    protected void updateItemDataComponentTypeIds(final StructuredDataContainer container, final boolean mappedNames) {
        final MappingData mappingData = this.protocol.getMappingData();
        if (mappingData == null) {
            return;
        }
        FullMappings dataComponentMappings = mappingData.getDataComponentSerializerMappings();
        if (dataComponentMappings == null) {
            return;
        }
        if (!mappedNames) {
            dataComponentMappings = dataComponentMappings.inverse();
        }
        container.setIdLookup(this.protocol, mappedNames);
        final Protocol<?, ?, ?, ?> protocol = this.protocol;
        final FullMappings obj = dataComponentMappings;
        Objects.requireNonNull(obj);
        container.updateIds(protocol, obj::getNewId);
    }
    
    protected void updateItemDataComponents(final UserConnection connection, final Item item, final boolean clientbound) {
        final StructuredDataContainer container = item.dataContainer();
        final MappingData mappingData = this.protocol.getMappingData();
        Int2IntFunction itemIdRewriter = null;
        if (mappingData.getItemMappings() != null) {
            Int2IntFunction int2IntFunction;
            if (clientbound) {
                final MappingData obj = mappingData;
                Objects.requireNonNull(obj);
                int2IntFunction = obj::getNewItemId;
            }
            else {
                final MappingData obj2 = mappingData;
                Objects.requireNonNull(obj2);
                int2IntFunction = obj2::getOldItemId;
            }
            itemIdRewriter = int2IntFunction;
            container.replace(StructuredDataKey.TRIM1_20_5, value -> value.rewrite(itemIdRewriter));
            container.replace(StructuredDataKey.TRIM1_21_2, value -> value.rewrite(itemIdRewriter));
            container.replace(StructuredDataKey.TRIM1_21_4, value -> value.rewrite(itemIdRewriter));
            container.replace(StructuredDataKey.POT_DECORATIONS, value -> value.rewrite(itemIdRewriter));
            container.replace(StructuredDataKey.REPAIRABLE, value -> value.rewrite(itemIdRewriter));
        }
        if (mappingData.getFullItemMappings() != null) {
            final Function<String, String> itemIdRewriter2 = (Function<String, String>)(clientbound ? (id -> this.mappedIdentifier(mappingData.getFullItemMappings(), id)) : (id -> this.unmappedIdentifier(mappingData.getFullItemMappings(), id)));
            container.replace(StructuredDataKey.USE_COOLDOWN, value -> value.rewrite(itemIdRewriter));
        }
        if (mappingData.getBlockMappings() != null) {
            Int2IntFunction int2IntFunction2;
            if (clientbound) {
                final MappingData obj3 = mappingData;
                Objects.requireNonNull(obj3);
                int2IntFunction2 = obj3::getNewBlockId;
            }
            else {
                final MappingData obj4 = mappingData;
                Objects.requireNonNull(obj4);
                int2IntFunction2 = obj4::getOldBlockId;
            }
            final Int2IntFunction blockIdRewriter = int2IntFunction2;
            container.replace(StructuredDataKey.TOOL, value -> value.rewrite(blockIdRewriter));
            container.replace(StructuredDataKey.CAN_PLACE_ON, value -> value.rewrite(blockIdRewriter));
            container.replace(StructuredDataKey.CAN_BREAK, value -> value.rewrite(blockIdRewriter));
        }
        if (mappingData.getSoundMappings() != null) {
            Int2IntFunction int2IntFunction3;
            if (clientbound) {
                final MappingData obj5 = mappingData;
                Objects.requireNonNull(obj5);
                int2IntFunction3 = obj5::getNewSoundId;
            }
            else {
                final MappingData obj6 = mappingData;
                Objects.requireNonNull(obj6);
                int2IntFunction3 = obj6::getOldSoundId;
            }
            final Int2IntFunction soundIdRewriter = int2IntFunction3;
            container.replace(StructuredDataKey.INSTRUMENT1_20_5, value -> value.isDirect() ? Holder.of(value.value().rewrite(soundIdRewriter)) : value);
            container.replace(StructuredDataKey.INSTRUMENT1_21_2, value -> value.isDirect() ? Holder.of(value.value().rewrite(soundIdRewriter)) : value);
            container.replace(StructuredDataKey.JUKEBOX_PLAYABLE, value -> value.rewrite(soundIdRewriter));
        }
        if (clientbound && this.protocol.getComponentRewriter() != null) {
            this.updateComponent(connection, item, StructuredDataKey.ITEM_NAME, "item_name");
            this.updateComponent(connection, item, StructuredDataKey.CUSTOM_NAME, "custom_name");
            final Tag[] lore = container.get(StructuredDataKey.LORE);
            if (lore != null) {
                for (final Tag tag : lore) {
                    this.protocol.getComponentRewriter().processTag(connection, tag);
                }
            }
            final WrittenBook book = container.get(StructuredDataKey.WRITTEN_BOOK_CONTENT);
            if (book != null) {
                for (final FilterableComponent page : book.pages()) {
                    this.protocol.getComponentRewriter().processTag(connection, page.raw());
                    if (page.isFiltered()) {
                        this.protocol.getComponentRewriter().processTag(connection, page.filtered());
                    }
                }
            }
        }
        final ItemHandler itemHandler = clientbound ? this::handleItemToClient : this::handleItemToServer;
        for (final Map.Entry<StructuredDataKey<?>, StructuredData<?>> entry : container.data().entrySet()) {
            final StructuredData<?> data = entry.getValue();
            if (data.isEmpty()) {
                continue;
            }
            final StructuredDataKey<?> key = entry.getKey();
            final Class<?> outputClass = key.type().getOutputClass();
            if (outputClass == Item.class) {
                final StructuredData<Item> itemData = (StructuredData<Item>)data;
                itemData.setValue(itemHandler.rewrite(connection, itemData.value()));
            }
            else {
                if (outputClass != Item[].class) {
                    continue;
                }
                final StructuredData<Item[]> itemArrayData = (StructuredData<Item[]>)data;
                final Item[] items = itemArrayData.value();
                for (int i = 0; i < items.length; ++i) {
                    items[i] = itemHandler.rewrite(connection, items[i]);
                }
            }
        }
    }
    
    protected void updateComponent(final UserConnection connection, final Item item, final StructuredDataKey<Tag> key, final String backupKey) {
        final Tag name = item.dataContainer().get(key);
        if (name == null) {
            return;
        }
        final Tag originalName = name.copy();
        this.protocol.getComponentRewriter().processTag(connection, name);
        if (!name.equals(originalName)) {
            this.saveTag(this.createCustomTag(item), originalName, backupKey);
        }
    }
    
    protected void restoreTextComponents(final Item item) {
        final StructuredDataContainer data = item.dataContainer();
        final CompoundTag customData = data.get(StructuredDataKey.CUSTOM_DATA);
        if (customData == null) {
            return;
        }
        if (customData.remove(this.nbtTagName("added_custom_name")) != null) {
            data.remove(StructuredDataKey.CUSTOM_NAME);
            this.removeCustomTag(data, customData);
        }
        else {
            final Tag customName = this.removeBackupTag(customData, "custom_name");
            if (customName != null) {
                data.set(StructuredDataKey.CUSTOM_NAME, customName);
                this.removeCustomTag(data, customData);
            }
            final Tag itemName = this.removeBackupTag(customData, "item_name");
            if (itemName != null) {
                data.set(StructuredDataKey.ITEM_NAME, itemName);
                this.removeCustomTag(data, customData);
            }
        }
    }
    
    protected CompoundTag createCustomTag(final Item item) {
        final StructuredDataContainer data = item.dataContainer();
        CompoundTag customData = data.get(StructuredDataKey.CUSTOM_DATA);
        if (customData == null) {
            customData = new CompoundTag();
            customData.putBoolean("VV|custom_data", true);
            data.set(StructuredDataKey.CUSTOM_DATA, customData);
        }
        return customData;
    }
    
    protected void saveTag(final CompoundTag customData, final Tag tag, final String name) {
        final String backupName = this.nbtTagName(name);
        if (!customData.contains(backupName)) {
            customData.put(backupName, tag);
        }
    }
    
    protected Tag removeBackupTag(final CompoundTag customData, final String tagName) {
        return customData.remove(this.nbtTagName(tagName));
    }
    
    protected void removeCustomTag(final StructuredDataContainer data, final CompoundTag customData) {
        if (customData.contains("VV|custom_data") && customData.size() == 1) {
            data.remove(StructuredDataKey.CUSTOM_DATA);
        }
    }
    
    @FunctionalInterface
    private interface ItemHandler
    {
        Item rewrite(final UserConnection p0, final Item p1);
    }
}
