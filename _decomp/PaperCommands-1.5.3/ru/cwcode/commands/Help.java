// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import ru.cwcode.commands.api.Sender;

public interface Help
{
    void sendTo(final Sender p0, final String[] p1);
    
    default void sendTo(final Sender sender, final Command command, final String label, final String[] args) {
        this.sendTo(sender, args);
    }
}
