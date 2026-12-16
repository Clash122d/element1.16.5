// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.config;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import com.sk89q.worldedit.util.formatting.text.Component;

public class TextConfig extends Config<String>
{
    private static final TextConfig COMMAND_PREFIX;
    
    public static TextConfig commandPrefix() {
        return TextConfig.COMMAND_PREFIX;
    }
    
    public static Component commandPrefixValue() {
        return commandPrefix().value();
    }
    
    private TextConfig(final String key) {
        super(key, "");
    }
    
    @Override
    protected Config<String> copyForDefault() {
        return new TextConfig(this.getKey());
    }
    
    @Override
    public TextConfig value(@Nullable final String value) {
        super.value(value);
        return this;
    }
    
    @Override
    protected void checkValue(@Nullable final String value) {
        Preconditions.checkNotNull((Object)value);
    }
    
    @Override
    protected Component apply(final TranslatableComponent placeholder) {
        Preconditions.checkState(placeholder.args().isEmpty(), (Object)"TextConfig takes no arguments");
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder(this.getValue())).mergeStyle(placeholder)).append(placeholder.children())).build();
    }
    
    static {
        COMMAND_PREFIX = new TextConfig("piston.text.command.prefix");
    }
}
