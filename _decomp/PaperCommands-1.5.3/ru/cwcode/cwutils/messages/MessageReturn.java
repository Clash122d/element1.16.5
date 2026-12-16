// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.messages;

import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.Component;

public class MessageReturn extends RuntimeException
{
    private final Component componentMessage;
    private final boolean styled;
    
    public MessageReturn(final Component message) {
        this.componentMessage = message;
        this.styled = true;
    }
    
    public MessageReturn(final String text) {
        this.componentMessage = Component.text(text);
        this.styled = false;
    }
    
    public Component getComponentMessage() {
        return this.componentMessage;
    }
    
    public boolean isStyled() {
        return this.styled;
    }
    
    @Override
    public String getMessage() {
        return ((TextComponent)this.componentMessage).content();
    }
}
