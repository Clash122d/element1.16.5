// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nStandardClassIds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,279:1\n1279#2,2:280\n1293#2,4:282\n1279#2,2:286\n1293#2,4:288\n*S KotlinDebug\n*F\n+ 1 StandardClassIds.kt\norg/jetbrains/kotlin/name/StandardClassIds\n*L\n94#1:280,2\n94#1:282,4\n98#1:286,2\n98#1:288,4\n*E\n" })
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
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    10: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    13: dup            
        //    14: ldc             "xyz.jpenilla.announcerplus.lib.kotlin"
        //    16: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //    19: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    25: pop            
        //    26: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    29: ldc             "reflect"
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    37: dup            
        //    38: ldc             "child(...)"
        //    40: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    43: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_REFLECT_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    46: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    49: pop            
        //    50: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    53: ldc             "collections"
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    58: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    61: dup            
        //    62: ldc             "child(...)"
        //    64: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    67: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    70: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    73: pop            
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    77: ldc             "ranges"
        //    79: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    82: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    85: dup            
        //    86: ldc             "child(...)"
        //    88: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    91: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    94: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //    97: pop            
        //    98: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   101: ldc             "jvm"
        //   103: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   109: dup            
        //   110: ldc             "child(...)"
        //   112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   115: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   118: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   121: pop            
        //   122: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   125: ldc             "internal"
        //   127: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   133: dup            
        //   134: ldc             "child(...)"
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   139: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_INTERNAL_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   142: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   145: pop            
        //   146: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   149: ldc             "functions"
        //   151: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   154: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   157: dup            
        //   158: ldc             "child(...)"
        //   160: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   163: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_JVM_FUNCTIONS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   166: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   169: pop            
        //   170: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   173: ldc             "annotation"
        //   175: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   178: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   181: dup            
        //   182: ldc             "child(...)"
        //   184: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   187: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   190: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   193: pop            
        //   194: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   197: ldc             "internal"
        //   199: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   202: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   205: dup            
        //   206: ldc             "child(...)"
        //   208: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   211: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   214: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   217: pop            
        //   218: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   221: ldc             "ir"
        //   223: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   229: dup            
        //   230: ldc             "child(...)"
        //   232: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   235: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_IR_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   238: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   241: pop            
        //   242: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   245: ldc             "coroutines"
        //   247: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   250: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   253: dup            
        //   254: ldc             "child(...)"
        //   256: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   259: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COROUTINES_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   262: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   265: pop            
        //   266: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   269: ldc             "enums"
        //   271: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   274: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   277: dup            
        //   278: ldc             "child(...)"
        //   280: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   283: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ENUMS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   286: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   289: pop            
        //   290: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   293: ldc             "contracts"
        //   295: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   298: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   301: dup            
        //   302: ldc             "child(...)"
        //   304: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   307: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_CONTRACTS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   310: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   313: pop            
        //   314: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   317: ldc             "concurrent"
        //   319: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   322: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   325: dup            
        //   326: ldc             "child(...)"
        //   328: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   331: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_CONCURRENT_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   334: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   337: pop            
        //   338: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   341: ldc             "test"
        //   343: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   346: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   349: dup            
        //   350: ldc             "child(...)"
        //   352: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   355: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_TEST_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   358: iconst_4       
        //   359: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   362: astore_0       
        //   363: aload_0        
        //   364: iconst_0       
        //   365: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   368: pop            
        //   369: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   372: aastore        
        //   373: aload_0        
        //   374: iconst_1       
        //   375: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   378: pop            
        //   379: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   382: aastore        
        //   383: aload_0        
        //   384: iconst_2       
        //   385: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   388: pop            
        //   389: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   392: aastore        
        //   393: aload_0        
        //   394: iconst_3       
        //   395: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   398: pop            
        //   399: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   402: aastore        
        //   403: aload_0        
        //   404: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   407: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.builtInsPackagesWithDefaultNamedImport:Ljava/util/Set;
        //   410: bipush          7
        //   412: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   415: astore_0       
        //   416: aload_0        
        //   417: iconst_0       
        //   418: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   421: pop            
        //   422: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_KOTLIN_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   425: aastore        
        //   426: aload_0        
        //   427: iconst_1       
        //   428: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   431: pop            
        //   432: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COLLECTIONS_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   435: aastore        
        //   436: aload_0        
        //   437: iconst_2       
        //   438: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   441: pop            
        //   442: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_RANGES_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   445: aastore        
        //   446: aload_0        
        //   447: iconst_3       
        //   448: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   451: pop            
        //   452: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_ANNOTATION_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   455: aastore        
        //   456: aload_0        
        //   457: iconst_4       
        //   458: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   461: pop            
        //   462: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_REFLECT_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   465: aastore        
        //   466: aload_0        
        //   467: iconst_5       
        //   468: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   471: pop            
        //   472: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_INTERNAL_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   475: aastore        
        //   476: aload_0        
        //   477: bipush          6
        //   479: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   482: pop            
        //   483: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.BASE_COROUTINES_PACKAGE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   486: aastore        
        //   487: aload_0        
        //   488: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   491: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.builtInsPackages:Ljava/util/Set;
        //   494: ldc             "Nothing"
        //   496: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   499: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Nothing:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   502: ldc             "Unit"
        //   504: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   507: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Unit:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   510: ldc             "Any"
        //   512: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   515: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Any:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   518: ldc             "Enum"
        //   520: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   523: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   526: ldc             "Annotation"
        //   528: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   531: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Annotation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   534: ldc_w           "Array"
        //   537: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   540: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Array:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   543: ldc_w           "Boolean"
        //   546: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   549: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Boolean:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   552: ldc_w           "Char"
        //   555: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   558: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Char:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   561: ldc_w           "Byte"
        //   564: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   567: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   570: ldc_w           "Short"
        //   573: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   576: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   579: ldc_w           "Int"
        //   582: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   585: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   588: ldc_w           "Long"
        //   591: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   594: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   597: ldc_w           "Float"
        //   600: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   603: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Float:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   606: ldc_w           "Double"
        //   609: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   612: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Double:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   615: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   618: pop            
        //   619: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   622: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   625: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UByte:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   628: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   631: pop            
        //   632: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   635: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   638: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UShort:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   641: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   644: pop            
        //   645: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   648: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   651: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UInt:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   654: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   657: pop            
        //   658: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   661: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$unsignedId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   664: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ULong:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   667: ldc_w           "CharSequence"
        //   670: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   673: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharSequence:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   676: ldc_w           "String"
        //   679: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   682: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   685: ldc_w           "Throwable"
        //   688: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   691: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Throwable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   694: ldc_w           "Cloneable"
        //   697: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   700: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Cloneable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   703: ldc_w           "KProperty"
        //   706: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   709: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   712: ldc_w           "KMutableProperty"
        //   715: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   718: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   721: ldc_w           "KProperty0"
        //   724: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   727: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   730: ldc_w           "KMutableProperty0"
        //   733: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   736: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty0:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   739: ldc_w           "KProperty1"
        //   742: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   745: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty1:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   748: ldc_w           "KMutableProperty1"
        //   751: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   754: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty1:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   757: ldc_w           "KProperty2"
        //   760: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   763: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KProperty2:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   766: ldc_w           "KMutableProperty2"
        //   769: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   772: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KMutableProperty2:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   775: ldc_w           "KFunction"
        //   778: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   781: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KFunction:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   784: ldc_w           "KClass"
        //   787: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   790: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   793: ldc_w           "KCallable"
        //   796: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   799: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KCallable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   802: ldc_w           "KType"
        //   805: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$reflectId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   808: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.KType:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   811: ldc_w           "Comparable"
        //   814: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   817: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Comparable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   820: ldc_w           "Number"
        //   823: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   826: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Number:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   829: ldc_w           "Function"
        //   832: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   835: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Function:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   838: bipush          8
        //   840: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   843: astore_0       
        //   844: aload_0        
        //   845: iconst_0       
        //   846: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   849: pop            
        //   850: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Boolean:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   853: aastore        
        //   854: aload_0        
        //   855: iconst_1       
        //   856: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   859: pop            
        //   860: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Char:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   863: aastore        
        //   864: aload_0        
        //   865: iconst_2       
        //   866: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   869: pop            
        //   870: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Byte:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   873: aastore        
        //   874: aload_0        
        //   875: iconst_3       
        //   876: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   879: pop            
        //   880: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Short:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   883: aastore        
        //   884: aload_0        
        //   885: iconst_4       
        //   886: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   889: pop            
        //   890: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Int:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   893: aastore        
        //   894: aload_0        
        //   895: iconst_5       
        //   896: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   899: pop            
        //   900: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Long:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   903: aastore        
        //   904: aload_0        
        //   905: bipush          6
        //   907: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   910: pop            
        //   911: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Float:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   914: aastore        
        //   915: aload_0        
        //   916: bipush          7
        //   918: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   921: pop            
        //   922: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Double:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   925: aastore        
        //   926: aload_0        
        //   927: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //   930: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //   933: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   936: pop            
        //   937: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //   940: checkcast       Ljava/lang/Iterable;
        //   943: astore_0        /* $this$associateWith$iv */
        //   944: iconst_0       
        //   945: istore_1        /* $i$f$associateWith */
        //   946: new             Ljava/util/LinkedHashMap;
        //   949: dup            
        //   950: aload_0         /* $this$associateWith$iv */
        //   951: bipush          10
        //   953: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   956: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   959: bipush          16
        //   961: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   964: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   967: astore_2        /* result$iv */
        //   968: aload_0         /* $this$associateWith$iv */
        //   969: astore_3        /* $this$associateWithTo$iv$iv */
        //   970: iconst_0       
        //   971: istore          $i$f$associateWithTo
        //   973: aload_3         /* $this$associateWithTo$iv$iv */
        //   974: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   979: astore          5
        //   981: aload           5
        //   983: invokeinterface java/util/Iterator.hasNext:()Z
        //   988: ifeq            1045
        //   991: aload           5
        //   993: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   998: astore          element$iv$iv
        //  1000: aload_2         /* result$iv */
        //  1001: checkcast       Ljava/util/Map;
        //  1004: aload           element$iv$iv
        //  1006: aload           element$iv$iv
        //  1008: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1011: astore          7
        //  1013: astore          10
        //  1015: astore          9
        //  1017: iconst_0       
        //  1018: istore          $i$a$-associateWith-StandardClassIds$primitiveArrayTypeByElementType$1
        //  1020: aload           id
        //  1022: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1025: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$primitiveArrayId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1028: astore          11
        //  1030: aload           9
        //  1032: aload           10
        //  1034: aload           11
        //  1036: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1041: pop            
        //  1042: goto            981
        //  1045: aload_2         /* result$iv */
        //  1046: checkcast       Ljava/util/Map;
        //  1049: nop            
        //  1050: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveArrayTypeByElementType:Ljava/util/Map;
        //  1053: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1056: pop            
        //  1057: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveArrayTypeByElementType:Ljava/util/Map;
        //  1060: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$inverseMap:(Ljava/util/Map;)Ljava/util/Map;
        //  1063: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.elementTypeByPrimitiveArrayType:Ljava/util/Map;
        //  1066: iconst_4       
        //  1067: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1070: astore_0       
        //  1071: aload_0        
        //  1072: iconst_0       
        //  1073: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1076: pop            
        //  1077: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UByte:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1080: aastore        
        //  1081: aload_0        
        //  1082: iconst_1       
        //  1083: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1086: pop            
        //  1087: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UShort:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1090: aastore        
        //  1091: aload_0        
        //  1092: iconst_2       
        //  1093: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1096: pop            
        //  1097: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.UInt:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1100: aastore        
        //  1101: aload_0        
        //  1102: iconst_3       
        //  1103: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1106: pop            
        //  1107: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ULong:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1110: aastore        
        //  1111: aload_0        
        //  1112: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.setOf:([Ljava/lang/Object;)Ljava/util/Set;
        //  1115: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1118: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1121: pop            
        //  1122: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1125: checkcast       Ljava/lang/Iterable;
        //  1128: astore_0        /* $this$associateWith$iv */
        //  1129: iconst_0       
        //  1130: istore_1        /* $i$f$associateWith */
        //  1131: new             Ljava/util/LinkedHashMap;
        //  1134: dup            
        //  1135: aload_0         /* $this$associateWith$iv */
        //  1136: bipush          10
        //  1138: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //  1141: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1144: bipush          16
        //  1146: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //  1149: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1152: astore_2        /* result$iv */
        //  1153: aload_0         /* $this$associateWith$iv */
        //  1154: astore_3        /* $this$associateWithTo$iv$iv */
        //  1155: iconst_0       
        //  1156: istore          $i$f$associateWithTo
        //  1158: aload_3         /* $this$associateWithTo$iv$iv */
        //  1159: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1164: astore          5
        //  1166: aload           5
        //  1168: invokeinterface java/util/Iterator.hasNext:()Z
        //  1173: ifeq            1230
        //  1176: aload           5
        //  1178: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1183: astore          element$iv$iv
        //  1185: aload_2         /* result$iv */
        //  1186: checkcast       Ljava/util/Map;
        //  1189: aload           element$iv$iv
        //  1191: aload           element$iv$iv
        //  1193: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1196: astore          7
        //  1198: astore          10
        //  1200: astore          9
        //  1202: iconst_0       
        //  1203: istore          $i$a$-associateWith-StandardClassIds$unsignedArrayTypeByElementType$1
        //  1205: aload           id
        //  1207: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1210: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$primitiveArrayId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1213: astore          11
        //  1215: aload           9
        //  1217: aload           10
        //  1219: aload           11
        //  1221: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1226: pop            
        //  1227: goto            1166
        //  1230: aload_2         /* result$iv */
        //  1231: checkcast       Ljava/util/Map;
        //  1234: nop            
        //  1235: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedArrayTypeByElementType:Ljava/util/Map;
        //  1238: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1241: pop            
        //  1242: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedArrayTypeByElementType:Ljava/util/Map;
        //  1245: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$inverseMap:(Ljava/util/Map;)Ljava/util/Map;
        //  1248: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.elementTypeByUnsignedArrayType:Ljava/util/Map;
        //  1251: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1254: pop            
        //  1255: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //  1258: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1261: pop            
        //  1262: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1265: checkcast       Ljava/lang/Iterable;
        //  1268: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //  1271: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1274: pop            
        //  1275: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1278: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1281: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.constantAllowedTypes:Ljava/util/Set;
        //  1284: ldc_w           "Continuation"
        //  1287: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$coroutinesId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1290: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Continuation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1293: ldc_w           "Iterator"
        //  1296: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1299: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Iterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1302: ldc_w           "Iterable"
        //  1305: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1308: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Iterable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1311: ldc_w           "Collection"
        //  1314: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1317: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Collection:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1320: ldc_w           "List"
        //  1323: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1326: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.List:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1329: ldc_w           "ListIterator"
        //  1332: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1335: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.ListIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1338: ldc_w           "Set"
        //  1341: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1344: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Set:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1347: ldc_w           "Map"
        //  1350: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1353: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1356: ldc_w           "MutableIterator"
        //  1359: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1362: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1365: ldc_w           "CharIterator"
        //  1368: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1371: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1374: ldc_w           "MutableIterable"
        //  1377: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1380: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableIterable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1383: ldc_w           "MutableCollection"
        //  1386: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1389: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableCollection:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1392: ldc_w           "MutableList"
        //  1395: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1398: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableList:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1401: ldc_w           "MutableListIterator"
        //  1404: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1407: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableListIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1410: ldc_w           "MutableSet"
        //  1413: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1416: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableSet:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1419: ldc_w           "MutableMap"
        //  1422: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$collectionsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1425: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMap:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1428: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1431: pop            
        //  1432: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1435: ldc_w           "Entry"
        //  1438: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1441: dup            
        //  1442: ldc_w           "identifier(...)"
        //  1445: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1448: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1451: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MapEntry:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1454: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1457: pop            
        //  1458: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMap:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1461: ldc_w           "MutableEntry"
        //  1464: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1467: dup            
        //  1468: ldc_w           "identifier(...)"
        //  1471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1474: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1477: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.MutableMapEntry:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1480: ldc_w           "Result"
        //  1483: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1486: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Result:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1489: ldc_w           "IntRange"
        //  1492: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1495: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.IntRange:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1498: ldc_w           "LongRange"
        //  1501: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1504: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.LongRange:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1507: ldc_w           "CharRange"
        //  1510: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$rangesId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1513: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.CharRange:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1516: ldc_w           "AnnotationRetention"
        //  1519: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$annotationId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1522: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.AnnotationRetention:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1525: ldc_w           "AnnotationTarget"
        //  1528: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$annotationId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1531: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.AnnotationTarget:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1534: ldc_w           "DeprecationLevel"
        //  1537: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$baseId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1540: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.DeprecationLevel:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1543: ldc_w           "EnumEntries"
        //  1546: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIdsKt.access$enumsId:(Ljava/lang/String;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1549: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.EnumEntries:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1552: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1555: pop            
        //  1556: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.primitiveTypes:Ljava/util/Set;
        //  1559: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1562: pop            
        //  1563: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.unsignedTypes:Ljava/util/Set;
        //  1566: checkcast       Ljava/lang/Iterable;
        //  1569: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;
        //  1572: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1575: pop            
        //  1576: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.String:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1579: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1582: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1585: pop            
        //  1586: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Unit:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1589: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1592: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1595: pop            
        //  1596: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Any:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1599: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1602: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //  1605: pop            
        //  1606: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.Enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1609: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/SetsKt.plus:(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
        //  1612: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.allBuiltinTypes:Ljava/util/Set;
        //  1615: return         
        //    StackMapTable: 00 04 FF 03 D5 00 06 00 00 07 01 66 00 00 07 01 81 00 00 F8 00 3F FE 00 78 00 00 07 01 81 F8 00 3F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
