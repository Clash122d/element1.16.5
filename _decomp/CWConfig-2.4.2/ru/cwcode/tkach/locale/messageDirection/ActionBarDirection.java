// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.messageDirection;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;

public class ActionBarDirection extends MessageDirection
{
    public static final ActionBarDirection INSTANCE;
    
    private ActionBarDirection() {
    }
    
    @Override
    public void send(final Audience audience, final Component message) {
        if (message == null) {
            return;
        }
        audience.sendActionBar(message);
    }
    
    static {
        INSTANCE = new ActionBarDirection();
    }
}
