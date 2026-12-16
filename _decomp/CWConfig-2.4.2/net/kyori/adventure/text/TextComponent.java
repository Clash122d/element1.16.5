// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text;

import org.jetbrains.annotations.Contract;
import java.util.List;
import net.kyori.adventure.text.format.Style;
import java.util.Arrays;

public interface TextComponent extends BuildableComponent<TextComponent, Builder>, ScopedComponent<TextComponent>
{
    default TextComponent ofChildren(final ComponentLike... components) {
        if (components.length == 0) {
            return Component.empty();
        }
        return new TextComponentImpl(Arrays.asList(components), Style.empty(), "");
    }
    
    String content();
    
    @Contract(pure = true)
    TextComponent content(final String content);
    
    public interface Builder extends ComponentBuilder<TextComponent, Builder>
    {
        String content();
        
        @Contract("_ -> this")
        Builder content(final String content);
    }
}
