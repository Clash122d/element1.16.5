// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.action;

import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.Placeholder;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.locale.Message;

public class SendMessageAction implements Action
{
    Message message;
    
    public SendMessageAction(final Message message) {
        this.message = new Message();
        this.message = message;
    }
    
    public SendMessageAction() {
        this.message = new Message();
    }
    
    @Override
    public void accept(final MenuContext context, final ClickType clickType) {
        this.message.send((Audience)context.player(), Placeholder.add("player", context.player().getName()));
    }
}
