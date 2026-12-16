// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions.impl;

import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.preconditions.Precondition;

public class OnlyForPlayersPrecondition implements Precondition
{
    static OnlyForPlayersPrecondition instance;
    
    private OnlyForPlayersPrecondition() {
    }
    
    public static OnlyForPlayersPrecondition getInstance() {
        if (OnlyForPlayersPrecondition.instance == null) {
            OnlyForPlayersPrecondition.instance = new OnlyForPlayersPrecondition();
        }
        return OnlyForPlayersPrecondition.instance;
    }
    
    @Override
    public boolean canExecute(final Sender sender) {
        return sender.isPlayer();
    }
    
    @Override
    public boolean canSee(final Sender sender) {
        return this.canExecute(sender);
    }
    
    @Override
    public String cannotExecuteFeedback(final Sender sender) {
        return CommandsAPI.l10n.get("precondition.onlyForPlayer.cannotExecute", new Object[0]);
    }
}
