// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

public final class ExcludedTypeAnnotations
{
    @NotNull
    public static final ExcludedTypeAnnotations INSTANCE;
    @NotNull
    private static final Set<FqName> internalAnnotationsForResolve;
    
    private ExcludedTypeAnnotations() {
    }
    
    @NotNull
    public final Set<FqName> getInternalAnnotationsForResolve() {
        return ExcludedTypeAnnotations.internalAnnotationsForResolve;
    }
    
    static {
        INSTANCE = new ExcludedTypeAnnotations();
        internalAnnotationsForResolve = SetsKt__SetsKt.setOf(new FqName[] { new FqName("xyz.jpenilla.announcerplus.lib.kotlin.internal.NoInfer"), new FqName("xyz.jpenilla.announcerplus.lib.kotlin.internal.Exact") });
    }
}
