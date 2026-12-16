// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationUseSiteTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker
{
    public SimpleType() {
        super(null);
    }
    
    @NotNull
    @Override
    public abstract SimpleType replaceAttributes(@NotNull final TypeAttributes p0);
    
    @NotNull
    @Override
    public abstract SimpleType makeNullableAsSpecified(final boolean p0);
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u240;
        final StringBuilder sb = $this$toString_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        for (final AnnotationDescriptor annotation : this.getAnnotations()) {
            StringsKt__StringBuilderKt.append($this$toString_u24lambda_u240, "[", DescriptorRenderer.renderAnnotation$default(DescriptorRenderer.DEBUG_TEXT, annotation, null, 2, null), "] ");
        }
        $this$toString_u24lambda_u240.append(this.getConstructor());
        if (!this.getArguments().isEmpty()) {
            CollectionsKt___CollectionsKt.joinTo$default(this.getArguments(), $this$toString_u24lambda_u240, ", ", "<", ">", 0, null, null, 112, null);
        }
        if (this.isMarkedNullable()) {
            $this$toString_u24lambda_u240.append("?");
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
