// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.TypeRegistry;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.NullableArrayMapAccessor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1Impl;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Reflection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.PropertyReference1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.properties.ReadOnlyProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KProperty;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAnnotationsTypeAttribute.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n+ 2 TypeAttributes.kt\norg/jetbrains/kotlin/types/TypeAttributes$Companion\n*L\n1#1,40:1\n42#2:41\n*S KotlinDebug\n*F\n+ 1 AnnotationsTypeAttribute.kt\norg/jetbrains/kotlin/types/AnnotationsTypeAttributeKt\n*L\n37#1:41\n*E\n" })
public final class AnnotationsTypeAttributeKt
{
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    @NotNull
    private static final ReadOnlyProperty annotationsAttribute$delegate;
    
    @Nullable
    public static final AnnotationsTypeAttribute getAnnotationsAttribute(@NotNull final TypeAttributes $this$annotationsAttribute) {
        Intrinsics.checkNotNullParameter($this$annotationsAttribute, "<this>");
        return AnnotationsTypeAttributeKt.annotationsAttribute$delegate.getValue($this$annotationsAttribute, AnnotationsTypeAttributeKt.$$delegatedProperties[0]);
    }
    
    @NotNull
    public static final Annotations getAnnotations(@NotNull final TypeAttributes $this$annotations) {
        Intrinsics.checkNotNullParameter($this$annotations, "<this>");
        final AnnotationsTypeAttribute annotationsAttribute = getAnnotationsAttribute($this$annotations);
        Annotations annotations;
        if (annotationsAttribute == null || (annotations = annotationsAttribute.getAnnotations()) == null) {
            annotations = Annotations.Companion.getEMPTY();
        }
        return annotations;
    }
    
    static {
        $$delegatedProperties = new KProperty[] { Reflection.property1(new PropertyReference1Impl(Reflection.getOrCreateKotlinPackage(AnnotationsTypeAttributeKt.class, "descriptors"), "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;")) };
        final TypeAttributes.Companion this_$iv = TypeAttributes.Companion;
        final int $i$f$attributeAccessor = 0;
        final NullableArrayMapAccessor<Object, Object, Object> generateNullableAccessor = ((TypeRegistry<Object, Object>)this_$iv).generateNullableAccessor((KClass<Object>)Reflection.getOrCreateKotlinClass(AnnotationsTypeAttribute.class));
        Intrinsics.checkNotNull(generateNullableAccessor, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        annotationsAttribute$delegate = generateNullableAccessor;
    }
}
