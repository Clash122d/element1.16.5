// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionTypeKind;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.jvm.JvmStatic;
import java.util.Set;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.JvmField;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public final class StandardNames
{
    @NotNull
    public static final StandardNames INSTANCE;
    @JvmField
    @NotNull
    public static final Name BACKING_FIELD;
    @JvmField
    @NotNull
    public static final Name DEFAULT_VALUE_PARAMETER;
    @JvmField
    @NotNull
    public static final Name ENUM_VALUES;
    @JvmField
    @NotNull
    public static final Name ENUM_ENTRIES;
    @JvmField
    @NotNull
    public static final Name ENUM_VALUE_OF;
    @JvmField
    @NotNull
    public static final Name DATA_CLASS_COPY;
    @JvmField
    @NotNull
    public static final String DATA_CLASS_COMPONENT_PREFIX;
    @JvmField
    @NotNull
    public static final Name HASHCODE_NAME;
    @JvmField
    @NotNull
    public static final Name TO_STRING_NAME;
    @JvmField
    @NotNull
    public static final Name EQUALS_NAME;
    @JvmField
    @NotNull
    public static final Name CHAR_CODE;
    @JvmField
    @NotNull
    public static final Name NAME;
    @JvmField
    @NotNull
    public static final Name MAIN;
    @JvmField
    @NotNull
    public static final Name NEXT_CHAR;
    @JvmField
    @NotNull
    public static final Name IMPLICIT_LAMBDA_PARAMETER_NAME;
    @JvmField
    @NotNull
    public static final Name CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME;
    @JvmField
    @NotNull
    public static final FqName DYNAMIC_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName COROUTINES_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName CONTINUATION_INTERFACE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName RESULT_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName KOTLIN_REFLECT_FQ_NAME;
    @JvmField
    @NotNull
    public static final List<String> PREFIXES;
    @JvmField
    @NotNull
    public static final Name BUILT_INS_PACKAGE_NAME;
    @JvmField
    @NotNull
    public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName ANNOTATION_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName RANGES_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName TEXT_PACKAGE_FQ_NAME;
    @JvmField
    @NotNull
    public static final FqName KOTLIN_INTERNAL_FQ_NAME;
    @NotNull
    private static final FqName NON_EXISTENT_CLASS;
    @JvmField
    @NotNull
    public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
    
    private StandardNames() {
    }
    
    @JvmStatic
    @NotNull
    public static final String getFunctionName(final int parameterCount) {
        return "Function" + parameterCount;
    }
    
    @JvmStatic
    @NotNull
    public static final ClassId getFunctionClassId(final int parameterCount) {
        final FqName built_INS_PACKAGE_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final StandardNames instance = StandardNames.INSTANCE;
        final Name identifier = Name.identifier(getFunctionName(parameterCount));
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return new ClassId(built_INS_PACKAGE_FQ_NAME, identifier);
    }
    
    @JvmStatic
    @NotNull
    public static final String getSuspendFunctionName(final int parameterCount) {
        return FunctionTypeKind.SuspendFunction.INSTANCE.getClassNamePrefix() + parameterCount;
    }
    
    @JvmStatic
    public static final boolean isPrimitiveArray(@NotNull final FqNameUnsafe arrayFqName) {
        Intrinsics.checkNotNullParameter(arrayFqName, "arrayFqName");
        return FqNames.arrayClassFqNameToPrimitiveType.get(arrayFqName) != null;
    }
    
    @JvmStatic
    @NotNull
    public static final FqName getPrimitiveFqName(@NotNull final PrimitiveType primitiveType) {
        Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
        return StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.getTypeName());
    }
    
    static {
        INSTANCE = new StandardNames();
        final Name identifier = Name.identifier("field");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        BACKING_FIELD = identifier;
        final Name identifier2 = Name.identifier("value");
        Intrinsics.checkNotNullExpressionValue(identifier2, "identifier(...)");
        DEFAULT_VALUE_PARAMETER = identifier2;
        final Name identifier3 = Name.identifier("values");
        Intrinsics.checkNotNullExpressionValue(identifier3, "identifier(...)");
        ENUM_VALUES = identifier3;
        final Name identifier4 = Name.identifier("entries");
        Intrinsics.checkNotNullExpressionValue(identifier4, "identifier(...)");
        ENUM_ENTRIES = identifier4;
        final Name identifier5 = Name.identifier("valueOf");
        Intrinsics.checkNotNullExpressionValue(identifier5, "identifier(...)");
        ENUM_VALUE_OF = identifier5;
        final Name identifier6 = Name.identifier("copy");
        Intrinsics.checkNotNullExpressionValue(identifier6, "identifier(...)");
        DATA_CLASS_COPY = identifier6;
        DATA_CLASS_COMPONENT_PREFIX = "component";
        final Name identifier7 = Name.identifier("hashCode");
        Intrinsics.checkNotNullExpressionValue(identifier7, "identifier(...)");
        HASHCODE_NAME = identifier7;
        final Name identifier8 = Name.identifier("toString");
        Intrinsics.checkNotNullExpressionValue(identifier8, "identifier(...)");
        TO_STRING_NAME = identifier8;
        final Name identifier9 = Name.identifier("equals");
        Intrinsics.checkNotNullExpressionValue(identifier9, "identifier(...)");
        EQUALS_NAME = identifier9;
        final Name identifier10 = Name.identifier("code");
        Intrinsics.checkNotNullExpressionValue(identifier10, "identifier(...)");
        CHAR_CODE = identifier10;
        final Name identifier11 = Name.identifier("name");
        Intrinsics.checkNotNullExpressionValue(identifier11, "identifier(...)");
        NAME = identifier11;
        final Name identifier12 = Name.identifier("main");
        Intrinsics.checkNotNullExpressionValue(identifier12, "identifier(...)");
        MAIN = identifier12;
        final Name identifier13 = Name.identifier("nextChar");
        Intrinsics.checkNotNullExpressionValue(identifier13, "identifier(...)");
        NEXT_CHAR = identifier13;
        final Name identifier14 = Name.identifier("it");
        Intrinsics.checkNotNullExpressionValue(identifier14, "identifier(...)");
        IMPLICIT_LAMBDA_PARAMETER_NAME = identifier14;
        final Name identifier15 = Name.identifier("count");
        Intrinsics.checkNotNullExpressionValue(identifier15, "identifier(...)");
        CONTEXT_FUNCTION_TYPE_PARAMETER_COUNT_NAME = identifier15;
        DYNAMIC_FQ_NAME = new FqName("<dynamic>");
        COROUTINES_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines");
        COROUTINES_JVM_INTERNAL_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.jvm.internal");
        COROUTINES_INTRINSICS_PACKAGE_FQ_NAME = new FqName("kotlin.coroutines.intrinsics");
        final FqName coroutines_PACKAGE_FQ_NAME = StandardNames.COROUTINES_PACKAGE_FQ_NAME;
        final Name identifier16 = Name.identifier("Continuation");
        Intrinsics.checkNotNullExpressionValue(identifier16, "identifier(...)");
        CONTINUATION_INTERFACE_FQ_NAME = coroutines_PACKAGE_FQ_NAME.child(identifier16);
        RESULT_FQ_NAME = new FqName("kotlin.Result");
        KOTLIN_REFLECT_FQ_NAME = new FqName("kotlin.reflect");
        PREFIXES = CollectionsKt__CollectionsKt.listOf(new String[] { "KProperty", "KMutableProperty", "KFunction", "KSuspendFunction" });
        final Name identifier17 = Name.identifier("kotlin");
        Intrinsics.checkNotNullExpressionValue(identifier17, "identifier(...)");
        BUILT_INS_PACKAGE_NAME = identifier17;
        BUILT_INS_PACKAGE_FQ_NAME = FqName.Companion.topLevel(StandardNames.BUILT_INS_PACKAGE_NAME);
        final FqName built_INS_PACKAGE_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier18 = Name.identifier("annotation");
        Intrinsics.checkNotNullExpressionValue(identifier18, "identifier(...)");
        ANNOTATION_PACKAGE_FQ_NAME = built_INS_PACKAGE_FQ_NAME.child(identifier18);
        final FqName built_INS_PACKAGE_FQ_NAME2 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier19 = Name.identifier("collections");
        Intrinsics.checkNotNullExpressionValue(identifier19, "identifier(...)");
        COLLECTIONS_PACKAGE_FQ_NAME = built_INS_PACKAGE_FQ_NAME2.child(identifier19);
        final FqName built_INS_PACKAGE_FQ_NAME3 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier20 = Name.identifier("ranges");
        Intrinsics.checkNotNullExpressionValue(identifier20, "identifier(...)");
        RANGES_PACKAGE_FQ_NAME = built_INS_PACKAGE_FQ_NAME3.child(identifier20);
        final FqName built_INS_PACKAGE_FQ_NAME4 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier21 = Name.identifier("text");
        Intrinsics.checkNotNullExpressionValue(identifier21, "identifier(...)");
        TEXT_PACKAGE_FQ_NAME = built_INS_PACKAGE_FQ_NAME4.child(identifier21);
        final FqName built_INS_PACKAGE_FQ_NAME5 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier22 = Name.identifier("internal");
        Intrinsics.checkNotNullExpressionValue(identifier22, "identifier(...)");
        KOTLIN_INTERNAL_FQ_NAME = built_INS_PACKAGE_FQ_NAME5.child(identifier22);
        NON_EXISTENT_CLASS = new FqName("error.NonExistentClass");
        BUILT_INS_PACKAGE_FQ_NAMES = SetsKt__SetsKt.setOf(new FqName[] { StandardNames.BUILT_INS_PACKAGE_FQ_NAME, StandardNames.COLLECTIONS_PACKAGE_FQ_NAME, StandardNames.RANGES_PACKAGE_FQ_NAME, StandardNames.ANNOTATION_PACKAGE_FQ_NAME, StandardNames.KOTLIN_REFLECT_FQ_NAME, StandardNames.KOTLIN_INTERNAL_FQ_NAME, StandardNames.COROUTINES_PACKAGE_FQ_NAME });
    }
    
    @SourceDebugExtension({ "SMAP\nStandardNames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StandardNames.kt\norg/jetbrains/kotlin/builtins/StandardNames$FqNames\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,307:1\n11493#2,3:308\n11493#2,3:311\n*S KotlinDebug\n*F\n+ 1 StandardNames.kt\norg/jetbrains/kotlin/builtins/StandardNames$FqNames\n*L\n203#1:308,3\n207#1:311,3\n*E\n" })
    public static final class FqNames
    {
        @NotNull
        public static final FqNames INSTANCE;
        @JvmField
        @NotNull
        public static final FqNameUnsafe any;
        @JvmField
        @NotNull
        public static final FqNameUnsafe nothing;
        @JvmField
        @NotNull
        public static final FqNameUnsafe cloneable;
        @JvmField
        @NotNull
        public static final FqName suppress;
        @JvmField
        @NotNull
        public static final FqNameUnsafe unit;
        @JvmField
        @NotNull
        public static final FqNameUnsafe charSequence;
        @JvmField
        @NotNull
        public static final FqNameUnsafe string;
        @JvmField
        @NotNull
        public static final FqNameUnsafe array;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _boolean;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _char;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _byte;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _short;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _int;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _long;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _float;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _double;
        @JvmField
        @NotNull
        public static final FqNameUnsafe number;
        @JvmField
        @NotNull
        public static final FqNameUnsafe _enum;
        @JvmField
        @NotNull
        public static final FqNameUnsafe functionSupertype;
        @JvmField
        @NotNull
        public static final FqName throwable;
        @JvmField
        @NotNull
        public static final FqName comparable;
        @JvmField
        @NotNull
        public static final FqNameUnsafe intRange;
        @JvmField
        @NotNull
        public static final FqNameUnsafe longRange;
        @JvmField
        @NotNull
        public static final FqName deprecated;
        @JvmField
        @NotNull
        public static final FqName deprecatedSinceKotlin;
        @JvmField
        @NotNull
        public static final FqName deprecationLevel;
        @JvmField
        @NotNull
        public static final FqName replaceWith;
        @JvmField
        @NotNull
        public static final FqName extensionFunctionType;
        @JvmField
        @NotNull
        public static final FqName contextFunctionTypeParams;
        @JvmField
        @NotNull
        public static final FqName parameterName;
        @JvmField
        @NotNull
        public static final ClassId parameterNameClassId;
        @JvmField
        @NotNull
        public static final FqName annotation;
        @JvmField
        @NotNull
        public static final FqName target;
        @JvmField
        @NotNull
        public static final ClassId targetClassId;
        @JvmField
        @NotNull
        public static final FqName annotationTarget;
        @JvmField
        @NotNull
        public static final FqName annotationRetention;
        @JvmField
        @NotNull
        public static final FqName retention;
        @JvmField
        @NotNull
        public static final ClassId retentionClassId;
        @JvmField
        @NotNull
        public static final FqName repeatable;
        @JvmField
        @NotNull
        public static final ClassId repeatableClassId;
        @JvmField
        @NotNull
        public static final FqName mustBeDocumented;
        @JvmField
        @NotNull
        public static final FqName unsafeVariance;
        @JvmField
        @NotNull
        public static final FqName publishedApi;
        @JvmField
        @NotNull
        public static final FqName accessibleLateinitPropertyLiteral;
        @JvmField
        @NotNull
        public static final FqName platformDependent;
        @JvmField
        @NotNull
        public static final ClassId platformDependentClassId;
        @JvmField
        @NotNull
        public static final FqName iterator;
        @JvmField
        @NotNull
        public static final FqName iterable;
        @JvmField
        @NotNull
        public static final FqName collection;
        @JvmField
        @NotNull
        public static final FqName list;
        @JvmField
        @NotNull
        public static final FqName listIterator;
        @JvmField
        @NotNull
        public static final FqName set;
        @JvmField
        @NotNull
        public static final FqName map;
        @JvmField
        @NotNull
        public static final FqName mapEntry;
        @JvmField
        @NotNull
        public static final FqName mutableIterator;
        @JvmField
        @NotNull
        public static final FqName mutableIterable;
        @JvmField
        @NotNull
        public static final FqName mutableCollection;
        @JvmField
        @NotNull
        public static final FqName mutableList;
        @JvmField
        @NotNull
        public static final FqName mutableListIterator;
        @JvmField
        @NotNull
        public static final FqName mutableSet;
        @JvmField
        @NotNull
        public static final FqName mutableMap;
        @JvmField
        @NotNull
        public static final FqName mutableMapEntry;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kClass;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kType;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kCallable;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kProperty0;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kProperty1;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kProperty2;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kMutableProperty0;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kMutableProperty1;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kMutableProperty2;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kPropertyFqName;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kMutablePropertyFqName;
        @JvmField
        @NotNull
        public static final ClassId kProperty;
        @JvmField
        @NotNull
        public static final FqNameUnsafe kDeclarationContainer;
        @JvmField
        @NotNull
        public static final FqNameUnsafe findAssociatedObject;
        @JvmField
        @NotNull
        public static final FqName uByteFqName;
        @JvmField
        @NotNull
        public static final FqName uShortFqName;
        @JvmField
        @NotNull
        public static final FqName uIntFqName;
        @JvmField
        @NotNull
        public static final FqName uLongFqName;
        @JvmField
        @NotNull
        public static final ClassId uByte;
        @JvmField
        @NotNull
        public static final ClassId uShort;
        @JvmField
        @NotNull
        public static final ClassId uInt;
        @JvmField
        @NotNull
        public static final ClassId uLong;
        @JvmField
        @NotNull
        public static final FqName uByteArrayFqName;
        @JvmField
        @NotNull
        public static final FqName uShortArrayFqName;
        @JvmField
        @NotNull
        public static final FqName uIntArrayFqName;
        @JvmField
        @NotNull
        public static final FqName uLongArrayFqName;
        @JvmField
        @NotNull
        public static final Set<Name> primitiveTypeShortNames;
        @JvmField
        @NotNull
        public static final Set<Name> primitiveArrayTypeShortNames;
        @JvmField
        @NotNull
        public static final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
        @JvmField
        @NotNull
        public static final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
        
        private FqNames() {
        }
        
        private final FqNameUnsafe fqNameUnsafe(final String simpleName) {
            return this.fqName(simpleName).toUnsafe();
        }
        
        private final FqName fqName(final String simpleName) {
            final FqName built_INS_PACKAGE_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return built_INS_PACKAGE_FQ_NAME.child(identifier);
        }
        
        private final FqName collectionsFqName(final String simpleName) {
            final FqName collections_PACKAGE_FQ_NAME = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return collections_PACKAGE_FQ_NAME.child(identifier);
        }
        
        private final FqNameUnsafe rangesFqName(final String simpleName) {
            final FqName ranges_PACKAGE_FQ_NAME = StandardNames.RANGES_PACKAGE_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return ranges_PACKAGE_FQ_NAME.child(identifier).toUnsafe();
        }
        
        @JvmStatic
        @NotNull
        public static final FqNameUnsafe reflect(@NotNull final String simpleName) {
            Intrinsics.checkNotNullParameter(simpleName, "simpleName");
            final FqName kotlin_REFLECT_FQ_NAME = StandardNames.KOTLIN_REFLECT_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return kotlin_REFLECT_FQ_NAME.child(identifier).toUnsafe();
        }
        
        private final FqName annotationName(final String simpleName) {
            final FqName annotation_PACKAGE_FQ_NAME = StandardNames.ANNOTATION_PACKAGE_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return annotation_PACKAGE_FQ_NAME.child(identifier);
        }
        
        private final FqName internalName(final String simpleName) {
            final FqName kotlin_INTERNAL_FQ_NAME = StandardNames.KOTLIN_INTERNAL_FQ_NAME;
            final Name identifier = Name.identifier(simpleName);
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            return kotlin_INTERNAL_FQ_NAME.child(identifier);
        }
        
        static {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     3: dup            
            //     4: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.<init>:()V
            //     7: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    10: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    13: ldc             "Any"
            //    15: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    18: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.any:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    21: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    24: ldc             "Nothing"
            //    26: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    29: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.nothing:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    32: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    35: ldc             "Cloneable"
            //    37: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    40: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.cloneable:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    43: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    46: ldc             "Suppress"
            //    48: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    51: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.suppress:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //    54: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    57: ldc             "Unit"
            //    59: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    62: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.unit:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    65: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    68: ldc             "CharSequence"
            //    70: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    73: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.charSequence:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    76: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    79: ldc             "String"
            //    81: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    84: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.string:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    87: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //    90: ldc             "Array"
            //    92: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    95: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.array:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //    98: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   101: ldc             "Boolean"
            //   103: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   106: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._boolean:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   109: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   112: ldc             "Char"
            //   114: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   117: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._char:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   120: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   123: ldc             "Byte"
            //   125: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   128: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._byte:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   131: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   134: ldc             "Short"
            //   136: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   139: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._short:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   142: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   145: ldc             "Int"
            //   147: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   150: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._int:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   153: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   156: ldc             "Long"
            //   158: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   161: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._long:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   164: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   167: ldc             "Float"
            //   169: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   172: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._float:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   175: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   178: ldc             "Double"
            //   180: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   183: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._double:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   186: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   189: ldc_w           "Number"
            //   192: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   195: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.number:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   198: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   201: ldc_w           "Enum"
            //   204: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   207: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   210: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   213: ldc_w           "Function"
            //   216: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   219: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.functionSupertype:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   222: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   225: ldc_w           "Throwable"
            //   228: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   231: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.throwable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   234: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   237: ldc_w           "Comparable"
            //   240: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   243: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.comparable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   246: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   249: ldc_w           "IntRange"
            //   252: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.rangesFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   255: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.intRange:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   258: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   261: ldc_w           "LongRange"
            //   264: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.rangesFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   267: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.longRange:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   270: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   273: ldc_w           "Deprecated"
            //   276: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   279: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.deprecated:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   282: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   285: ldc_w           "DeprecatedSinceKotlin"
            //   288: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   291: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.deprecatedSinceKotlin:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   294: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   297: ldc_w           "DeprecationLevel"
            //   300: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   303: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.deprecationLevel:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   306: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   309: ldc_w           "ReplaceWith"
            //   312: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   315: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.replaceWith:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   318: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   321: ldc_w           "ExtensionFunctionType"
            //   324: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   327: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.extensionFunctionType:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   330: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   333: ldc_w           "ContextFunctionTypeParams"
            //   336: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   339: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.contextFunctionTypeParams:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   342: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   345: ldc_w           "ParameterName"
            //   348: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   351: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.parameterName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   354: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   357: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.parameterName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   360: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   363: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.parameterNameClassId:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   366: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   369: ldc_w           "Annotation"
            //   372: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   375: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotation:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   378: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   381: ldc_w           "Target"
            //   384: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   387: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.target:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   390: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   393: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.target:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   396: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   399: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.targetClassId:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   402: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   405: ldc_w           "AnnotationTarget"
            //   408: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   411: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationTarget:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   414: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   417: ldc_w           "AnnotationRetention"
            //   420: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   423: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationRetention:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   426: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   429: ldc_w           "Retention"
            //   432: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   435: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.retention:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   438: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   441: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.retention:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   444: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   447: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.retentionClassId:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   450: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   453: ldc_w           "Repeatable"
            //   456: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   459: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.repeatable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   462: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   465: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.repeatable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   468: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   471: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.repeatableClassId:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   474: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   477: ldc_w           "MustBeDocumented"
            //   480: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotationName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   483: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mustBeDocumented:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   486: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   489: ldc_w           "UnsafeVariance"
            //   492: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   495: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.unsafeVariance:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   498: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   501: ldc_w           "PublishedApi"
            //   504: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   507: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.publishedApi:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   510: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   513: ldc_w           "AccessibleLateinitPropertyLiteral"
            //   516: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.internalName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   519: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.accessibleLateinitPropertyLiteral:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   522: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   525: dup            
            //   526: ldc_w           "kotlin.internal.PlatformDependent"
            //   529: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
            //   532: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.platformDependent:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   535: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   538: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.platformDependent:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   541: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   544: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.platformDependentClassId:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   547: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   550: ldc_w           "Iterator"
            //   553: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   556: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   559: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   562: ldc_w           "Iterable"
            //   565: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   568: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   571: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   574: ldc_w           "Collection"
            //   577: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   580: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   583: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   586: ldc_w           "List"
            //   589: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   592: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.list:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   595: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   598: ldc_w           "ListIterator"
            //   601: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   604: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.listIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   607: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   610: ldc_w           "Set"
            //   613: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   616: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.set:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   619: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   622: ldc_w           "Map"
            //   625: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   628: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   631: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   634: ldc_w           "Entry"
            //   637: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   640: dup            
            //   641: ldc             "identifier(...)"
            //   643: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   646: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   649: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   652: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   655: ldc_w           "MutableIterator"
            //   658: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   661: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   664: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   667: ldc_w           "MutableIterable"
            //   670: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   673: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   676: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   679: ldc_w           "MutableCollection"
            //   682: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   685: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableCollection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   688: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   691: ldc_w           "MutableList"
            //   694: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   697: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableList:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   700: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   703: ldc_w           "MutableListIterator"
            //   706: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   709: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableListIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   712: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   715: ldc_w           "MutableSet"
            //   718: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   721: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableSet:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   724: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   727: ldc_w           "MutableMap"
            //   730: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collectionsFqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   733: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMap:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   736: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMap:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   739: ldc_w           "MutableEntry"
            //   742: invokestatic    kotlin/reflect/jvm/internal/impl/name/Name.identifier:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/Name;
            //   745: dup            
            //   746: ldc             "identifier(...)"
            //   748: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //   751: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.child:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   754: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   757: ldc_w           "KClass"
            //   760: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   763: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kClass:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   766: ldc_w           "KType"
            //   769: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   772: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kType:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   775: ldc_w           "KCallable"
            //   778: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   781: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kCallable:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   784: ldc_w           "KProperty0"
            //   787: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   790: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kProperty0:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   793: ldc_w           "KProperty1"
            //   796: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   799: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kProperty1:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   802: ldc_w           "KProperty2"
            //   805: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   808: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kProperty2:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   811: ldc_w           "KMutableProperty0"
            //   814: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   817: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kMutableProperty0:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   820: ldc_w           "KMutableProperty1"
            //   823: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   826: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kMutableProperty1:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   829: ldc_w           "KMutableProperty2"
            //   832: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   835: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kMutableProperty2:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   838: ldc_w           "KProperty"
            //   841: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   844: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kPropertyFqName:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   847: ldc_w           "KMutableProperty"
            //   850: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   853: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kMutablePropertyFqName:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   856: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   859: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kPropertyFqName:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   862: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   865: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   868: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kProperty:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   871: ldc_w           "KDeclarationContainer"
            //   874: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   877: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.kDeclarationContainer:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   880: ldc_w           "findAssociatedObject"
            //   883: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.reflect:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   886: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.findAssociatedObject:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //   889: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   892: ldc_w           "UByte"
            //   895: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   898: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uByteFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   901: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   904: ldc_w           "UShort"
            //   907: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   910: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uShortFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   913: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   916: ldc_w           "UInt"
            //   919: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   922: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uIntFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   925: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   928: ldc_w           "ULong"
            //   931: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   934: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uLongFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   937: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   940: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uByteFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   943: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   946: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uByte:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   949: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   952: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uShortFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   955: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   958: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uShort:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   961: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   964: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uIntFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   967: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   970: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uInt:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   973: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
            //   976: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uLongFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   979: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   982: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uLong:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
            //   985: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //   988: ldc_w           "UByteArray"
            //   991: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   994: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uByteArrayFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //   997: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //  1000: ldc_w           "UShortArray"
            //  1003: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1006: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uShortArrayFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1009: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //  1012: ldc_w           "UIntArray"
            //  1015: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1018: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uIntArrayFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1021: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //  1024: ldc_w           "ULongArray"
            //  1027: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqName:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1030: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.uLongArrayFqName:Lkotlin/reflect/jvm/internal/impl/name/FqName;
            //  1033: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1036: arraylength    
            //  1037: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.newHashSetWithExpectedSize:(I)Ljava/util/HashSet;
            //  1040: astore_0       
            //  1041: aload_0        
            //  1042: astore_1        /* $this$primitiveTypeShortNames_u24lambda_u241 */
            //  1043: iconst_0       
            //  1044: istore_2        /* $i$a$-apply-StandardNames$FqNames$primitiveTypeShortNames$1 */
            //  1045: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1048: astore_3        /* $this$mapTo$iv */
            //  1049: iconst_0       
            //  1050: istore          $i$f$mapTo
            //  1052: iconst_0       
            //  1053: istore          5
            //  1055: aload_3         /* $this$mapTo$iv */
            //  1056: arraylength    
            //  1057: istore          6
            //  1059: iload           5
            //  1061: iload           6
            //  1063: if_icmpge       1105
            //  1066: aload_3         /* $this$mapTo$iv */
            //  1067: iload           5
            //  1069: aaload         
            //  1070: astore          item$iv
            //  1072: aload_1         /* $this$primitiveTypeShortNames_u24lambda_u241 */
            //  1073: checkcast       Ljava/util/Collection;
            //  1076: aload           item$iv
            //  1078: astore          8
            //  1080: astore          9
            //  1082: iconst_0       
            //  1083: istore          $i$a$-mapTo-StandardNames$FqNames$primitiveTypeShortNames$1$1
            //  1085: aload           it
            //  1087: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.getTypeName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //  1090: aload           9
            //  1092: swap           
            //  1093: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //  1098: pop            
            //  1099: iinc            5, 1
            //  1102: goto            1059
            //  1105: aload_1         /* $this$primitiveTypeShortNames_u24lambda_u241 */
            //  1106: checkcast       Ljava/util/Collection;
            //  1109: pop            
            //  1110: nop            
            //  1111: aload_0        
            //  1112: checkcast       Ljava/util/Set;
            //  1115: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.primitiveTypeShortNames:Ljava/util/Set;
            //  1118: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1121: arraylength    
            //  1122: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.newHashSetWithExpectedSize:(I)Ljava/util/HashSet;
            //  1125: astore_0       
            //  1126: aload_0        
            //  1127: astore_1        /* $this$primitiveArrayTypeShortNames_u24lambda_u243 */
            //  1128: iconst_0       
            //  1129: istore_2        /* $i$a$-apply-StandardNames$FqNames$primitiveArrayTypeShortNames$1 */
            //  1130: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1133: astore_3        /* $this$mapTo$iv */
            //  1134: iconst_0       
            //  1135: istore          $i$f$mapTo
            //  1137: iconst_0       
            //  1138: istore          5
            //  1140: aload_3         /* $this$mapTo$iv */
            //  1141: arraylength    
            //  1142: istore          6
            //  1144: iload           5
            //  1146: iload           6
            //  1148: if_icmpge       1190
            //  1151: aload_3         /* $this$mapTo$iv */
            //  1152: iload           5
            //  1154: aaload         
            //  1155: astore          item$iv
            //  1157: aload_1         /* $this$primitiveArrayTypeShortNames_u24lambda_u243 */
            //  1158: checkcast       Ljava/util/Collection;
            //  1161: aload           item$iv
            //  1163: astore          8
            //  1165: astore          9
            //  1167: iconst_0       
            //  1168: istore          $i$a$-mapTo-StandardNames$FqNames$primitiveArrayTypeShortNames$1$1
            //  1170: aload           it
            //  1172: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.getArrayTypeName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //  1175: aload           9
            //  1177: swap           
            //  1178: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //  1183: pop            
            //  1184: iinc            5, 1
            //  1187: goto            1144
            //  1190: aload_1         /* $this$primitiveArrayTypeShortNames_u24lambda_u243 */
            //  1191: checkcast       Ljava/util/Collection;
            //  1194: pop            
            //  1195: nop            
            //  1196: aload_0        
            //  1197: checkcast       Ljava/util/Set;
            //  1200: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.primitiveArrayTypeShortNames:Ljava/util/Set;
            //  1203: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1206: arraylength    
            //  1207: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.newHashMapWithExpectedSize:(I)Ljava/util/HashMap;
            //  1210: astore_0       
            //  1211: aload_0        
            //  1212: astore_1        /* $this$fqNameToPrimitiveType_u24lambda_u244 */
            //  1213: iconst_0       
            //  1214: istore_2        /* $i$a$-apply-StandardNames$FqNames$fqNameToPrimitiveType$1 */
            //  1215: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1218: astore_3       
            //  1219: iconst_0       
            //  1220: istore          4
            //  1222: aload_3        
            //  1223: arraylength    
            //  1224: istore          5
            //  1226: iload           4
            //  1228: iload           5
            //  1230: if_icmpge       1283
            //  1233: aload_3        
            //  1234: iload           4
            //  1236: aaload         
            //  1237: astore          primitiveType
            //  1239: aload_1         /* $this$fqNameToPrimitiveType_u24lambda_u244 */
            //  1240: checkcast       Ljava/util/Map;
            //  1243: astore          7
            //  1245: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //  1248: aload           primitiveType
            //  1250: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.getTypeName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //  1253: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //  1256: dup            
            //  1257: ldc_w           "asString(...)"
            //  1260: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //  1263: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //  1266: aload           7
            //  1268: swap           
            //  1269: aload           primitiveType
            //  1271: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //  1276: pop            
            //  1277: iinc            4, 1
            //  1280: goto            1226
            //  1283: nop            
            //  1284: aload_0        
            //  1285: checkcast       Ljava/util/Map;
            //  1288: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameToPrimitiveType:Ljava/util/Map;
            //  1291: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1294: arraylength    
            //  1295: invokestatic    kotlin/reflect/jvm/internal/impl/utils/CollectionsKt.newHashMapWithExpectedSize:(I)Ljava/util/HashMap;
            //  1298: astore_0       
            //  1299: aload_0        
            //  1300: astore_1        /* $this$arrayClassFqNameToPrimitiveType_u24lambda_u245 */
            //  1301: iconst_0       
            //  1302: istore_2        /* $i$a$-apply-StandardNames$FqNames$arrayClassFqNameToPrimitiveType$1 */
            //  1303: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
            //  1306: astore_3       
            //  1307: iconst_0       
            //  1308: istore          4
            //  1310: aload_3        
            //  1311: arraylength    
            //  1312: istore          5
            //  1314: iload           4
            //  1316: iload           5
            //  1318: if_icmpge       1371
            //  1321: aload_3        
            //  1322: iload           4
            //  1324: aaload         
            //  1325: astore          primitiveType
            //  1327: aload_1         /* $this$arrayClassFqNameToPrimitiveType_u24lambda_u245 */
            //  1328: checkcast       Ljava/util/Map;
            //  1331: astore          7
            //  1333: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames;
            //  1336: aload           primitiveType
            //  1338: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType.getArrayTypeName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
            //  1341: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
            //  1344: dup            
            //  1345: ldc_w           "asString(...)"
            //  1348: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
            //  1351: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.fqNameUnsafe:(Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
            //  1354: aload           7
            //  1356: swap           
            //  1357: aload           primitiveType
            //  1359: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
            //  1364: pop            
            //  1365: iinc            4, 1
            //  1368: goto            1314
            //  1371: nop            
            //  1372: aload_0        
            //  1373: checkcast       Ljava/util/Map;
            //  1376: putstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.arrayClassFqNameToPrimitiveType:Ljava/util/Map;
            //  1379: return         
            //    StackMapTable: 00 08 FF 04 23 00 07 07 02 31 07 02 31 00 07 02 33 00 01 01 00 00 FF 00 2D 00 02 07 02 31 07 02 31 00 00 FF 00 26 00 07 07 02 31 07 02 31 00 07 02 33 00 01 01 00 00 FF 00 2D 00 02 07 02 31 07 02 31 00 00 FF 00 23 00 06 07 02 4C 07 02 4C 00 07 02 33 01 01 00 00 FF 00 38 00 01 07 02 4C 00 00 FF 00 1E 00 06 07 02 4C 07 02 4C 00 07 02 33 01 01 00 00 FF 00 38 00 01 07 02 4C 00 00
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
    }
}
