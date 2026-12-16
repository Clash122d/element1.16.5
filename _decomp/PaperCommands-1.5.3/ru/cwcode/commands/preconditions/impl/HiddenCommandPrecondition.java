// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions.impl;

import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.preconditions.Precondition;

public class HiddenCommandPrecondition implements Precondition
{
    @Override
    public boolean canSee(final Sender sender) {
        return false;
    }
    
    @Override
    public boolean canExecute(final Sender sender) {
        return true;
    }
    
    @Override
    public String cannotExecuteFeedback(final Sender sender) {
        return "";
    }
}
