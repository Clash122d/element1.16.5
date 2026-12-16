// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text.format;

import net.skinsrestorer.shadow.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;
import net.skinsrestorer.shadow.kyori.examination.Examinable;

@ApiStatus.NonExtendable
public interface TextDecorationAndState extends Examinable, StyleBuilderApplicable
{
    @NotNull
    TextDecoration decoration();
    
    TextDecoration.State state();
    
    default void styleApply(final Style.Builder style) {
        style.decoration(this.decoration(), this.state());
    }
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of((ExaminableProperty[])new ExaminableProperty[] { ExaminableProperty.of("decoration", this.decoration()), ExaminableProperty.of("state", this.state()) });
    }
}
