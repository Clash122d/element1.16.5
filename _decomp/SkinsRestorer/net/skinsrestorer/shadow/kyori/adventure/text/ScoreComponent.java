// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.kyori.adventure.text;

import net.skinsrestorer.shadow.kyori.examination.ExaminableProperty;
import java.util.stream.Stream;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.jbannotations.Contract;
import net.skinsrestorer.shadow.jbannotations.NotNull;

public interface ScoreComponent extends BuildableComponent<ScoreComponent, Builder>, ScopedComponent<ScoreComponent>
{
    @NotNull
    String name();
    
    @Contract(pure = true)
    @NotNull
    ScoreComponent name(@NotNull final String name);
    
    @NotNull
    String objective();
    
    @Contract(pure = true)
    @NotNull
    ScoreComponent objective(@NotNull final String objective);
    
    @Deprecated
    @Nullable
    String value();
    
    @Deprecated
    @Contract(pure = true)
    @NotNull
    ScoreComponent value(@Nullable final String value);
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat((Stream<? extends ExaminableProperty>)Stream.of((T[])new ExaminableProperty[] { ExaminableProperty.of("name", this.name()), ExaminableProperty.of("objective", this.objective()), ExaminableProperty.of("value", this.value()) }), super.examinableProperties());
    }
    
    public interface Builder extends ComponentBuilder<ScoreComponent, Builder>
    {
        @Contract("_ -> this")
        @NotNull
        Builder name(@NotNull final String name);
        
        @Contract("_ -> this")
        @NotNull
        Builder objective(@NotNull final String objective);
        
        @Deprecated
        @Contract("_ -> this")
        @NotNull
        Builder value(@Nullable final String value);
    }
}
