// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.caption;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.translation.GlobalTranslator;
import java.util.Locale;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain.PlainComponentSerializer;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.immutables.value.Value;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface RichVariable extends CaptionVariable, ComponentLike
{
    default RichVariable of(final String key, final Component component) {
        return RichVariableImpl.of(key, component);
    }
    
    String key();
    
    Component component();
    
    @NotNull
    default Component asComponent() {
        return this.component();
    }
    
    default String value() {
        return PlainComponentSerializer.plain().serialize(GlobalTranslator.render(this.component(), Locale.getDefault()));
    }
}
