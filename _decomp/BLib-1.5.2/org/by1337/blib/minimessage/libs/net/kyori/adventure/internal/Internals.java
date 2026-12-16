// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.minimessage.libs.net.kyori.adventure.internal;

import org.by1337.blib.minimessage.libs.net.kyori.examination.Examiner;
import org.by1337.blib.minimessage.libs.net.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import org.by1337.blib.minimessage.libs.net.kyori.examination.Examinable;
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
