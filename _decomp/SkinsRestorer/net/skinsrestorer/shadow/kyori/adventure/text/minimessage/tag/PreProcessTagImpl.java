// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag;

import net.skinsrestorer.shadow.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Objects;
import net.skinsrestorer.shadow.jbannotations.NotNull;

final class PreProcessTagImpl extends AbstractTag implements PreProcess
{
    private final String value;
    
    PreProcessTagImpl(final String value) {
        this.value = value;
    }
    
    @NotNull
    @Override
    public String value() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreProcessTagImpl)) {
            return false;
        }
        final PreProcessTagImpl that = (PreProcessTagImpl)other;
        return Objects.equals(this.value, that.value);
    }
    
    @NotNull
    @Override
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("value", this.value));
    }
}
