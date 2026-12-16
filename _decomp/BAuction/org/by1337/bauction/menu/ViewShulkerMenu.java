// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import org.by1337.blib.command.CommandException;
import org.bukkit.block.BlockState;
import org.bukkit.inventory.meta.ItemMeta;
import org.by1337.bmenu.menu.requirement.Requirements;
import org.by1337.blib.chat.Placeholderable;
import java.util.Collections;
import org.bukkit.block.ShulkerBox;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.by1337.bmenu.menu.MenuItem;
import org.by1337.blib.chat.placeholder.Placeholder;
import org.by1337.bauction.api.auc.ItemHolder;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.bukkit.inventory.ItemStack;
import org.by1337.bmenu.menu.Menu;

public class ViewShulkerMenu extends Menu
{
    private ItemStack itemStack;
    
    public ViewShulkerMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        if (previousMenu != null) {
            final MenuItem item = previousMenu.getLastClickedItem();
            if (item != null) {
                final Object data2 = item.getData();
                if (data2 instanceof final ItemHolder itemHolder) {
                    final Object data = item.getData();
                    this.itemStack = itemHolder.getItemStack();
                    if (data instanceof final Placeholder placeholder) {
                        this.registerPlaceholders(placeholder);
                    }
                    return;
                }
            }
            Menu m;
            for (m = this; !(m instanceof ItemHolder) && m != null; m = m.getPreviousMenu()) {}
            if (m instanceof final ItemHolder itemHolder2) {
                this.itemStack = itemHolder2.getItemStack();
            }
            if (m != null && m != this) {
                this.registerPlaceholders((Placeholder)m);
            }
        }
    }
    
    @Override
    protected void generate() {
        this.customItems.clear();
        if (this.itemStack != null) {
            final ItemMeta itemMeta = this.itemStack.getItemMeta();
            if (itemMeta instanceof final BlockStateMeta blockStateMeta) {
                if (blockStateMeta.hasBlockState()) {
                    final BlockState blockState = blockStateMeta.getBlockState();
                    if (blockState instanceof final ShulkerBox shulkerBox) {
                        for (int i = 0; i < 27; ++i) {
                            final ItemStack item = shulkerBox.getInventory().getItem(i);
                            if (item != null) {
                                final MenuItem menuItem = new MenuItem(new int[] { i }, item, Collections.emptyMap(), (Placeholderable)this, null);
                                this.customItems.add(menuItem);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        return false;
    }
}
