// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.name;

import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,291:1\n1279#2,2:292\n1293#2,4:294\n1279#2,2:298\n1293#2,4:300\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n*L\n96#1:292,2\n96#1:294,4\n100#1:298,2\n100#1:300,4\n*E\n" })
public final class StandardClassIds
{
    @NotNull
    public static final StandardClassIds INSTANCE;
    @NotNull
    private static final FqName BASE_KOTLIN_PACKAGE;
    @NotNull
    private static final FqName BASE_REFLECT_PACKAGE;
    @NotNull
    private static final FqName BASE_COLLECTIONS_PACKAGE;
    @NotNull
    private static final FqName BASE_RANGES_PACKAGE;
    @NotNull
    private static final FqName BASE_JVM_PACKAGE;
    @NotNull
    private static final FqName BASE_ANNOTATIONS_JVM_PACKAGE;
    @NotNull
    private static final FqName BASE_JVM_INTERNAL_PACKAGE;
    @NotNull
    private static final FqName BASE_JVM_FUNCTIONS_PACKAGE;
    @NotNull
    private static final FqName BASE_ANNOTATION_PACKAGE;
    @NotNull
    private static final FqName BASE_INTERNAL_PACKAGE;
    @NotNull
    private static final FqName BASE_INTERNAL_IR_PACKAGE;
    @NotNull
    private static final FqName BASE_COROUTINES_PACKAGE;
    @NotNull
    private static final FqName BASE_ENUMS_PACKAGE;
    @NotNull
    private static final FqName BASE_CONTRACTS_PACKAGE;
    @NotNull
    private static final FqName BASE_CONCURRENT_PACKAGE;
    @NotNull
    private static final FqName BASE_TEST_PACKAGE;
    @NotNull
    private static final Set<FqName> builtInsPackagesWithDefaultNamedImport;
    @NotNull
    private static final Set<FqName> builtInsPackages;
    @NotNull
    private static final ClassId Nothing;
    @NotNull
    private static final ClassId Unit;
    @NotNull
    private static final ClassId Any;
    @NotNull
    private static final ClassId Enum;
    @NotNull
    private static final ClassId Annotation;
    @NotNull
    private static final ClassId Array;
    @NotNull
    private static final ClassId Boolean;
    @NotNull
    private static final ClassId Char;
    @NotNull
    private static final ClassId Byte;
    @NotNull
    private static final ClassId Short;
    @NotNull
    private static final ClassId Int;
    @NotNull
    private static final ClassId Long;
    @NotNull
    private static final ClassId Float;
    @NotNull
    private static final ClassId Double;
    @NotNull
    private static final ClassId UByte;
    @NotNull
    private static final ClassId UShort;
    @NotNull
    private static final ClassId UInt;
    @NotNull
    private static final ClassId ULong;
    @NotNull
    private static final ClassId CharSequence;
    @NotNull
    private static final ClassId String;
    @NotNull
    private static final ClassId Throwable;
    @NotNull
    private static final ClassId Cloneable;
    @NotNull
    private static final ClassId KProperty;
    @NotNull
    private static final ClassId KMutableProperty;
    @NotNull
    private static final ClassId KProperty0;
    @NotNull
    private static final ClassId KMutableProperty0;
    @NotNull
    private static final ClassId KProperty1;
    @NotNull
    private static final ClassId KMutableProperty1;
    @NotNull
    private static final ClassId KProperty2;
    @NotNull
    private static final ClassId KMutableProperty2;
    @NotNull
    private static final ClassId KFunction;
    @NotNull
    private static final ClassId KClass;
    @NotNull
    private static final ClassId KCallable;
    @NotNull
    private static final ClassId KType;
    @NotNull
    private static final ClassId Comparable;
    @NotNull
    private static final ClassId Number;
    @NotNull
    private static final ClassId Function;
    @NotNull
    private static final Set<ClassId> primitiveTypes;
    @NotNull
    private static final Set<ClassId> signedIntegerTypes;
    @NotNull
    private static final Map<ClassId, ClassId> primitiveArrayTypeByElementType;
    @NotNull
    private static final Map<ClassId, ClassId> elementTypeByPrimitiveArrayType;
    @NotNull
    private static final Set<ClassId> unsignedTypes;
    @NotNull
    private static final Map<ClassId, ClassId> unsignedArrayTypeByElementType;
    @NotNull
    private static final Map<ClassId, ClassId> elementTypeByUnsignedArrayType;
    @NotNull
    private static final Set<ClassId> constantAllowedTypes;
    @NotNull
    private static final ClassId Continuation;
    @NotNull
    private static final ClassId Iterator;
    @NotNull
    private static final ClassId Iterable;
    @NotNull
    private static final ClassId Collection;
    @NotNull
    private static final ClassId List;
    @NotNull
    private static final ClassId ListIterator;
    @NotNull
    private static final ClassId Set;
    @NotNull
    private static final ClassId Map;
    @NotNull
    private static final ClassId MutableIterator;
    @NotNull
    private static final ClassId CharIterator;
    @NotNull
    private static final ClassId MutableIterable;
    @NotNull
    private static final ClassId MutableCollection;
    @NotNull
    private static final ClassId MutableList;
    @NotNull
    private static final ClassId MutableListIterator;
    @NotNull
    private static final ClassId MutableSet;
    @NotNull
    private static final ClassId MutableMap;
    @NotNull
    private static final ClassId MapEntry;
    @NotNull
    private static final ClassId MutableMapEntry;
    @NotNull
    private static final ClassId Result;
    @NotNull
    private static final ClassId IntRange;
    @NotNull
    private static final ClassId LongRange;
    @NotNull
    private static final ClassId CharRange;
    @NotNull
    private static final ClassId AnnotationRetention;
    @NotNull
    private static final ClassId AnnotationTarget;
    @NotNull
    private static final ClassId DeprecationLevel;
    @NotNull
    private static final ClassId EnumEntries;
    @NotNull
    private static final Set<ClassId> allBuiltinTypes;
    
    private StandardClassIds() {
    }
    
    @NotNull
    public final FqName getBASE_KOTLIN_PACKAGE() {
        return StandardClassIds.BASE_KOTLIN_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_REFLECT_PACKAGE() {
        return StandardClassIds.BASE_REFLECT_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_COLLECTIONS_PACKAGE() {
        return StandardClassIds.BASE_COLLECTIONS_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_RANGES_PACKAGE() {
        return StandardClassIds.BASE_RANGES_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_ANNOTATION_PACKAGE() {
        return StandardClassIds.BASE_ANNOTATION_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_COROUTINES_PACKAGE() {
        return StandardClassIds.BASE_COROUTINES_PACKAGE;
    }
    
    @NotNull
    public final FqName getBASE_ENUMS_PACKAGE() {
        return StandardClassIds.BASE_ENUMS_PACKAGE;
    }
    
    @NotNull
    public final ClassId getArray() {
        return StandardClassIds.Array;
    }
    
    @NotNull
    public final ClassId getKFunction() {
        return StandardClassIds.KFunction;
    }
    
    @NotNull
    public final ClassId getKClass() {
        return StandardClassIds.KClass;
    }
    
    @NotNull
    public final ClassId getMutableList() {
        return StandardClassIds.MutableList;
    }
    
    @NotNull
    public final ClassId getMutableSet() {
        return StandardClassIds.MutableSet;
    }
    
    @NotNull
    public final ClassId getMutableMap() {
        return StandardClassIds.MutableMap;
    }
    
    @NotNull
    public final ClassId getEnumEntries() {
        return StandardClassIds.EnumEntries;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/name/StandardClassIds.<init>:()V
        //     7: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    10: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    13: dup            
        //    14: ldc             "kotlin"
        //    16: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    19: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    22: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    25: pop            
        //    26: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    29: ldc             "reflect"
        //    31: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    34: dup            
        //    35: ldc             "identifier(...)"
        //    37: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    40: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    43: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_REFLECT_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    46: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    49: pop            
        //    50: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    53: ldc             "collections"
        //    55: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    58: dup            
        //    59: ldc             "identifier(...)"
        //    61: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    64: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    67: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    70: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    73: pop            
        //    74: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    77: ldc             "ranges"
        //    79: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //    82: dup            
        //    83: ldc             "identifier(...)"
        //    85: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    88: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    91: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    94: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    97: pop            
        //    98: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   101: ldc             "jvm"
        //   103: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   106: dup            
        //   107: ldc             "identifier(...)"
        //   109: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   112: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   115: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   118: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   121: pop            
        //   122: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   125: ldc             "annotations"
        //   127: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   130: dup            
        //   131: ldc             "identifier(...)"
        //   133: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   136: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   139: ldc             "jvm"
        //   141: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   144: dup            
        //   145: ldc             "identifier(...)"
        //   147: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   150: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   153: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATIONS_JVM_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   156: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   159: pop            
        //   160: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   163: ldc             "internal"
        //   165: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   168: dup            
        //   169: ldc             "identifier(...)"
        //   171: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   174: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   177: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_INTERNAL_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   180: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   183: pop            
        //   184: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   187: ldc             "functions"
        //   189: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   192: dup            
        //   193: ldc             "identifier(...)"
        //   195: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   198: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   201: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_FUNCTIONS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   204: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   207: pop            
        //   208: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   211: ldc             "annotation"
        //   213: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   216: dup            
        //   217: ldc             "identifier(...)"
        //   219: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   222: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   225: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   228: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   231: pop            
        //   232: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   235: ldc             "internal"
        //   237: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   240: dup            
        //   241: ldc             "identifier(...)"
        //   243: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   246: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   249: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   252: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   255: pop            
        //   256: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   259: ldc             "ir"
        //   261: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   264: dup            
        //   265: ldc             "identifier(...)"
        //   267: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   270: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   273: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_IR_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   276: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   279: pop            
        //   280: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   283: ldc             "coroutines"
        //   285: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   288: dup            
        //   289: ldc             "identifier(...)"
        //   291: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   294: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   297: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COROUTINES_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   300: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   303: pop            
        //   304: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   307: ldc             "enums"
        //   309: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   312: dup            
        //   313: ldc             "identifier(...)"
        //   315: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   318: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   321: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ENUMS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   324: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   327: pop            
        //   328: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   331: ldc             "contracts"
        //   333: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   336: dup            
        //   337: ldc             "identifier(...)"
        //   339: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   342: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   345: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_CONTRACTS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   348: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   351: pop            
        //   352: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   355: ldc             "concurrent"
        //   357: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   360: dup            
        //   361: ldc             "identifier(...)"
        //   363: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   366: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   369: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_CONCURRENT_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   372: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   375: pop            
        //   376: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   379: ldc             "test"
        //   381: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   384: dup            
        //   385: ldc             "identifier(...)"
        //   387: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   390: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   393: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_TEST_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   396: iconst_4       
        //   397: anewarray       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   400: astore_0       
        //   401: aload_0        
        //   402: iconst_0       
        //   403: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   406: pop            
        //   407: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   410: aastore        
        //   411: aload_0        
        //   412: iconst_1       
        //   413: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   416: pop            
        //   417: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   420: aastore        
        //   421: aload_0        
        //   422: iconst_2       
        //   423: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   426: pop            
        //   427: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   430: aastore        
        //   431: aload_0        
        //   432: iconst_3       
        //   433: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   436: pop            
        //   437: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   440: aastore        
        //   441: aload_0        
        //   442: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   445: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.builtInsPackagesWithDefaultNamedImport:Ljava/util/Set;
        //   448: bipush          7
        //   450: anewarray       Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   453: astore_0       
        //   454: aload_0        
        //   455: iconst_0       
        //   456: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   459: pop            
        //   460: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   463: aastore        
        //   464: aload_0        
        //   465: iconst_1       
        //   466: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   469: pop            
        //   470: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   473: aastore        
        //   474: aload_0        
        //   475: iconst_2       
        //   476: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   479: pop            
        //   480: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   483: aastore        
        //   484: aload_0        
        //   485: iconst_3       
        //   486: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   489: pop            
        //   490: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   493: aastore        
        //   494: aload_0        
        //   495: iconst_4       
        //   496: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   499: pop            
        //   500: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_REFLECT_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   503: aastore        
        //   504: aload_0        
        //   505: iconst_5       
        //   506: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   509: pop            
        //   510: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   513: aastore        
        //   514: aload_0        
        //   515: bipush          6
        //   517: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   520: pop            
        //   521: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COROUTINES_PACKAGE:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   524: aastore        
        //   525: aload_0        
        //   526: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   529: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.builtInsPackages:Ljava/util/Set;
        //   532: ldc             "Nothing"
        //   534: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   537: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Nothing:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   540: ldc             "Unit"
        //   542: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   545: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Unit:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   548: ldc             "Any"
        //   550: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   553: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Any:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   556: ldc_w           "Enum"
        //   559: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   562: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Enum:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   565: ldc_w           "Annotation"
        //   568: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   571: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Annotation:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   574: ldc_w           "Array"
        //   577: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   580: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Array:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   583: ldc_w           "Boolean"
        //   586: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   589: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Boolean:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   592: ldc_w           "Char"
        //   595: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   598: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Char:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   601: ldc_w           "Byte"
        //   604: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   607: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   610: ldc_w           "Short"
        //   613: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   616: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   619: ldc_w           "Int"
        //   622: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   625: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   628: ldc_w           "Long"
        //   631: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   634: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   637: ldc_w           "Float"
        //   640: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   643: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Float:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   646: ldc_w           "Double"
        //   649: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   652: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Double:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   655: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   658: pop            
        //   659: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   662: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   665: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UByte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   668: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   671: pop            
        //   672: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   675: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   678: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UShort:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   681: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   684: pop            
        //   685: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   688: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   691: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UInt:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   694: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   697: pop            
        //   698: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   701: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   704: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ULong:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   707: ldc_w           "CharSequence"
        //   710: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   713: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharSequence:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   716: ldc_w           "String"
        //   719: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   722: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   725: ldc_w           "Throwable"
        //   728: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   731: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Throwable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   734: ldc_w           "Cloneable"
        //   737: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   740: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Cloneable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   743: ldc_w           "KProperty"
        //   746: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   749: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   752: ldc_w           "KMutableProperty"
        //   755: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   758: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   761: ldc_w           "KProperty0"
        //   764: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   767: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty0:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   770: ldc_w           "KMutableProperty0"
        //   773: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   776: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty0:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   779: ldc_w           "KProperty1"
        //   782: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   785: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty1:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   788: ldc_w           "KMutableProperty1"
        //   791: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   794: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty1:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   797: ldc_w           "KProperty2"
        //   800: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   803: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty2:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   806: ldc_w           "KMutableProperty2"
        //   809: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   812: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty2:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   815: ldc_w           "KFunction"
        //   818: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   821: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KFunction:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   824: ldc_w           "KClass"
        //   827: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   830: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KClass:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   833: ldc_w           "KCallable"
        //   836: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   839: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KCallable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   842: ldc_w           "KType"
        //   845: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   848: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KType:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   851: ldc_w           "Comparable"
        //   854: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   857: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Comparable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   860: ldc_w           "Number"
        //   863: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   866: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Number:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   869: ldc_w           "Function"
        //   872: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   875: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Function:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   878: bipush          8
        //   880: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   883: astore_0       
        //   884: aload_0        
        //   885: iconst_0       
        //   886: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   889: pop            
        //   890: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Boolean:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   893: aastore        
        //   894: aload_0        
        //   895: iconst_1       
        //   896: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   899: pop            
        //   900: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Char:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   903: aastore        
        //   904: aload_0        
        //   905: iconst_2       
        //   906: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   909: pop            
        //   910: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   913: aastore        
        //   914: aload_0        
        //   915: iconst_3       
        //   916: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   919: pop            
        //   920: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   923: aastore        
        //   924: aload_0        
        //   925: iconst_4       
        //   926: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   929: pop            
        //   930: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   933: aastore        
        //   934: aload_0        
        //   935: iconst_5       
        //   936: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   939: pop            
        //   940: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   943: aastore        
        //   944: aload_0        
        //   945: bipush          6
        //   947: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   950: pop            
        //   951: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Float:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   954: aastore        
        //   955: aload_0        
        //   956: bipush          7
        //   958: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   961: pop            
        //   962: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Double:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   965: aastore        
        //   966: aload_0        
        //   967: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   970: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //   973: iconst_4       
        //   974: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   977: astore_0       
        //   978: aload_0        
        //   979: iconst_0       
        //   980: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   983: pop            
        //   984: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   987: aastore        
        //   988: aload_0        
        //   989: iconst_1       
        //   990: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   993: pop            
        //   994: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   997: aastore        
        //   998: aload_0        
        //   999: iconst_2       
        //  1000: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1003: pop            
        //  1004: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1007: aastore        
        //  1008: aload_0        
        //  1009: iconst_3       
        //  1010: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1013: pop            
        //  1014: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1017: aastore        
        //  1018: aload_0        
        //  1019: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //  1022: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.signedIntegerTypes:Ljava/util/Set;
        //  1025: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1028: pop            
        //  1029: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //  1032: checkcast       Ljava/lang/Iterable;
        //  1035: astore_0        /* $this$associateWith$iv */
        //  1036: iconst_0       
        //  1037: istore_1        /* $i$f$associateWith */
        //  1038: new             Ljava/util/LinkedHashMap;
        //  1041: dup            
        //  1042: aload_0         /* $this$associateWith$iv */
        //  1043: bipush          10
        //  1045: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1048: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1051: bipush          16
        //  1053: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1056: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1059: astore_2        /* result$iv */
        //  1060: aload_0         /* $this$associateWith$iv */
        //  1061: astore_3        /* $this$associateWithTo$iv$iv */
        //  1062: iconst_0       
        //  1063: istore          $i$f$associateWithTo
        //  1065: aload_3         /* $this$associateWithTo$iv$iv */
        //  1066: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1071: astore          5
        //  1073: aload           5
        //  1075: invokeinterface java/util/Iterator.hasNext:()Z
        //  1080: ifeq            1137
        //  1083: aload           5
        //  1085: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1090: astore          element$iv$iv
        //  1092: aload_2         /* result$iv */
        //  1093: checkcast       Ljava/util/Map;
        //  1096: aload           element$iv$iv
        //  1098: aload           element$iv$iv
        //  1100: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1103: astore          7
        //  1105: astore          10
        //  1107: astore          9
        //  1109: iconst_0       
        //  1110: istore          $i$a$-associateWith-StandardClassIds$primitiveArrayTypeByElementType$1
        //  1112: aload           id
        //  1114: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1117: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$primitiveArrayId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1120: astore          11
        //  1122: aload           9
        //  1124: aload           10
        //  1126: aload           11
        //  1128: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1133: pop            
        //  1134: goto            1073
        //  1137: aload_2         /* result$iv */
        //  1138: checkcast       Ljava/util/Map;
        //  1141: nop            
        //  1142: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveArrayTypeByElementType:Ljava/util/Map;
        //  1145: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1148: pop            
        //  1149: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveArrayTypeByElementType:Ljava/util/Map;
        //  1152: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$inverseMap:(Ljava/util/Map;)Ljava/util/Map;
        //  1155: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.elementTypeByPrimitiveArrayType:Ljava/util/Map;
        //  1158: iconst_4       
        //  1159: anewarray       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1162: astore_0       
        //  1163: aload_0        
        //  1164: iconst_0       
        //  1165: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1168: pop            
        //  1169: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UByte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1172: aastore        
        //  1173: aload_0        
        //  1174: iconst_1       
        //  1175: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1178: pop            
        //  1179: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UShort:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1182: aastore        
        //  1183: aload_0        
        //  1184: iconst_2       
        //  1185: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1188: pop            
        //  1189: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UInt:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1192: aastore        
        //  1193: aload_0        
        //  1194: iconst_3       
        //  1195: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1198: pop            
        //  1199: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ULong:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1202: aastore        
        //  1203: aload_0        
        //  1204: invokestatic    kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //  1207: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1210: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1213: pop            
        //  1214: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1217: checkcast       Ljava/lang/Iterable;
        //  1220: astore_0        /* $this$associateWith$iv */
        //  1221: iconst_0       
        //  1222: istore_1        /* $i$f$associateWith */
        //  1223: new             Ljava/util/LinkedHashMap;
        //  1226: dup            
        //  1227: aload_0         /* $this$associateWith$iv */
        //  1228: bipush          10
        //  1230: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1233: invokestatic    kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1236: bipush          16
        //  1238: invokestatic    kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1241: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1244: astore_2        /* result$iv */
        //  1245: aload_0         /* $this$associateWith$iv */
        //  1246: astore_3        /* $this$associateWithTo$iv$iv */
        //  1247: iconst_0       
        //  1248: istore          $i$f$associateWithTo
        //  1250: aload_3         /* $this$associateWithTo$iv$iv */
        //  1251: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1256: astore          5
        //  1258: aload           5
        //  1260: invokeinterface java/util/Iterator.hasNext:()Z
        //  1265: ifeq            1322
        //  1268: aload           5
        //  1270: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1275: astore          element$iv$iv
        //  1277: aload_2         /* result$iv */
        //  1278: checkcast       Ljava/util/Map;
        //  1281: aload           element$iv$iv
        //  1283: aload           element$iv$iv
        //  1285: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1288: astore          7
        //  1290: astore          10
        //  1292: astore          9
        //  1294: iconst_0       
        //  1295: istore          $i$a$-associateWith-StandardClassIds$unsignedArrayTypeByElementType$1
        //  1297: aload           id
        //  1299: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1302: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$primitiveArrayId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1305: astore          11
        //  1307: aload           9
        //  1309: aload           10
        //  1311: aload           11
        //  1313: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1318: pop            
        //  1319: goto            1258
        //  1322: aload_2         /* result$iv */
        //  1323: checkcast       Ljava/util/Map;
        //  1326: nop            
        //  1327: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedArrayTypeByElementType:Ljava/util/Map;
        //  1330: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1333: pop            
        //  1334: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedArrayTypeByElementType:Ljava/util/Map;
        //  1337: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$inverseMap:(Ljava/util/Map;)Ljava/util/Map;
        //  1340: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.elementTypeByUnsignedArrayType:Ljava/util/Map;
        //  1343: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1346: pop            
        //  1347: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //  1350: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1353: pop            
        //  1354: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1357: checkcast       Ljava/lang/Iterable;
        //  1360: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //  1363: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1366: pop            
        //  1367: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1370: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1373: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.constantAllowedTypes:Ljava/util/Set;
        //  1376: ldc_w           "Continuation"
        //  1379: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$coroutinesId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1382: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Continuation:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1385: ldc_w           "Iterator"
        //  1388: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1391: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Iterator:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1394: ldc_w           "Iterable"
        //  1397: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1400: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Iterable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1403: ldc_w           "Collection"
        //  1406: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1409: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Collection:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1412: ldc_w           "List"
        //  1415: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1418: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.List:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1421: ldc_w           "ListIterator"
        //  1424: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1427: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ListIterator:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1430: ldc_w           "Set"
        //  1433: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1436: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Set:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1439: ldc_w           "Map"
        //  1442: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1445: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Map:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1448: ldc_w           "MutableIterator"
        //  1451: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1454: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableIterator:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1457: ldc_w           "CharIterator"
        //  1460: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1463: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharIterator:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1466: ldc_w           "MutableIterable"
        //  1469: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1472: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableIterable:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1475: ldc_w           "MutableCollection"
        //  1478: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1481: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableCollection:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1484: ldc_w           "MutableList"
        //  1487: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1490: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableList:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1493: ldc_w           "MutableListIterator"
        //  1496: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1499: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableListIterator:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1502: ldc_w           "MutableSet"
        //  1505: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1508: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableSet:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1511: ldc_w           "MutableMap"
        //  1514: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1517: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMap:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1520: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1523: pop            
        //  1524: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Map:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1527: ldc_w           "Entry"
        //  1530: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1533: dup            
        //  1534: ldc             "identifier(...)"
        //  1536: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1539: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1542: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MapEntry:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1545: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1548: pop            
        //  1549: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMap:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1552: ldc_w           "MutableEntry"
        //  1555: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1558: dup            
        //  1559: ldc             "identifier(...)"
        //  1561: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1564: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1567: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMapEntry:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1570: ldc_w           "Result"
        //  1573: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1576: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Result:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1579: ldc_w           "IntRange"
        //  1582: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1585: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.IntRange:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1588: ldc_w           "LongRange"
        //  1591: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1594: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.LongRange:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1597: ldc_w           "CharRange"
        //  1600: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1603: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharRange:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1606: ldc_w           "AnnotationRetention"
        //  1609: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$annotationId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1612: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.AnnotationRetention:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1615: ldc_w           "AnnotationTarget"
        //  1618: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$annotationId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1621: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.AnnotationTarget:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1624: ldc_w           "DeprecationLevel"
        //  1627: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1630: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.DeprecationLevel:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1633: ldc_w           "EnumEntries"
        //  1636: invokestatic    kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$enumsId:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1639: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.EnumEntries:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1642: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1645: pop            
        //  1646: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //  1649: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1652: pop            
        //  1653: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1656: checkcast       Ljava/lang/Iterable;
        //  1659: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //  1662: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1665: pop            
        //  1666: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1669: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1672: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1675: pop            
        //  1676: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Unit:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1679: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1682: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1685: pop            
        //  1686: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Any:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1689: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1692: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1695: pop            
        //  1696: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Enum:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1699: invokestatic    kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1702: putstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.allBuiltinTypes:Ljava/util/Set;
        //  1705: return         
        //    StackMapTable: 00 04 FF 04 31 00 06 00 00 07 01 6E 00 00 07 01 89 00 00 F8 00 3F FE 00 78 00 00 07 01 89 F8 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
