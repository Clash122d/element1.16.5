// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.internal;

import com.extendedclip.deluxemenus.libs.adventure.examination.Examiner;
import com.extendedclip.deluxemenus.libs.adventure.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.examination.Examinable;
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
