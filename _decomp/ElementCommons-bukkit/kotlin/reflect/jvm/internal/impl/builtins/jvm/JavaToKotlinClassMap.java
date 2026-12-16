// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin._Assertions;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;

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
        Intrinsics.checkNotNullParameter(kotlinFqName, "kotlinFqName");
        return this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.FUNCTION_N_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : (this.isKotlinFunctionWithBigArity(kotlinFqName, JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX) ? JavaToKotlinClassMap.K_FUNCTION_CLASS_ID : JavaToKotlinClassMap.kotlinToJava.get(kotlinFqName))));
    }
    
    private final boolean isKotlinFunctionWithBigArity(final FqNameUnsafe kotlinFqName, final String prefix) {
        final String fqNameAsString = kotlinFqName.asString();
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
        this.addTopLevel(javaClass, kotlinFqName.toSafe());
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
            final ClassId.Companion companion = ClassId.Companion;
            final String canonicalName = clazz.getCanonicalName();
            Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
            classId = companion.topLevel(new FqName(canonicalName));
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
        //     4: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.<init>:()V
        //     7: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //    10: new             Ljava/lang/StringBuilder;
        //    13: dup            
        //    14: invokespecial   java/lang/StringBuilder.<init>:()V
        //    17: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
        //    20: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    23: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    26: bipush          46
        //    28: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    31: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function;
        //    34: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$Function.getClassNamePrefix:()Ljava/lang/String;
        //    37: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    40: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    43: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_FUNCTION_PREFIX:Ljava/lang/String;
        //    46: new             Ljava/lang/StringBuilder;
        //    49: dup            
        //    50: invokespecial   java/lang/StringBuilder.<init>:()V
        //    53: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
        //    56: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    59: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    62: bipush          46
        //    64: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //    67: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction;
        //    70: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KFunction.getClassNamePrefix:()Ljava/lang/String;
        //    73: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    76: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    79: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //    82: new             Ljava/lang/StringBuilder;
        //    85: dup            
        //    86: invokespecial   java/lang/StringBuilder.<init>:()V
        //    89: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
        //    92: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //    95: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    98: bipush          46
        //   100: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   103: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction;
        //   106: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$SuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //   109: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   112: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   115: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   118: new             Ljava/lang/StringBuilder;
        //   121: dup            
        //   122: invokespecial   java/lang/StringBuilder.<init>:()V
        //   125: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //   128: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   131: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   134: bipush          46
        //   136: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   139: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //   142: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //   145: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   148: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   151: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_SUSPEND_FUNCTION_PREFIX:Ljava/lang/String;
        //   154: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   157: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   160: dup            
        //   161: ldc_w           "kotlin.jvm.functions.FunctionN"
        //   164: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //   167: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   170: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   173: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   176: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.asSingleFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   179: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.FUNCTION_N_FQ_NAME:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   182: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   185: invokevirtual   kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getKFunction:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   188: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   191: getstatic       kotlin/reflect/jvm/internal/impl/name/StandardClassIds.INSTANCE:Lkotlin/reflect/jvm/internal/impl/name/StandardClassIds;
        //   194: invokevirtual   kotlin/reflect/jvm/internal/impl/name/StandardClassIds.getKClass:()Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   197: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_CLASS_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   200: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   203: ldc_w           Ljava/lang/Class;.class
        //   206: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   209: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.CLASS_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   212: new             Ljava/util/HashMap;
        //   215: dup            
        //   216: invokespecial   java/util/HashMap.<init>:()V
        //   219: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.javaToKotlin:Ljava/util/HashMap;
        //   222: new             Ljava/util/HashMap;
        //   225: dup            
        //   226: invokespecial   java/util/HashMap.<init>:()V
        //   229: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.kotlinToJava:Ljava/util/HashMap;
        //   232: new             Ljava/util/HashMap;
        //   235: dup            
        //   236: invokespecial   java/util/HashMap.<init>:()V
        //   239: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnly:Ljava/util/HashMap;
        //   242: new             Ljava/util/HashMap;
        //   245: dup            
        //   246: invokespecial   java/util/HashMap.<init>:()V
        //   249: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutable:Ljava/util/HashMap;
        //   252: new             Ljava/util/HashMap;
        //   255: dup            
        //   256: invokespecial   java/util/HashMap.<init>:()V
        //   259: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutableToReadOnlyClassId:Ljava/util/HashMap;
        //   262: new             Ljava/util/HashMap;
        //   265: dup            
        //   266: invokespecial   java/util/HashMap.<init>:()V
        //   269: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.readOnlyToMutableClassId:Ljava/util/HashMap;
        //   272: bipush          8
        //   274: anewarray       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   277: astore_0       
        //   278: aload_0        
        //   279: iconst_0       
        //   280: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   283: astore_1       
        //   284: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   287: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   290: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   293: astore_2       
        //   294: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   297: astore_3        /* kotlinMutable$iv */
        //   298: iconst_0       
        //   299: istore          $i$f$mutabilityMapping
        //   301: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   304: dup            
        //   305: aload_2         /* kotlinReadOnly$iv */
        //   306: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   309: aload_3         /* kotlinMutable$iv */
        //   310: aload_2         /* kotlinReadOnly$iv */
        //   311: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   314: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   317: iconst_0       
        //   318: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   321: astore          mutableClassId$iv
        //   323: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   326: dup            
        //   327: aload_1         /* this_$iv */
        //   328: ldc_w           Ljava/lang/Iterable;.class
        //   331: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   334: aload_2         /* kotlinReadOnly$iv */
        //   335: aload           mutableClassId$iv
        //   337: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   340: aastore        
        //   341: aload_0        
        //   342: iconst_1       
        //   343: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   346: astore_1       
        //   347: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   350: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.iterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   353: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   356: astore_2       
        //   357: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   360: astore_3        /* kotlinMutable$iv */
        //   361: iconst_0       
        //   362: istore          $i$f$mutabilityMapping
        //   364: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   367: dup            
        //   368: aload_2         /* kotlinReadOnly$iv */
        //   369: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   372: aload_3         /* kotlinMutable$iv */
        //   373: aload_2         /* kotlinReadOnly$iv */
        //   374: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   377: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   380: iconst_0       
        //   381: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   384: astore          mutableClassId$iv
        //   386: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   389: dup            
        //   390: aload_1         /* this_$iv */
        //   391: ldc_w           Ljava/util/Iterator;.class
        //   394: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   397: aload_2         /* kotlinReadOnly$iv */
        //   398: aload           mutableClassId$iv
        //   400: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   403: aastore        
        //   404: aload_0        
        //   405: iconst_2       
        //   406: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   409: astore_1       
        //   410: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   413: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.collection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   416: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   419: astore_2       
        //   420: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableCollection:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   423: astore_3        /* kotlinMutable$iv */
        //   424: iconst_0       
        //   425: istore          $i$f$mutabilityMapping
        //   427: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   430: dup            
        //   431: aload_2         /* kotlinReadOnly$iv */
        //   432: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   435: aload_3         /* kotlinMutable$iv */
        //   436: aload_2         /* kotlinReadOnly$iv */
        //   437: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   440: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   443: iconst_0       
        //   444: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   447: astore          mutableClassId$iv
        //   449: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   452: dup            
        //   453: aload_1         /* this_$iv */
        //   454: ldc_w           Ljava/util/Collection;.class
        //   457: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   460: aload_2         /* kotlinReadOnly$iv */
        //   461: aload           mutableClassId$iv
        //   463: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   466: aastore        
        //   467: aload_0        
        //   468: iconst_3       
        //   469: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   472: astore_1       
        //   473: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   476: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.list:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   479: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   482: astore_2       
        //   483: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableList:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   486: astore_3        /* kotlinMutable$iv */
        //   487: iconst_0       
        //   488: istore          $i$f$mutabilityMapping
        //   490: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   493: dup            
        //   494: aload_2         /* kotlinReadOnly$iv */
        //   495: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   498: aload_3         /* kotlinMutable$iv */
        //   499: aload_2         /* kotlinReadOnly$iv */
        //   500: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   503: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   506: iconst_0       
        //   507: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   510: astore          mutableClassId$iv
        //   512: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   515: dup            
        //   516: aload_1         /* this_$iv */
        //   517: ldc_w           Ljava/util/List;.class
        //   520: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   523: aload_2         /* kotlinReadOnly$iv */
        //   524: aload           mutableClassId$iv
        //   526: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   529: aastore        
        //   530: aload_0        
        //   531: iconst_4       
        //   532: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   535: astore_1       
        //   536: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   539: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.set:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   542: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   545: astore_2       
        //   546: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableSet:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   549: astore_3        /* kotlinMutable$iv */
        //   550: iconst_0       
        //   551: istore          $i$f$mutabilityMapping
        //   553: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   556: dup            
        //   557: aload_2         /* kotlinReadOnly$iv */
        //   558: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   561: aload_3         /* kotlinMutable$iv */
        //   562: aload_2         /* kotlinReadOnly$iv */
        //   563: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   566: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   569: iconst_0       
        //   570: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   573: astore          mutableClassId$iv
        //   575: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   578: dup            
        //   579: aload_1         /* this_$iv */
        //   580: ldc_w           Ljava/util/Set;.class
        //   583: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   586: aload_2         /* kotlinReadOnly$iv */
        //   587: aload           mutableClassId$iv
        //   589: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   592: aastore        
        //   593: aload_0        
        //   594: iconst_5       
        //   595: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   598: astore_1       
        //   599: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   602: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.listIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   605: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   608: astore_2       
        //   609: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableListIterator:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   612: astore_3        /* kotlinMutable$iv */
        //   613: iconst_0       
        //   614: istore          $i$f$mutabilityMapping
        //   616: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   619: dup            
        //   620: aload_2         /* kotlinReadOnly$iv */
        //   621: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   624: aload_3         /* kotlinMutable$iv */
        //   625: aload_2         /* kotlinReadOnly$iv */
        //   626: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   629: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   632: iconst_0       
        //   633: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   636: astore          mutableClassId$iv
        //   638: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   641: dup            
        //   642: aload_1         /* this_$iv */
        //   643: ldc_w           Ljava/util/ListIterator;.class
        //   646: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   649: aload_2         /* kotlinReadOnly$iv */
        //   650: aload           mutableClassId$iv
        //   652: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   655: aastore        
        //   656: aload_0        
        //   657: bipush          6
        //   659: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   662: astore_1       
        //   663: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   666: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   669: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   672: astore_2       
        //   673: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMap:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   676: astore_3        /* kotlinMutable$iv */
        //   677: iconst_0       
        //   678: istore          $i$f$mutabilityMapping
        //   680: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   683: dup            
        //   684: aload_2         /* kotlinReadOnly$iv */
        //   685: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   688: aload_3         /* kotlinMutable$iv */
        //   689: aload_2         /* kotlinReadOnly$iv */
        //   690: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   693: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   696: iconst_0       
        //   697: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   700: astore          mutableClassId$iv
        //   702: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   705: dup            
        //   706: aload_1         /* this_$iv */
        //   707: ldc             Ljava/util/Map;.class
        //   709: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   712: aload_2         /* kotlinReadOnly$iv */
        //   713: aload           mutableClassId$iv
        //   715: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   718: aastore        
        //   719: aload_0        
        //   720: bipush          7
        //   722: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   725: astore_1       
        //   726: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   729: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.map:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   732: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   735: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   738: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqName.shortName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //   741: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   744: astore_2       
        //   745: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.mutableMapEntry:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   748: astore_3       
        //   749: nop            
        //   750: iconst_0       
        //   751: istore          $i$f$mutabilityMapping
        //   753: new             Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   756: dup            
        //   757: aload_2         /* kotlinReadOnly$iv */
        //   758: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   761: aload_3         /* kotlinMutable$iv */
        //   762: aload_2         /* kotlinReadOnly$iv */
        //   763: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   766: invokestatic    kotlin/reflect/jvm/internal/impl/name/FqNamesUtilKt.tail:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   769: iconst_0       
        //   770: invokespecial   kotlin/reflect/jvm/internal/impl/name/ClassId.<init>:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/FqName;Z)V
        //   773: astore          mutableClassId$iv
        //   775: new             Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   778: dup            
        //   779: aload_1         /* this_$iv */
        //   780: ldc             Ljava/util/Map$Entry;.class
        //   782: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   785: aload_2         /* kotlinReadOnly$iv */
        //   786: aload           mutableClassId$iv
        //   788: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping.<init>:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //   791: aastore        
        //   792: aload_0        
        //   793: invokestatic    kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   796: putstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //   799: nop            
        //   800: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   803: ldc             Ljava/lang/Object;.class
        //   805: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.any:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   808: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   811: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   814: ldc             Ljava/lang/String;.class
        //   816: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.string:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   819: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   822: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   825: ldc             Ljava/lang/CharSequence;.class
        //   827: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.charSequence:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   830: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   833: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   836: ldc_w           Ljava/lang/Throwable;.class
        //   839: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.throwable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   842: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   845: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   848: ldc_w           Ljava/lang/Cloneable;.class
        //   851: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.cloneable:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   854: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   857: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   860: ldc_w           Ljava/lang/Number;.class
        //   863: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.number:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   866: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   869: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   872: ldc_w           Ljava/lang/Comparable;.class
        //   875: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.comparable:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   878: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   881: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   884: ldc_w           Ljava/lang/Enum;.class
        //   887: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames._enum:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //   890: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;)V
        //   893: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   896: ldc_w           Ljava/lang/annotation/Annotation;.class
        //   899: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.annotation:Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   902: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addTopLevel:(Ljava/lang/Class;Lkotlin/reflect/jvm/internal/impl/name/FqName;)V
        //   905: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   908: pop            
        //   909: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.mutabilityMappings:Ljava/util/List;
        //   912: invokeinterface java/util/List.iterator:()Ljava/util/Iterator;
        //   917: astore_0       
        //   918: aload_0        
        //   919: invokeinterface java/util/Iterator.hasNext:()Z
        //   924: ifeq            947
        //   927: aload_0        
        //   928: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   933: checkcast       Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;
        //   936: astore_1        /* platformCollection */
        //   937: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   940: aload_1         /* platformCollection */
        //   941: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addMapping:(Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap$PlatformMutabilityMapping;)V
        //   944: goto            918
        //   947: invokestatic    kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.values:()[Lkotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType;
        //   950: astore_0       
        //   951: iconst_0       
        //   952: istore_1       
        //   953: aload_0        
        //   954: arraylength    
        //   955: istore_2       
        //   956: iload_1        
        //   957: iload_2        
        //   958: if_icmpge       1014
        //   961: aload_0        
        //   962: iload_1        
        //   963: aaload         
        //   964: astore_3        /* jvmType */
        //   965: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //   968: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   971: aload_3         /* jvmType */
        //   972: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getWrapperFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //   975: dup            
        //   976: ldc_w           "getWrapperFqName(...)"
        //   979: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   982: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //   985: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //   988: aload_3         /* jvmType */
        //   989: invokevirtual   kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType.getPrimitiveType:()Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;
        //   992: dup            
        //   993: ldc_w           "getPrimitiveType(...)"
        //   996: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   999: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames.getPrimitiveFqName:(Lkotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1002: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1005: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1008: iinc            1, 1
        //  1011: goto            956
        //  1014: getstatic       kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping;
        //  1017: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/CompanionObjectMapping.allClassesWithIntrinsicCompanions:()Ljava/util/Set;
        //  1020: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //  1025: astore_0       
        //  1026: aload_0        
        //  1027: invokeinterface java/util/Iterator.hasNext:()Z
        //  1032: ifeq            1106
        //  1035: aload_0        
        //  1036: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1041: checkcast       Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1044: astore_1        /* classId */
        //  1045: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1048: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //  1051: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1054: dup            
        //  1055: new             Ljava/lang/StringBuilder;
        //  1058: dup            
        //  1059: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1062: ldc_w           "kotlin.jvm.internal."
        //  1065: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1068: aload_1         /* classId */
        //  1069: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.getShortClassName:()Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1072: invokevirtual   kotlin/reflect/jvm/internal/impl/name/Name.asString:()Ljava/lang/String;
        //  1075: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1078: ldc_w           "CompanionObject"
        //  1081: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1084: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1087: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1090: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1093: aload_1         /* classId */
        //  1094: getstatic       kotlin/reflect/jvm/internal/impl/name/SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT:Lkotlin/reflect/jvm/internal/impl/name/Name;
        //  1097: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId.createNestedClassId:(Lkotlin/reflect/jvm/internal/impl/name/Name;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1100: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1103: goto            1026
        //  1106: iconst_0       
        //  1107: istore_0        /* i */
        //  1108: iload_0         /* i */
        //  1109: bipush          23
        //  1111: if_icmpge       1199
        //  1114: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1117: getstatic       kotlin/reflect/jvm/internal/impl/name/ClassId.Companion:Lkotlin/reflect/jvm/internal/impl/name/ClassId$Companion;
        //  1120: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1123: dup            
        //  1124: new             Ljava/lang/StringBuilder;
        //  1127: dup            
        //  1128: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1131: ldc_w           "kotlin.jvm.functions.Function"
        //  1134: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1137: iload_0         /* i */
        //  1138: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1141: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1144: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1147: invokevirtual   kotlin/reflect/jvm/internal/impl/name/ClassId$Companion.topLevel:(Lkotlin/reflect/jvm/internal/impl/name/FqName;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1150: iload_0         /* i */
        //  1151: invokestatic    kotlin/reflect/jvm/internal/impl/builtins/StandardNames.getFunctionClassId:(I)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1154: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.add:(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1157: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1160: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1163: dup            
        //  1164: new             Ljava/lang/StringBuilder;
        //  1167: dup            
        //  1168: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1171: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.NUMBERED_K_FUNCTION_PREFIX:Ljava/lang/String;
        //  1174: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1177: iload_0         /* i */
        //  1178: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1181: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1184: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1187: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1190: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1193: iinc            i, 1
        //  1196: goto            1108
        //  1199: iconst_0       
        //  1200: istore_0        /* i */
        //  1201: iload_0         /* i */
        //  1202: bipush          22
        //  1204: if_icmpge       1281
        //  1207: getstatic       kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction;
        //  1210: astore_1        /* kSuspendFunction */
        //  1211: new             Ljava/lang/StringBuilder;
        //  1214: dup            
        //  1215: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1218: aload_1         /* kSuspendFunction */
        //  1219: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getPackageFqName:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1222: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //  1225: bipush          46
        //  1227: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //  1230: aload_1         /* kSuspendFunction */
        //  1231: invokevirtual   kotlin/reflect/jvm/internal/impl/builtins/functions/FunctionTypeKind$KSuspendFunction.getClassNamePrefix:()Ljava/lang/String;
        //  1234: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1237: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1240: astore_2        /* kSuspendFun */
        //  1241: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1244: new             Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1247: dup            
        //  1248: new             Ljava/lang/StringBuilder;
        //  1251: dup            
        //  1252: invokespecial   java/lang/StringBuilder.<init>:()V
        //  1255: aload_2         /* kSuspendFun */
        //  1256: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //  1259: iload_0         /* i */
        //  1260: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //  1263: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //  1266: invokespecial   kotlin/reflect/jvm/internal/impl/name/FqName.<init>:(Ljava/lang/String;)V
        //  1269: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.K_FUNCTION_CLASS_ID:Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1272: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1275: iinc            i, 1
        //  1278: goto            1201
        //  1281: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1284: getstatic       kotlin/reflect/jvm/internal/impl/builtins/StandardNames$FqNames.nothing:Lkotlin/reflect/jvm/internal/impl/name/FqNameUnsafe;
        //  1287: invokevirtual   kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe.toSafe:()Lkotlin/reflect/jvm/internal/impl/name/FqName;
        //  1290: getstatic       kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.INSTANCE:Lkotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap;
        //  1293: ldc_w           Ljava/lang/Void;.class
        //  1296: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.classId:(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/name/ClassId;
        //  1299: invokespecial   kotlin/reflect/jvm/internal/impl/builtins/jvm/JavaToKotlinClassMap.addKotlinToJava:(Lkotlin/reflect/jvm/internal/impl/name/FqName;Lkotlin/reflect/jvm/internal/impl/name/ClassId;)V
        //  1302: return         
        //    StackMapTable: 00 0A FC 03 96 07 01 90 FA 00 1C FE 00 08 07 02 03 01 01 F8 00 39 FC 00 0B 07 01 90 FA 00 4F FC 00 01 01 FA 00 5A FC 00 01 01 FA 00 4F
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
            Intrinsics.checkNotNullParameter(kotlinReadOnly, "kotlinReadOnly");
            Intrinsics.checkNotNullParameter(kotlinMutable, "kotlinMutable");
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
