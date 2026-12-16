// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.rewriter.ItemRewriter;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class RecipeDisplayRewriter<C extends ClientboundPacketType>
{
    protected final Protocol<C, ?, ?, ?> protocol;
    
    public RecipeDisplayRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.protocol = protocol;
    }
    
    public void registerUpdateRecipes(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough(Types.STRING);
                this.rewriteItemIds(wrapper.passthrough(Types.VAR_INT_ARRAY_PRIMITIVE));
            }
            for (int stonecutterRecipesSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < stonecutterRecipesSize; ++j) {
                this.handleIngredient(wrapper);
                this.handleSlotDisplay(wrapper);
            }
        });
    }
    
    public void registerRecipeBookAdd(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                this.handleRecipeDisplay(wrapper);
                wrapper.passthrough((Type<Object>)Types.OPTIONAL_VAR_INT);
                wrapper.passthrough((Type<Object>)Types.VAR_INT);
                if (wrapper.passthrough((Type<Boolean>)Types.BOOLEAN)) {
                    for (int ingredientsSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), j = 0; j < ingredientsSize; ++j) {
                        this.handleIngredient(wrapper);
                    }
                }
                wrapper.passthrough((Type<Object>)Types.BYTE);
            }
        });
    }
    
    public void registerPlaceGhostRecipe(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            wrapper.passthrough((Type<Object>)Types.VAR_INT);
            this.handleRecipeDisplay(wrapper);
        });
    }
    
    protected void handleShapeless(final PacketWrapper wrapper) {
        this.handleSlotDisplayList(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleShaped(final PacketWrapper wrapper) {
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        this.handleSlotDisplayList(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleFurnace(final PacketWrapper wrapper) {
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        wrapper.passthrough((Type<Object>)Types.FLOAT);
    }
    
    protected void handleStoneCutter(final PacketWrapper wrapper) {
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleSmithing(final PacketWrapper wrapper) {
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleRecipeDisplay(final PacketWrapper wrapper) {
        final int type = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        switch (type) {
            case 0: {
                this.handleShapeless(wrapper);
                break;
            }
            case 1: {
                this.handleShaped(wrapper);
                break;
            }
            case 2: {
                this.handleFurnace(wrapper);
                break;
            }
            case 3: {
                this.handleStoneCutter(wrapper);
                break;
            }
            case 4: {
                this.handleSmithing(wrapper);
                break;
            }
        }
    }
    
    protected void handleSlotDisplay(final PacketWrapper wrapper) {
        final int type = wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        switch (type) {
            case 2: {
                this.handleItemId(wrapper);
                break;
            }
            case 3: {
                this.handleItem(wrapper);
                break;
            }
            case 4: {
                wrapper.passthrough(Types.STRING);
                break;
            }
            case 5: {
                this.handleSmithingTrimSlotDisplay(wrapper);
                break;
            }
            case 6: {
                this.handleWithRemainderSlotDisplay(wrapper);
                break;
            }
            case 7: {
                this.handleSlotDisplayList(wrapper);
                break;
            }
        }
    }
    
    protected void handleSlotDisplayList(final PacketWrapper wrapper) {
        for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
            this.handleSlotDisplay(wrapper);
        }
    }
    
    protected void handleSmithingTrimSlotDisplay(final PacketWrapper wrapper) {
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleWithRemainderSlotDisplay(final PacketWrapper wrapper) {
        this.handleSlotDisplay(wrapper);
        this.handleSlotDisplay(wrapper);
    }
    
    protected void handleIngredient(final PacketWrapper wrapper) {
        final HolderSet items = wrapper.passthrough(Types.HOLDER_SET);
        if (items.hasTagKey()) {
            return;
        }
        final int[] ids = items.ids();
        for (int i = 0; i < ids.length; ++i) {
            ids[i] = this.rewriteItemId(ids[i]);
        }
    }
    
    protected void handleItemId(final PacketWrapper wrapper) {
        final int id = wrapper.read((Type<Integer>)Types.VAR_INT);
        wrapper.write(Types.VAR_INT, this.rewriteItemId(id));
    }
    
    protected void handleItem(final PacketWrapper wrapper) {
        final ItemRewriter<?> itemRewriter = this.protocol.getItemRewriter();
        final Item item = wrapper.read(itemRewriter.itemType());
        itemRewriter.handleItemToClient(wrapper.user(), item);
        wrapper.write(itemRewriter.mappedItemType(), item);
    }
    
    protected int rewriteItemId(final int id) {
        if (this.protocol.getMappingData() != null && this.protocol.getMappingData().getItemMappings() != null) {
            return this.protocol.getMappingData().getItemMappings().getNewIdOrDefault(id, id);
        }
        return id;
    }
    
    protected void rewriteItemIds(final int[] ids) {
        for (int i = 0; i < ids.length; ++i) {
            final int id = ids[i];
            ids[i] = this.rewriteItemId(id);
        }
    }
}
