// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import org.jetbrains.annotations.NotNull;

public abstract class TypeRefinementSupport
{
    private final boolean isEnabled;
    
    public final boolean isEnabled() {
        return this.isEnabled;
    }
    
    public static final class Enabled extends TypeRefinementSupport
    {
        @NotNull
        private final KotlinTypeRefiner typeRefiner;
        
        @NotNull
        public final KotlinTypeRefiner getTypeRefiner() {
            return this.typeRefiner;
        }
    }
}
