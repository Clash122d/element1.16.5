// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Recipes;

import org.bukkit.Bukkit;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.UUID;
import net.Zrips.CMILib.NBT.CMINBT;
import net.Zrips.CMILib.Container.CMIList;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.CookingRecipe;
import org.bukkit.inventory.BlastingRecipe;
import org.bukkit.inventory.SmokingRecipe;
import org.bukkit.inventory.CampfireRecipe;
import org.bukkit.inventory.StonecuttingRecipe;
import org.bukkit.inventory.SmithingRecipe;
import net.Zrips.CMILib.Container.CMINamespacedKey;
import org.bukkit.inventory.RecipeChoice;
import java.util.Map;
import java.util.LinkedHashMap;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Version.Version;
import java.util.Iterator;
import java.util.List;
import org.bukkit.inventory.FurnaceRecipe;
import org.bukkit.inventory.ShapelessRecipe;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import org.bukkit.inventory.ShapedRecipe;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Recipe;

public class CMIRecipe
{
    private Recipe recipe;
    private String identificator;
    private String customKey;
    private CMIRecipeType type;
    private CMIRecipeCraftData data;
    
    public CMIRecipe(final String identificator, final CMIRecipeType type) {
        this.recipe = null;
        this.identificator = null;
        this.customKey = null;
        this.type = null;
        this.data = null;
        this.identificator = identificator;
        this.type = type;
    }
    
    public String getIdentificator() {
        return this.identificator;
    }
    
    public CMIRecipe setIdentificator(final String identificator) {
        this.identificator = identificator;
        return this;
    }
    
    public Recipe getRecipe() {
        return this.recipe;
    }
    
    public CMIRecipe setRecipe(final Recipe recipe) {
        this.recipe = recipe;
        return this;
    }
    
    public CMIRecipeType getType() {
        return this.type;
    }
    
    public CMIRecipe setType(final CMIRecipeType type) {
        this.type = type;
        return this;
    }
    
    public ItemStack getResult() {
        return this.recipe.getResult();
    }
    
    public HashMap<Integer, ItemStack> getIngridients() {
        final HashMap<Integer, ItemStack> map = new HashMap<Integer, ItemStack>();
        switch (this.type) {
            case Shaped: {
                final ShapedRecipe src = (ShapedRecipe)this.recipe;
                final String[] shape = src.getShape();
                final List<String> chars = new ArrayList<String>();
                for (final String one : shape) {
                    chars.addAll(Arrays.asList(one.split("(?<=\\G.)")));
                }
                for (int i = 0; i < 9 && chars.size() > i; ++i) {
                    final String ch = chars.get(i);
                    final ItemStack item = src.getIngredientMap().get(ch.charAt(0));
                    if (item != null) {
                        map.put(i + 1, item);
                    }
                }
                return map;
            }
            case Shapeless: {
                final ShapelessRecipe rc = (ShapelessRecipe)this.recipe;
                int j = 0;
                for (final ItemStack one2 : rc.getIngredientList()) {
                    ++j;
                    if (one2 == null) {
                        continue;
                    }
                    map.put(j, one2);
                }
                return map;
            }
            case Furnace: {
                final FurnaceRecipe fc = (FurnaceRecipe)this.recipe;
                map.put(1, fc.getInput());
                return map;
            }
            default: {
                return null;
            }
        }
    }
    
    public static Recipe makeShapedRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe) {
        return makeShapedRecipe(result, Recipe, null);
    }
    
    public static Recipe makeShapedRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe, final String customKey) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final ShapedRecipe NewShapedRecipe = new ShapedRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Shaped, result, Recipe) : customKey), result);
            final LinkedHashMap<String, CMIRecipeIngredient> itemsused = new LinkedHashMap<String, CMIRecipeIngredient>();
            final StringBuilder ss = new StringBuilder();
            int y = 0;
            for (int i = 0; i < 9; ++i) {
                final CMIRecipeIngredient ritem = Recipe.get(i);
                if (ritem == null) {
                    ss.append(" ");
                }
                else {
                    int e = 1;
                    final ItemStack item = ritem.getItem().clone();
                    final String ident = item.toString();
                    if (!itemsused.containsKey(ident)) {
                        itemsused.put(ident, ritem.setItem(item));
                        e = ++y;
                    }
                    else {
                        e = getIndex(itemsused, ident) + 1;
                    }
                    ss.append(String.valueOf(e));
                }
            }
            NewShapedRecipe.shape(ss.toString().split("(?<=\\G...)"));
            final char[] charId = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
            int j = 0;
            for (final Map.Entry<String, CMIRecipeIngredient> one : itemsused.entrySet()) {
                final char ch = charId[j];
                final ItemStack item2 = one.getValue().getItem();
                if (item2 == null) {
                    continue;
                }
                ++j;
                NewShapedRecipe.setIngredient(ch, (RecipeChoice)one.getValue().generateChoice());
            }
            return (Recipe)NewShapedRecipe;
        }
        ShapedRecipe NewShapedRecipe = null;
        if (Version.isCurrentHigher(Version.v1_11_R1)) {
            NewShapedRecipe = new ShapedRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Shaped, result, Recipe) : customKey), result);
        }
        else {
            NewShapedRecipe = new ShapedRecipe(result);
        }
        final LinkedHashMap<String, CMIRecipeIngredient> itemsused = new LinkedHashMap<String, CMIRecipeIngredient>();
        String ss2 = "";
        int y = 0;
        for (int i = 0; i < 9; ++i) {
            final CMIRecipeIngredient ritem = Recipe.get(i);
            if (ritem == null) {
                ss2 += " ";
            }
            else {
                int e = 1;
                final ItemStack item = new ItemStack(ritem.getItem().getType(), 1, (short)ritem.getItem().getData().getData());
                if (!itemsused.containsKey(item.getType() + ":" + ritem.getItem().getData().getData())) {
                    itemsused.put(item.getType() + ":" + ritem.getItem().getData().getData(), ritem.setItem(item));
                    e = ++y;
                }
                else {
                    e = getIndex(itemsused, item.getType() + ":" + ritem.getItem().getData().getData()) + 1;
                }
                ss2 += String.valueOf(e);
            }
        }
        NewShapedRecipe.shape(ss2.split("(?<=\\G...)"));
        final char[] charId = { '1', '2', '3', '4', '5', '6', '7', '8', '9' };
        int j = 0;
        for (final Map.Entry<String, CMIRecipeIngredient> one : itemsused.entrySet()) {
            final char ch = charId[j];
            final ItemStack item2 = one.getValue().getItem();
            if (item2 == null) {
                continue;
            }
            ++j;
            NewShapedRecipe.setIngredient(ch, item2.getData());
        }
        return (Recipe)NewShapedRecipe;
    }
    
    public static int getIndex(final LinkedHashMap<String, CMIRecipeIngredient> itemsused, final Object value) {
        int result = 0;
        for (final Map.Entry<String, CMIRecipeIngredient> entry : itemsused.entrySet()) {
            if (entry.getKey().equals(value)) {
                return result;
            }
            ++result;
        }
        return -1;
    }
    
    public static Recipe makeShaplessRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> recipe) {
        return makeShaplessRecipe(result, recipe, null, null);
    }
    
    public static Recipe makeShaplessRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> recipe, final String customKey) {
        return makeShaplessRecipe(result, recipe, null, customKey);
    }
    
    public static Recipe makeShaplessRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> recipe, final CMINamespacedKey key) {
        return makeShaplessRecipe(result, recipe, key, null);
    }
    
    public static Recipe makeShaplessRecipe(final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> recipe, final CMINamespacedKey key, final String customKey) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            final ShapelessRecipe NewShapelessRecipe = new ShapelessRecipe((key == null) ? new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Shapeless, result, recipe) : customKey) : new NamespacedKey(key.getNamespace(), key.getKey()), result);
            for (final CMIRecipeIngredient item : recipe.values()) {
                if (item == null) {
                    continue;
                }
                NewShapelessRecipe.addIngredient((RecipeChoice)item.generateChoice());
            }
            return (Recipe)NewShapelessRecipe;
        }
        ShapelessRecipe NewShapelessRecipe = null;
        if (Version.isCurrentHigher(Version.v1_11_R1)) {
            NewShapelessRecipe = new ShapelessRecipe((key == null) ? new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Shapeless, result, recipe) : customKey) : new NamespacedKey(key.getNamespace(), key.getKey()), result);
        }
        else {
            NewShapelessRecipe = new ShapelessRecipe(result);
        }
        for (final CMIRecipeIngredient item : recipe.values()) {
            if (item == null) {
                continue;
            }
            NewShapelessRecipe.addIngredient(1, item.getItem().getData());
        }
        return (Recipe)NewShapelessRecipe;
    }
    
    public static Recipe makeFurnaceRecipe(final ItemStack result, final CMIRecipeIngredient Recipe) {
        return makeFurnaceRecipe(result, Recipe, null, null);
    }
    
    public static Recipe makeFurnaceRecipe(final ItemStack result, final CMIRecipeIngredient Recipe, final CMIRecipeCraftData temp) {
        return makeFurnaceRecipe(result, Recipe, temp, null);
    }
    
    public static Recipe makeFurnaceRecipe(final ItemStack result, final CMIRecipeIngredient Recipe, final CMIRecipeCraftData temp, final String customKey) {
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            float exp = 0.1f;
            int duration = 60;
            if (temp != null) {
                exp = temp.getExp();
                duration = temp.getCookingTime();
            }
            return (Recipe)new FurnaceRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Furnace, result, Recipe) : customKey), result, (RecipeChoice)Recipe.generateChoice(), exp, duration);
        }
        final FurnaceRecipe NewShapelessRecipe = new FurnaceRecipe(result, Recipe.getItem().getData());
        return (Recipe)NewShapelessRecipe;
    }
    
    public static Recipe makeSmithingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeIngredient ingredient2) {
        return makeSmithingRecipe(result, ingredient1, ingredient2, null);
    }
    
    public static Recipe makeSmithingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeIngredient ingredient2, final String customKey) {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
            return null;
        }
        return (Recipe)new SmithingRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Smithing, result, ingredient1, ingredient2) : customKey), result, (RecipeChoice)ingredient1.generateChoice(), (RecipeChoice)ingredient2.generateChoice());
    }
    
    public static Recipe makeStonecuttingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1) {
        return makeStonecuttingRecipe(result, ingredient1, null);
    }
    
    public static Recipe makeStonecuttingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final String customKey) {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
            return null;
        }
        return (Recipe)new StonecuttingRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Stonecutting, result, ingredient1) : customKey), result, (RecipeChoice)ingredient1.generateChoice());
    }
    
    public static Recipe makeCampfireRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp) {
        return makeCampfireRecipe(result, ingredient1, temp, null);
    }
    
    public static Recipe makeCampfireRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp, final String customKey) {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
            return null;
        }
        float exp = 0.1f;
        int duration = 60;
        if (temp != null) {
            exp = temp.getExp();
            duration = temp.getCookingTime();
        }
        return (Recipe)new CampfireRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Campfire, result, ingredient1) : customKey), result, (RecipeChoice)ingredient1.generateChoice(), exp, duration);
    }
    
    public static Recipe makeSmokingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp) {
        return makeSmokingRecipe(result, ingredient1, temp, null);
    }
    
    public static Recipe makeSmokingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp, final String customKey) {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
            return null;
        }
        float exp = 0.1f;
        int duration = 60;
        if (temp != null) {
            exp = temp.getExp();
            duration = temp.getCookingTime();
        }
        return (Recipe)new SmokingRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Smoking, result, ingredient1) : customKey), result, (RecipeChoice)ingredient1.generateChoice(), exp, duration);
    }
    
    public static Recipe makeBlastingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp) {
        return makeBlastingRecipe(result, ingredient1, temp, null);
    }
    
    public static Recipe makeBlastingRecipe(final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeCraftData temp, final String customKey) {
        if (Version.isCurrentEqualOrLower(Version.v1_13_R1)) {
            return null;
        }
        float exp = 0.1f;
        int duration = 60;
        if (temp != null) {
            exp = temp.getExp();
            duration = temp.getCookingTime();
        }
        return (Recipe)new BlastingRecipe(new NamespacedKey((Plugin)CMILib.getInstance(), (customKey == null) ? getRecipeIdentificator(CMIRecipeType.Blasting, result, ingredient1) : customKey), result, (RecipeChoice)ingredient1.generateChoice(), exp, duration);
    }
    
    public static Recipe createRecipe(final CMIRecipeType type, final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe) {
        return createRecipe(type, result, Recipe, null);
    }
    
    public static Recipe createRecipe(final CMIRecipeType type, final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe, final CMIRecipeCraftData temp) {
        return createRecipe(type, result, Recipe, temp, null);
    }
    
    public static Recipe createRecipe(final CMIRecipeType type, final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe, final CMIRecipeCraftData temp, final String customKey) {
        Recipe recipe = null;
        switch (type) {
            case Shaped: {
                recipe = makeShapedRecipe(result, Recipe, customKey);
                break;
            }
            case Shapeless: {
                recipe = makeShaplessRecipe(result, Recipe, customKey);
                break;
            }
            case Furnace: {
                recipe = makeFurnaceRecipe(result, Recipe.get(0), temp, customKey);
                break;
            }
            case Smithing: {
                recipe = makeSmithingRecipe(result, Recipe.get(0), Recipe.get(1), customKey);
                break;
            }
            case Stonecutting: {
                recipe = makeStonecuttingRecipe(result, Recipe.get(0), customKey);
                break;
            }
            case Campfire: {
                recipe = makeCampfireRecipe(result, Recipe.get(0), temp, customKey);
                break;
            }
            case Smoking: {
                recipe = makeSmokingRecipe(result, Recipe.get(0), temp, customKey);
                break;
            }
            case Blasting: {
                recipe = makeBlastingRecipe(result, Recipe.get(0), temp, customKey);
                break;
            }
        }
        return recipe;
    }
    
    public static List<ItemStack> getIngredientsList(final Recipe recipe) {
        final List<ItemStack> list = new ArrayList<ItemStack>();
        for (final CMIRecipeIngredient one : getIngredientsMap(recipe).values()) {
            if (one.getItem() != null) {
                list.add(one.getItem());
            }
        }
        return list;
    }
    
    public HashMap<Integer, CMIRecipeIngredient> getIngredients() {
        return getIngredientsMap(this.recipe);
    }
    
    public static HashMap<Integer, CMIRecipeIngredient> getIngredientsMap(final Recipe recipe) {
        final HashMap<Integer, CMIRecipeIngredient> map = new HashMap<Integer, CMIRecipeIngredient>();
        if (recipe == null) {
            return map;
        }
        if (recipe instanceof ShapelessRecipe) {
            final ShapelessRecipe rc = (ShapelessRecipe)recipe;
            for (int i = 0; i < rc.getIngredientList().size(); ++i) {
                final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(rc.getIngredientList().get(i));
                if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                    setChoice(rc.getChoiceList().get(i), CMIri);
                }
                map.put(i, CMIri);
            }
        }
        else if (recipe instanceof ShapedRecipe) {
            final ShapedRecipe rc2 = (ShapedRecipe)recipe;
            final String[] shape = rc2.getShape();
            int j = -1;
            for (int x = 0; x < 3 && shape.length > x; ++x) {
                final String line = shape[x];
                for (int z = 0; z < 3; ++z) {
                    ++j;
                    if (line.length() > z) {
                        final char oneS = line.charAt(z);
                        final ItemStack item = rc2.getIngredientMap().get(oneS);
                        if (item != null) {
                            final CMIRecipeIngredient CMIri2 = new CMIRecipeIngredient(item);
                            if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                                setChoice(rc2.getChoiceMap().get(oneS), CMIri2);
                            }
                            map.put(j, CMIri2);
                        }
                    }
                }
            }
        }
        else if (recipe instanceof FurnaceRecipe) {
            final FurnaceRecipe rc3 = (FurnaceRecipe)recipe;
            final CMIRecipeIngredient CMIri3 = new CMIRecipeIngredient(rc3.getInput());
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                setChoice(rc3.getInputChoice(), CMIri3);
            }
            map.put(0, CMIri3);
        }
        else {
            final CMIRecipeType recipeType = CMIRecipeType.getByName(recipe.getClass().getSimpleName());
            switch (recipeType) {
                case Blasting: {
                    final BlastingRecipe brc = (BlastingRecipe)recipe;
                    final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(brc.getInput());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(brc.getInputChoice(), CMIri);
                    }
                    map.put(0, CMIri);
                    break;
                }
                case Campfire: {
                    final CampfireRecipe cfr = (CampfireRecipe)recipe;
                    final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(cfr.getInput());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(cfr.getInputChoice(), CMIri);
                    }
                    map.put(0, CMIri);
                    break;
                }
                case Cooking: {
                    final CookingRecipe cor = (CookingRecipe)recipe;
                    final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(cor.getInput());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(cor.getInputChoice(), CMIri);
                    }
                    map.put(0, CMIri);
                    break;
                }
                case Merchant: {
                    final MerchantRecipe mer = (MerchantRecipe)recipe;
                    for (int k = 0; k < mer.getIngredients().size(); ++k) {
                        final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(mer.getIngredients().get(k));
                        map.put(k, CMIri);
                    }
                    break;
                }
                case Smoking: {
                    final SmokingRecipe smr = (SmokingRecipe)recipe;
                    final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(smr.getInput());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(smr.getInputChoice(), CMIri);
                    }
                    map.put(0, CMIri);
                    break;
                }
                case Stonecutting: {
                    final StonecuttingRecipe str = (StonecuttingRecipe)recipe;
                    final CMIRecipeIngredient CMIri = new CMIRecipeIngredient(str.getInput());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(str.getInputChoice(), CMIri);
                    }
                    map.put(0, CMIri);
                    break;
                }
                case Smithing: {
                    final SmithingRecipe smtr = (SmithingRecipe)recipe;
                    CMIRecipeIngredient CMIri = new CMIRecipeIngredient(smtr.getBase().getItemStack());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(smtr.getBase(), CMIri);
                    }
                    map.put(0, CMIri);
                    CMIri = new CMIRecipeIngredient(smtr.getAddition().getItemStack());
                    if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                        setChoice(smtr.getAddition(), CMIri);
                    }
                    map.put(1, CMIri);
                    break;
                }
            }
        }
        return map;
    }
    
    private static void setChoice(final RecipeChoice choice, final CMIRecipeIngredient CMIri) {
        try {
            if (choice instanceof RecipeChoice.ExactChoice) {
                CMIri.setChoice(CMIRecipeChoice.byItemStack);
            }
            else {
                CMIri.setChoice(CMIRecipeChoice.byMaterial);
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    public static String getRecipeIdentificator(final CMIRecipeType type, final Recipe recipe) {
        return getRecipeIdentificator(type, recipe.getResult(), getIngredientsMap(recipe));
    }
    
    private static String getRecipeIdentificator(final CMIRecipeType type, final ItemStack result, final CMIRecipeIngredient ingredient1, final CMIRecipeIngredient ingredient2) {
        final HashMap<Integer, CMIRecipeIngredient> temp = new HashMap<Integer, CMIRecipeIngredient>();
        temp.put(1, ingredient1);
        temp.put(2, ingredient2);
        return getRecipeIdentificator(type, result, temp);
    }
    
    private static String getRecipeIdentificator(final CMIRecipeType type, final ItemStack result, final CMIRecipeIngredient ingredient1) {
        final HashMap<Integer, CMIRecipeIngredient> temp = new HashMap<Integer, CMIRecipeIngredient>();
        temp.put(1, ingredient1);
        return getRecipeIdentificator(type, result, temp);
    }
    
    private static String getRecipeIdentificator(final CMIRecipeType type, final ItemStack result, final HashMap<Integer, CMIRecipeIngredient> Recipe) {
        final StringBuilder str = new StringBuilder();
        str.append(type.toString());
        str.append(result.getType() + ":" + result.getAmount());
        for (final Map.Entry<Integer, CMIRecipeIngredient> one : Recipe.entrySet()) {
            if (one.getValue().getItem() == null) {
                continue;
            }
            if (one.getValue().getChoice().equals(CMIRecipeChoice.byItemStack)) {
                if (one.getValue().getItem().hasItemMeta()) {
                    final ItemMeta meta = one.getValue().getItem().getItemMeta();
                    if (meta.hasDisplayName()) {
                        str.append(":" + meta.getDisplayName());
                    }
                    if (meta.hasLore()) {
                        str.append(CMIList.listToString(meta.getLore()));
                    }
                }
                final CMINBT nbt = new CMINBT(one.getValue().getItem());
                final Integer value = nbt.getInt("CustomModelData");
                if (value != null) {
                    str.append(":" + value);
                }
            }
            str.append(one.getValue().getItem().getType() + ":" + one.getValue().getItem().getAmount() + ":" + (one.getValue().getChoice().equals(CMIRecipeChoice.byItemStack) ? "1:" : "") + one.getKey());
        }
        return UUID.nameUUIDFromBytes(str.toString().getBytes()).toString();
    }
    
    public static Recipe getRecipe(final CMINamespacedKey key) {
        if (Version.isCurrentEqualOrHigher(Version.v1_17_R1)) {
            return Bukkit.getServer().getRecipe(new NamespacedKey(key.getNamespace(), key.getKey()));
        }
        final Iterator<Recipe> iter = Bukkit.getServer().recipeIterator();
        while (iter.hasNext()) {
            final Recipe recipe = iter.next();
            final CMINamespacedKey subKey = CMINamespacedKey.getKey(recipe);
            if (subKey != null && subKey.toString().equals(key.toString())) {
                return recipe;
            }
        }
        return null;
    }
    
    public CMIRecipeCraftData getData() {
        return this.data;
    }
    
    public CMIRecipe setData(final CMIRecipeCraftData data) {
        this.data = data;
        return this;
    }
    
    public String getCustomKey() {
        return this.customKey;
    }
    
    public CMIRecipe setCustomKey(final String customKey) {
        this.customKey = customKey;
        return this;
    }
}
