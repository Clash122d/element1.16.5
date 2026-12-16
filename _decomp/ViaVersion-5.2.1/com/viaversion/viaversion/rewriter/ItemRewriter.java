// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.data.Mappings;
import com.viaversion.nbt.tag.Tag;
import com.viaversion.viaversion.api.rewriter.ComponentRewriter;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandler;
import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.protocol.remapper.PacketHandlers;
import com.viaversion.viaversion.util.Limit;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.rewriter.RewriterBase;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ServerboundPacketType;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class ItemRewriter<C extends ClientboundPacketType, S extends ServerboundPacketType, T extends Protocol<C, ?, ?, S>> extends RewriterBase<T> implements com.viaversion.viaversion.api.rewriter.ItemRewriter<T>
{
    private final Type<Item> itemType;
    private final Type<Item> mappedItemType;
    private final Type<Item[]> itemArrayType;
    private final Type<Item[]> mappedItemArrayType;
    private final Type<Item> itemCostType;
    private final Type<Item> mappedItemCostType;
    private final Type<Item> optionalItemCostType;
    private final Type<Item> mappedOptionalItemCostType;
    
    public ItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType, final Type<Item> mappedItemType, final Type<Item[]> mappedItemArrayType, final Type<Item> itemCostType, final Type<Item> optionalItemCostType, final Type<Item> mappedItemCostType, final Type<Item> mappedOptionalItemCostType) {
        super(protocol);
        this.itemType = itemType;
        this.itemArrayType = itemArrayType;
        this.mappedItemType = mappedItemType;
        this.mappedItemArrayType = mappedItemArrayType;
        this.itemCostType = itemCostType;
        this.mappedItemCostType = mappedItemCostType;
        this.optionalItemCostType = optionalItemCostType;
        this.mappedOptionalItemCostType = mappedOptionalItemCostType;
    }
    
    public ItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType, final Type<Item> mappedItemType, final Type<Item[]> mappedItemArrayType) {
        this(protocol, itemType, itemArrayType, mappedItemType, mappedItemArrayType, null, null, null, null);
    }
    
    public ItemRewriter(final T protocol, final Type<Item> itemType, final Type<Item[]> itemArrayType) {
        this(protocol, itemType, itemArrayType, itemType, itemArrayType);
    }
    
    @Override
    public Item handleItemToClient(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (this.protocol.getMappingData() != null && this.protocol.getMappingData().getItemMappings() != null) {
            item.setIdentifier(this.protocol.getMappingData().getNewItemId(item.identifier()));
        }
        return item;
    }
    
    @Override
    public Item handleItemToServer(final UserConnection connection, final Item item) {
        if (item == null) {
            return null;
        }
        if (this.protocol.getMappingData() != null && this.protocol.getMappingData().getItemMappings() != null) {
            item.setIdentifier(this.protocol.getMappingData().getOldItemId(item.identifier()));
        }
        return item;
    }
    
    public void registerSetContent(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            final Item[] items = wrapper.passthroughAndMap(this.itemArrayType, this.mappedItemArrayType);
            for (int i = 0; i < items.length; ++i) {
                items[i] = this.handleItemToClient(wrapper.user(), items[i]);
            }
        });
    }
    
    public void registerSetContent1_17_1(final C packetType) {
        this.registerSetContent1_17_1(packetType, Types.UNSIGNED_BYTE);
    }
    
    public void registerSetContent1_21_2(final C packetType) {
        this.registerSetContent1_17_1(packetType, Types.VAR_INT);
    }
    
    private void registerSetContent1_17_1(final C packetType, final Type<? extends Number> containerIdType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)containerIdType);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            final Item[] items = wrapper.passthroughAndMap(this.itemArrayType, this.mappedItemArrayType);
            for (int i = 0; i < items.length; ++i) {
                items[i] = this.handleItemToClient(wrapper.user(), items[i]);
            }
            this.passthroughClientboundItem(wrapper);
        });
    }
    
    public void registerOpenScreen(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.handleMenuType(wrapper);
        });
    }
    
    public void handleMenuType(final PacketWrapper wrapper) {
        final int windowType = wrapper.read((Type<Integer>)Types.VAR_INT);
        final int mappedId = this.protocol.getMappingData().getMenuMappings().getNewId(windowType);
        if (mappedId == -1) {
            wrapper.cancel();
            return;
        }
        wrapper.write(Types.VAR_INT, mappedId);
    }
    
    public void registerSetSlot(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            this.passthroughClientboundItem(wrapper);
        });
    }
    
    public void registerSetSlot1_17_1(final C packetType) {
        this.registerSetSlot1_17_1(packetType, Types.UNSIGNED_BYTE);
    }
    
    public void registerSetSlot1_21_2(final C packetType) {
        this.registerSetSlot1_17_1(packetType, Types.VAR_INT);
    }
    
    private void registerSetSlot1_17_1(final C packetType, final Type<? extends Number> containerIdType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)containerIdType);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            this.passthroughClientboundItem(wrapper);
        });
    }
    
    public void registerSetEquippedItem(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.passthroughClientboundItem(wrapper);
        });
    }
    
    public void registerSetEquipment(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            byte slot;
            do {
                slot = wrapper.passthrough((Type<Byte>)Types.BYTE);
                this.passthroughClientboundItem(wrapper);
            } while (slot < 0);
        });
    }
    
    public void registerSetCreativeModeSlot(final S packetType) {
        ((Protocol<CU, CM, SM, ?>)this.protocol).registerServerbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.SHORT);
            this.passthroughServerboundItem(wrapper);
        });
    }
    
    public void registerContainerClick(final S packetType) {
        ((Protocol<CU, CM, SM, ?>)this.protocol).registerServerbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.passthroughServerboundItem(wrapper);
        });
    }
    
    public void registerContainerClick1_17_1(final S packetType) {
        this.registerContainerClick1_17_1(packetType, Types.UNSIGNED_BYTE);
    }
    
    public void registerContainerClick1_21_2(final S packetType) {
        this.registerContainerClick1_17_1(packetType, Types.VAR_INT);
    }
    
    public void registerContainerClick1_17_1(final S packetType, final Type<? extends Number> containerIdType) {
        ((Protocol<CU, CM, SM, ?>)this.protocol).registerServerbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)containerIdType);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            wrapper.passthrough((Type<Object>)Types.SHORT);
            wrapper.passthrough((Type<Object>)Types.BYTE);
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int length = Limit.max(wrapper.passthrough((Type<Integer>)Types.VAR_INT), 128), i = 0; i < length; ++i) {
                wrapper.passthrough((Type<Object>)Types.SHORT);
                this.passthroughServerboundItem(wrapper);
            }
            this.passthroughServerboundItem(wrapper);
        });
    }
    
    public void registerSetPlayerInventory(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.passthroughClientboundItem(wrapper);
        });
    }
    
    public void registerCooldown(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            final int itemId = wrapper.read((Type<Integer>)Types.VAR_INT);
            wrapper.write(Types.VAR_INT, this.protocol.getMappingData().getNewItemId(itemId));
        });
    }
    
    public void registerCooldown1_21_2(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            String itemIdentifier = wrapper.read(Types.STRING);
            if (itemIdentifier != null) {
                itemIdentifier = this.mappedIdentifier(this.protocol.getMappingData().getFullItemMappings(), itemIdentifier);
            }
            wrapper.write(Types.STRING, itemIdentifier);
        });
    }
    
    public void registerCustomPayloadTradeList(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, new PacketHandlers() {
            @Override
            protected void register() {
                this.map(Types.STRING);
                this.handlerSoftFail(wrapper -> {
                    final String channel = wrapper.get(Types.STRING, 0);
                    if (channel.equals("MC|TrList")) {
                        ItemRewriter.this.handleTradeList(wrapper);
                    }
                });
            }
        });
    }
    
    public void handleTradeList(final PacketWrapper wrapper) {
        wrapper.passthrough((Type<Object>)Types.INT);
        for (int size = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE), i = 0; i < size; ++i) {
            this.passthroughClientboundItem(wrapper);
            this.passthroughClientboundItem(wrapper);
            if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                this.passthroughClientboundItem(wrapper);
            }
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            wrapper.passthrough((Type<Object>)Types.INT);
            wrapper.passthrough((Type<Object>)Types.INT);
        }
    }
    
    public void registerMerchantOffers(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size = wrapper.passthrough((Type<Short>)Types.UNSIGNED_BYTE), i = 0; i < size; ++i) {
                this.passthroughClientboundItem(wrapper);
                this.passthroughClientboundItem(wrapper);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    this.passthroughClientboundItem(wrapper);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.INT);
            }
        });
    }
    
    public void registerMerchantOffers1_19(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                this.passthroughClientboundItem(wrapper);
                this.passthroughClientboundItem(wrapper);
                this.passthroughClientboundItem(wrapper);
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.INT);
            }
        });
    }
    
    public void registerMerchantOffers1_20_5(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final Item input = wrapper.read(this.itemCostType);
                wrapper.write(this.mappedItemCostType, this.handleItemToClient(wrapper.user(), input));
                this.passthroughClientboundItem(wrapper);
                final Item secondInput = wrapper.read(this.optionalItemCostType);
                if (secondInput != null) {
                    this.handleItemToClient(wrapper.user(), secondInput);
                }
                wrapper.write(this.mappedOptionalItemCostType, secondInput);
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.INT);
                wrapper.passthrough((Type<Object>)Types.FLOAT);
                wrapper.passthrough((Type<Object>)Types.INT);
            }
        });
    }
    
    public void registerAdvancements(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    final JsonElement title = wrapper.passthrough(Types.COMPONENT);
                    final JsonElement description = wrapper.passthrough(Types.COMPONENT);
                    final ComponentRewriter componentRewriter = this.protocol.getComponentRewriter();
                    if (componentRewriter != null) {
                        componentRewriter.processText(wrapper.user(), title);
                        componentRewriter.processText(wrapper.user(), description);
                    }
                    this.passthroughClientboundItem(wrapper);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                wrapper.passthrough(Types.STRING_ARRAY);
                for (int arrayLength = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array = 0; array < arrayLength; ++array) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
            }
        });
    }
    
    public void registerAdvancements1_20_3(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.OPTIONAL_STRING);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    final Tag title = wrapper.passthrough(Types.TAG);
                    final Tag description = wrapper.passthrough(Types.TAG);
                    final ComponentRewriter componentRewriter = this.protocol.getComponentRewriter();
                    if (componentRewriter != null) {
                        componentRewriter.processTag(wrapper.user(), title);
                        componentRewriter.processTag(wrapper.user(), description);
                    }
                    this.passthroughClientboundItem(wrapper);
                    wrapper.passthrough((Type<Object>)Types.VAR_INT);
                    final int flags = wrapper.passthrough((Type<Integer>)Types.INT);
                    if ((flags & 0x1) != 0x0) {
                        wrapper.passthrough(Types.STRING);
                    }
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                    wrapper.passthrough((Type<Object>)Types.FLOAT);
                }
                for (int requirements = wrapper.passthrough((Type<Integer>)Types.VAR_INT), array = 0; array < requirements; ++array) {
                    wrapper.passthrough(Types.STRING_ARRAY);
                }
                wrapper.passthrough((Type<Object>)Types.BOOLEAN);
            }
        });
    }
    
    public void registerContainerSetData(final C packetType) {
        ((Protocol<?, CM, SM, SU>)this.protocol).registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.UNSIGNED_BYTE);
            final Mappings mappings = this.protocol.getMappingData().getEnchantmentMappings();
            if (mappings != null) {
                final short property = wrapper.passthrough((Type<Short>)Types.SHORT);
                if (property >= 4 && property <= 6) {
                    final short enchantmentId = (short)mappings.getNewId(wrapper.read((Type<Short>)Types.SHORT));
                    wrapper.write(Types.SHORT, enchantmentId);
                }
            }
        });
    }
    
    protected void passthroughClientboundItem(final PacketWrapper wrapper) {
        final Item item = this.handleItemToClient(wrapper.user(), wrapper.read(this.itemType));
        wrapper.write(this.mappedItemType, item);
    }
    
    protected void passthroughServerboundItem(final PacketWrapper wrapper) {
        final Item item = this.handleItemToServer(wrapper.user(), wrapper.read(this.mappedItemType));
        wrapper.write(this.itemType, item);
    }
    
    protected String mappedIdentifier(final FullMappings mappings, final String identifier) {
        if (mappings.id(identifier) == -1) {
            return identifier;
        }
        return mappings.mappedIdentifier(identifier);
    }
    
    protected String unmappedIdentifier(final FullMappings mappings, final String mappedIdentifier) {
        if (mappings.mappedId(mappedIdentifier) == -1) {
            return mappedIdentifier;
        }
        return mappings.identifier(mappedIdentifier);
    }
    
    @Override
    public Type<Item> itemType() {
        return this.itemType;
    }
    
    @Override
    public Type<Item[]> itemArrayType() {
        return this.itemArrayType;
    }
    
    @Override
    public Type<Item> mappedItemType() {
        return this.mappedItemType;
    }
    
    @Override
    public Type<Item[]> mappedItemArrayType() {
        return this.mappedItemArrayType;
    }
}
