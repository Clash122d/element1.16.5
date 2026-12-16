// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.component;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;

public class TextComponentProducer
{
    private TextComponent.Builder builder;
    
    public TextComponentProducer() {
        this.builder = TextComponent.builder().content("");
    }
    
    public TextComponent.Builder getBuilder() {
        return this.builder;
    }
    
    public TextComponentProducer append(final Component component) {
        this.getBuilder().append(component);
        return this;
    }
    
    public TextComponentProducer append(final String string) {
        this.getBuilder().append(TextComponent.of(string));
        return this;
    }
    
    public TextComponentProducer newline() {
        this.getBuilder().append(TextComponent.newline());
        return this;
    }
    
    public TextComponent create() {
        return ((ComponentBuilder<TextComponent, B>)this.builder).build();
    }
    
    public TextComponentProducer reset() {
        this.builder = TextComponent.builder().content("");
        return this;
    }
}
