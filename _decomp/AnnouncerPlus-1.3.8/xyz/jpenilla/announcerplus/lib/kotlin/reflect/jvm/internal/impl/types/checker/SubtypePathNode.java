// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

final class SubtypePathNode
{
    @NotNull
    private final KotlinType type;
    @Nullable
    private final SubtypePathNode previous;
    
    public SubtypePathNode(@NotNull final KotlinType type, @Nullable final SubtypePathNode previous) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.previous = previous;
    }
    
    @NotNull
    public final KotlinType getType() {
        return this.type;
    }
    
    @Nullable
    public final SubtypePathNode getPrevious() {
        return this.previous;
    }
}
