// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJavaToKotlinClassMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,218:1\n49#1,2:220\n49#1,2:222\n49#1,2:224\n49#1,2:226\n49#1,2:228\n49#1,2:230\n49#1,2:232\n49#1,2:234\n1#2:219\n*S KotlinDebug\n*F\n+ 1 JavaToKotlinClassMap.kt\norg/jetbrains/kotlin/builtins/jvm/JavaToKotlinClassMap\n*L\n54#1:220,2\n55#1:222,2\n56#1:224,2\n57#1:226,2\n58#1:228,2\n59#1:230,2\n60#1:232,2\n61#1:234,2\n*E\n" })
public final class JavaToKotlinClassMap
{
    @NotNull
    public static final JavaToKotlinClassMap INSTANCE;
    @NotNull
    private static final String NUMBERED_FUNCTION_PREFIX;
    @NotNull
    private static final String NUMBERED_K_FUNCTION_PREFIX;
    @NotNull
    private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
    @NotNull
    private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
    @NotNull
    private static final ClassId FUNCTION_N_CLASS_ID;
    @NotNull
    private static final FqName FUNCTION_N_FQ_NAME;
    @NotNull
    private static final ClassId K_FUNCTION_CLASS_ID;
    @NotNull
    private static final ClassId K_CLASS_CLASS_ID;
    @NotNull
    private static final ClassId CLASS_CLASS_ID;
    @NotNull
    private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin;
    @NotNull
    private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava;
    @NotNull
    private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly;
    @NotNull
    private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable;
    @NotNull
    private static final HashMap<ClassId, ClassId> mutableToReadOnlyClassId;
    @NotNull
    private static final HashMap<ClassId, ClassId> readOnlyToMutableClassId;
    @NotNull
    private static final List<PlatformMutabilityMapping> mutabilityMappings;
    
    private JavaToKotlinClassMap() {
    }
    
    @NotNull
    public final FqName getFUNCTION_N_FQ_NAME() {
        return JavaToKotlinClassMap.FUNCTION_N_FQ_NAME;
    }
    
    @NotNull
    public final List<PlatformMutabilityMapping> getMutabilityMappings() {
        return JavaToKotlinClassMap.mutabilityMappings;
    }
    
    @Nullable
    public final ClassId mapJavaToKotlin(@NotNull final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return JavaToKotlinClassMap.javaToKotlin.get(fqName.toUnsafe());
    }
    
    @Nullable
    public final ClassId mapKotlinToJava(@NotNull final FqNameUnsafe kotlinFqName) {
        Intrinsics.checkNotNullParameter(kotlinFqName, "xyz.jpenilla.announcerplus.lib.kotlinFqName");
        return this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : JavaToKotlinClassMap.kotlinToJava.get(kotlinFqName))));
    }
    
    private final boolean isKotlinFunctionWithBigArity(final FqNameUnsafe kotlinFqName, final String prefix) {
        final String string = kotlinFqName.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String fqNameAsString = string;
        if (!StringsKt__StringsJVMKt.startsWith$default(fqNameAsString, prefix, false, 2, null)) {
            return false;
        }
        final String substring = fqNameAsString.substring(prefix.length());
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        final String arityString = substring;
        if (!StringsKt__StringsKt.startsWith$default(arityString, '0', false, 2, null)) {
            final Integer arity = StringsKt__StringNumberConversionsKt.toIntOrNull(arityString);
            return arity != null && arity >= 23;
        }
        return false;
    }
    
    private final void addMapping(final PlatformMutabilityMapping platformMutabilityMapping) {
        final ClassId javaClassId = platformMutabilityMapping.component1();
        final ClassId readOnlyClassId = platformMutabilityMapping.component2();
        final ClassId mutableClassId = platformMutabilityMapping.component3();
        this.add(javaClassId, readOnlyClassId);
        this.addKotlinToJava(mutableClassId.asSingleFqName(), javaClassId);
        JavaToKotlinClassMap.mutableToReadOnlyClassId.put(mutableClassId, readOnlyClassId);
        JavaToKotlinClassMap.readOnlyToMutableClassId.put(readOnlyClassId, mutableClassId);
        final FqName readOnlyFqName = readOnlyClassId.asSingleFqName();
        final FqName mutableFqName = mutableClassId.asSingleFqName();
        JavaToKotlinClassMap.mutableToReadOnly.put(mutableClassId.asSingleFqName().toUnsafe(), readOnlyFqName);
        JavaToKotlinClassMap.readOnlyToMutable.put(readOnlyFqName.toUnsafe(), mutableFqName);
    }
    
    private final void add(final ClassId javaClassId, final ClassId kotlinClassId) {
        this.addJavaToKotlin(javaClassId, kotlinClassId);
        this.addKotlinToJava(kotlinClassId.asSingleFqName(), javaClassId);
    }
    
    private final void addTopLevel(final Class<?> javaClass, final FqNameUnsafe kotlinFqName) {
        final FqName safe = kotlinFqName.toSafe();
        Intrinsics.checkNotNullExpressionValue(safe, "toSafe(...)");
        this.addTopLevel(javaClass, safe);
    }
    
    private final void addTopLevel(final Class<?> javaClass, final FqName kotlinFqName) {
        this.add(this.classId(javaClass), ClassId.Companion.topLevel(kotlinFqName));
    }
    
    private final void addJavaToKotlin(final ClassId javaClassId, final ClassId kotlinClassId) {
        JavaToKotlinClassMap.javaToKotlin.put(javaClassId.asSingleFqName().toUnsafe(), kotlinClassId);
    }
    
    private final void addKotlinToJava(final FqName kotlinFqNameUnsafe, final ClassId javaClassId) {
        JavaToKotlinClassMap.kotlinToJava.put(kotlinFqNameUnsafe.toUnsafe(), javaClassId);
    }
    
    @Nullable
    public final FqName mutableToReadOnly(@Nullable final FqNameUnsafe fqNameUnsafe) {
        return JavaToKotlinClassMap.mutableToReadOnly.get(fqNameUnsafe);
    }
    
    @Nullable
    public final FqName readOnlyToMutable(@Nullable final FqNameUnsafe fqNameUnsafe) {
        return JavaToKotlinClassMap.readOnlyToMutable.get(fqNameUnsafe);
    }
    
    public final boolean isMutable(@Nullable final FqNameUnsafe fqNameUnsafe) {
        return JavaToKotlinClassMap.mutableToReadOnly.containsKey(fqNameUnsafe);
    }
    
    public final boolean isReadOnly(@Nullable final FqNameUnsafe fqNameUnsafe) {
        return JavaToKotlinClassMap.readOnlyToMutable.containsKey(fqNameUnsafe);
    }
    
    private final ClassId classId(final Class<?> clazz) {
        final boolean b = !clazz.isPrimitive() && !clazz.isArray();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Invalid class: " + clazz));
        }
        final Class outer = clazz.getDeclaringClass();
        ClassId classId;
        if (outer == null) {
            classId = ClassId.Companion.topLevel(new FqName(clazz.getCanonicalName()));
        }
        else {
            final ClassId classId2 = this.classId(outer);
            final Name identifier = Name.identifier(clazz.getSimpleName());
            Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
            classId = classId2.createNestedClassId(identifier);
        }
        return classId;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.<init>:()V
        //     7: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //    10: new             Ljava/lang/StringBuilder;
        //    13: dup            
        //    14: invokespecial   java/lang/StringBuilder.<init>:()V
        //    17: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
        //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    26: bipush          46
        //    28: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    31: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.getClassNamePrefix:()Ljava/lang/String;
        //    37: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    40: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    43: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX:Ljava/lang/String;
        //    46: new             Ljava/lang/StringBuilder;
        //    49: dup            
        //    50: invokespecial   java/lang/StringBuilder.<init>:()V
        //    53: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
        //    56: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    62: bipush          46
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
        //    70: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.getClassNamePrefix:()Ljava/lang/String;
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    79: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //    82: new             Ljava/lang/StringBuilder;
        //    85: dup            
        //    86: invokespecial   java/lang/StringBuilder.<init>:()V
        //    89: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
        //    92: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    98: bipush          46
        //   100: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   103: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
        //   106: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //   109: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   112: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   115: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   118: new             Ljava/lang/StringBuilder;
        //   121: dup            
        //   122: invokespecial   java/lang/StringBuilder.<init>:()V
        //   125: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //   128: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   134: bipush          46
        //   136: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   139: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //   142: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //   145: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   148: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   151: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   154: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   157: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   160: dup            
        //   161: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.FunctionN"
        //   164: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   167: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   170: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   173: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   176: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   179: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_FQ_NAME:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   182: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   185: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getKFunction:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   188: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   191: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   194: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getKClass:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   197: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_CLASS_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   200: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   203: ldc_w           Ljava/lang/Class;.class
        //   206: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   209: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.CLASS_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   212: new             Ljava/util/HashMap;
        //   215: dup            
        //   216: invokespecial   java/util/HashMap.<init>:()V
        //   219: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.javaToKotlin:Ljava/util/HashMap;
        //   222: new             Ljava/util/HashMap;
        //   225: dup            
        //   226: invokespecial   java/util/HashMap.<init>:()V
        //   229: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.kotlinToJava:Ljava/util/HashMap;
        //   232: new             Ljava/util/HashMap;
        //   235: dup            
        //   236: invokespecial   java/util/HashMap.<init>:()V
        //   239: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnly:Ljava/util/HashMap;
        //   242: new             Ljava/util/HashMap;
        //   245: dup            
        //   246: invokespecial   java/util/HashMap.<init>:()V
        //   249: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutable:Ljava/util/HashMap;
        //   252: new             Ljava/util/HashMap;
        //   255: dup            
        //   256: invokespecial   java/util/HashMap.<init>:()V
        //   259: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnlyClassId:Ljava/util/HashMap;
        //   262: new             Ljava/util/HashMap;
        //   265: dup            
        //   266: invokespecial   java/util/HashMap.<init>:()V
        //   269: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutableClassId:Ljava/util/HashMap;
        //   272: bipush          8
        //   274: anewarray       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   277: astore_0       
        //   278: aload_0        
        //   279: iconst_0       
        //   280: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   283: astore_1       
        //   284: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   287: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   290: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   293: astore_2       
        //   294: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   297: astore_3        /* kotlinMutable$iv */
        //   298: iconst_0       
        //   299: istore          $i$f$mutabilityMapping
        //   301: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   304: dup            
        //   305: aload_2         /* kotlinReadOnly$iv */
        //   306: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   309: aload_3         /* kotlinMutable$iv */
        //   310: aload_2         /* kotlinReadOnly$iv */
        //   311: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   314: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   317: iconst_0       
        //   318: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   321: astore          mutableClassId$iv
        //   323: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   326: dup            
        //   327: aload_1         /* this_$iv */
        //   328: ldc_w           Ljava/lang/Iterable;.class
        //   331: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   334: aload_2         /* kotlinReadOnly$iv */
        //   335: aload           mutableClassId$iv
        //   337: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   340: aastore        
        //   341: aload_0        
        //   342: iconst_1       
        //   343: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   346: astore_1       
        //   347: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   350: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   353: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   356: astore_2       
        //   357: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   360: astore_3        /* kotlinMutable$iv */
        //   361: iconst_0       
        //   362: istore          $i$f$mutabilityMapping
        //   364: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   367: dup            
        //   368: aload_2         /* kotlinReadOnly$iv */
        //   369: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   372: aload_3         /* kotlinMutable$iv */
        //   373: aload_2         /* kotlinReadOnly$iv */
        //   374: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   377: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   380: iconst_0       
        //   381: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   384: astore          mutableClassId$iv
        //   386: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   389: dup            
        //   390: aload_1         /* this_$iv */
        //   391: ldc_w           Ljava/util/Iterator;.class
        //   394: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   397: aload_2         /* kotlinReadOnly$iv */
        //   398: aload           mutableClassId$iv
        //   400: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   403: aastore        
        //   404: aload_0        
        //   405: iconst_2       
        //   406: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   409: astore_1       
        //   410: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   413: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collection:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   416: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   419: astore_2       
        //   420: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableCollection:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   423: astore_3        /* kotlinMutable$iv */
        //   424: iconst_0       
        //   425: istore          $i$f$mutabilityMapping
        //   427: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   430: dup            
        //   431: aload_2         /* kotlinReadOnly$iv */
        //   432: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   435: aload_3         /* kotlinMutable$iv */
        //   436: aload_2         /* kotlinReadOnly$iv */
        //   437: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   440: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   443: iconst_0       
        //   444: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   447: astore          mutableClassId$iv
        //   449: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   452: dup            
        //   453: aload_1         /* this_$iv */
        //   454: ldc_w           Ljava/util/Collection;.class
        //   457: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   460: aload_2         /* kotlinReadOnly$iv */
        //   461: aload           mutableClassId$iv
        //   463: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   466: aastore        
        //   467: aload_0        
        //   468: iconst_3       
        //   469: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   472: astore_1       
        //   473: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   476: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.list:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   479: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   482: astore_2       
        //   483: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableList:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   486: astore_3        /* kotlinMutable$iv */
        //   487: iconst_0       
        //   488: istore          $i$f$mutabilityMapping
        //   490: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   493: dup            
        //   494: aload_2         /* kotlinReadOnly$iv */
        //   495: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   498: aload_3         /* kotlinMutable$iv */
        //   499: aload_2         /* kotlinReadOnly$iv */
        //   500: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   503: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   506: iconst_0       
        //   507: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   510: astore          mutableClassId$iv
        //   512: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   515: dup            
        //   516: aload_1         /* this_$iv */
        //   517: ldc_w           Ljava/util/List;.class
        //   520: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   523: aload_2         /* kotlinReadOnly$iv */
        //   524: aload           mutableClassId$iv
        //   526: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   529: aastore        
        //   530: aload_0        
        //   531: iconst_4       
        //   532: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   535: astore_1       
        //   536: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   539: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.set:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   542: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   545: astore_2       
        //   546: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableSet:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   549: astore_3        /* kotlinMutable$iv */
        //   550: iconst_0       
        //   551: istore          $i$f$mutabilityMapping
        //   553: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   556: dup            
        //   557: aload_2         /* kotlinReadOnly$iv */
        //   558: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   561: aload_3         /* kotlinMutable$iv */
        //   562: aload_2         /* kotlinReadOnly$iv */
        //   563: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   566: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   569: iconst_0       
        //   570: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   573: astore          mutableClassId$iv
        //   575: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   578: dup            
        //   579: aload_1         /* this_$iv */
        //   580: ldc_w           Ljava/util/Set;.class
        //   583: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   586: aload_2         /* kotlinReadOnly$iv */
        //   587: aload           mutableClassId$iv
        //   589: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   592: aastore        
        //   593: aload_0        
        //   594: iconst_5       
        //   595: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   598: astore_1       
        //   599: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   602: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.listIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   605: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   608: astore_2       
        //   609: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableListIterator:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   612: astore_3        /* kotlinMutable$iv */
        //   613: iconst_0       
        //   614: istore          $i$f$mutabilityMapping
        //   616: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   619: dup            
        //   620: aload_2         /* kotlinReadOnly$iv */
        //   621: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   624: aload_3         /* kotlinMutable$iv */
        //   625: aload_2         /* kotlinReadOnly$iv */
        //   626: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   629: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   632: iconst_0       
        //   633: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   636: astore          mutableClassId$iv
        //   638: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   641: dup            
        //   642: aload_1         /* this_$iv */
        //   643: ldc_w           Ljava/util/ListIterator;.class
        //   646: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   649: aload_2         /* kotlinReadOnly$iv */
        //   650: aload           mutableClassId$iv
        //   652: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   655: aastore        
        //   656: aload_0        
        //   657: bipush          6
        //   659: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   662: astore_1       
        //   663: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   666: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   669: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   672: astore_2       
        //   673: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMap:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   676: astore_3        /* kotlinMutable$iv */
        //   677: iconst_0       
        //   678: istore          $i$f$mutabilityMapping
        //   680: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   683: dup            
        //   684: aload_2         /* kotlinReadOnly$iv */
        //   685: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   688: aload_3         /* kotlinMutable$iv */
        //   689: aload_2         /* kotlinReadOnly$iv */
        //   690: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   693: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   696: iconst_0       
        //   697: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   700: astore          mutableClassId$iv
        //   702: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   705: dup            
        //   706: aload_1         /* this_$iv */
        //   707: ldc             Ljava/util/Map;.class
        //   709: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   712: aload_2         /* kotlinReadOnly$iv */
        //   713: aload           mutableClassId$iv
        //   715: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   718: aastore        
        //   719: aload_0        
        //   720: bipush          7
        //   722: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   725: astore_1       
        //   726: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   729: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   732: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   735: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mapEntry:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   738: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   741: dup            
        //   742: ldc_w           "shortName(...)"
        //   745: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   748: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   751: astore_2       
        //   752: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMapEntry:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   755: astore_3       
        //   756: nop            
        //   757: iconst_0       
        //   758: istore          $i$f$mutabilityMapping
        //   760: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   763: dup            
        //   764: aload_2         /* kotlinReadOnly$iv */
        //   765: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   768: aload_3         /* kotlinMutable$iv */
        //   769: aload_2         /* kotlinReadOnly$iv */
        //   770: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   773: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   776: iconst_0       
        //   777: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   780: astore          mutableClassId$iv
        //   782: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   785: dup            
        //   786: aload_1         /* this_$iv */
        //   787: ldc             Ljava/util/Map$Entry;.class
        //   789: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   792: aload_2         /* kotlinReadOnly$iv */
        //   793: aload           mutableClassId$iv
        //   795: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   798: aastore        
        //   799: aload_0        
        //   800: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   803: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //   806: nop            
        //   807: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   810: ldc             Ljava/lang/Object;.class
        //   812: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.any:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   815: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   818: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   821: ldc             Ljava/lang/String;.class
        //   823: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.string:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   826: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   829: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   832: ldc             Ljava/lang/CharSequence;.class
        //   834: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.charSequence:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   837: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   840: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   843: ldc_w           Ljava/lang/Throwable;.class
        //   846: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.throwable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   849: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   852: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   855: ldc_w           Ljava/lang/Cloneable;.class
        //   858: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.cloneable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   861: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   864: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   867: ldc_w           Ljava/lang/Number;.class
        //   870: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.number:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   873: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   876: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   879: ldc_w           Ljava/lang/Comparable;.class
        //   882: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.comparable:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   885: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   888: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   891: ldc_w           Ljava/lang/Enum;.class
        //   894: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   897: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   900: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   903: ldc_w           Ljava/lang/annotation/Annotation;.class
        //   906: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotation:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   909: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   912: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   915: pop            
        //   916: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //   919: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   924: astore_0       
        //   925: aload_0        
        //   926: invokeinterface java/util/Iterator.hasNext:()Z
        //   931: ifeq            954
        //   934: aload_0        
        //   935: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   940: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   943: astore_1        /* platformCollection */
        //   944: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   947: aload_1         /* platformCollection */
        //   948: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addMapping:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;)V
        //   951: goto            925
        //   954: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.values:()[Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   957: astore_0       
        //   958: iconst_0       
        //   959: istore_1       
        //   960: aload_0        
        //   961: arraylength    
        //   962: istore_2       
        //   963: iload_1        
        //   964: iload_2        
        //   965: if_icmpge       1021
        //   968: aload_0        
        //   969: iload_1        
        //   970: aaload         
        //   971: astore_3        /* jvmType */
        //   972: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   975: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   978: aload_3         /* jvmType */
        //   979: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //   982: dup            
        //   983: ldc_w           "getWrapperFqName(...)"
        //   986: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   989: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   992: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   995: aload_3         /* jvmType */
        //   996: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getPrimitiveType:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //   999: dup            
        //  1000: ldc_w           "getPrimitiveType(...)"
        //  1003: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1006: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.getPrimitiveFqName:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1009: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1012: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1015: iinc            1, 1
        //  1018: goto            963
        //  1021: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping;
        //  1024: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.allClassesWithIntrinsicCompanions:()Ljava/util/Set;
        //  1027: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //  1032: astore_0       
        //  1033: aload_0        
        //  1034: invokeinterface java/util/Iterator.hasNext:()Z
        //  1039: ifeq            1113
        //  1042: aload_0        
        //  1043: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1048: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1051: astore_1        /* classId */
        //  1052: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1055: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //  1058: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1061: dup            
        //  1062: new             Ljava/lang/StringBuilder;
        //  1065: dup            
        //  1066: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1069: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal."
        //  1072: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1075: aload_1         /* classId */
        //  1076: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1079: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //  1082: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1085: ldc_w           "CompanionObject"
        //  1088: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1091: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1094: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1097: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1100: aload_1         /* classId */
        //  1101: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //  1104: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1107: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1110: goto            1033
        //  1113: iconst_0       
        //  1114: istore_0        /* i */
        //  1115: iload_0         /* i */
        //  1116: bipush          23
        //  1118: if_icmpge       1206
        //  1121: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1124: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //  1127: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1130: dup            
        //  1131: new             Ljava/lang/StringBuilder;
        //  1134: dup            
        //  1135: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1138: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function"
        //  1141: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1144: iload_0         /* i */
        //  1145: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1148: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1151: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1154: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1157: iload_0         /* i */
        //  1158: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames.getFunctionClassId:(I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1161: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1164: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1167: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1170: dup            
        //  1171: new             Ljava/lang/StringBuilder;
        //  1174: dup            
        //  1175: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1178: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //  1181: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1184: iload_0         /* i */
        //  1185: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1188: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1191: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1194: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1197: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1200: iinc            i, 1
        //  1203: goto            1115
        //  1206: iconst_0       
        //  1207: istore_0        /* i */
        //  1208: iload_0         /* i */
        //  1209: bipush          22
        //  1211: if_icmpge       1288
        //  1214: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //  1217: astore_1        /* kSuspendFunction */
        //  1218: new             Ljava/lang/StringBuilder;
        //  1221: dup            
        //  1222: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1225: aload_1         /* kSuspendFunction */
        //  1226: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getPackageFqName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1229: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1232: bipush          46
        //  1234: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  1237: aload_1         /* kSuspendFunction */
        //  1238: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //  1241: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1244: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1247: astore_2        /* kSuspendFun */
        //  1248: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1251: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1254: dup            
        //  1255: new             Ljava/lang/StringBuilder;
        //  1258: dup            
        //  1259: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1262: aload_2         /* kSuspendFun */
        //  1263: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1266: iload_0         /* i */
        //  1267: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1270: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1273: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1276: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1279: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1282: iinc            i, 1
        //  1285: goto            1208
        //  1288: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1291: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.nothing:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1294: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;
        //  1297: dup            
        //  1298: ldc             "toSafe(...)"
        //  1300: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //  1303: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1306: ldc_w           Ljava/lang/Void;.class
        //  1309: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1312: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/FqName;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1315: return         
        //    StackMapTable: 00 0A FC 03 9D 07 01 93 FA 00 1C FE 00 08 07 02 08 01 01 F8 00 39 FC 00 0B 07 01 93 FA 00 4F FC 00 01 01 FA 00 5A FC 00 01 01 FA 00 4F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public static final class PlatformMutabilityMapping
    {
        @NotNull
        private final ClassId javaClass;
        @NotNull
        private final ClassId kotlinReadOnly;
        @NotNull
        private final ClassId kotlinMutable;
        
        public PlatformMutabilityMapping(@NotNull final ClassId javaClass, @NotNull final ClassId kotlinReadOnly, @NotNull final ClassId kotlinMutable) {
            Intrinsics.checkNotNullParameter(javaClass, "javaClass");
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "xyz.jpenilla.announcerplus.lib.kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "xyz.jpenilla.announcerplus.lib.kotlinMutable");
            this.javaClass = javaClass;
            this.kotlinReadOnly = kotlinReadOnly;
            this.kotlinMutable = kotlinMutable;
        }
        
        @NotNull
        public final ClassId getJavaClass() {
            return this.javaClass;
        }
        
        @NotNull
        public final ClassId component1() {
            return this.javaClass;
        }
        
        @NotNull
        public final ClassId component2() {
            return this.kotlinReadOnly;
        }
        
        @NotNull
        public final ClassId component3() {
            return this.kotlinMutable;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.javaClass + ", kotlinReadOnly=" + this.kotlinReadOnly + ", kotlinMutable=" + this.kotlinMutable + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.javaClass.hashCode();
            result = result * 31 + this.kotlinReadOnly.hashCode();
            result = result * 31 + this.kotlinMutable.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlatformMutabilityMapping)) {
                return false;
            }
            final PlatformMutabilityMapping platformMutabilityMapping = (PlatformMutabilityMapping)other;
            return Intrinsics.areEqual(this.javaClass, platformMutabilityMapping.javaClass) && Intrinsics.areEqual(this.kotlinReadOnly, platformMutabilityMapping.kotlinReadOnly) && Intrinsics.areEqual(this.kotlinMutable, platformMutabilityMapping.kotlinMutable);
        }
    }
}
