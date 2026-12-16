// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.rewriter;

import com.viaversion.viaversion.exception.InformativeException;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.connection.UserConnection;
import com.viaversion.viaversion.api.data.FullMappings;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import java.util.HashMap;
import java.util.Map;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class RecipeRewriter<C extends ClientboundPacketType>
{
    protected final Protocol<C, ?, ?, ?> protocol;
    protected final Map<String, RecipeConsumer> recipeHandlers;
    
    public RecipeRewriter(final Protocol<C, ?, ?, ?> protocol) {
        this.recipeHandlers = new HashMap<String, RecipeConsumer>();
        this.protocol = protocol;
        this.recipeHandlers.put("crafting_shapeless", this::handleCraftingShapeless);
        this.recipeHandlers.put("crafting_shaped", this::handleCraftingShaped);
        this.recipeHandlers.put("smelting", this::handleSmelting);
        this.recipeHandlers.put("blasting", this::handleSmelting);
        this.recipeHandlers.put("smoking", this::handleSmelting);
        this.recipeHandlers.put("campfire_cooking", this::handleSmelting);
        this.recipeHandlers.put("stonecutting", this::handleStonecutting);
        this.recipeHandlers.put("smithing", this::handleSmithing);
        this.recipeHandlers.put("smithing_transform", this::handleSmithingTransform);
        this.recipeHandlers.put("smithing_trim", this::handleSmithingTrim);
        this.recipeHandlers.put("crafting_decorated_pot", this::handleSimpleRecipe);
    }
    
    public void handleRecipeType(final PacketWrapper wrapper, final String type) {
        final RecipeConsumer handler = this.recipeHandlers.get(Key.stripMinecraftNamespace(type));
        if (handler != null) {
            handler.accept(wrapper);
        }
    }
    
    public void register(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            for (int size = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final String type = wrapper.passthrough(Types.STRING);
                wrapper.passthrough(Types.STRING);
                this.handleRecipeType(wrapper, type);
            }
        });
    }
    
    public void register1_20_5(final C packetType) {
        this.protocol.registerClientbound(packetType, wrapper -> {
            int newSize;
            for (int size = newSize = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < size; ++i) {
                final String recipeIdentifier = wrapper.read(Types.STRING);
                final FullMappings recipeSerializerMappings = this.protocol.getMappingData().getRecipeSerializerMappings();
                final int typeId = wrapper.read((Type<Integer>)Types.VAR_INT);
                final int mappedId = recipeSerializerMappings.getNewId(typeId);
                if (mappedId != -1) {
                    wrapper.write(Types.STRING, recipeIdentifier);
                    wrapper.write(Types.VAR_INT, mappedId);
                }
                else {
                    wrapper.set(Types.VAR_INT, 0, --newSize);
                }
                this.handleRecipeType(wrapper, Key.stripMinecraftNamespace(recipeSerializerMappings.identifier(typeId)));
            }
        });
    }
    
    public void handleCraftingShaped(final PacketWrapper wrapper) {
        final int ingredientsNo = wrapper.passthrough((Type<Integer>)Types.VAR_INT) * wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        wrapper.passthrough(Types.STRING);
        for (int i = 0; i < ingredientsNo; ++i) {
            this.handleIngredient(wrapper);
        }
        this.handleResult(wrapper);
    }
    
    public void handleCraftingShapeless(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        this.handleIngredients(wrapper);
        this.handleResult(wrapper);
    }
    
    public void handleSmelting(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        this.handleIngredient(wrapper);
        this.handleResult(wrapper);
        wrapper.passthrough((Type<Object>)Types.FLOAT);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
    }
    
    public void handleStonecutting(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        this.handleIngredient(wrapper);
        this.handleResult(wrapper);
    }
    
    public void handleSmithing(final PacketWrapper wrapper) {
        this.handleIngredient(wrapper);
        this.handleIngredient(wrapper);
        this.handleResult(wrapper);
    }
    
    public void handleSimpleRecipe(final PacketWrapper wrapper) {
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
    }
    
    public void handleSmithingTransform(final PacketWrapper wrapper) {
        this.handleIngredient(wrapper);
        this.handleIngredient(wrapper);
        this.handleIngredient(wrapper);
        this.handleResult(wrapper);
    }
    
    public void handleSmithingTrim(final PacketWrapper wrapper) {
        this.handleIngredient(wrapper);
        this.handleIngredient(wrapper);
        this.handleIngredient(wrapper);
    }
    
    protected int rewrite(final int itemId) {
        if (this.protocol.getMappingData() != null && this.protocol.getItemRewriter() != null) {
            return this.protocol.getMappingData().getNewItemId(itemId);
        }
        return itemId;
    }
    
    protected Item rewrite(final UserConnection connection, final Item item) {
        if (this.protocol.getItemRewriter() != null) {
            return this.protocol.getItemRewriter().handleItemToClient(connection, item);
        }
        return item;
    }
    
    protected void handleIngredient(final PacketWrapper wrapper) {
        final Item[] items = wrapper.passthroughAndMap(this.itemArrayType(), this.mappedItemArrayType());
        for (int i = 0; i < items.length; ++i) {
            final Item item = items[i];
            items[i] = this.rewrite(wrapper.user(), item);
        }
    }
    
    protected void handleIngredients(final PacketWrapper wrapper) {
        for (int ingredients = wrapper.passthrough((Type<Integer>)Types.VAR_INT), i = 0; i < ingredients; ++i) {
            this.handleIngredient(wrapper);
        }
    }
    
    protected void handleResult(final PacketWrapper wrapper) {
        final Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        wrapper.write(this.mappedItemType(), result);
    }
    
    protected Type<Item> itemType() {
        return Types.ITEM1_13_2;
    }
    
    protected Type<Item[]> itemArrayType() {
        return Types.ITEM1_13_2_ARRAY;
    }
    
    protected Type<Item> mappedItemType() {
        return this.itemType();
    }
    
    protected Type<Item[]> mappedItemArrayType() {
        return this.itemArrayType();
    }
    
    @FunctionalInterface
    public interface RecipeConsumer
    {
        void accept(final PacketWrapper p0);
    }
}
