// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.internal;

import net.kyori.examination.Examiner;
import net.kyori.examination.string.StringExaminer;
import net.william278.husksync.libraries.annotations.NotNull;
import net.kyori.examination.Examinable;
import net.william278.husksync.libraries.annotations.ApiStatus;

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
