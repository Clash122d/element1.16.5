// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.api;

import net.kyori.adventure.audience.Audience;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import net.kyori.adventure.text.Component;

public interface Sender
{
    boolean hasPermission(final String p0);
    
    String getName();
    
    void sendMessage(final Component p0);
    
    boolean isPlayer();
    
    void sendMessage(final TargetableMessageReturn p0);
    
    void sendMessage(final String p0);
    
    default boolean isOp() {
        return this.hasPermission("*");
    }
    
    Audience getAudience();
    
    void confirm(final String p0, final long p1, final Runnable p2, final Runnable p3);
}
