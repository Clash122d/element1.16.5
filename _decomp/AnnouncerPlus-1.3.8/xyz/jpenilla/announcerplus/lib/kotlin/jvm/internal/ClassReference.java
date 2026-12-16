// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmClassMappingKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.KotlinReflectionNotSupportedError;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KTypeParameter;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import java.lang.annotation.Annotation;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KFunction;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinNothingValueException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KCallable;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.kotlin.Function;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.KClass;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 O2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001OB\u0011\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010F\u001a\u00020\u00122\b\u0010G\u001a\u0004\u0018\u00010\u0002H\u0096\u0002J\b\u0010H\u001a\u00020IH\u0002J\b\u0010J\u001a\u00020KH\u0016J\u0012\u0010L\u001a\u00020\u00122\b\u0010M\u001a\u0004\u0018\u00010\u0002H\u0017J\b\u0010N\u001a\u000201H\u0016R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR \u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015R\u001a\u0010\u001a\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001a\u0010\u0015R\u001a\u0010\u001c\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001c\u0010\u0015R\u001a\u0010\u001e\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001f\u0010\u0014\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010 \u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b!\u0010\u0014\u001a\u0004\b \u0010\u0015R\u001a\u0010\"\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b#\u0010\u0014\u001a\u0004\b\"\u0010\u0015R\u001a\u0010$\u001a\u00020\u00128VX\u0097\u0004¢\u0006\f\u0012\u0004\b%\u0010\u0014\u001a\u0004\b$\u0010\u0015R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001e\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\u0010R\u001e\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0010R\u0016\u0010-\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0016\u00100\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R(\u00104\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u00010\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b5\u0010\u0014\u001a\u0004\b6\u0010\u000bR\u0016\u00107\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00103R \u00109\u001a\b\u0012\u0004\u0012\u00020:0\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b;\u0010\u0014\u001a\u0004\b<\u0010\u000bR \u0010=\u001a\b\u0012\u0004\u0012\u00020>0\b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b?\u0010\u0014\u001a\u0004\b@\u0010\u000bR\u001c\u0010A\u001a\u0004\u0018\u00010B8VX\u0097\u0004¢\u0006\f\u0012\u0004\bC\u0010\u0014\u001a\u0004\bD\u0010E¨\u0006P" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference;", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KClass;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassBasedDeclarationContainer;", "jClass", "Ljava/lang/Class;", "(Ljava/lang/Class;)V", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "constructors", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KFunction;", "getConstructors", "()Ljava/util/Collection;", "isAbstract", "", "isAbstract$annotations", "()V", "()Z", "isCompanion", "isCompanion$annotations", "isData", "isData$annotations", "isFinal", "isFinal$annotations", "isFun", "isFun$annotations", "isInner", "isInner$annotations", "isOpen", "isOpen$annotations", "isSealed", "isSealed$annotations", "isValue", "isValue$annotations", "getJClass", "()Ljava/lang/Class;", "members", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KCallable;", "getMembers", "nestedClasses", "getNestedClasses", "objectInstance", "getObjectInstance", "()Ljava/lang/Object;", "qualifiedName", "", "getQualifiedName", "()Ljava/lang/String;", "sealedSubclasses", "getSealedSubclasses$annotations", "getSealedSubclasses", "simpleName", "getSimpleName", "supertypes", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KType;", "getSupertypes$annotations", "getSupertypes", "typeParameters", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KTypeParameter;", "getTypeParameters$annotations", "getTypeParameters", "visibility", "Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/KVisibility;", "getVisibility$annotations", "getVisibility", "()Lkotlin/reflect/KVisibility;", "equals", "other", "error", "", "hashCode", "", "isInstance", "value", "toString", "Companion", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,205:1\n1567#2:206\n1598#2,4:207\n1261#2,4:211\n1246#2,4:217\n462#3:215\n412#3:216\n*S KotlinDebug\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference\n*L\n107#1:206\n107#1:207,4\n155#1:211,4\n163#1:217,4\n163#1:215\n163#1:216\n*E\n" })
public final class ClassReference implements KClass<Object>, ClassBasedDeclarationContainer
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Class<?> jClass;
    @NotNull
    private static final Map<Class<? extends Function<?>>, Integer> FUNCTION_CLASSES;
    @NotNull
    private static final HashMap<String, String> primitiveFqNames;
    @NotNull
    private static final HashMap<String, String> primitiveWrapperFqNames;
    @NotNull
    private static final HashMap<String, String> classFqNames;
    @NotNull
    private static final Map<String, String> simpleNames;
    
    public ClassReference(@NotNull final Class<?> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
    }
    
    @NotNull
    @Override
    public Class<?> getJClass() {
        return this.jClass;
    }
    
    @Nullable
    @Override
    public String getSimpleName() {
        return ClassReference.Companion.getClassSimpleName(this.getJClass());
    }
    
    @Nullable
    @Override
    public String getQualifiedName() {
        return ClassReference.Companion.getClassQualifiedName(this.getJClass());
    }
    
    @NotNull
    @Override
    public Collection<KCallable<?>> getMembers() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public Collection<KFunction<Object>> getConstructors() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public Collection<KClass<?>> getNestedClasses() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Nullable
    @Override
    public Object getObjectInstance() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @SinceKotlin(version = "1.1")
    @Override
    public boolean isInstance(@Nullable final Object value) {
        return ClassReference.Companion.isInstance(value, this.getJClass());
    }
    
    @NotNull
    @Override
    public List<KTypeParameter> getTypeParameters() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public List<KType> getSupertypes() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @NotNull
    @Override
    public List<KClass<?>> getSealedSubclasses() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Nullable
    @Override
    public KVisibility getVisibility() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isFinal() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isOpen() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isAbstract() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isSealed() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isData() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isInner() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isCompanion() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isFun() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    @Override
    public boolean isValue() {
        this.error();
        throw new KotlinNothingValueException();
    }
    
    private final Void error() {
        throw new KotlinReflectionNotSupportedError();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ClassReference && Intrinsics.areEqual(JvmClassMappingKt.getJavaObjectType((KClass<Object>)this), JvmClassMappingKt.getJavaObjectType((KClass<Object>)other));
    }
    
    @Override
    public int hashCode() {
        return JvmClassMappingKt.getJavaObjectType((KClass<Object>)this).hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getJClass().toString() + " (Kotlin reflection is not available)";
    }
    
    public static final /* synthetic */ Map access$getSimpleNames$cp() {
        return ClassReference.simpleNames;
    }
    
    public static final /* synthetic */ HashMap access$getClassFqNames$cp() {
        return ClassReference.classFqNames;
    }
    
    public static final /* synthetic */ Map access$getFUNCTION_CLASSES$cp() {
        return ClassReference.FUNCTION_CLASSES;
    }
    
    static {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aconst_null    
        //     5: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference$Companion.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/DefaultConstructorMarker;)V
        //     8: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.Companion:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference$Companion;
        //    11: bipush          23
        //    13: anewarray       Ljava/lang/Class;
        //    16: astore_0       
        //    17: aload_0        
        //    18: iconst_0       
        //    19: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function0;.class
        //    21: aastore        
        //    22: aload_0        
        //    23: iconst_1       
        //    24: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;.class
        //    26: aastore        
        //    27: aload_0        
        //    28: iconst_2       
        //    29: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function2;.class
        //    31: aastore        
        //    32: aload_0        
        //    33: iconst_3       
        //    34: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function3;.class
        //    36: aastore        
        //    37: aload_0        
        //    38: iconst_4       
        //    39: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function4;.class
        //    41: aastore        
        //    42: aload_0        
        //    43: iconst_5       
        //    44: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function5;.class
        //    46: aastore        
        //    47: aload_0        
        //    48: bipush          6
        //    50: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function6;.class
        //    52: aastore        
        //    53: aload_0        
        //    54: bipush          7
        //    56: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function7;.class
        //    58: aastore        
        //    59: aload_0        
        //    60: bipush          8
        //    62: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function8;.class
        //    64: aastore        
        //    65: aload_0        
        //    66: bipush          9
        //    68: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function9;.class
        //    70: aastore        
        //    71: aload_0        
        //    72: bipush          10
        //    74: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function10;.class
        //    76: aastore        
        //    77: aload_0        
        //    78: bipush          11
        //    80: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function11;.class
        //    82: aastore        
        //    83: aload_0        
        //    84: bipush          12
        //    86: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function12;.class
        //    88: aastore        
        //    89: aload_0        
        //    90: bipush          13
        //    92: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function13;.class
        //    94: aastore        
        //    95: aload_0        
        //    96: bipush          14
        //    98: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function14;.class
        //   100: aastore        
        //   101: aload_0        
        //   102: bipush          15
        //   104: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function15;.class
        //   106: aastore        
        //   107: aload_0        
        //   108: bipush          16
        //   110: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function16;.class
        //   112: aastore        
        //   113: aload_0        
        //   114: bipush          17
        //   116: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function17;.class
        //   118: aastore        
        //   119: aload_0        
        //   120: bipush          18
        //   122: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function18;.class
        //   124: aastore        
        //   125: aload_0        
        //   126: bipush          19
        //   128: ldc             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function19;.class
        //   130: aastore        
        //   131: aload_0        
        //   132: bipush          20
        //   134: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function20;.class
        //   137: aastore        
        //   138: aload_0        
        //   139: bipush          21
        //   141: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function21;.class
        //   144: aastore        
        //   145: aload_0        
        //   146: bipush          22
        //   148: ldc_w           Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function22;.class
        //   151: aastore        
        //   152: aload_0        
        //   153: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //   156: checkcast       Ljava/lang/Iterable;
        //   159: astore_0       
        //   160: nop            
        //   161: iconst_0       
        //   162: istore_1        /* $i$f$mapIndexed */
        //   163: aload_0         /* $this$mapIndexed$iv */
        //   164: astore_2       
        //   165: new             Ljava/util/ArrayList;
        //   168: dup            
        //   169: aload_0         /* $this$mapIndexed$iv */
        //   170: bipush          10
        //   172: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   175: invokespecial   java/util/ArrayList.<init>:(I)V
        //   178: checkcast       Ljava/util/Collection;
        //   181: astore_3        /* destination$iv$iv */
        //   182: iconst_0       
        //   183: istore          $i$f$mapIndexedTo
        //   185: iconst_0       
        //   186: istore          index$iv$iv
        //   188: aload_2         /* $this$mapIndexedTo$iv$iv */
        //   189: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   194: astore          6
        //   196: aload           6
        //   198: invokeinterface java/util/Iterator.hasNext:()Z
        //   203: ifeq            269
        //   206: aload           6
        //   208: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   213: astore          item$iv$iv
        //   215: aload_3         /* destination$iv$iv */
        //   216: iload           index$iv$iv
        //   218: iinc            index$iv$iv, 1
        //   221: istore          8
        //   223: iload           8
        //   225: ifge            231
        //   228: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.throwIndexOverflow:()V
        //   231: iload           8
        //   233: aload           item$iv$iv
        //   235: checkcast       Ljava/lang/Class;
        //   238: astore          9
        //   240: istore          10
        //   242: astore          15
        //   244: iconst_0       
        //   245: istore          $i$a$-mapIndexed-ClassReference$Companion$FUNCTION_CLASSES$1
        //   247: aload           clazz
        //   249: iload           i
        //   251: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   257: aload           15
        //   259: swap           
        //   260: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   265: pop            
        //   266: goto            196
        //   269: aload_3         /* destination$iv$iv */
        //   270: checkcast       Ljava/util/List;
        //   273: nop            
        //   274: checkcast       Ljava/lang/Iterable;
        //   277: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   280: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.FUNCTION_CLASSES:Ljava/util/Map;
        //   283: new             Ljava/util/HashMap;
        //   286: dup            
        //   287: invokespecial   java/util/HashMap.<init>:()V
        //   290: astore_0       
        //   291: aload_0        
        //   292: astore_1        /* $this$primitiveFqNames_u24lambda_u241 */
        //   293: iconst_0       
        //   294: istore_2        /* $i$a$-apply-ClassReference$Companion$primitiveFqNames$1 */
        //   295: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   296: ldc_w           "boolean"
        //   299: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Boolean"
        //   302: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   305: pop            
        //   306: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   307: ldc_w           "char"
        //   310: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Char"
        //   313: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   316: pop            
        //   317: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   318: ldc_w           "byte"
        //   321: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Byte"
        //   324: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   327: pop            
        //   328: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   329: ldc_w           "short"
        //   332: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Short"
        //   335: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   338: pop            
        //   339: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   340: ldc_w           "int"
        //   343: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Int"
        //   346: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   349: pop            
        //   350: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   351: ldc_w           "float"
        //   354: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Float"
        //   357: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   360: pop            
        //   361: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   362: ldc_w           "long"
        //   365: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Long"
        //   368: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   371: pop            
        //   372: aload_1         /* $this$primitiveFqNames_u24lambda_u241 */
        //   373: ldc_w           "double"
        //   376: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Double"
        //   379: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   382: pop            
        //   383: nop            
        //   384: aload_0        
        //   385: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.primitiveFqNames:Ljava/util/HashMap;
        //   388: new             Ljava/util/HashMap;
        //   391: dup            
        //   392: invokespecial   java/util/HashMap.<init>:()V
        //   395: astore_0       
        //   396: aload_0        
        //   397: astore_1        /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   398: iconst_0       
        //   399: istore_2        /* $i$a$-apply-ClassReference$Companion$primitiveWrapperFqNames$1 */
        //   400: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   401: ldc_w           "java.lang.Boolean"
        //   404: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Boolean"
        //   407: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   410: pop            
        //   411: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   412: ldc_w           "java.lang.Character"
        //   415: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Char"
        //   418: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   421: pop            
        //   422: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   423: ldc_w           "java.lang.Byte"
        //   426: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Byte"
        //   429: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   432: pop            
        //   433: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   434: ldc_w           "java.lang.Short"
        //   437: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Short"
        //   440: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   443: pop            
        //   444: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   445: ldc_w           "java.lang.Integer"
        //   448: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Int"
        //   451: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   454: pop            
        //   455: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   456: ldc_w           "java.lang.Float"
        //   459: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Float"
        //   462: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   465: pop            
        //   466: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   467: ldc_w           "java.lang.Long"
        //   470: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Long"
        //   473: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   476: pop            
        //   477: aload_1         /* $this$primitiveWrapperFqNames_u24lambda_u242 */
        //   478: ldc_w           "java.lang.Double"
        //   481: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Double"
        //   484: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   487: pop            
        //   488: nop            
        //   489: aload_0        
        //   490: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.primitiveWrapperFqNames:Ljava/util/HashMap;
        //   493: new             Ljava/util/HashMap;
        //   496: dup            
        //   497: invokespecial   java/util/HashMap.<init>:()V
        //   500: astore_0       
        //   501: aload_0        
        //   502: astore_1        /* $this$classFqNames_u24lambda_u244 */
        //   503: iconst_0       
        //   504: istore_2        /* $i$a$-apply-ClassReference$Companion$classFqNames$1 */
        //   505: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   506: ldc_w           "java.lang.Object"
        //   509: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Any"
        //   512: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   515: pop            
        //   516: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   517: ldc_w           "java.lang.String"
        //   520: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.String"
        //   523: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   526: pop            
        //   527: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   528: ldc_w           "java.lang.CharSequence"
        //   531: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.CharSequence"
        //   534: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   537: pop            
        //   538: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   539: ldc_w           "java.lang.Throwable"
        //   542: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Throwable"
        //   545: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   548: pop            
        //   549: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   550: ldc_w           "java.lang.Cloneable"
        //   553: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Cloneable"
        //   556: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   559: pop            
        //   560: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   561: ldc_w           "java.lang.Number"
        //   564: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Number"
        //   567: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   570: pop            
        //   571: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   572: ldc_w           "java.lang.Comparable"
        //   575: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Comparable"
        //   578: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   581: pop            
        //   582: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   583: ldc_w           "java.lang.Enum"
        //   586: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Enum"
        //   589: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   592: pop            
        //   593: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   594: ldc_w           "java.lang.annotation.Annotation"
        //   597: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Annotation"
        //   600: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   603: pop            
        //   604: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   605: ldc_w           "java.lang.Iterable"
        //   608: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Iterable"
        //   611: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   614: pop            
        //   615: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   616: ldc_w           "java.util.Iterator"
        //   619: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Iterator"
        //   622: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   625: pop            
        //   626: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   627: ldc_w           "java.util.Collection"
        //   630: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Collection"
        //   633: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   636: pop            
        //   637: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   638: ldc_w           "java.util.List"
        //   641: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.List"
        //   644: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   647: pop            
        //   648: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   649: ldc_w           "java.util.Set"
        //   652: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Set"
        //   655: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   658: pop            
        //   659: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   660: ldc_w           "java.util.ListIterator"
        //   663: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.ListIterator"
        //   666: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   669: pop            
        //   670: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   671: ldc_w           "java.util.Map"
        //   674: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Map"
        //   677: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   680: pop            
        //   681: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   682: ldc_w           "java.util.Map$Entry"
        //   685: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.collections.Map.Entry"
        //   688: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   691: pop            
        //   692: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   693: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.StringCompanionObject"
        //   696: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.String.Companion"
        //   699: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   702: pop            
        //   703: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   704: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.EnumCompanionObject"
        //   707: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Enum.Companion"
        //   710: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   713: pop            
        //   714: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   715: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.primitiveFqNames:Ljava/util/HashMap;
        //   718: checkcast       Ljava/util/Map;
        //   721: invokevirtual   java/util/HashMap.putAll:(Ljava/util/Map;)V
        //   724: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   725: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.primitiveWrapperFqNames:Ljava/util/HashMap;
        //   728: checkcast       Ljava/util/Map;
        //   731: invokevirtual   java/util/HashMap.putAll:(Ljava/util/Map;)V
        //   734: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.primitiveFqNames:Ljava/util/HashMap;
        //   737: invokevirtual   java/util/HashMap.values:()Ljava/util/Collection;
        //   740: dup            
        //   741: ldc_w           "<get-values>(...)"
        //   744: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   747: checkcast       Ljava/lang/Iterable;
        //   750: astore_3        /* $this$associateTo$iv */
        //   751: iconst_0       
        //   752: istore          $i$f$associateTo
        //   754: aload_3         /* $this$associateTo$iv */
        //   755: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   760: astore          5
        //   762: aload           5
        //   764: invokeinterface java/util/Iterator.hasNext:()Z
        //   769: ifeq            884
        //   772: aload           5
        //   774: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   779: astore          element$iv
        //   781: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   782: checkcast       Ljava/util/Map;
        //   785: astore          7
        //   787: aload           element$iv
        //   789: checkcast       Ljava/lang/String;
        //   792: astore          kotlinName
        //   794: iconst_0       
        //   795: istore          $i$a$-associateTo-ClassReference$Companion$classFqNames$1$1
        //   797: new             Ljava/lang/StringBuilder;
        //   800: dup            
        //   801: invokespecial   java/lang/StringBuilder.<init>:()V
        //   804: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal."
        //   807: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   810: aload           kotlinName
        //   812: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   815: aload           kotlinName
        //   817: bipush          46
        //   819: aconst_null    
        //   820: iconst_2       
        //   821: aconst_null    
        //   822: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.substringAfterLast$default:(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
        //   825: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   828: ldc_w           "CompanionObject"
        //   831: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   834: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   837: new             Ljava/lang/StringBuilder;
        //   840: dup            
        //   841: invokespecial   java/lang/StringBuilder.<init>:()V
        //   844: aload           kotlinName
        //   846: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   849: ldc_w           ".Companion"
        //   852: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   855: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   858: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/Pair;
        //   861: astore          null
        //   863: aload           7
        //   865: aload           8
        //   867: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   870: aload           8
        //   872: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   875: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   880: pop            
        //   881: goto            762
        //   884: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   885: checkcast       Ljava/util/Map;
        //   888: pop            
        //   889: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.FUNCTION_CLASSES:Ljava/util/Map;
        //   892: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   897: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   902: astore_3       
        //   903: aload_3        
        //   904: invokeinterface java/util/Iterator.hasNext:()Z
        //   909: ifeq            984
        //   912: aload_3        
        //   913: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   918: checkcast       Ljava/util/Map$Entry;
        //   921: astore          4
        //   923: aload           4
        //   925: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   930: checkcast       Ljava/lang/Class;
        //   933: astore          klass
        //   935: aload           4
        //   937: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   942: checkcast       Ljava/lang/Number;
        //   945: invokevirtual   java/lang/Number.intValue:()I
        //   948: istore          arity
        //   950: aload_1         /* $this$classFqNames_u24lambda_u244 */
        //   951: aload           klass
        //   953: invokevirtual   java/lang/Class.getName:()Ljava/lang/String;
        //   956: new             Ljava/lang/StringBuilder;
        //   959: dup            
        //   960: invokespecial   java/lang/StringBuilder.<init>:()V
        //   963: ldc_w           "xyz.jpenilla.announcerplus.lib.kotlin.Function"
        //   966: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   969: iload           arity
        //   971: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   974: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   977: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   980: pop            
        //   981: goto            903
        //   984: nop            
        //   985: aload_0        
        //   986: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.classFqNames:Ljava/util/HashMap;
        //   989: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.classFqNames:Ljava/util/HashMap;
        //   992: checkcast       Ljava/util/Map;
        //   995: astore_0        /* $this$mapValues$iv */
        //   996: iconst_0       
        //   997: istore_1        /* $i$f$mapValues */
        //   998: aload_0         /* $this$mapValues$iv */
        //   999: astore_2       
        //  1000: new             Ljava/util/LinkedHashMap;
        //  1003: dup            
        //  1004: aload_0         /* $this$mapValues$iv */
        //  1005: invokeinterface java/util/Map.size:()I
        //  1010: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //  1013: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //  1016: checkcast       Ljava/util/Map;
        //  1019: astore_3        /* destination$iv$iv */
        //  1020: iconst_0       
        //  1021: istore          $i$f$mapValuesTo
        //  1023: aload_2         /* $this$mapValuesTo$iv$iv */
        //  1024: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //  1029: checkcast       Ljava/lang/Iterable;
        //  1032: astore          $this$associateByTo$iv$iv$iv
        //  1034: iconst_0       
        //  1035: istore          $i$f$associateByTo
        //  1037: aload           $this$associateByTo$iv$iv$iv
        //  1039: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //  1044: astore          7
        //  1046: aload           7
        //  1048: invokeinterface java/util/Iterator.hasNext:()Z
        //  1053: ifeq            1141
        //  1056: aload           7
        //  1058: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //  1063: astore          element$iv$iv$iv
        //  1065: aload_3         /* destination$iv$iv */
        //  1066: aload           element$iv$iv$iv
        //  1068: checkcast       Ljava/util/Map$Entry;
        //  1071: astore          9
        //  1073: astore          10
        //  1075: iconst_0       
        //  1076: istore          $i$a$-associateByTo-MapsKt__MapsKt$mapValuesTo$1$iv$iv
        //  1078: aload           it$iv$iv
        //  1080: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //  1085: aload           10
        //  1087: swap           
        //  1088: aload           element$iv$iv$iv
        //  1090: checkcast       Ljava/util/Map$Entry;
        //  1093: astore          12
        //  1095: astore          16
        //  1097: astore          15
        //  1099: iconst_0       
        //  1100: istore          $i$a$-mapValues-ClassReference$Companion$simpleNames$1
        //  1102: aload           12
        //  1104: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //  1109: checkcast       Ljava/lang/String;
        //  1112: astore          fqName
        //  1114: aload           fqName
        //  1116: bipush          46
        //  1118: aconst_null    
        //  1119: iconst_2       
        //  1120: aconst_null    
        //  1121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/text/StringsKt.substringAfterLast$default:(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;
        //  1124: astore          17
        //  1126: aload           15
        //  1128: aload           16
        //  1130: aload           17
        //  1132: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //  1137: pop            
        //  1138: goto            1046
        //  1141: aload_3         /* destination$iv$iv */
        //  1142: nop            
        //  1143: nop            
        //  1144: putstatic       xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference.simpleNames:Ljava/util/Map;
        //  1147: return         
        //    StackMapTable: 00 09 FF 00 C4 00 07 07 01 0C 01 07 01 0C 07 01 17 01 01 07 01 1D 00 00 FF 00 22 00 09 07 01 0C 01 07 01 0C 07 01 17 01 01 07 01 1D 07 00 05 01 00 01 07 01 17 F9 00 25 FF 01 EC 00 07 07 01 3F 07 01 3F 01 07 01 0C 01 07 01 1D 07 00 05 00 00 FB 00 79 FF 00 12 00 06 07 01 3F 07 01 3F 01 07 01 1D 00 07 00 05 00 00 FB 00 50 FF 00 3D 00 08 07 00 65 01 07 00 65 07 00 65 01 07 01 0C 01 07 01 1D 00 00 FB 00 5E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00012\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0005R&\u0010\u0003\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tj\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n`\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/ClassReference$Companion;", "", "()V", "FUNCTION_CLASSES", "", "Ljava/lang/Class;", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function;", "", "classFqNames", "Ljava/util/HashMap;", "", "Lxyz/jpenilla/announcerplus/lib/kotlin/collections/HashMap;", "primitiveFqNames", "primitiveWrapperFqNames", "simpleNames", "getClassQualifiedName", "jClass", "getClassSimpleName", "isInstance", "", "value", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nClassReference.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassReference.kt\nkotlin/jvm/internal/ClassReference$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,205:1\n1#2:206\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @Nullable
        public final String getClassSimpleName(@NotNull final Class<?> jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String s;
            if (jClass.isAnonymousClass()) {
                s = null;
            }
            else if (jClass.isLocalClass()) {
                final String name = jClass.getSimpleName();
                final Method enclosingMethod = jClass.getEnclosingMethod();
                if (enclosingMethod != null) {
                    final Method method = enclosingMethod;
                    final int n = 0;
                    Intrinsics.checkNotNull(name);
                    if ((s = StringsKt__StringsKt.substringAfter$default(name, method.getName() + '$', null, 2, null)) != null) {
                        return s;
                    }
                }
                final Constructor enclosingConstructor = jClass.getEnclosingConstructor();
                if (enclosingConstructor != null) {
                    final Constructor constructor = enclosingConstructor;
                    final int n2 = 0;
                    Intrinsics.checkNotNull(name);
                    s = StringsKt__StringsKt.substringAfter$default(name, constructor.getName() + '$', null, 2, null);
                }
                else {
                    Intrinsics.checkNotNull(name);
                    s = StringsKt__StringsKt.substringAfter$default(name, '$', null, 2, null);
                }
            }
            else if (jClass.isArray()) {
                final Class componentType = jClass.getComponentType();
                String s2;
                if (componentType.isPrimitive()) {
                    final String str = ClassReference.access$getSimpleNames$cp().get(componentType.getName());
                    s = (s2 = ((str != null) ? (str + "Array") : null));
                }
                else {
                    s = (s2 = null);
                }
                if (s2 == null) {
                    s = "Array";
                }
            }
            else if ((s = ClassReference.access$getSimpleNames$cp().get(jClass.getName())) == null) {
                s = jClass.getSimpleName();
            }
            return s;
        }
        
        @Nullable
        public final String getClassQualifiedName(@NotNull final Class<?> jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            String canonicalName;
            if (jClass.isAnonymousClass()) {
                canonicalName = null;
            }
            else if (jClass.isLocalClass()) {
                canonicalName = null;
            }
            else if (jClass.isArray()) {
                final Class componentType = jClass.getComponentType();
                String s;
                if (componentType.isPrimitive()) {
                    final String str = ClassReference.access$getClassFqNames$cp().get(componentType.getName());
                    canonicalName = (s = ((str != null) ? (str + "Array") : null));
                }
                else {
                    canonicalName = (s = null);
                }
                if (s == null) {
                    canonicalName = "xyz.jpenilla.announcerplus.lib.kotlin.Array";
                }
            }
            else if ((canonicalName = ClassReference.access$getClassFqNames$cp().get(jClass.getName())) == null) {
                canonicalName = jClass.getCanonicalName();
            }
            return canonicalName;
        }
        
        public final boolean isInstance(@Nullable final Object value, @NotNull final Class<?> jClass) {
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            final Map access$getFUNCTION_CLASSES$cp = ClassReference.access$getFUNCTION_CLASSES$cp();
            Intrinsics.checkNotNull(access$getFUNCTION_CLASSES$cp, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
            final Integer n = access$getFUNCTION_CLASSES$cp.get(jClass);
            if (n != null) {
                final int arity = n.intValue();
                final int n2 = 0;
                return TypeIntrinsics.isFunctionOfArity(value, arity);
            }
            final Class objectType = jClass.isPrimitive() ? JvmClassMappingKt.getJavaObjectType((KClass<?>)JvmClassMappingKt.getKotlinClass(jClass)) : jClass;
            return objectType.isInstance(value);
        }
    }
}
