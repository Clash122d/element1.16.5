// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_19_1to1_19_3.rewriter;

import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.rewriter.RecipeRewriter;
import com.viaversion.viaversion.api.protocol.packet.ClientboundPacketType;

public class RecipeRewriter1_19_3<C extends ClientboundPacketType> extends RecipeRewriter<C>
{
    public RecipeRewriter1_19_3(final Protocol<C, ?, ?, ?> protocol) {
        super(protocol);
        this.recipeHandlers.put("crafting_special_armordye", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_bookcloning", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_mapcloning", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_mapextending", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_firework_rocket", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_firework_star", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_firework_star_fade", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_tippedarrow", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_bannerduplicate", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_shielddecoration", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_shulkerboxcoloring", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_suspiciousstew", this::handleSimpleRecipe);
        this.recipeHandlers.put("crafting_special_repairitem", this::handleSimpleRecipe);
    }
    
    @Override
    public void handleCraftingShapeless(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        this.handleIngredients(wrapper);
        this.handleResult(wrapper);
    }
    
    @Override
    public void handleCraftingShaped(final PacketWrapper wrapper) {
        final int ingredients = wrapper.passthrough((Type<Integer>)Types.VAR_INT) * wrapper.passthrough((Type<Integer>)Types.VAR_INT);
        wrapper.passthrough(Types.STRING);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        for (int i = 0; i < ingredients; ++i) {
            this.handleIngredient(wrapper);
        }
        this.handleResult(wrapper);
    }
    
    @Override
    public void handleSmelting(final PacketWrapper wrapper) {
        wrapper.passthrough(Types.STRING);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
        this.handleIngredient(wrapper);
        this.handleResult(wrapper);
        wrapper.passthrough((Type<Object>)Types.FLOAT);
        wrapper.passthrough((Type<Object>)Types.VAR_INT);
    }
}
