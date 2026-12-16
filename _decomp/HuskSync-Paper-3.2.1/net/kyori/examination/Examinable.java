// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.examination;

import java.util.stream.Stream;
import net.william278.husksync.libraries.annotations.NotNull;

public interface Examinable
{
    @NotNull
    default String examinableName() {
        return this.getClass().getSimpleName();
    }
    
    @NotNull
    default Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.empty();
    }
    
    @NotNull
    default <R> R examine(@NotNull final Examiner<R> examiner) {
        return examiner.examine(this);
    }
}
