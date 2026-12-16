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
import java.util.Base64;
import ru.cwcode.commands.paperplatform.executor.Executor;

public class ItemToBase64Command extends Executor
{
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final String base64 = Base64.getEncoder().encodeToString(this.player().getInventory().getItemInMainHand().serializeAsBytes());
        this.player().sendMessage(Component.text(base64).clickEvent(ClickEvent.copyToClipboard(base64)).hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text("<copy>"))));
    }
}
