// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public interface LookupTracker
{
    boolean getRequiresPosition();
    
    void record(@NotNull final String p0, @NotNull final Position p1, @NotNull final String p2, @NotNull final ScopeKind p3, @NotNull final String p4);
    
    public static final class DO_NOTHING implements LookupTracker
    {
        @NotNull
        public static final DO_NOTHING INSTANCE;
        
        private DO_NOTHING() {
        }
        
        @Override
        public boolean getRequiresPosition() {
            return false;
        }
        
        @Override
        public void record(@NotNull final String filePath, @NotNull final Position position, @NotNull final String scopeFqName, @NotNull final ScopeKind scopeKind, @NotNull final String name) {
            Intrinsics.checkNotNullParameter(filePath, "filePath");
            Intrinsics.checkNotNullParameter(position, "position");
            Intrinsics.checkNotNullParameter(scopeFqName, "scopeFqName");
            Intrinsics.checkNotNullParameter(scopeKind, "scopeKind");
            Intrinsics.checkNotNullParameter(name, "name");
        }
        
        static {
            INSTANCE = new DO_NOTHING();
        }
    }
}
