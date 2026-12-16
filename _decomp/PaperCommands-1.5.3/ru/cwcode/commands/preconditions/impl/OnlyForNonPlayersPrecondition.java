// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions.impl;

import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.preconditions.Precondition;

public class OnlyForNonPlayersPrecondition implements Precondition
{
    static OnlyForNonPlayersPrecondition instance;
    
    private OnlyForNonPlayersPrecondition() {
    }
    
    public static OnlyForNonPlayersPrecondition getInstance() {
        if (OnlyForNonPlayersPrecondition.instance == null) {
            OnlyForNonPlayersPrecondition.instance = new OnlyForNonPlayersPrecondition();
        }
        return OnlyForNonPlayersPrecondition.instance;
    }
    
    @Override
    public boolean canExecute(final Sender sender) {
        return !sender.isPlayer();
    }
    
    @Override
    public boolean canSee(final Sender sender) {
        return this.canExecute(sender);
    }
    
    @Override
    public String cannotExecuteFeedback(final Sender sender) {
        return CommandsAPI.l10n.get("precondition.onlyForNonPlayer.cannotExecute", new Object[0]);
    }
}
