// 
// Decompiled by Procyon v0.6.0
// 

package ru.cyanoriss.leetrecipes;

import org.bukkit.Keyed;
import java.util.Iterator;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.Recipe;
import org.bukkit.Bukkit;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;

public class Recipes
{
    public static void register(final ConfigurationSection section, final String name) {
        try {
            final String type = section.getString("type");
            if (type.equalsIgnoreCase("shaped")) {
                final List<String> matrix = section.getStringList("matrix");
                String[] item = null;
                final List<String[]> items = (List<String[]>)section.getStringList("items").stream().map(item -> item.split(":")).collect(Collectors.toList());
                final String result = section.getString("result");
                final ShapedRecipe recipe = new ShapedRecipe(new NamespacedKey((Plugin)LeetRecipes.getInstance(), name), Items.stringToItemStack(result));
                recipe.shape((String[])matrix.toArray(new String[0]));
                final Iterator<String[]> iterator = items.iterator();
                while (iterator.hasNext()) {
                    item = iterator.next();
                    recipe.setIngredient(item[0].charAt(0), (RecipeChoice)new RecipeChoice.ExactChoice(Items.stringToItemStack(item[1])));
                }
                Bukkit.addRecipe((Recipe)recipe);
            }
            else {
                if (!type.equalsIgnoreCase("shapeless")) {
                    throw new IllegalArgumentException("\u0422\u0438\u043f \u0440\u0435\u0446\u0435\u043f\u0442\u0430 " + type + " \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442");
                }
                final List<String> items2 = section.getStringList("items");
                final String result2 = section.getString("result");
                final ShapelessRecipe recipe2 = new ShapelessRecipe(new NamespacedKey((Plugin)LeetRecipes.getInstance(), name), Items.stringToItemStack(result2));
                for (final String item2 : items2) {
                    recipe2.addIngredient(Items.stringToItemStack(item2));
                }
                Bukkit.addRecipe((Recipe)recipe2);
            }
        }
        catch (final Exception e) {
            LeetRecipes.getInstance().getLogger().severe("\u0427\u0442\u043e-\u0442\u043e \u043f\u043e\u0448\u043b\u043e \u043d\u0435 \u0442\u0430\u043a \u043f\u0440\u0438 \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0435 \u0440\u0435\u0446\u0435\u043f\u0442\u0430 " + name);
            LeetRecipes.getInstance().getLogger().severe("\u0423\u0431\u0435\u0434\u0438\u0442\u0435\u0441\u044c \u0447\u0442\u043e \u0432\u044b \u043f\u0440\u0430\u0432\u0438\u043b\u044c\u043d\u043e \u0432\u0441\u0451 \u043d\u0430\u0441\u0442\u0440\u043e\u0438\u043b\u0438. \u0412\u043e\u0442 \u0442\u0435\u043a\u0441\u0442 \u043e\u0448\u0438\u0431\u043a\u0438: " + e.getMessage());
        }
    }
    
    public static void unregister() {
        final Iterator<Recipe> iterator = Bukkit.recipeIterator();
        while (iterator.hasNext()) {
            final Recipe recipe = iterator.next();
            if (!(recipe instanceof Keyed)) {
                continue;
            }
            final Keyed keyed = (Keyed)recipe;
            final NamespacedKey key = keyed.getKey();
            if (!key.getNamespace().startsWith("leetrecipes")) {
                continue;
            }
            Bukkit.removeRecipe(key);
        }
    }
}
