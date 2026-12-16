// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.internal;

import lonelibs.net.kyori.examination.Examiner;
import lonelibs.net.kyori.examination.string.StringExaminer;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.examination.Examinable;
import lonelibs.org.jetbrains.annotations.ApiStatus;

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
