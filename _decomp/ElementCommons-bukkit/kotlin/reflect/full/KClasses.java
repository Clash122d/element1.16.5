// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.full;

import java.util.Map;
import kotlin.reflect.KParameter;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import java.util.List;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KCallable;
import java.util.Collection;
import kotlin.Deprecated;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.KTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.KType;
import kotlin.SinceKotlin;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.KFunctionImpl;
import kotlin.reflect.jvm.internal.KClassImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.JvmName;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 2, xi = 48, d1 = { "\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0013\u001a\u001c\u0010S\u001a\u00020D*\u0006\u0012\u0002\b\u00030\u00042\n\u0010T\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007\u001a\u001c\u0010U\u001a\u00020D*\u0006\u0012\u0002\b\u00030\u00042\n\u0010V\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0007\u001a+\u0010W\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\b\u0010X\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010Y\u001a-\u0010Z\u001a\u0004\u0018\u0001H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\b\u0010X\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\u0010Y\u001a!\u0010[\u001a\u0002H\u0002\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u0007¢\u0006\u0002\u0010\u0010\"6\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"(\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\f\"$\u0010\r\u001a\u0004\u0018\u00010\u0003*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\u0010\"\"\u0010\u0011\u001a\u00020\u0012*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\u0015\",\u0010\u0016\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\u001b\",\u0010\u001c\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\u001b\",\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\u001b\",\u0010\"\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\u001b\",\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b&\u0010\u0006\u001a\u0004\b'\u0010\u001b\",\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\u001b\",\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0006\u001a\u0004\b-\u0010\u001b\",\u0010.\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\u001b\",\u00101\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u0003020\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\u001b\">\u00105\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u0003060\u0017\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\u001b\"B\u00109\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u0003\u0012\u0002\b\u00030:0\u0017\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\u001b\">\u0010=\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u0003060\u0017\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\b>\u0010\u0006\u001a\u0004\b?\u0010\u001b\"B\u0010@\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u0002H\u0002\u0012\u0002\b\u0003\u0012\u0002\b\u00030:0\u0017\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bA\u0010\u0006\u001a\u0004\bB\u0010\u001b\"\u001c\u0010C\u001a\u00020D*\u0006\u0012\u0002\b\u00030E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010F\"\u001c\u0010G\u001a\u00020D*\u0006\u0012\u0002\b\u00030E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010F\",\u0010H\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040I*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bJ\u0010\u0006\u001a\u0004\bK\u0010L\"(\u0010M\u001a\b\u0012\u0004\u0012\u00020\u00120\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bN\u0010\u0006\u001a\u0004\bO\u0010\u001b\",\u0010P\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0017*\u0006\u0012\u0002\b\u00030\u00048FX\u0087\u0004¢\u0006\f\u0012\u0004\bQ\u0010\u0006\u001a\u0004\bR\u0010\u001b¨\u0006\\" }, d2 = { "primaryConstructor", "Lkotlin/reflect/KFunction;", "T", "", "Lkotlin/reflect/KClass;", "getPrimaryConstructor$annotations", "(Lkotlin/reflect/KClass;)V", "getPrimaryConstructor", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KFunction;", "companionObject", "getCompanionObject$annotations", "getCompanionObject", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KClass;", "companionObjectInstance", "getCompanionObjectInstance$annotations", "getCompanionObjectInstance", "(Lkotlin/reflect/KClass;)Ljava/lang/Object;", "defaultType", "Lkotlin/reflect/KType;", "getDefaultType$annotations", "getDefaultType", "(Lkotlin/reflect/KClass;)Lkotlin/reflect/KType;", "declaredMembers", "", "Lkotlin/reflect/KCallable;", "getDeclaredMembers$annotations", "getDeclaredMembers", "(Lkotlin/reflect/KClass;)Ljava/util/Collection;", "functions", "getFunctions$annotations", "getFunctions", "staticFunctions", "getStaticFunctions$annotations", "getStaticFunctions", "memberFunctions", "getMemberFunctions$annotations", "getMemberFunctions", "memberExtensionFunctions", "getMemberExtensionFunctions$annotations", "getMemberExtensionFunctions", "declaredFunctions", "getDeclaredFunctions$annotations", "getDeclaredFunctions", "declaredMemberFunctions", "getDeclaredMemberFunctions$annotations", "getDeclaredMemberFunctions", "declaredMemberExtensionFunctions", "getDeclaredMemberExtensionFunctions$annotations", "getDeclaredMemberExtensionFunctions", "staticProperties", "Lkotlin/reflect/KProperty0;", "getStaticProperties$annotations", "getStaticProperties", "memberProperties", "Lkotlin/reflect/KProperty1;", "getMemberProperties$annotations", "getMemberProperties", "memberExtensionProperties", "Lkotlin/reflect/KProperty2;", "getMemberExtensionProperties$annotations", "getMemberExtensionProperties", "declaredMemberProperties", "getDeclaredMemberProperties$annotations", "getDeclaredMemberProperties", "declaredMemberExtensionProperties", "getDeclaredMemberExtensionProperties$annotations", "getDeclaredMemberExtensionProperties", "isExtension", "", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z", "isNotExtension", "superclasses", "", "getSuperclasses$annotations", "getSuperclasses", "(Lkotlin/reflect/KClass;)Ljava/util/List;", "allSupertypes", "getAllSupertypes$annotations", "getAllSupertypes", "allSuperclasses", "getAllSuperclasses$annotations", "getAllSuperclasses", "isSubclassOf", "base", "isSuperclassOf", "derived", "cast", "value", "(Lkotlin/reflect/KClass;Ljava/lang/Object;)Ljava/lang/Object;", "safeCast", "createInstance", "kotlin-reflection" })
@JvmName(name = "KClasses")
@SourceDebugExtension({ "SMAP\nKClasses.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KClasses.kt\nkotlin/reflect/full/KClasses\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n295#2,2:282\n295#2,2:284\n808#2,11:286\n808#2,11:297\n774#2:308\n865#2,2:309\n774#2:311\n865#2,2:312\n808#2,11:314\n774#2:325\n865#2,2:326\n774#2:328\n865#2,2:329\n774#2:331\n865#2,2:332\n774#2:334\n865#2,2:335\n774#2:337\n865#2,2:338\n774#2:340\n865#2,2:341\n774#2:343\n865#2,2:344\n1611#2,9:346\n1863#2:355\n1864#2:357\n1620#2:358\n1557#2:359\n1628#2,3:360\n669#2,4:363\n1734#2,3:367\n673#2,7:370\n1557#2:377\n1628#2,3:378\n1#3:356\n*S KotlinDebug\n*F\n+ 1 KClasses.kt\nkotlin/reflect/full/KClasses\n*L\n36#1:282,2\n47#1:284,2\n89#1:286,11\n96#1:297,11\n103#1:308\n103#1:309,2\n110#1:311\n110#1:312,2\n119#1:314,11\n126#1:325\n126#1:326,2\n133#1:328\n133#1:329,2\n141#1:331\n141#1:332,2\n148#1:334\n148#1:335,2\n155#1:337\n155#1:338,2\n162#1:340\n162#1:341,2\n169#1:343\n169#1:344,2\n184#1:346,9\n184#1:355\n184#1:357\n184#1:358\n223#1:359\n223#1:360,3\n276#1:363,4\n276#1:367,3\n276#1:370,7\n200#1:377\n200#1:378,3\n184#1:356\n*E\n" })
public final class KClasses
{
    @Nullable
    public static final <T> KFunction<T> getPrimaryConstructor(@NotNull final KClass<T> $this$primaryConstructor) {
        Intrinsics.checkNotNullParameter($this$primaryConstructor, "<this>");
        final Iterable $this$firstOrNull$iv = ((KClassImpl)$this$primaryConstructor).getConstructors();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KFunction it = (KFunction)element$iv;
            final int n = 0;
            Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
            final FunctionDescriptor descriptor = ((KFunctionImpl)it).getDescriptor();
            Intrinsics.checkNotNull(descriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
            if (((ConstructorDescriptor)descriptor).isPrimary()) {
                final Object o = element$iv;
                return (KFunction<T>)o;
            }
        }
        final Object o = null;
        return (KFunction<T>)o;
    }
    
    @Nullable
    public static final KClass<?> getCompanionObject(@NotNull final KClass<?> $this$companionObject) {
        Intrinsics.checkNotNullParameter($this$companionObject, "<this>");
        final Iterable $this$firstOrNull$iv = $this$companionObject.getNestedClasses();
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final KClass it = (KClass)element$iv;
            final int n = 0;
            Intrinsics.checkNotNull(it, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            if (((KClassImpl)it).getDescriptor().isCompanionObject()) {
                final Object o = element$iv;
                return (KClass<?>)o;
            }
        }
        final Object o = null;
        return (KClass<?>)o;
    }
    
    @Nullable
    public static final Object getCompanionObjectInstance(@NotNull final KClass<?> $this$companionObjectInstance) {
        Intrinsics.checkNotNullParameter($this$companionObjectInstance, "<this>");
        final KClass<?> companionObject = getCompanionObject($this$companionObjectInstance);
        return (companionObject != null) ? companionObject.getObjectInstance() : null;
    }
    
    @NotNull
    @java.lang.Deprecated
    public static final KType getDefaultType(@NotNull final KClass<?> $this$defaultType) {
        Intrinsics.checkNotNullParameter($this$defaultType, "<this>");
        final SimpleType defaultType = ((KClassImpl)$this$defaultType).getDescriptor().getDefaultType();
        Intrinsics.checkNotNullExpressionValue(defaultType, "getDefaultType(...)");
        return new KTypeImpl(defaultType, new KClasses$$Lambda$0($this$defaultType));
    }
    
    @NotNull
    public static final Collection<KCallable<?>> getDeclaredMembers(@NotNull final KClass<?> $this$declaredMembers) {
        Intrinsics.checkNotNullParameter($this$declaredMembers, "<this>");
        return (Collection<KCallable<?>>)((KClassImpl.Data)((KClassImpl)$this$declaredMembers).getData().getValue()).getDeclaredMembers();
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getFunctions(@NotNull final KClass<?> $this$functions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$functions */
        //     7: invokeinterface kotlin/reflect/KClass.getMembers:()Ljava/util/Collection;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$filterIsInstance$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$filterIsInstance */
        //    18: aload_1         /* $this$filterIsInstance$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$filterIsInstanceTo
        //    35: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          6
        //    43: aload           6
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            83
        //    53: aload           6
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          element$iv$iv
        //    62: aload           element$iv$iv
        //    64: instanceof      Lkotlin/reflect/KFunction;
        //    67: ifeq            43
        //    70: aload           destination$iv$iv
        //    72: aload           element$iv$iv
        //    74: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    79: pop            
        //    80: goto            43
        //    83: aload           destination$iv$iv
        //    85: checkcast       Ljava/util/List;
        //    88: nop            
        //    89: checkcast       Ljava/util/Collection;
        //    92: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 2B 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 F9 00 27
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getStaticFunctions(@NotNull final KClass<?> $this$staticFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$staticFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filterIsInstance$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filterIsInstance */
        //    30: aload_1         /* $this$filterIsInstance$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterIsInstanceTo
        //    47: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            95
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: instanceof      Lkotlin/reflect/KFunction;
        //    79: ifeq            55
        //    82: aload           destination$iv$iv
        //    84: aload           element$iv$iv
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            55
        //    95: aload           destination$iv$iv
        //    97: checkcast       Ljava/util/List;
        //   100: nop            
        //   101: checkcast       Ljava/util/Collection;
        //   104: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 F9 00 27
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getMemberFunctions(@NotNull final KClass<?> $this$memberFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$memberFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$memberFunctions$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KFunction;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getMemberExtensionFunctions(@NotNull final KClass<?> $this$memberExtensionFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$memberExtensionFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$memberExtensionFunctions$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KFunction;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getDeclaredFunctions(@NotNull final KClass<?> $this$declaredFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$declaredFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filterIsInstance$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filterIsInstance */
        //    30: aload_1         /* $this$filterIsInstance$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterIsInstanceTo
        //    47: aload_3         /* $this$filterIsInstanceTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            95
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: instanceof      Lkotlin/reflect/KFunction;
        //    79: ifeq            55
        //    82: aload           destination$iv$iv
        //    84: aload           element$iv$iv
        //    86: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    91: pop            
        //    92: goto            55
        //    95: aload           destination$iv$iv
        //    97: checkcast       Ljava/util/List;
        //   100: nop            
        //   101: checkcast       Ljava/util/Collection;
        //   104: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 02 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 F9 00 27
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getDeclaredMemberFunctions(@NotNull final KClass<?> $this$declaredMemberFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$declaredMemberFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$declaredMemberFunctions$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KFunction;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KFunction<?>> getDeclaredMemberExtensionFunctions(@NotNull final KClass<?> $this$declaredMemberExtensionFunctions) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$declaredMemberExtensionFunctions */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$declaredMemberExtensionFunctions$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KFunction;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KFunction<*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KProperty0<?>> getStaticProperties(@NotNull final KClass<?> $this$staticProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$staticProperties */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$staticProperties$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KProperty0;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KProperty0<*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T> Collection<KProperty1<T, ?>> getMemberProperties(@NotNull final KClass<T> $this$memberProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$memberProperties */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$memberProperties$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KProperty1;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty1<TT;*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T> Collection<KProperty2<T, ?, ?>> getMemberExtensionProperties(@NotNull final KClass<T> $this$memberExtensionProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$memberExtensionProperties */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getAllNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$memberExtensionProperties$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KProperty2;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty2<TT;**>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T> Collection<KProperty1<T, ?>> getDeclaredMemberProperties(@NotNull final KClass<T> $this$declaredMemberProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$declaredMemberProperties */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$declaredMemberProperties$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isNotExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KProperty1;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty1<TT;*>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final <T> Collection<KProperty2<T, ?, ?>> getDeclaredMemberExtensionProperties(@NotNull final KClass<T> $this$declaredMemberExtensionProperties) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$declaredMemberExtensionProperties */
        //     7: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl;
        //    10: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl.getData:()Lkotlin/Lazy;
        //    13: invokeinterface kotlin/Lazy.getValue:()Ljava/lang/Object;
        //    18: checkcast       Lkotlin/reflect/jvm/internal/KClassImpl$Data;
        //    21: invokevirtual   kotlin/reflect/jvm/internal/KClassImpl$Data.getDeclaredNonStaticMembers:()Ljava/util/Collection;
        //    24: checkcast       Ljava/lang/Iterable;
        //    27: astore_1        /* $this$filter$iv */
        //    28: iconst_0       
        //    29: istore_2        /* $i$f$filter */
        //    30: aload_1         /* $this$filter$iv */
        //    31: astore_3       
        //    32: new             Ljava/util/ArrayList;
        //    35: dup            
        //    36: invokespecial   java/util/ArrayList.<init>:()V
        //    39: checkcast       Ljava/util/Collection;
        //    42: astore          destination$iv$iv
        //    44: iconst_0       
        //    45: istore          $i$f$filterTo
        //    47: aload_3         /* $this$filterTo$iv$iv */
        //    48: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    53: astore          6
        //    55: aload           6
        //    57: invokeinterface java/util/Iterator.hasNext:()Z
        //    62: ifeq            121
        //    65: aload           6
        //    67: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    72: astore          element$iv$iv
        //    74: aload           element$iv$iv
        //    76: checkcast       Lkotlin/reflect/jvm/internal/KCallableImpl;
        //    79: astore          it
        //    81: iconst_0       
        //    82: istore          $i$a$-filter-KClasses$declaredMemberExtensionProperties$1
        //    84: aload           it
        //    86: invokestatic    kotlin/reflect/full/KClasses.isExtension:(Lkotlin/reflect/jvm/internal/KCallableImpl;)Z
        //    89: ifeq            104
        //    92: aload           it
        //    94: instanceof      Lkotlin/reflect/KProperty2;
        //    97: ifeq            104
        //   100: iconst_1       
        //   101: goto            105
        //   104: iconst_0       
        //   105: ifeq            55
        //   108: aload           destination$iv$iv
        //   110: aload           element$iv$iv
        //   112: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   117: pop            
        //   118: goto            55
        //   121: aload           destination$iv$iv
        //   123: checkcast       Ljava/util/List;
        //   126: nop            
        //   127: checkcast       Ljava/util/Collection;
        //   130: areturn        
        //    Signature:
        //  <T:Ljava/lang/Object;>(Lkotlin/reflect/KClass<TT;>;)Ljava/util/Collection<Lkotlin/reflect/KProperty2<TT;**>;>;
        //    StackMapTable: 00 04 FF 00 37 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FC 00 30 07 00 04 40 01 F8 00 0F
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final boolean isExtension(final KCallableImpl<?> $this$isExtension) {
        return $this$isExtension.getDescriptor().getExtensionReceiverParameter() != null;
    }
    
    private static final boolean isNotExtension(final KCallableImpl<?> $this$isNotExtension) {
        return !isExtension($this$isNotExtension);
    }
    
    @NotNull
    public static final List<KClass<?>> getSuperclasses(@NotNull final KClass<?> $this$superclasses) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$superclasses */
        //     7: invokeinterface kotlin/reflect/KClass.getSupertypes:()Ljava/util/List;
        //    12: checkcast       Ljava/lang/Iterable;
        //    15: astore_1        /* $this$mapNotNull$iv */
        //    16: iconst_0       
        //    17: istore_2        /* $i$f$mapNotNull */
        //    18: aload_1         /* $this$mapNotNull$iv */
        //    19: astore_3       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/Collection;
        //    30: astore          destination$iv$iv
        //    32: iconst_0       
        //    33: istore          $i$f$mapNotNullTo
        //    35: aload_3         /* $this$mapNotNullTo$iv$iv */
        //    36: astore          $this$forEach$iv$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$forEach
        //    41: aload           $this$forEach$iv$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          8
        //    50: aload           8
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            139
        //    60: aload           8
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv$iv
        //    69: aload           element$iv$iv$iv
        //    71: astore          element$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    76: aload           element$iv$iv
        //    78: checkcast       Lkotlin/reflect/KType;
        //    81: astore          it
        //    83: iconst_0       
        //    84: istore          $i$a$-mapNotNull-KClasses$superclasses$1
        //    86: aload           it
        //    88: invokeinterface kotlin/reflect/KType.getClassifier:()Lkotlin/reflect/KClassifier;
        //    93: astore          14
        //    95: aload           14
        //    97: instanceof      Lkotlin/reflect/KClass;
        //   100: ifeq            111
        //   103: aload           14
        //   105: checkcast       Lkotlin/reflect/KClass;
        //   108: goto            112
        //   111: aconst_null    
        //   112: dup            
        //   113: ifnull          134
        //   116: astore          it$iv$iv
        //   118: iconst_0       
        //   119: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   121: aload           destination$iv$iv
        //   123: aload           it$iv$iv
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            135
        //   134: pop            
        //   135: nop            
        //   136: goto            50
        //   139: nop            
        //   140: aload           destination$iv$iv
        //   142: checkcast       Ljava/util/List;
        //   145: nop            
        //   146: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/List<Lkotlin/reflect/KClass<*>;>;
        //    StackMapTable: 00 06 FF 00 32 00 09 00 00 00 00 07 01 11 00 00 00 07 00 9D 00 00 3C 40 07 00 C8 55 07 00 C8 00 FF 00 03 00 05 00 00 00 00 07 01 11 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final Collection<KType> getAllSupertypes(@NotNull final KClass<?> $this$allSupertypes) {
        Intrinsics.checkNotNullParameter($this$allSupertypes, "<this>");
        final Collection<KType> dfs = DFS.dfs($this$allSupertypes.getSupertypes(), KClasses$$Lambda$1.INSTANCE, new DFS.VisitedWithSet<Object>(), (DFS.NodeHandler<Object, Collection<KType>>)new KClasses$allSupertypes.KClasses$allSupertypes$2());
        Intrinsics.checkNotNullExpressionValue(dfs, "dfs(...)");
        return dfs;
    }
    
    @NotNull
    public static final Collection<KClass<?>> getAllSuperclasses(@NotNull final KClass<?> $this$allSuperclasses) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $this$allSuperclasses */
        //     7: invokestatic    kotlin/reflect/full/KClasses.getAllSupertypes:(Lkotlin/reflect/KClass;)Ljava/util/Collection;
        //    10: checkcast       Ljava/lang/Iterable;
        //    13: astore_1        /* $this$map$iv */
        //    14: iconst_0       
        //    15: istore_2        /* $i$f$map */
        //    16: aload_1         /* $this$map$iv */
        //    17: astore_3       
        //    18: new             Ljava/util/ArrayList;
        //    21: dup            
        //    22: aload_1         /* $this$map$iv */
        //    23: bipush          10
        //    25: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    28: invokespecial   java/util/ArrayList.<init>:(I)V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: iconst_0       
        //    37: istore          $i$f$mapTo
        //    39: aload_3         /* $this$mapTo$iv$iv */
        //    40: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    45: astore          6
        //    47: aload           6
        //    49: invokeinterface java/util/Iterator.hasNext:()Z
        //    54: ifeq            152
        //    57: aload           6
        //    59: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    64: astore          item$iv$iv
        //    66: aload           destination$iv$iv
        //    68: aload           item$iv$iv
        //    70: checkcast       Lkotlin/reflect/KType;
        //    73: astore          8
        //    75: astore          11
        //    77: iconst_0       
        //    78: istore          $i$a$-map-KClasses$allSuperclasses$1
        //    80: aload           supertype
        //    82: invokeinterface kotlin/reflect/KType.getClassifier:()Lkotlin/reflect/KClassifier;
        //    87: astore          10
        //    89: aload           10
        //    91: instanceof      Lkotlin/reflect/KClass;
        //    94: ifeq            105
        //    97: aload           10
        //    99: checkcast       Lkotlin/reflect/KClass;
        //   102: goto            106
        //   105: aconst_null    
        //   106: dup            
        //   107: ifnonnull       140
        //   110: pop            
        //   111: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   114: dup            
        //   115: new             Ljava/lang/StringBuilder;
        //   118: dup            
        //   119: invokespecial   java/lang/StringBuilder.<init>:()V
        //   122: ldc_w           "Supertype not a class: "
        //   125: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   128: aload           supertype
        //   130: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   133: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   136: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   139: athrow         
        //   140: aload           11
        //   142: swap           
        //   143: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   148: pop            
        //   149: goto            47
        //   152: aload           destination$iv$iv
        //   154: checkcast       Ljava/util/List;
        //   157: nop            
        //   158: checkcast       Ljava/util/Collection;
        //   161: areturn        
        //    Signature:
        //  (Lkotlin/reflect/KClass<*>;)Ljava/util/Collection<Lkotlin/reflect/KClass<*>;>;
        //    StackMapTable: 00 05 FF 00 2F 00 07 00 00 00 00 07 01 11 00 07 00 9D 00 00 FF 00 39 00 0C 00 00 00 00 07 01 11 00 07 00 9D 00 07 00 F5 00 00 07 01 11 00 00 40 07 00 C8 FF 00 21 00 0C 00 00 00 00 07 01 11 00 07 00 9D 00 00 00 00 07 01 11 00 01 07 00 C8 FF 00 0B 00 05 00 00 00 00 07 01 11 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSubclassOf(@NotNull final KClass<?> $this$isSubclassOf, @NotNull final KClass<?> base) {
        Intrinsics.checkNotNullParameter($this$isSubclassOf, "<this>");
        Intrinsics.checkNotNullParameter(base, "base");
        return Intrinsics.areEqual($this$isSubclassOf, base) || DFS.ifAny((Collection<Object>)CollectionsKt__CollectionsJVMKt.listOf($this$isSubclassOf), new KClasses$$Lambda$2((KProperty1)KClasses$isSubclassOf.KClasses$isSubclassOf$1.INSTANCE), new KClasses$$Lambda$3(base));
    }
    
    @SinceKotlin(version = "1.1")
    public static final boolean isSuperclassOf(@NotNull final KClass<?> $this$isSuperclassOf, @NotNull final KClass<?> derived) {
        Intrinsics.checkNotNullParameter($this$isSuperclassOf, "<this>");
        Intrinsics.checkNotNullParameter(derived, "derived");
        return isSubclassOf(derived, $this$isSuperclassOf);
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <T> T cast(@NotNull final KClass<T> $this$cast, @Nullable final Object value) {
        Intrinsics.checkNotNullParameter($this$cast, "<this>");
        if (!$this$cast.isInstance(value)) {
            throw new TypeCastException("Value cannot be cast to " + $this$cast.getQualifiedName());
        }
        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.cast");
        return (T)value;
    }
    
    @SinceKotlin(version = "1.1")
    @Nullable
    public static final <T> T safeCast(@NotNull final KClass<T> $this$safeCast, @Nullable final Object value) {
        Intrinsics.checkNotNullParameter($this$safeCast, "<this>");
        Object o;
        if ($this$safeCast.isInstance(value)) {
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type T of kotlin.reflect.full.KClasses.safeCast");
            o = value;
        }
        else {
            o = null;
        }
        return (T)o;
    }
    
    @SinceKotlin(version = "1.1")
    @NotNull
    public static final <T> T createInstance(@NotNull final KClass<T> $this$createInstance) {
        Intrinsics.checkNotNullParameter($this$createInstance, "<this>");
        final Iterable $this$singleOrNull$iv = $this$createInstance.getConstructors();
        final int $i$f$singleOrNull = 0;
        Object single$iv = null;
        boolean found$iv = false;
        while (true) {
            for (final Object element$iv : $this$singleOrNull$iv) {
                final KFunction it = (KFunction)element$iv;
                final int n = 0;
                final Iterable $this$all$iv = it.getParameters();
                final int $i$f$all = 0;
                boolean b = false;
                Label_0154: {
                    if ($this$all$iv instanceof Collection && ((Collection)$this$all$iv).isEmpty()) {
                        b = true;
                    }
                    else {
                        for (final Object element$iv2 : $this$all$iv) {
                            final KParameter p0 = (KParameter)element$iv2;
                            final int n2 = 0;
                            if (!p0.isOptional()) {
                                b = false;
                                break Label_0154;
                            }
                        }
                        b = true;
                    }
                }
                if (b) {
                    if (found$iv) {
                        final Object o = null;
                        final KFunction kFunction = (KFunction)o;
                        if (kFunction == null) {
                            throw new IllegalArgumentException("Class should have a single no-arg constructor: " + $this$createInstance);
                        }
                        final KFunction noArgsConstructor = kFunction;
                        return (T)noArgsConstructor.callBy(MapsKt__MapsKt.emptyMap());
                    }
                    else {
                        single$iv = element$iv;
                        found$iv = true;
                    }
                }
            }
            final Object o = found$iv ? single$iv : null;
            continue;
        }
    }
    
    private static final Type _get_defaultType_$lambda$2(final KClass $this_defaultType) {
        return ((KClassImpl)$this_defaultType).getJClass();
    }
    
    private static final Iterable _get_allSupertypes_$lambda$15(final KType current) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokeinterface kotlin/reflect/KType.getClassifier:()Lkotlin/reflect/KClassifier;
        //     6: astore_3       
        //     7: aload_3        
        //     8: instanceof      Lkotlin/reflect/KClass;
        //    11: ifeq            21
        //    14: aload_3        
        //    15: checkcast       Lkotlin/reflect/KClass;
        //    18: goto            22
        //    21: aconst_null    
        //    22: dup            
        //    23: ifnonnull       55
        //    26: pop            
        //    27: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //    30: dup            
        //    31: new             Ljava/lang/StringBuilder;
        //    34: dup            
        //    35: invokespecial   java/lang/StringBuilder.<init>:()V
        //    38: ldc_w           "Supertype not a class: "
        //    41: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    44: aload_0         /* current */
        //    45: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //    48: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    51: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //    54: athrow         
        //    55: astore_1        /* klass */
        //    56: aload_1         /* klass */
        //    57: invokeinterface kotlin/reflect/KClass.getSupertypes:()Ljava/util/List;
        //    62: astore_2        /* supertypes */
        //    63: aload_0         /* current */
        //    64: invokeinterface kotlin/reflect/KType.getArguments:()Ljava/util/List;
        //    69: astore_3        /* typeArguments */
        //    70: aload_3         /* typeArguments */
        //    71: invokeinterface java/util/List.isEmpty:()Z
        //    76: ifeq            86
        //    79: aload_2         /* supertypes */
        //    80: checkcast       Ljava/lang/Iterable;
        //    83: goto            294
        //    86: aload_0         /* current */
        //    87: ldc_w           "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl"
        //    90: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    93: aload_0         /* current */
        //    94: checkcast       Lkotlin/reflect/jvm/internal/KTypeImpl;
        //    97: invokevirtual   kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   100: invokestatic    kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.create:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;)Lkotlin/reflect/jvm/internal/impl/types/TypeSubstitutor;
        //   103: astore          substitutor
        //   105: iconst_0       
        //   106: istore          $i$a$-let-KClasses$allSupertypes$1$1
        //   108: aload_2         /* supertypes */
        //   109: checkcast       Ljava/lang/Iterable;
        //   112: astore          $this$map$iv
        //   114: iconst_0       
        //   115: istore          $i$f$map
        //   117: aload           $this$map$iv
        //   119: astore          8
        //   121: new             Ljava/util/ArrayList;
        //   124: dup            
        //   125: aload           $this$map$iv
        //   127: bipush          10
        //   129: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   132: invokespecial   java/util/ArrayList.<init>:(I)V
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          destination$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$mapTo
        //   143: aload           $this$mapTo$iv$iv
        //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   150: astore          11
        //   152: aload           11
        //   154: invokeinterface java/util/Iterator.hasNext:()Z
        //   159: ifeq            284
        //   162: aload           11
        //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   169: astore          item$iv$iv
        //   171: aload           destination$iv$iv
        //   173: aload           item$iv$iv
        //   175: checkcast       Lkotlin/reflect/KType;
        //   178: astore          13
        //   180: astore          14
        //   182: iconst_0       
        //   183: istore          $i$a$-map-KClasses$allSupertypes$1$1$1
        //   185: aload           substitutor
        //   187: aload           supertype
        //   189: ldc_w           "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl"
        //   192: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   195: aload           supertype
        //   197: checkcast       Lkotlin/reflect/jvm/internal/KTypeImpl;
        //   200: invokevirtual   kotlin/reflect/jvm/internal/KTypeImpl.getType:()Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   203: getstatic       kotlin/reflect/jvm/internal/impl/types/Variance.INVARIANT:Lkotlin/reflect/jvm/internal/impl/types/Variance;
        //   206: invokevirtual   kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor.substitute:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/reflect/jvm/internal/impl/types/Variance;)Lkotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   209: dup            
        //   210: ifnonnull       258
        //   213: pop            
        //   214: new             Lkotlin/reflect/jvm/internal/KotlinReflectionInternalError;
        //   217: dup            
        //   218: new             Ljava/lang/StringBuilder;
        //   221: dup            
        //   222: invokespecial   java/lang/StringBuilder.<init>:()V
        //   225: ldc_w           "Type substitution failed: "
        //   228: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   231: aload           supertype
        //   233: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   236: ldc_w           " ("
        //   239: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   242: aload_0         /* current */
        //   243: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   246: bipush          41
        //   248: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   251: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   254: invokespecial   kotlin/reflect/jvm/internal/KotlinReflectionInternalError.<init>:(Ljava/lang/String;)V
        //   257: athrow         
        //   258: astore          substituted
        //   260: new             Lkotlin/reflect/jvm/internal/KTypeImpl;
        //   263: dup            
        //   264: aload           substituted
        //   266: aconst_null    
        //   267: iconst_2       
        //   268: aconst_null    
        //   269: invokespecial   kotlin/reflect/jvm/internal/KTypeImpl.<init>:(Lkotlin/reflect/jvm/internal/impl/types/KotlinType;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
        //   272: aload           14
        //   274: swap           
        //   275: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   280: pop            
        //   281: goto            152
        //   284: aload           destination$iv$iv
        //   286: checkcast       Ljava/util/List;
        //   289: nop            
        //   290: nop            
        //   291: checkcast       Ljava/lang/Iterable;
        //   294: areturn        
        //    StackMapTable: 00 08 15 40 07 00 C8 60 07 00 C8 FD 00 1E 00 07 01 17 FF 00 41 00 0C 07 00 F5 00 00 00 07 02 1F 00 00 00 00 07 01 11 00 07 00 9D 00 00 FF 00 69 00 0F 07 00 F5 00 00 00 07 02 1F 00 00 00 00 07 01 11 00 07 00 9D 00 00 07 01 11 00 01 07 00 EB FF 00 19 00 0A 00 00 00 00 00 00 00 00 00 07 01 11 00 00 FF 00 09 00 00 00 01 07 00 97
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot read field "references" because "newVariable" is null
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Iterable isSubclassOf$lambda$17(final KProperty1 $tmp0, final KClass p0) {
        return $tmp0.invoke(p0);
    }
    
    private static final Boolean isSubclassOf$lambda$18(final KClass $base, final KClass it) {
        return Intrinsics.areEqual(it, $base);
    }
}
