// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import java.util.regex.Pattern;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionFormatter;

@API(status = API.Status.STABLE, since = "2.0.0")
public interface ComponentCaptionFormatter<C> extends CaptionFormatter<C, Component>
{
    default <C> ComponentCaptionFormatter<C> miniMessage() {
        return miniMessage(MiniMessage.miniMessage());
    }
    
    default <C> ComponentCaptionFormatter<C> miniMessage(final MiniMessage miniMessage) {
        return miniMessage(miniMessage, new TagResolver[0]);
    }
    
    default <C> ComponentCaptionFormatter<C> miniMessage(final MiniMessage miniMessage, final TagResolver... resolvers) {
        return new MiniMessageComponentCaptionFormatter<C>(miniMessage, Arrays.asList(resolvers));
    }
    
    @API(status = API.Status.EXPERIMENTAL)
    default <C> ComponentCaptionFormatter<C> translatable() {
        return new ComponentCaptionFormatter<C>() {
            @Override
            public Component formatCaption(final Caption captionKey, final C recipient, final String caption, final List<CaptionVariable> variables) {
                return Component.translatable(captionKey.key(), (List<? extends ComponentLike>)variables.stream().map(variable -> {
                    if (variable instanceof RichVariable) {
                        return (CaptionVariable)variable;
                    }
                    else {
                        return Component.text(variable.value());
                    }
                }).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            }
        };
    }
    
    default <C> ComponentCaptionFormatter<C> patternReplacing(final Pattern pattern) {
        return new PatternReplacingComponentCaptionFormatter<C>(pattern);
    }
    
    default <C> ComponentCaptionFormatter<C> placeholderReplacing() {
        return new PatternReplacingComponentCaptionFormatter<C>(CaptionFormatter.placeholderPattern());
    }
}
