// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Ref;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nSpecialJvmAnnotations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,42:1\n1628#2,3:43\n*S KotlinDebug\n*F\n+ 1 SpecialJvmAnnotations.kt\norg/jetbrains/kotlin/SpecialJvmAnnotations\n*L\n22#1:43,3\n*E\n" })
public final class SpecialJvmAnnotations
{
    @NotNull
    public static final SpecialJvmAnnotations INSTANCE;
    @NotNull
    private static final Set<ClassId> SPECIAL_ANNOTATIONS;
    @NotNull
    private static final ClassId JAVA_LANG_ANNOTATION_REPEATABLE;
    
    private SpecialJvmAnnotations() {
    }
    
    @NotNull
    public final Set<ClassId> getSPECIAL_ANNOTATIONS() {
        return SpecialJvmAnnotations.SPECIAL_ANNOTATIONS;
    }
    
    @NotNull
    public final ClassId getJAVA_LANG_ANNOTATION_REPEATABLE() {
        return SpecialJvmAnnotations.JAVA_LANG_ANNOTATION_REPEATABLE;
    }
    
    public final boolean isAnnotatedWithContainerMetaAnnotation(@NotNull final KotlinJvmBinaryClass klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        final Ref.BooleanRef result = new Ref.BooleanRef();
        klass.loadClassAnnotations((KotlinJvmBinaryClass.AnnotationVisitor)new SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation.SpecialJvmAnnotations$isAnnotatedWithContainerMetaAnnotation$1(result), null);
        return result.element;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/SpecialJvmAnnotations.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/SpecialJvmAnnotations.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/SpecialJvmAnnotations;
        //    10: bipush          6
        //    12: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    15: astore_0       
        //    16: aload_0        
        //    17: iconst_0       
        //    18: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.METADATA_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    21: aastore        
        //    22: aload_0        
        //    23: iconst_1       
        //    24: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.JETBRAINS_NOT_NULL_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    27: aastore        
        //    28: aload_0        
        //    29: iconst_2       
        //    30: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.JETBRAINS_NULLABLE_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    33: aastore        
        //    34: aload_0        
        //    35: iconst_3       
        //    36: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.TARGET_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    39: aastore        
        //    40: aload_0        
        //    41: iconst_4       
        //    42: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.RETENTION_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    45: aastore        
        //    46: aload_0        
        //    47: iconst_5       
        //    48: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.DOCUMENTED_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    51: aastore        
        //    52: aload_0        
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore_0       
        //    60: new             Ljava/util/LinkedHashSet;
        //    63: dup            
        //    64: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    67: checkcast       Ljava/util/Set;
        //    70: checkcast       Ljava/util/Collection;
        //    73: astore_1       
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //    77: astore_2       
        //    78: iconst_0       
        //    79: istore_3        /* $i$f$mapTo */
        //    80: aload_0         /* $this$mapTo$iv */
        //    81: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    86: astore          4
        //    88: aload           4
        //    90: invokeinterface java/util/Iterator.hasNext:()Z
        //    95: ifeq            138
        //    98: aload           4
        //   100: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   105: astore          item$iv
        //   107: aload_1         /* destination$iv */
        //   108: aload           item$iv
        //   110: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   113: astore          6
        //   115: astore          8
        //   117: iconst_0       
        //   118: istore          $i$a$-mapTo-SpecialJvmAnnotations$SPECIAL_ANNOTATIONS$1
        //   120: aload_2        
        //   121: aload           p0
        //   123: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   126: aload           8
        //   128: swap           
        //   129: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   134: pop            
        //   135: goto            88
        //   138: aload_1         /* destination$iv */
        //   139: checkcast       Ljava/util/Set;
        //   142: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/SpecialJvmAnnotations.SPECIAL_ANNOTATIONS:Ljava/util/Set;
        //   145: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   148: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/JvmAnnotationNames.REPEATABLE_ANNOTATION:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   151: dup            
        //   152: ldc             "REPEATABLE_ANNOTATION"
        //   154: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   157: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   160: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/SpecialJvmAnnotations.JAVA_LANG_ANNOTATION_REPEATABLE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   163: return         
        //    StackMapTable: 00 02 FF 00 58 00 05 00 07 00 72 07 00 16 00 07 00 7B 00 00 F8 00 31
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
