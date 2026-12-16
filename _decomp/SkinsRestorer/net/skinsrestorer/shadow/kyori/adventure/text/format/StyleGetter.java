// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.format;

import net.skinsrestorer.shadow.kyori.adventure.text.event.HoverEvent;
import net.skinsrestorer.shadow.kyori.adventure.text.event.ClickEvent;
import java.util.EnumMap;
import java.util.Map;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.kyori.adventure.key.Key;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.NonExtendable
public interface StyleGetter
{
    @Nullable
    Key font();
    
    @Nullable
    TextColor color();
    
    default boolean hasDecoration(@NotNull final TextDecoration decoration) {
        return this.decoration(decoration) == TextDecoration.State.TRUE;
    }
    
    TextDecoration.State decoration(@NotNull final TextDecoration decoration);
    
    @NotNull
    default Map<TextDecoration, TextDecoration.State> decorations() {
        final Map<TextDecoration, TextDecoration.State> decorations = new EnumMap<TextDecoration, TextDecoration.State>(TextDecoration.class);
        for (int i = 0, length = DecorationMap.DECORATIONS.length; i < length; ++i) {
            final TextDecoration decoration = DecorationMap.DECORATIONS[i];
            final TextDecoration.State value = this.decoration(decoration);
            decorations.put(decoration, value);
        }
        return decorations;
    }
    
    @Nullable
    ClickEvent clickEvent();
    
    @Nullable
    HoverEvent<?> hoverEvent();
    
    @Nullable
    String insertion();
}
