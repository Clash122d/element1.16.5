// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nReflectJavaAnnotationOwner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaAnnotationOwner.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotationOwnerKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n11102#2:44\n11437#2,3:45\n1310#2,2:48\n1#3:50\n*S KotlinDebug\n*F\n+ 1 ReflectJavaAnnotationOwner.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaAnnotationOwnerKt\n*L\n37#1:44\n37#1:45,3\n41#1:48,2\n*E\n" })
public final class ReflectJavaAnnotationOwnerKt
{
    @NotNull
    public static final List<ReflectJavaAnnotation> getAnnotations(@NotNull final Annotation[] $this$getAnnotations) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$getAnnotations */
        //     7: astore_1        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_2        /* $i$f$map */
        //    10: aload_1         /* $this$map$iv */
        //    11: astore_3       
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: aload_1         /* $this$map$iv */
        //    17: arraylength    
        //    18: invokespecial   java/util/ArrayList.<init>:(I)V
        //    21: checkcast       Ljava/util/Collection;
        //    24: astore          destination$iv$iv
        //    26: iconst_0       
        //    27: istore          $i$f$mapTo
        //    29: iconst_0       
        //    30: istore          6
        //    32: aload_3         /* $this$mapTo$iv$iv */
        //    33: arraylength    
        //    34: istore          7
        //    36: iload           6
        //    38: iload           7
        //    40: if_icmpge       84
        //    43: aload_3         /* $this$mapTo$iv$iv */
        //    44: iload           6
        //    46: aaload         
        //    47: astore          item$iv$iv
        //    49: aload           destination$iv$iv
        //    51: aload           item$iv$iv
        //    53: astore          9
        //    55: astore          11
        //    57: iconst_0       
        //    58: istore          $i$a$-map-ReflectJavaAnnotationOwnerKt$getAnnotations$1
        //    60: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation;
        //    63: dup            
        //    64: aload           p0
        //    66: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation.<init>:(Ljava/lang/annotation/Annotation;)V
        //    69: aload           11
        //    71: swap           
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: iinc            6, 1
        //    81: goto            36
        //    84: aload           destination$iv$iv
        //    86: checkcast       Ljava/util/List;
        //    89: nop            
        //    90: areturn        
        //    Signature:
        //  ([Ljava/lang/annotation/Annotation;)Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaAnnotation;>;
        //    StackMapTable: 00 02 FF 00 24 00 08 00 00 00 07 00 1E 07 00 1C 00 01 01 00 00 FF 00 2F 00 05 00 00 00 00 07 00 1C 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public static final ReflectJavaAnnotation findAnnotation(@NotNull final Annotation[] $this$findAnnotation, @NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter($this$findAnnotation, "<this>");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final Object[] $this$firstOrNull$iv = $this$findAnnotation;
        final int $i$f$firstOrNull = 0;
        while (true) {
            for (int i = 0; i < $this$firstOrNull$iv.length; ++i) {
                final Annotation it;
                final Object element$iv = it = (Annotation)$this$firstOrNull$iv[i];
                final int n = 0;
                if (Intrinsics.areEqual(ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(it))).asSingleFqName(), fqName)) {
                    final Object o2;
                    final Object o = o2 = element$iv;
                    ReflectJavaAnnotation reflectJavaAnnotation;
                    if (o2 != null) {
                        final Annotation p0 = (Annotation)o;
                        final int n2 = 0;
                        reflectJavaAnnotation = new ReflectJavaAnnotation(p0);
                    }
                    else {
                        reflectJavaAnnotation = null;
                    }
                    return reflectJavaAnnotation;
                }
            }
            Object o2;
            final Object o = o2 = null;
            continue;
        }
    }
}
