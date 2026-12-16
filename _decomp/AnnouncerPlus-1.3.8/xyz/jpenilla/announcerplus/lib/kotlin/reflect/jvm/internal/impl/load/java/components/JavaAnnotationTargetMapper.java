// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import xyz.jpenilla.announcerplus.lib.kotlin.TuplesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import java.util.EnumSet;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaAnnotationMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationTargetMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,182:1\n808#2,11:183\n1368#2:194\n1454#2,5:195\n1557#2:200\n1628#2,3:201\n*S KotlinDebug\n*F\n+ 1 JavaAnnotationMapper.kt\norg/jetbrains/kotlin/load/java/components/JavaAnnotationTargetMapper\n*L\n153#1:183,11\n154#1:194\n154#1:195,5\n155#1:200\n155#1:201,3\n*E\n" })
public final class JavaAnnotationTargetMapper
{
    @NotNull
    public static final JavaAnnotationTargetMapper INSTANCE;
    @NotNull
    private static final Map<String, EnumSet<KotlinTarget>> targetNameLists;
    @NotNull
    private static final Map<String, KotlinRetention> retentionNameList;
    
    private JavaAnnotationTargetMapper() {
    }
    
    @NotNull
    public final Set<KotlinTarget> mapJavaTargetArgumentByName(@Nullable final String argumentName) {
        final EnumSet set = JavaAnnotationTargetMapper.targetNameLists.get(argumentName);
        return (Set<KotlinTarget>)((set != null) ? set : SetsKt__SetsKt.emptySet());
    }
    
    @NotNull
    public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(@NotNull final List<? extends JavaAnnotationArgument> arguments) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "arguments"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* arguments */
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore_3        /* $this$filterIsInstance$iv */
        //    11: iconst_0       
        //    12: istore          $i$f$filterIsInstance
        //    14: aload_3         /* $this$filterIsInstance$iv */
        //    15: astore          5
        //    17: new             Ljava/util/ArrayList;
        //    20: dup            
        //    21: invokespecial   java/util/ArrayList.<init>:()V
        //    24: checkcast       Ljava/util/Collection;
        //    27: astore          destination$iv$iv
        //    29: iconst_0       
        //    30: istore          $i$f$filterIsInstanceTo
        //    32: aload           $this$filterIsInstanceTo$iv$iv
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          8
        //    41: aload           8
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            81
        //    51: aload           8
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          element$iv$iv
        //    60: aload           element$iv$iv
        //    62: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument;
        //    65: ifeq            41
        //    68: aload           destination$iv$iv
        //    70: aload           element$iv$iv
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: goto            41
        //    81: aload           destination$iv$iv
        //    83: checkcast       Ljava/util/List;
        //    86: nop            
        //    87: checkcast       Ljava/lang/Iterable;
        //    90: astore_3       
        //    91: nop            
        //    92: iconst_0       
        //    93: istore          $i$f$flatMap
        //    95: aload_3         /* $this$flatMap$iv */
        //    96: astore          5
        //    98: new             Ljava/util/ArrayList;
        //   101: dup            
        //   102: invokespecial   java/util/ArrayList.<init>:()V
        //   105: checkcast       Ljava/util/Collection;
        //   108: astore          destination$iv$iv
        //   110: iconst_0       
        //   111: istore          $i$f$flatMapTo
        //   113: aload           $this$flatMapTo$iv$iv
        //   115: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   120: astore          8
        //   122: aload           8
        //   124: invokeinterface java/util/Iterator.hasNext:()Z
        //   129: ifeq            192
        //   132: aload           8
        //   134: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   139: astore          element$iv$iv
        //   141: aload           element$iv$iv
        //   143: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument;
        //   146: astore          it
        //   148: iconst_0       
        //   149: istore          $i$a$-flatMap-JavaAnnotationTargetMapper$mapJavaTargetArguments$kotlinTargets$1
        //   151: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper;
        //   154: aload           it
        //   156: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaEnumValueAnnotationArgument.getEntryName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   161: dup            
        //   162: ifnull          171
        //   165: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //   168: goto            173
        //   171: pop            
        //   172: aconst_null    
        //   173: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper.mapJavaTargetArgumentByName:(Ljava/lang/String;)Ljava/util/Set;
        //   176: checkcast       Ljava/lang/Iterable;
        //   179: astore          list$iv$iv
        //   181: aload           destination$iv$iv
        //   183: aload           list$iv$iv
        //   185: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.addAll:(Ljava/util/Collection;Ljava/lang/Iterable;)Z
        //   188: pop            
        //   189: goto            122
        //   192: aload           destination$iv$iv
        //   194: checkcast       Ljava/util/List;
        //   197: nop            
        //   198: checkcast       Ljava/lang/Iterable;
        //   201: astore_3       
        //   202: nop            
        //   203: iconst_0       
        //   204: istore          $i$f$map
        //   206: aload_3         /* $this$map$iv */
        //   207: astore          5
        //   209: new             Ljava/util/ArrayList;
        //   212: dup            
        //   213: aload_3         /* $this$map$iv */
        //   214: bipush          10
        //   216: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   219: invokespecial   java/util/ArrayList.<init>:(I)V
        //   222: checkcast       Ljava/util/Collection;
        //   225: astore          destination$iv$iv
        //   227: iconst_0       
        //   228: istore          $i$f$mapTo
        //   230: aload           $this$mapTo$iv$iv
        //   232: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   237: astore          8
        //   239: aload           8
        //   241: invokeinterface java/util/Iterator.hasNext:()Z
        //   246: ifeq            314
        //   249: aload           8
        //   251: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   256: astore          item$iv$iv
        //   258: aload           destination$iv$iv
        //   260: aload           item$iv$iv
        //   262: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget;
        //   265: astore          10
        //   267: astore          12
        //   269: iconst_0       
        //   270: istore          $i$a$-map-JavaAnnotationTargetMapper$mapJavaTargetArguments$kotlinTargets$2
        //   272: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue;
        //   275: dup            
        //   276: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   279: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationTarget:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   282: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   285: aload           kotlinTarget
        //   287: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/KotlinTarget.name:()Ljava/lang/String;
        //   290: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   293: dup            
        //   294: ldc             "identifier(...)"
        //   296: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   299: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/EnumValue.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)V
        //   302: aload           12
        //   304: swap           
        //   305: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   310: pop            
        //   311: goto            239
        //   314: aload           destination$iv$iv
        //   316: checkcast       Ljava/util/List;
        //   319: nop            
        //   320: astore_2        /* kotlinTargets */
        //   321: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   324: dup            
        //   325: aload_2         /* kotlinTargets */
        //   326: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper$$Lambda$0.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/JavaAnnotationTargetMapper$$Lambda$0;
        //   329: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.<init>:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   332: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //   335: areturn        
        //    Signature:
        //  (Ljava/util/List<+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaAnnotationArgument;>;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue<*>;
        //    StackMapTable: 00 08 FF 00 29 00 09 00 00 00 00 00 00 07 00 49 00 07 00 4F 00 00 F9 00 27 FD 00 28 00 07 00 4F FF 00 30 00 09 00 00 00 00 00 00 07 00 49 00 07 00 4F 00 02 07 00 02 07 00 67 FF 00 01 00 09 00 00 00 00 00 00 07 00 49 00 07 00 4F 00 02 07 00 02 07 00 6D F9 00 12 FD 00 2E 00 07 00 4F F9 00 4A
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(@Nullable final JavaAnnotationArgument element) {
        final JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = (element instanceof JavaEnumValueAnnotationArgument) ? ((JavaEnumValueAnnotationArgument)element) : null;
        EnumValue enumValue;
        if (javaEnumValueAnnotationArgument != null) {
            final JavaEnumValueAnnotationArgument it = javaEnumValueAnnotationArgument;
            final int n = 0;
            final Map<String, KotlinRetention> retentionNameList = JavaAnnotationTargetMapper.retentionNameList;
            final Name entryName = it.getEntryName();
            final KotlinRetention kotlinRetention = retentionNameList.get((entryName != null) ? entryName.asString() : null);
            if (kotlinRetention != null) {
                final KotlinRetention retention = kotlinRetention;
                final int n2 = 0;
                final ClassId topLevel;
                final Name identifier;
                enumValue = new EnumValue(topLevel, identifier);
                topLevel = ClassId.Companion.topLevel(StandardNames.FqNames.annotationRetention);
                identifier = Name.identifier(retention.name());
                Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            }
            else {
                enumValue = null;
            }
        }
        else {
            enumValue = null;
        }
        return enumValue;
    }
    
    private static final KotlinType mapJavaTargetArguments$lambda$2(final ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        final ValueParameterDescriptor annotationParameterByName;
        final ValueParameterDescriptor parameterDescriptor = annotationParameterByName = DescriptorResolverUtils.getAnnotationParameterByName(JavaAnnotationMapper.INSTANCE.getTARGET_ANNOTATION_ALLOWED_TARGETS$descriptors_jvm(), module.getBuiltIns().getBuiltInClassByFqName(StandardNames.FqNames.target));
        KotlinType type;
        if (annotationParameterByName == null || (type = annotationParameterByName.getType()) == null) {
            type = ErrorUtils.createErrorType(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]);
        }
        return type;
    }
    
    static {
        INSTANCE = new JavaAnnotationTargetMapper();
        targetNameLists = MapsKt__MapsKt.mapOf(TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)), TuplesKt.to("TYPE", EnumSet.of((Enum)KotlinTarget.CLASS, (Enum)KotlinTarget.FILE)), TuplesKt.to("ANNOTATION_TYPE", EnumSet.of((Enum)KotlinTarget.ANNOTATION_CLASS)), TuplesKt.to("TYPE_PARAMETER", EnumSet.of((Enum)KotlinTarget.TYPE_PARAMETER)), TuplesKt.to("FIELD", EnumSet.of((Enum)KotlinTarget.FIELD)), TuplesKt.to("LOCAL_VARIABLE", EnumSet.of((Enum)KotlinTarget.LOCAL_VARIABLE)), TuplesKt.to("PARAMETER", EnumSet.of((Enum)KotlinTarget.VALUE_PARAMETER)), TuplesKt.to("CONSTRUCTOR", EnumSet.of((Enum)KotlinTarget.CONSTRUCTOR)), TuplesKt.to("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, (Enum)KotlinTarget.PROPERTY_SETTER)), TuplesKt.to("TYPE_USE", EnumSet.of((Enum)KotlinTarget.TYPE)));
        retentionNameList = MapsKt__MapsKt.mapOf(TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.to("CLASS", KotlinRetention.BINARY), TuplesKt.to("SOURCE", KotlinRetention.SOURCE));
    }
}
