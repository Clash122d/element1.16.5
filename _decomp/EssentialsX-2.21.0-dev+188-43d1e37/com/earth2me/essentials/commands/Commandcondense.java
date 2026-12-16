// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Collections;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.inventory.ShapelessRecipe;
import org.bukkit.inventory.ShapedRecipe;
import java.util.Collection;
import java.util.Comparator;
import net.ess3.api.MaxMoneyException;
import com.earth2me.essentials.ChargeException;
import net.ess3.api.IUser;
import com.earth2me.essentials.Trade;
import org.bukkit.inventory.Recipe;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Material;
import com.earth2me.essentials.craftbukkit.Inventories;
import java.util.ArrayList;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;
import java.util.Map;

public class Commandcondense extends EssentialsCommand
{
    private final Map<ItemStack, SimpleRecipe> condenseList;
    
    public Commandcondense() {
        super("condense");
        this.condenseList = new HashMap<ItemStack, SimpleRecipe>();
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        List<ItemStack> is = new ArrayList<ItemStack>();
        boolean validateReverse = false;
        if (args.length > 0) {
            is = this.ess.getItemDb().getMatching(user, args);
        }
        else {
            for (final ItemStack stack : Inventories.getInventory(user.getBase(), false)) {
                if (stack != null) {
                    if (stack.getType() != Material.AIR) {
                        is.add(stack);
                    }
                }
            }
            validateReverse = true;
        }
        boolean didConvert = false;
        for (final ItemStack itemStack : is) {
            if (this.condenseStack(user, itemStack, validateReverse)) {
                didConvert = true;
            }
        }
        user.getBase().updateInventory();
        if (didConvert) {
            user.sendTl("itemsConverted", new Object[0]);
            return;
        }
        user.sendTl("itemsNotConverted", new Object[0]);
        throw new NoChargeException();
    }
    
    private boolean condenseStack(final User user, final ItemStack stack, final boolean validateReverse) throws ChargeException, MaxMoneyException {
        final SimpleRecipe condenseType = this.getCondenseType(stack);
        if (condenseType != null) {
            final ItemStack input = condenseType.getInput();
            final ItemStack result = condenseType.getResult();
            if (validateReverse) {
                boolean pass = false;
                for (final Recipe revRecipe : this.ess.getServer().getRecipesFor(input)) {
                    if (this.getStackOnRecipeMatch(revRecipe, result) != null) {
                        pass = true;
                        break;
                    }
                }
                if (!pass) {
                    return false;
                }
            }
            int amount = 0;
            for (final ItemStack contents : Inventories.getInventory(user.getBase(), false)) {
                if (contents != null && contents.isSimilar(stack)) {
                    amount += contents.getAmount();
                }
            }
            final int output = amount / input.getAmount() * result.getAmount();
            amount -= amount % input.getAmount();
            if (amount > 0) {
                input.setAmount(amount);
                result.setAmount(output);
                final Trade remove = new Trade(input, this.ess);
                final Trade add = new Trade(result, this.ess);
                remove.charge(user);
                add.pay(user, Trade.OverflowType.DROP);
                return true;
            }
        }
        return false;
    }
    
    private SimpleRecipe getCondenseType(final ItemStack stack) {
        if (this.condenseList.containsKey(stack)) {
            return this.condenseList.get(stack);
        }
        final Iterator<Recipe> intr = this.ess.getServer().recipeIterator();
        final List<SimpleRecipe> bestRecipes = new ArrayList<SimpleRecipe>();
        while (intr.hasNext()) {
            final Recipe recipe = intr.next();
            final Collection<ItemStack> recipeItems = this.getStackOnRecipeMatch(recipe, stack);
            if (recipeItems != null && (recipeItems.size() == 4 || recipeItems.size() == 9) && recipeItems.size() > recipe.getResult().getAmount()) {
                final ItemStack input = stack.clone();
                input.setAmount(recipeItems.size());
                final SimpleRecipe newRecipe = new SimpleRecipe(recipe.getResult(), input);
                bestRecipes.add(newRecipe);
            }
        }
        if (!bestRecipes.isEmpty()) {
            if (bestRecipes.size() > 1) {
                bestRecipes.sort(SimpleRecipeComparator.INSTANCE);
            }
            final SimpleRecipe recipe2 = bestRecipes.get(0);
            this.condenseList.put(stack, recipe2);
            return recipe2;
        }
        this.condenseList.put(stack, null);
        return null;
    }
    
    private Collection<ItemStack> getStackOnRecipeMatch(final Recipe recipe, final ItemStack stack) {
        Collection<ItemStack> inputList;
        if (recipe instanceof ShapedRecipe) {
            final ShapedRecipe sRecipe = (ShapedRecipe)recipe;
            if (sRecipe.getShape().length != sRecipe.getShape()[0].length()) {
                return null;
            }
            inputList = sRecipe.getIngredientMap().values();
        }
        else {
            if (!(recipe instanceof ShapelessRecipe)) {
                return null;
            }
            final ShapelessRecipe slRecipe = (ShapelessRecipe)recipe;
            inputList = slRecipe.getIngredientList();
        }
        boolean match = true;
        final Iterator<ItemStack> iter = inputList.iterator();
        while (iter.hasNext()) {
            final ItemStack inputSlot = iter.next();
            if (inputSlot == null) {
                iter.remove();
            }
            else {
                if (VersionUtil.PRE_FLATTENING && inputSlot.getDurability() == 32767) {
                    inputSlot.setDurability((short)0);
                }
                if (inputSlot.isSimilar(stack)) {
                    continue;
                }
                match = false;
            }
        }
        if (match) {
            return inputList;
        }
        return null;
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return this.getMatchingItems(args[0]);
        }
        return Collections.emptyList();
    }
    
    private static final class SimpleRecipe implements Recipe
    {
        private final ItemStack result;
        private final ItemStack input;
        
        private SimpleRecipe(final ItemStack result, final ItemStack input) {
            this.result = result;
            this.input = input;
        }
        
        public ItemStack getResult() {
            return this.result.clone();
        }
        
        public ItemStack getInput() {
            return this.input.clone();
        }
    }
    
    private static class SimpleRecipeComparator implements Comparator<SimpleRecipe>
    {
        private static final SimpleRecipeComparator INSTANCE;
        
        @Override
        public int compare(final SimpleRecipe o1, final SimpleRecipe o2) {
            return Integer.compare(o2.getInput().getAmount(), o1.getInput().getAmount());
        }
        
        static {
            INSTANCE = new SimpleRecipeComparator();
        }
    }
}
