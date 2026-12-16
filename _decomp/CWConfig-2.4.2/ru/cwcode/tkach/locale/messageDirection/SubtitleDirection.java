// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.messageDirection;

import net.kyori.adventure.title.Title;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.audience.Audience;

public class SubtitleDirection extends MessageDirection
{
    public static final SubtitleDirection INSTANCE;
    
    private SubtitleDirection() {
    }
    
    @Override
    public void send(final Audience audience, final Component message) {
        if (message == null) {
            return;
        }
        this.send(audience, Component.empty(), message, Title.DEFAULT_TIMES);
    }
    
    public void send(final Audience audience, final Component title, final Component subtitle, final Title.Times times) {
        audience.showTitle(Title.title(title, subtitle, times));
    }
    
    static {
        INSTANCE = new SubtitleDirection();
    }
}
