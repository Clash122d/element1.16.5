// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Map;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public interface NullabilityAnnotationStates<T>
{
    @NotNull
    public static final Companion Companion = NullabilityAnnotationStates.Companion.$$INSTANCE;
    
    @Nullable
    T get(@NotNull final FqName p0);
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final NullabilityAnnotationStates EMPTY;
        
        private Companion() {
        }
        
        @NotNull
        public final NullabilityAnnotationStates getEMPTY() {
            return Companion.EMPTY;
        }
        
        static {
            $$INSTANCE = new Companion();
            EMPTY = new NullabilityAnnotationStatesImpl(MapsKt__MapsKt.emptyMap());
        }
    }
}
