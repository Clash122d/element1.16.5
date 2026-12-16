// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.internal.placeholder;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveHashMap;
import java.util.Map;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholder;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.collection.CaseInsensitiveMap;
import me.filoghost.holographicdisplays.api.placeholder.GlobalPlaceholderFactory;

public class AnimationPlaceholderFactory implements GlobalPlaceholderFactory
{
    private final CaseInsensitiveMap<GlobalPlaceholder> animationsByFileName;
    
    public AnimationPlaceholderFactory(final Map<String, AnimationPlaceholder> animationsByFileName) {
        (this.animationsByFileName = new CaseInsensitiveHashMap<GlobalPlaceholder>()).putAllString(animationsByFileName);
    }
    
    @Override
    public GlobalPlaceholder getPlaceholder(final String fileNameArgument) {
        final GlobalPlaceholder placeholder = this.animationsByFileName.get(fileNameArgument);
        if (placeholder != null) {
            return placeholder;
        }
        return new ImmutablePlaceholder("[Animation not found: " + fileNameArgument + "]");
    }
}
