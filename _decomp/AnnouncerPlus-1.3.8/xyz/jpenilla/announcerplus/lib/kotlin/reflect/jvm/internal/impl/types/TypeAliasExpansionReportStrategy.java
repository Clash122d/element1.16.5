// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;

public interface TypeAliasExpansionReportStrategy
{
    void conflictingProjection(@NotNull final TypeAliasDescriptor p0, @Nullable final TypeParameterDescriptor p1, @NotNull final KotlinType p2);
    
    void recursiveTypeAlias(@NotNull final TypeAliasDescriptor p0);
    
    void boundsViolationInSubstitution(@NotNull final TypeSubstitutor p0, @NotNull final KotlinType p1, @NotNull final KotlinType p2, @NotNull final TypeParameterDescriptor p3);
    
    void repeatedAnnotation(@NotNull final AnnotationDescriptor p0);
    
    public static final class DO_NOTHING implements TypeAliasExpansionReportStrategy
    {
        @NotNull
        public static final DO_NOTHING INSTANCE;
        
        private DO_NOTHING() {
        }
        
        @Override
        public void conflictingProjection(@NotNull final TypeAliasDescriptor typeAlias, @Nullable final TypeParameterDescriptor typeParameter, @NotNull final KotlinType substitutedArgument) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
            Intrinsics.checkNotNullParameter(substitutedArgument, "substitutedArgument");
        }
        
        @Override
        public void recursiveTypeAlias(@NotNull final TypeAliasDescriptor typeAlias) {
            Intrinsics.checkNotNullParameter(typeAlias, "typeAlias");
        }
        
        @Override
        public void boundsViolationInSubstitution(@NotNull final TypeSubstitutor substitutor, @NotNull final KotlinType unsubstitutedArgument, @NotNull final KotlinType argument, @NotNull final TypeParameterDescriptor typeParameter) {
            Intrinsics.checkNotNullParameter(substitutor, "substitutor");
            Intrinsics.checkNotNullParameter(unsubstitutedArgument, "unsubstitutedArgument");
            Intrinsics.checkNotNullParameter(argument, "argument");
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        }
        
        @Override
        public void repeatedAnnotation(@NotNull final AnnotationDescriptor annotation) {
            Intrinsics.checkNotNullParameter(annotation, "annotation");
        }
        
        static {
            INSTANCE = new DO_NOTHING();
        }
    }
}
