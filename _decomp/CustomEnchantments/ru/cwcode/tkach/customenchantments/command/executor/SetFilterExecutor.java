// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.command.executor;

import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import java.util.Optional;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.tkach.customenchantments.menu.FilterMenu;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.customenchantments.service.CustomEnchantmentService;
import ru.cwcode.tkach.customenchantments.config.Messages;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class SetFilterExecutor extends AutowiredExecutor
{
    private static MenuManager menuManager;
    private static Messages messages;
    private static CustomEnchantmentService customEnchantmentService;
    
    public void setFilter() {
        final Optional<LeveledEnchantment> dropFilter = SetFilterExecutor.customEnchantmentService.getCustomEnchantment(this.player().getInventory().getItemInMainHand(), "drop_filter");
        if (dropFilter.isEmpty()) {
            SetFilterExecutor.messages.filterEnchantmentNotPresent.send((Audience)this.player());
            return;
        }
        SetFilterExecutor.menuManager.open((Menu)new FilterMenu(), this.player());
    }
}
