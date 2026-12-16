// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.text.minimessage.tag;

import org.by1337.blib.minimessage.libs.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;
import java.util.Arrays;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format.Style;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.Component;
import org.by1337.blib.minimessage.libs.net.kyori.adventure.text.format.StyleBuilderApplicable;

final class StylingTagImpl extends AbstractTag implements Inserting
{
    private final StyleBuilderApplicable[] styles;
    
    StylingTagImpl(final StyleBuilderApplicable[] styles) {
        this.styles = styles;
    }
    
    @NotNull
    @Override
    public Component value() {
        return Component.text("", Style.style(this.styles));
    }
    
    @Override
    public int hashCode() {
        return 31 + Arrays.hashCode(this.styles);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StylingTagImpl)) {
            return false;
        }
        final StylingTagImpl that = (StylingTagImpl)other;
        return Arrays.equals(this.styles, that.styles);
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("styles", this.styles));
    }
}
