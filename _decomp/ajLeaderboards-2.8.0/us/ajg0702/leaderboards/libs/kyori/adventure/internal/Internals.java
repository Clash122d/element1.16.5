// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.kyori.adventure.internal;

import us.ajg0702.leaderboards.libs.kyori.examination.Examiner;
import us.ajg0702.leaderboards.libs.kyori.examination.string.StringExaminer;
import org.jetbrains.annotations.NotNull;
import us.ajg0702.leaderboards.libs.kyori.examination.Examinable;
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
