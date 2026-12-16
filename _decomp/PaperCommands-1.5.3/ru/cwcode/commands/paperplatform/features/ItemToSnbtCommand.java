// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.features;

import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemStackUtils;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class ItemToSnbtCommand extends Executor
{
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final String snbt = ItemStackUtils.toSNBT(this.player().getInventory().getItemInMainHand());
        this.player().sendMessage(Component.text(snbt).clickEvent(ClickEvent.copyToClipboard(snbt)).hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text("<copy>"))));
    }
}
