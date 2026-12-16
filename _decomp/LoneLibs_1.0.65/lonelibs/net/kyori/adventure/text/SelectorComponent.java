// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.text;

import lonelibs.net.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import lonelibs.org.jetbrains.annotations.Nullable;
import lonelibs.org.jetbrains.annotations.Contract;
import lonelibs.org.jetbrains.annotations.NotNull;

public interface SelectorComponent extends BuildableComponent<SelectorComponent, Builder>, ScopedComponent<SelectorComponent>
{
    @NotNull
    String pattern();
    
    @Contract(pure = true)
    @NotNull
    SelectorComponent pattern(@NotNull final String pattern);
    
    @Nullable
    Component separator();
    
    @NotNull
    SelectorComponent separator(@Nullable final ComponentLike separator);
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of((T[])new ExaminableProperty[] { ExaminableProperty.of("pattern", this.pattern()), ExaminableProperty.of("separator", this.separator()) }), super.examinableProperties());
    }
    
    public interface Builder extends ComponentBuilder<SelectorComponent, Builder>
    {
        @Contract("_ -> this")
        @NotNull
        Builder pattern(@NotNull final String pattern);
        
        @Contract("_ -> this")
        @NotNull
        Builder separator(@Nullable final ComponentLike separator);
    }
}
