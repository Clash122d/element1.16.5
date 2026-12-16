// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.minimessage.MiniMessage;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
final class MiniMessageComponentCaptionFormatter<C> implements ComponentCaptionFormatter<C>
{
    private final MiniMessage miniMessage;
    private final List<TagResolver> extraResolvers;
    
    MiniMessageComponentCaptionFormatter(final MiniMessage miniMessage, final List<TagResolver> extraResolvers) {
        this.miniMessage = miniMessage;
        this.extraResolvers = extraResolvers;
    }
    
    @Override
    public Component formatCaption(final Caption captionKey, final C recipient, final String caption, final List<CaptionVariable> variables) {
        final TagResolver.Builder builder = TagResolver.builder();
        builder.resolvers(this.extraResolvers);
        for (final CaptionVariable variable : variables) {
            final String key = variable.key();
            if (variable instanceof RichVariable) {
                builder.resolver(Placeholder.component(key, ((RichVariable)variable).component()));
            }
            else {
                builder.resolver(Placeholder.parsed(key, variable.value()));
            }
        }
        return this.miniMessage.deserialize(caption, builder.build());
    }
}
