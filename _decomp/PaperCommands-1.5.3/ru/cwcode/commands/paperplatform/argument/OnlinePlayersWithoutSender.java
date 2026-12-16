// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.argument;

import java.util.Collection;
import ru.cwcode.commands.paperplatform.paper.PaperSender;
import java.util.List;
import ru.cwcode.commands.api.Sender;

public class OnlinePlayersWithoutSender extends OnlinePlayers
{
    @Override
    public List<String> completions(final Sender sender) {
        final List<String> completions = super.completions(sender);
        if (sender.isPlayer() && sender instanceof PaperSender) {
            completions.remove(((PaperSender)sender).getPlayer().getName());
        }
        return completions;
    }
    
    @Override
    public String argumentName() {
        return super.argumentName();
    }
}
