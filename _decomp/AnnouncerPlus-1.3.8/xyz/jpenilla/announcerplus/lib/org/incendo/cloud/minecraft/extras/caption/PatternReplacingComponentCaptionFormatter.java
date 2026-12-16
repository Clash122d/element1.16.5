// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextComponent;
import java.util.regex.MatchResult;
import java.util.Iterator;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.TextReplacementConfig;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import java.util.regex.Pattern;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class PatternReplacingComponentCaptionFormatter<C> implements ComponentCaptionFormatter<C>
{
    private final Pattern pattern;
    
    PatternReplacingComponentCaptionFormatter(final Pattern pattern) {
        this.pattern = pattern;
    }
    
    @Override
    public Component formatCaption(final Caption captionKey, final C recipient, final String caption, final List<CaptionVariable> variables) {
        final Map<String, Component> replacements = new HashMap<String, Component>();
        for (final CaptionVariable variable : variables) {
            if (variable instanceof RichVariable) {
                replacements.put(variable.key(), ((RichVariable)variable).component());
            }
            else {
                replacements.put(variable.key(), Component.text(variable.value()));
            }
        }
        final TextReplacementConfig replacementConfig = TextReplacementConfig.builder().match(this.pattern).replacement((matcher, builder) -> replacements.getOrDefault(matcher.group(1), Component.text(matcher.group()))).build();
        return Component.text(caption).replaceText(replacementConfig);
    }
}
