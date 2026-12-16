// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions;

import ru.cwcode.commands.api.Sender;

public interface Precondition
{
    boolean canExecute(final Sender p0);
    
    default boolean canSee(final Sender sender) {
        return true;
    }
    
    String cannotExecuteFeedback(final Sender p0);
}
