// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import java.util.Map;

public final class AnnotationsContainerWithConstants<A, C> extends AbstractBinaryClassAnnotationLoader.AnnotationsContainer<A>
{
    @NotNull
    private final Map<MemberSignature, List<A>> memberAnnotations;
    @NotNull
    private final Map<MemberSignature, C> propertyConstants;
    @NotNull
    private final Map<MemberSignature, C> annotationParametersDefaultValues;
    
    public AnnotationsContainerWithConstants(@NotNull final Map<MemberSignature, ? extends List<? extends A>> memberAnnotations, @NotNull final Map<MemberSignature, ? extends C> propertyConstants, @NotNull final Map<MemberSignature, ? extends C> annotationParametersDefaultValues) {
        Intrinsics.checkNotNullParameter(memberAnnotations, "memberAnnotations");
        Intrinsics.checkNotNullParameter(propertyConstants, "propertyConstants");
        Intrinsics.checkNotNullParameter(annotationParametersDefaultValues, "annotationParametersDefaultValues");
        this.memberAnnotations = (Map<MemberSignature, List<A>>)memberAnnotations;
        this.propertyConstants = (Map<MemberSignature, C>)propertyConstants;
        this.annotationParametersDefaultValues = (Map<MemberSignature, C>)annotationParametersDefaultValues;
    }
    
    @NotNull
    @Override
    public Map<MemberSignature, List<A>> getMemberAnnotations() {
        return this.memberAnnotations;
    }
    
    @NotNull
    public final Map<MemberSignature, C> getPropertyConstants() {
        return this.propertyConstants;
    }
    
    @NotNull
    public final Map<MemberSignature, C> getAnnotationParametersDefaultValues() {
        return this.annotationParametersDefaultValues;
    }
}
