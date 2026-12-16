// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.registry;

import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.core.connector.containers.CommandSenderContainer;

public interface CommandHandler
{
    void onExecute(final String p0, final String p1, final CommandSenderContainer p2, final ImmutableList<String> p3);
    
    default void onCommandFailure(final String[] command, final CommandSenderContainer sender, final CommandException exception, final ImmutableList<String> args) {
        sender.sendMessage(exception.getMessage());
    }
}
