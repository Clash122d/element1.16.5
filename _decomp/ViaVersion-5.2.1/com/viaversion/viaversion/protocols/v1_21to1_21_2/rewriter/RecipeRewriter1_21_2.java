// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_21to1_21_2.rewriter;

import com.viaversion.viaversion.api.type.types.version.Types1_21_2;
import com.viaversion.viaversion.libs.fastutil.ints.IntOpenHashSet;
import java.util.Iterator;
import java.util.Comparator;
import com.viaversion.viaversion.api.minecraft.HolderSet;
import com.viaversion.viaversion.api.minecraft.item.Item;
import com.viaversion.viaversion.api.type.Type;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.protocol.packet.PacketWrapper;
import com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap;
import java.util.HashMap;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntOpenHashMap;
import java.util.ArrayList;
import com.viaversion.viaversion.api.protocol.Protocol;
import com.viaversion.viaversion.util.Key;
import com.viaversion.viaversion.libs.fastutil.ints.IntSet;
import java.util.Map;
import com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap;
import java.util.List;
import com.viaversion.viaversion.api.connection.StorableObject;
import com.viaversion.viaversion.protocols.v1_20_5to1_21.packet.ClientboundPacket1_21;
import com.viaversion.viaversion.protocols.v1_20_2to1_20_3.rewriter.RecipeRewriter1_20_3;

final class RecipeRewriter1_21_2 extends RecipeRewriter1_20_3<ClientboundPacket1_21> implements StorableObject
{
    private static final int[] EMPTY_ARRAY;
    private final List<StoneCutterRecipe> stoneCutterRecipes;
    private final Object2IntMap<String> recipeGroups;
    private final Map<String, Recipe> recipesByKey;
    private final Map<String, IntSet> recipeInputs;
    private final List<Recipe> recipes;
    private String currentRecipeIdentifier;
    
    public void setCurrentRecipeIdentifier(final String recipeIdentifier) {
        this.currentRecipeIdentifier = Key.stripMinecraftNamespace(recipeIdentifier);
    }
    
    RecipeRewriter1_21_2(final Protocol<ClientboundPacket1_21, ?, ?, ?> protocol) {
        super(protocol);
        this.stoneCutterRecipes = new ArrayList<StoneCutterRecipe>();
        this.recipeGroups = new Object2IntOpenHashMap<String>();
        this.recipesByKey = new HashMap<String, Recipe>();
        this.recipeInputs = new Object2ObjectArrayMap<String, IntSet>();
        this.recipes = new ArrayList<Recipe>();
        this.recipeGroups.defaultReturnValue(-1);
        this.recipeHandlers.put("smelting", wrapper -> this.handleSmelting("furnace_input", wrapper));
        this.recipeHandlers.put("blasting", wrapper -> this.handleSmelting("blast_furnace_input", wrapper));
        this.recipeHandlers.put("smoking", wrapper -> this.handleSmelting("smoker_input", wrapper));
        this.recipeHandlers.put("campfire_cooking", wrapper -> this.handleSmelting("campfire_input", wrapper));
    }
    
    @Override
    public void handleSimpleRecipe(final PacketWrapper wrapper) {
        final int category = wrapper.read((Type<Integer>)Types.VAR_INT);
    }
    
    @Override
    public void handleStonecutting(final PacketWrapper wrapper) {
        final int group = this.readRecipeGroup(wrapper);
        final Item[] ingredient = this.readIngredient(wrapper);
        final Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        final StoneCutterRecipe recipe = new StoneCutterRecipe(this.currentRecipeIdentifier, group, ingredient, result);
        this.stoneCutterRecipes.add(recipe);
    }
    
    private void addRecipe(final Recipe recipe) {
        this.recipes.add(recipe);
        this.recipesByKey.put(this.currentRecipeIdentifier, recipe);
    }
    
    @Override
    public void handleSmithingTransform(final PacketWrapper wrapper) {
        this.readRecipeInputs("smithing_template", wrapper);
        this.readRecipeInputs("smithing_base", wrapper);
        this.readRecipeInputs("smithing_addition", wrapper);
        wrapper.read(this.itemType());
    }
    
    @Override
    public void handleSmithingTrim(final PacketWrapper wrapper) {
        this.readRecipeInputs("smithing_template", wrapper);
        this.readRecipeInputs("smithing_base", wrapper);
        this.readRecipeInputs("smithing_addition", wrapper);
    }
    
    @Override
    public void handleCraftingShaped(final PacketWrapper wrapper) {
        final int group = this.readRecipeGroup(wrapper);
        final int category = wrapper.read((Type<Integer>)Types.VAR_INT);
        final int width = wrapper.read((Type<Integer>)Types.VAR_INT);
        final int height = wrapper.read((Type<Integer>)Types.VAR_INT);
        final int ingredientsSize = width * height;
        final Item[][] ingredients = new Item[ingredientsSize][];
        for (int i = 0; i < ingredientsSize; ++i) {
            ingredients[i] = this.readIngredient(wrapper);
        }
        final Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        final boolean showNotification = wrapper.read((Type<Boolean>)Types.BOOLEAN);
        final ShapedRecipe recipe = new ShapedRecipe(this.recipesByKey.size(), this.currentRecipeIdentifier, group, category, width, height, ingredients, result, showNotification);
        this.addRecipe(recipe);
    }
    
    @Override
    public void handleCraftingShapeless(final PacketWrapper wrapper) {
        final int group = this.readRecipeGroup(wrapper);
        final int category = wrapper.read((Type<Integer>)Types.VAR_INT);
        final int ingredientsSize = wrapper.read((Type<Integer>)Types.VAR_INT);
        final Item[][] ingredients = new Item[ingredientsSize][];
        for (int i = 0; i < ingredientsSize; ++i) {
            ingredients[i] = this.readIngredient(wrapper);
        }
        final Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        final ShapelessRecipe recipe = new ShapelessRecipe(this.recipesByKey.size(), this.currentRecipeIdentifier, group, category, ingredients, result);
        this.addRecipe(recipe);
    }
    
    public void handleSmelting(final String key, final PacketWrapper wrapper) {
        final int group = this.readRecipeGroup(wrapper);
        final int category = wrapper.read((Type<Integer>)Types.VAR_INT);
        final Item[] ingredient = this.readRecipeInputs(key, wrapper);
        final Item result = this.rewrite(wrapper.user(), wrapper.read(this.itemType()));
        final float experience = wrapper.read((Type<Float>)Types.FLOAT);
        final int cookingTime = wrapper.read((Type<Integer>)Types.VAR_INT);
        final FurnaceRecipe recipe = new FurnaceRecipe(this.recipesByKey.size(), this.currentRecipeIdentifier, group, category, ingredient, result, cookingTime, experience);
        this.addRecipe(recipe);
    }
    
    private int readRecipeGroup(final PacketWrapper wrapper) {
        final String recipeGroup = Key.stripMinecraftNamespace(wrapper.read(Types.STRING));
        if (recipeGroup.isEmpty()) {
            return -1;
        }
        if (this.recipeGroups.containsKey(recipeGroup)) {
            return this.recipeGroups.getInt(recipeGroup);
        }
        final int size = this.recipeGroups.size();
        this.recipeGroups.put(recipeGroup, size);
        return size;
    }
    
    private Item[] readIngredient(final PacketWrapper wrapper) {
        final Item[] items = wrapper.read(this.itemArrayType());
        for (int i = 0; i < items.length; ++i) {
            final Item item = items[i];
            items[i] = this.rewrite(wrapper.user(), item);
        }
        return items;
    }
    
    public HolderSet toHolderSet(final Item[] ingredient) {
        final int[] ids = new int[ingredient.length];
        for (int i = 0; i < ingredient.length; ++i) {
            ids[i] = ingredient[i].identifier();
        }
        return HolderSet.of(ids);
    }
    
    public Recipe recipe(final String key) {
        return this.recipesByKey.get(Key.stripMinecraftNamespace(key));
    }
    
    public Recipe recipe(final int displayId) {
        return (displayId >= 0 && displayId < this.recipes.size()) ? this.recipes.get(displayId) : null;
    }
    
    public void finalizeRecipes() {
        this.stoneCutterRecipes.sort(Comparator.comparing(recipe -> recipe.identifier));
    }
    
    public void writeUpdateRecipeInputs(final PacketWrapper wrapper) {
        wrapper.write(Types.VAR_INT, this.recipeInputs.size());
        for (final Map.Entry<String, IntSet> entry : this.recipeInputs.entrySet()) {
            wrapper.write(Types.STRING, entry.getKey());
            wrapper.write(Types.VAR_INT_ARRAY_PRIMITIVE, entry.getValue().toArray(RecipeRewriter1_21_2.EMPTY_ARRAY));
        }
        wrapper.write(Types.VAR_INT, this.stoneCutterRecipes.size());
        for (final StoneCutterRecipe recipe : this.stoneCutterRecipes) {
            final HolderSet ingredient = this.toHolderSet(recipe.ingredient());
            wrapper.write(Types.HOLDER_SET, ingredient);
            writeItemDisplay(wrapper, recipe.result());
        }
    }
    
    private Item[] readRecipeInputs(final String key, final PacketWrapper wrapper) {
        final Item[] ingredient = this.readIngredient(wrapper);
        final IntSet ids = this.recipeInputs.computeIfAbsent(key, $ -> new IntOpenHashSet(ingredient.length));
        for (final Item item : ingredient) {
            ids.add(item.identifier());
        }
        return ingredient;
    }
    
    private static void writeIngredientsDisplay(final PacketWrapper wrapper, final Item[][] ingredients) {
        wrapper.write(Types.VAR_INT, ingredients.length);
        for (final Item[] ingredient : ingredients) {
            writeIngredientDisplay(wrapper, ingredient);
        }
    }
    
    private static void writeIngredientDisplay(final PacketWrapper wrapper, final Item[] ingredient) {
        if (ingredient.length == 0) {
            wrapper.write(Types.VAR_INT, 0);
            return;
        }
        if (ingredient.length == 1) {
            writeItemDisplay(wrapper, ingredient[0]);
            return;
        }
        wrapper.write(Types.VAR_INT, 7);
        wrapper.write(Types.VAR_INT, ingredient.length);
        for (final Item item : ingredient) {
            writeItemDisplay(wrapper, item);
        }
    }
    
    private static void writeItemDisplay(final PacketWrapper wrapper, final Item item) {
        wrapper.write(Types.VAR_INT, 3);
        wrapper.write(Types1_21_2.ITEM, item.copy());
    }
    
    private static void writeCraftingStationDisplay(final PacketWrapper wrapper) {
        wrapper.write(Types.VAR_INT, 0);
    }
    
    static {
        EMPTY_ARRAY = new int[0];
    }
    
    interface Recipe
    {
        public static final int SLOT_DISPLAY_EMPTY = 0;
        public static final int SLOT_DISPLAY_ANY_FUEL = 1;
        public static final int SLOT_DISPLAY_ITEM = 3;
        public static final int SLOT_DISPLAY_COMPOSITE = 7;
        
        int index();
        
        String identifier();
        
        int recipeDisplayId();
        
        default Item[][] ingredients() {
            final Item[] ingredient = this.ingredient();
            return (Item[][])((ingredient == null) ? null : new Item[][] { ingredient });
        }
        
        default Item[] ingredient() {
            return null;
        }
        
        default int group() {
            return -1;
        }
        
        default boolean showNotification() {
            return true;
        }
        
        int category();
        
        void writeRecipeDisplay(final PacketWrapper p0);
    }
    
    record ShapelessRecipe(int index, String identifier, int group, int category, Item[][] ingredients, Item result) implements Recipe {
        @Override
        public int recipeDisplayId() {
            return 0;
        }
        
        @Override
        public void writeRecipeDisplay(final PacketWrapper wrapper) {
            RecipeRewriter1_21_2.writeIngredientsDisplay(wrapper, this.ingredients);
            RecipeRewriter1_21_2.writeItemDisplay(wrapper, this.result);
            RecipeRewriter1_21_2.writeCraftingStationDisplay(wrapper);
        }
    }
    
    record ShapedRecipe(int index, String identifier, int group, int category, int width, int height, Item[][] ingredients, Item result, boolean showNotification) implements Recipe {
        @Override
        public int recipeDisplayId() {
            return 1;
        }
        
        @Override
        public void writeRecipeDisplay(final PacketWrapper wrapper) {
            wrapper.write(Types.VAR_INT, this.width);
            wrapper.write(Types.VAR_INT, this.height);
            RecipeRewriter1_21_2.writeIngredientsDisplay(wrapper, this.ingredients);
            RecipeRewriter1_21_2.writeItemDisplay(wrapper, this.result);
            RecipeRewriter1_21_2.writeCraftingStationDisplay(wrapper);
        }
    }
    
    record FurnaceRecipe(int index, String identifier, int group, int category, Item[] ingredient, Item result, int duration, float experience) implements Recipe {
        @Override
        public int recipeDisplayId() {
            return 2;
        }
        
        @Override
        public void writeRecipeDisplay(final PacketWrapper wrapper) {
            RecipeRewriter1_21_2.writeIngredientDisplay(wrapper, this.ingredient);
            wrapper.write(Types.VAR_INT, 1);
            RecipeRewriter1_21_2.writeItemDisplay(wrapper, this.result);
            RecipeRewriter1_21_2.writeCraftingStationDisplay(wrapper);
            wrapper.write(Types.VAR_INT, this.duration);
            wrapper.write(Types.FLOAT, this.experience);
        }
    }
    
    record StoneCutterRecipe(String identifier, int group, Item[] ingredient, Item result) {
        public int recipeDisplayId() {
            return 3;
        }
        
        public void writeRecipeDisplay(final PacketWrapper wrapper) {
            RecipeRewriter1_21_2.writeIngredientDisplay(wrapper, this.ingredient);
            RecipeRewriter1_21_2.writeItemDisplay(wrapper, this.result);
            RecipeRewriter1_21_2.writeCraftingStationDisplay(wrapper);
        }
    }
}
