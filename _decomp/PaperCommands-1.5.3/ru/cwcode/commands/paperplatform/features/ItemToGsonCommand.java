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
import com.google.gson.Gson;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class ItemToGsonCommand extends Executor
{
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final String json = new Gson().toJson((Object)this.player().getInventory().getItemInMainHand().serialize());
        this.player().sendMessage(Component.text(json).clickEvent(ClickEvent.copyToClipboard(json)).hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text("<copy>"))));
    }
}
