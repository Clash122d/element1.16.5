// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.translation.GlobalTranslator;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain.PlainComponentSerializer;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;

public final class RichDescription implements Description
{
    private static final RichDescription EMPTY;
    private final Component contents;
    
    RichDescription(final Component contents) {
        this.contents = contents;
    }
    
    public static RichDescription empty() {
        return RichDescription.EMPTY;
    }
    
    public static RichDescription of(final ComponentLike contents) {
        final Component componentContents = Objects.requireNonNull(contents, "contents").asComponent();
        if (Component.empty().equals(componentContents)) {
            return RichDescription.EMPTY;
        }
        return new RichDescription(componentContents);
    }
    
    public static RichDescription richDescription(final ComponentLike contents) {
        return of(contents);
    }
    
    public static RichDescription translatable(final String key) {
        Objects.requireNonNull(key, "key");
        return new RichDescription(Component.translatable(key));
    }
    
    public static RichDescription translatable(final String key, final ComponentLike... args) {
        Objects.requireNonNull(key, "key");
        Objects.requireNonNull(args, "args");
        return new RichDescription(Component.translatable(key, args));
    }
    
    @Deprecated
    @Override
    public String textDescription() {
        return PlainComponentSerializer.plain().serialize(GlobalTranslator.render(this.contents, Locale.getDefault()));
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public Component contents() {
        return this.contents;
    }
    
    @Override
    public boolean isEmpty() {
        return Component.empty().equals(this.contents);
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        final RichDescription that = (RichDescription)object;
        return Objects.equals(this.contents, that.contents);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.contents);
    }
    
    static {
        EMPTY = new RichDescription(Component.empty());
    }
}
