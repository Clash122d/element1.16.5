// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.adventure.internal;

import me.lucko.spark.lib.adventure.examination.Examiner;
import me.lucko.spark.lib.adventure.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import me.lucko.spark.lib.adventure.examination.Examinable;
import org.jetbrains.annotations.ApiStatus;

@ApiStatus.Internal
public final class Internals
{
    private Internals() {
    }
    
    @NotNull
    public static String toString(@NotNull final Examinable examinable) {
        return examinable.examine((Examiner<String>)StringExaminer.simpleEscaping());
    }
}
