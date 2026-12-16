// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.features;

import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class ItemFromSnbtCommand extends Executor
{
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final String snbt = this.argS(1);
        final ItemStack itemStack = ItemStackUtils.fromSNBT(snbt);
        if (itemStack == null) {
            this.player().sendMessage((Component)Component.text("Invalid snbt item", NamedTextColor.RED));
        }
        else {
            this.player().getInventory().addItem(new ItemStack[] { itemStack });
        }
    }
}
