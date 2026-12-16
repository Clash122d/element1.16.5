// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import net.citizensnpcs.util.Util;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.InputMenus;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.function.Consumer;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.persistence.Persist;

public class ExperienceAction extends NPCShopAction
{
    @Persist
    public int exp;
    
    public ExperienceAction() {
    }
    
    public ExperienceAction(final int cost) {
        this.exp = cost;
    }
    
    @Override
    public String describe() {
        return this.exp + " XP";
    }
    
    @Override
    public int getMaxRepeats(final Entity entity) {
        if (!(entity instanceof Player)) {
            return 0;
        }
        return ((Player)entity).getLevel() / this.exp;
    }
    
    @Override
    public Transaction grant(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Player player = (Player)entity;
        final int amount = this.exp * repeats;
        return Transaction.create(() -> true, () -> player.setLevel(player.getLevel() + amount), () -> player.setLevel(player.getLevel() - amount));
    }
    
    @Override
    public Transaction take(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Player player = (Player)entity;
        final int amount = this.exp * repeats;
        return Transaction.create(() -> player.getLevel() >= amount, () -> player.setLevel(player.getLevel() - amount), () -> player.setLevel(player.getLevel() + amount));
    }
    
    public static class ExperienceActionGUI implements GUI
    {
        @Override
        public InventoryMenuPage createEditor(final NPCShopAction previous, final Consumer<NPCShopAction> callback) {
            final ExperienceAction action = (ExperienceAction)((previous == null) ? new ExperienceAction() : previous);
            return InputMenus.filteredStringSetter(() -> Integer.toString(action.exp), s -> {
                try {
                    final int result = Integer.parseInt(s);
                    if (result < 0) {
                        return Boolean.valueOf(false);
                    }
                    else {
                        action.exp = result;
                    }
                }
                catch (final NumberFormatException nfe) {
                    return Boolean.valueOf(false);
                }
                callback.accept(action);
                return Boolean.valueOf(true);
            });
        }
        
        @Override
        public ItemStack createMenuItem(final NPCShopAction previous) {
            String description = null;
            if (previous != null) {
                final ExperienceAction old = (ExperienceAction)previous;
                description = old.describe();
            }
            return Util.createItem(Material.EXPERIENCE_BOTTLE, "Experience", description);
        }
        
        @Override
        public boolean manages(final NPCShopAction action) {
            return action instanceof ExperienceAction;
        }
    }
}
