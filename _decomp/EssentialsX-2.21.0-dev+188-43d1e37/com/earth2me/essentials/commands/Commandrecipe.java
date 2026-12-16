// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collections;
import java.util.Locale;
import com.earth2me.essentials.libs.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.inventory.InventoryView;
import com.earth2me.essentials.User;
import com.earth2me.essentials.utils.AdventureUtil;
import java.util.Map;
import java.util.HashMap;
import net.ess3.provider.InventoryViewProvider;
import org.bukkit.Location;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.FurnaceRecipe;
import org.bukkit.inventory.Recipe;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.craftbukkit.Inventories;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.CommandSource;
import org.bukkit.Server;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.Material;

public class Commandrecipe extends EssentialsCommand
{
    private static final Material FIREWORK_ROCKET;
    private static final Material FIREWORK_STAR;
    private static final Material GUNPOWDER;
    private final boolean unsupported;
    
    public Commandrecipe() {
        super("recipe");
        boolean unsupported = false;
        if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_12_0_R01)) {
            try {
                Class.forName("com.destroystokyo.paper.event.player.PlayerRecipeBookClickEvent");
            }
            catch (final ClassNotFoundException e) {
                unsupported = true;
            }
        }
        this.unsupported = unsupported;
    }
    
    public void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (this.unsupported) {
            sender.sendTl("unsupportedFeature", new Object[0]);
            return;
        }
        if (args.length < 1) {
            throw new NotEnoughArgumentsException();
        }
        ItemStack itemType;
        if (args[0].equalsIgnoreCase("hand")) {
            if (!sender.isPlayer()) {
                throw new TranslatableException("consoleCannotUseCommand", new Object[0]);
            }
            itemType = Inventories.getItemInHand(sender.getPlayer());
        }
        else {
            itemType = this.ess.getItemDb().get(args[0]);
        }
        int recipeNo = 0;
        if (args.length > 1) {
            if (!NumberUtil.isInt(args[1])) {
                throw new TranslatableException("invalidNumber", new Object[0]);
            }
            recipeNo = Integer.parseInt(args[1]) - 1;
        }
        final List<Recipe> recipesOfType = this.ess.getServer().getRecipesFor(itemType);
        if (recipesOfType.size() < 1) {
            throw new TranslatableException("recipeNone", new Object[] { this.getMaterialName(sender, itemType) });
        }
        if (recipeNo < 0 || recipeNo >= recipesOfType.size()) {
            throw new TranslatableException("recipeBadIndex", new Object[0]);
        }
        final Recipe selectedRecipe = recipesOfType.get(recipeNo);
        sender.sendTl("recipe", this.getMaterialName(sender, itemType), recipeNo + 1, recipesOfType.size());
        if (selectedRecipe instanceof FurnaceRecipe) {
            this.furnaceRecipe(sender, (FurnaceRecipe)selectedRecipe);
        }
        else if (selectedRecipe instanceof ShapedRecipe) {
            this.shapedRecipe(sender, (ShapedRecipe)selectedRecipe, sender.isPlayer());
        }
        else if (selectedRecipe instanceof ShapelessRecipe) {
            if (recipesOfType.size() == 1 && itemType.getType() == Commandrecipe.FIREWORK_ROCKET) {
                final ShapelessRecipe shapelessRecipe = new ShapelessRecipe(itemType);
                shapelessRecipe.addIngredient(Commandrecipe.GUNPOWDER);
                shapelessRecipe.addIngredient(Material.PAPER);
                shapelessRecipe.addIngredient(Commandrecipe.FIREWORK_STAR);
                this.shapelessRecipe(sender, shapelessRecipe, sender.isPlayer());
            }
            else {
                this.shapelessRecipe(sender, (ShapelessRecipe)selectedRecipe, sender.isPlayer());
            }
        }
        if (recipesOfType.size() > 1 && args.length == 1) {
            sender.sendTl("recipeMore", commandLabel, args[0], this.getMaterialName(sender, itemType));
        }
    }
    
    public void furnaceRecipe(final CommandSource sender, final FurnaceRecipe recipe) {
        sender.sendTl("recipeFurnace", this.getMaterialName(sender, recipe.getInput()));
    }
    
    public void shapedRecipe(final CommandSource sender, final ShapedRecipe recipe, final boolean showWindow) {
        final Map<Character, ItemStack> recipeMap = recipe.getIngredientMap();
        if (showWindow) {
            final User user = this.ess.getUser(sender.getPlayer());
            user.getBase().closeInventory();
            user.setRecipeSee(true);
            final InventoryView view = user.getBase().openWorkbench((Location)null, true);
            final String[] recipeShape = recipe.getShape();
            final Map<Character, ItemStack> ingredientMap = recipe.getIngredientMap();
            for (int j = 0; j < recipeShape.length; ++j) {
                for (int k = 0; k < recipeShape[j].length(); ++k) {
                    final ItemStack item = ingredientMap.get(recipeShape[j].toCharArray()[k]);
                    if (item != null) {
                        if (VersionUtil.PRE_FLATTENING && item.getDurability() == 32767) {
                            item.setDurability((short)0);
                        }
                        this.ess.provider(InventoryViewProvider.class).getTopInventory(view).setItem(j * 3 + k + 1, item);
                    }
                }
            }
        }
        else {
            final HashMap<Material, String> colorMap = new HashMap<Material, String>();
            int i = 1;
            for (final Character c : "abcdefghi".toCharArray()) {
                final ItemStack item = recipeMap.get(c);
                if (!colorMap.containsKey((item == null) ? null : item.getType())) {
                    colorMap.put((item == null) ? null : item.getType(), String.valueOf(i++));
                }
            }
            final Material[][] materials = new Material[3][3];
            for (int l = 0; l < recipe.getShape().length; ++l) {
                for (int m = 0; m < recipe.getShape()[l].length(); ++m) {
                    final ItemStack item2 = recipe.getIngredientMap().get(recipe.getShape()[l].toCharArray()[m]);
                    materials[l][m] = ((item2 == null) ? null : item2.getType());
                }
            }
            sender.sendTl("recipeGrid", this.colorTag(colorMap, materials, 0, 0), this.colorTag(colorMap, materials, 0, 1), this.colorTag(colorMap, materials, 0, 2));
            sender.sendTl("recipeGrid", this.colorTag(colorMap, materials, 1, 0), this.colorTag(colorMap, materials, 1, 1), this.colorTag(colorMap, materials, 1, 2));
            sender.sendTl("recipeGrid", this.colorTag(colorMap, materials, 2, 0), this.colorTag(colorMap, materials, 2, 1), this.colorTag(colorMap, materials, 2, 2));
            final StringBuilder s = new StringBuilder();
            for (final Material items : colorMap.keySet().toArray(new Material[0])) {
                s.append(sender.tl("recipeGridItem", colorMap.get(items), this.getMaterialName(sender, items))).append(" ");
            }
            sender.sendTl("recipeWhere", AdventureUtil.parsed(s.toString()));
        }
    }
    
    private AdventureUtil.ParsedPlaceholder colorTag(final Map<Material, String> colorMap, final Material[][] materials, final int x, final int y) {
        final char colorChar = colorMap.get(materials[x][y]).charAt(0);
        final NamedTextColor namedTextColor = AdventureUtil.fromChar(colorChar);
        if (namedTextColor == null) {
            throw new IllegalStateException("Illegal amount of materials in recipe");
        }
        return AdventureUtil.parsed("<" + namedTextColor + ">" + colorChar);
    }
    
    public void shapelessRecipe(final CommandSource sender, final ShapelessRecipe recipe, final boolean showWindow) {
        final List<ItemStack> ingredients = recipe.getIngredientList();
        if (showWindow) {
            final User user = this.ess.getUser(sender.getPlayer());
            user.getBase().closeInventory();
            user.setRecipeSee(true);
            final InventoryView view = user.getBase().openWorkbench((Location)null, true);
            for (int i = 0; i < ingredients.size(); ++i) {
                final ItemStack item = ingredients.get(i);
                if (VersionUtil.PRE_FLATTENING && item.getDurability() == 32767) {
                    item.setDurability((short)0);
                }
                this.ess.provider(InventoryViewProvider.class).setItem(view, i + 1, item);
            }
        }
        else {
            final StringBuilder s = new StringBuilder();
            for (int j = 0; j < ingredients.size(); ++j) {
                s.append(this.getMaterialName(sender, ingredients.get(j)));
                if (j != ingredients.size() - 1) {
                    s.append(",");
                }
                s.append(" ");
            }
            sender.sendTl("recipeShapeless", s.toString());
        }
    }
    
    public String getMaterialName(final CommandSource sender, final ItemStack stack) {
        if (stack == null) {
            return sender.tl("recipeNothing", new Object[0]);
        }
        return this.getMaterialName(sender, stack.getType());
    }
    
    public String getMaterialName(final CommandSource sender, final Material type) {
        if (type == null) {
            return sender.tl("recipeNothing", new Object[0]);
        }
        return type.toString().replace("_", " ").toLowerCase(Locale.ENGLISH);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getItems();
        }
        return Collections.emptyList();
    }
    
    static {
        FIREWORK_ROCKET = EnumUtil.getMaterial("FIREWORK_ROCKET", "FIREWORK");
        FIREWORK_STAR = EnumUtil.getMaterial("FIREWORK_STAR", "FIREWORK_CHARGE");
        GUNPOWDER = EnumUtil.getMaterial("GUNPOWDER", "SULPHUR");
    }
}
