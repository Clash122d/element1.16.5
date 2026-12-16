// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nTypeAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributesKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n1#2:134\n*E\n" })
public final class TypeAttributesKt
{
    @NotNull
    public static final TypeAttributes toDefaultAttributes(@NotNull final Annotations $this$toDefaultAttributes) {
        Intrinsics.checkNotNullParameter($this$toDefaultAttributes, "<this>");
        return TypeAttributeTranslator.DefaultImpls.toAttributes$default(DefaultTypeAttributeTranslator.INSTANCE, $this$toDefaultAttributes, null, null, 6, null);
    }
    
    @NotNull
    public static final TypeAttributes replaceAnnotations(@NotNull final TypeAttributes $this$replaceAnnotations, @NotNull final Annotations newAnnotations) {
        Intrinsics.checkNotNullParameter($this$replaceAnnotations, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        if (AnnotationsTypeAttributeKt.getAnnotations($this$replaceAnnotations) == newAnnotations) {
            return $this$replaceAnnotations;
        }
        final AnnotationsTypeAttribute annotationsAttribute = AnnotationsTypeAttributeKt.getAnnotationsAttribute($this$replaceAnnotations);
        TypeAttributes remove = null;
        Label_0049: {
            if (annotationsAttribute != null) {
                final AnnotationsTypeAttribute it = annotationsAttribute;
                final int n = 0;
                if ((remove = $this$replaceAnnotations.remove(it)) != null) {
                    break Label_0049;
                }
            }
            remove = $this$replaceAnnotations;
        }
        final TypeAttributes withoutAnnotations = remove;
        if (!newAnnotations.iterator().hasNext() && newAnnotations.isEmpty()) {
            return withoutAnnotations;
        }
        return withoutAnnotations.plus(new AnnotationsTypeAttribute(newAnnotations));
    }
}
