// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.features;

import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import org.bukkit.inventory.ItemStack;
import java.util.Base64;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class ItemFromBase64Command extends Executor
{
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final String base64 = this.argS(1);
        final ItemStack itemStack = ItemStack.deserializeBytes(Base64.getDecoder().decode(base64));
        this.player().getInventory().addItem(new ItemStack[] { itemStack });
    }
}
