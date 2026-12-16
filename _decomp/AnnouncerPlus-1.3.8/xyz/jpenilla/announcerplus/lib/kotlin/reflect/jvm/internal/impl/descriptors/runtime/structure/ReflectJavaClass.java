// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import java.lang.reflect.Modifier;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.lang.reflect.Method;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.sequences.Sequence;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;

@SourceDebugExtension({ "SMAP\nReflectJavaClass.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,209:1\n183#2,2:210\n1#3:212\n1557#4:213\n1628#4,3:214\n11102#5:217\n11437#5,3:218\n11102#5:221\n11437#5,3:222\n11102#5:225\n11437#5,3:226\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClass.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClass\n*L\n51#1:210,2\n64#1:213\n64#1:214,3\n118#1:217\n118#1:218,3\n131#1:221\n131#1:222,3\n138#1:225\n138#1:226,3\n*E\n" })
public final class ReflectJavaClass extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaClass
{
    @NotNull
    private final Class<?> klass;
    
    public ReflectJavaClass(@NotNull final Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.klass = klass;
    }
    
    @NotNull
    @Override
    public Class<?> getElement() {
        return this.klass;
    }
    
    @Override
    public int getModifiers() {
        return this.klass.getModifiers();
    }
    
    @NotNull
    @Override
    public List<Name> getInnerClassNames() {
        final Class<?>[] declaredClasses = this.klass.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        return (List<Name>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.mapNotNull((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence((? extends T[])declaredClasses), (Function1<? super Object, Boolean>)ReflectJavaClass$$Lambda$0.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$$Lambda$1.INSTANCE));
    }
    
    @NotNull
    @Override
    public FqName getFqName() {
        return ReflectClassUtilKt.getClassId(this.klass).asSingleFqName();
    }
    
    @Nullable
    @Override
    public ReflectJavaClass getOuterClass() {
        final Class<?> declaringClass = this.klass.getDeclaringClass();
        ReflectJavaClass reflectJavaClass;
        if (declaringClass != null) {
            final Class p0 = declaringClass;
            final int n = 0;
            reflectJavaClass = new ReflectJavaClass(p0);
        }
        else {
            reflectJavaClass = null;
        }
        return reflectJavaClass;
    }
    
    @NotNull
    @Override
    public Collection<JavaClassifierType> getSupertypes() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     4: ldc             Ljava/lang/Object;.class
        //     6: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //     9: ifeq            19
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    15: checkcast       Ljava/util/Collection;
        //    18: areturn        
        //    19: new             Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder;
        //    22: dup            
        //    23: iconst_2       
        //    24: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.<init>:(I)V
        //    27: astore_1       
        //    28: aload_1        
        //    29: aload_0         /* this */
        //    30: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //    33: invokevirtual   java/lang/Class.getGenericSuperclass:()Ljava/lang/reflect/Type;
        //    36: dup            
        //    37: ifnonnull       46
        //    40: pop            
        //    41: ldc             Ljava/lang/Object;.class
        //    43: checkcast       Ljava/lang/reflect/Type;
        //    46: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.add:(Ljava/lang/Object;)V
        //    49: aload_1        
        //    50: aload_0         /* this */
        //    51: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //    54: invokevirtual   java/lang/Class.getGenericInterfaces:()[Ljava/lang/reflect/Type;
        //    57: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.addSpread:(Ljava/lang/Object;)V
        //    60: aload_1        
        //    61: aload_1        
        //    62: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.size:()I
        //    65: anewarray       Ljava/lang/reflect/Type;
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/SpreadBuilder.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //    71: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOf:([Ljava/lang/Object;)Ljava/util/List;
        //    74: checkcast       Ljava/lang/Iterable;
        //    77: astore_1        /* $this$map$iv */
        //    78: iconst_0       
        //    79: istore_2        /* $i$f$map */
        //    80: aload_1         /* $this$map$iv */
        //    81: astore_3       
        //    82: new             Ljava/util/ArrayList;
        //    85: dup            
        //    86: aload_1         /* $this$map$iv */
        //    87: bipush          10
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    92: invokespecial   java/util/ArrayList.<init>:(I)V
        //    95: checkcast       Ljava/util/Collection;
        //    98: astore          destination$iv$iv
        //   100: iconst_0       
        //   101: istore          $i$f$mapTo
        //   103: aload_3         /* $this$mapTo$iv$iv */
        //   104: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   109: astore          6
        //   111: aload           6
        //   113: invokeinterface java/util/Iterator.hasNext:()Z
        //   118: ifeq            165
        //   121: aload           6
        //   123: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   128: astore          item$iv$iv
        //   130: aload           destination$iv$iv
        //   132: aload           item$iv$iv
        //   134: checkcast       Ljava/lang/reflect/Type;
        //   137: astore          8
        //   139: astore          10
        //   141: iconst_0       
        //   142: istore          $i$a$-map-ReflectJavaClass$supertypes$1
        //   144: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;
        //   147: dup            
        //   148: aload           p0
        //   150: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.<init>:(Ljava/lang/reflect/Type;)V
        //   153: aload           10
        //   155: swap           
        //   156: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   161: pop            
        //   162: goto            111
        //   165: aload           destination$iv$iv
        //   167: checkcast       Ljava/util/List;
        //   170: nop            
        //   171: checkcast       Ljava/util/Collection;
        //   174: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;>;
        //    StackMapTable: 00 04 13 FF 00 1A 00 02 07 00 02 07 00 8C 00 02 07 00 8C 07 00 95 FF 00 40 00 07 00 00 00 00 07 00 8A 00 07 00 BA 00 00 F9 00 35
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<ReflectJavaMethod> getMethods() {
        final Method[] declaredMethods = this.klass.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        return (List<ReflectJavaMethod>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filter((Sequence<?>)ArraysKt___ArraysKt.asSequence((Object[])declaredMethods), (Function1<? super Object, Boolean>)new ReflectJavaClass$$Lambda$2(this)), (Function1<? super Object, ?>)ReflectJavaClass$methods.ReflectJavaClass$methods$2.INSTANCE));
    }
    
    private final boolean isEnumValuesOrValueOf(final Method method) {
        final String name = method.getName();
        boolean b;
        if (Intrinsics.areEqual(name, "values")) {
            final Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            b = (parameterTypes.length == 0);
        }
        else {
            b = (Intrinsics.areEqual(name, "valueOf") && Arrays.equals(method.getParameterTypes(), new Class[] { String.class }));
        }
        return b;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaField> getFields() {
        final Field[] declaredFields = this.klass.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return (List<ReflectJavaField>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence((? extends T[])declaredFields), (Function1<? super Object, Boolean>)ReflectJavaClass$fields.ReflectJavaClass$fields$1.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$fields.ReflectJavaClass$fields$2.INSTANCE));
    }
    
    @NotNull
    @Override
    public List<ReflectJavaConstructor> getConstructors() {
        final Constructor<?>[] declaredConstructors = this.klass.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        return (List<ReflectJavaConstructor>)SequencesKt___SequencesKt.toList((Sequence<?>)SequencesKt___SequencesKt.map((Sequence<?>)SequencesKt___SequencesKt.filterNot((Sequence<?>)ArraysKt___ArraysKt.asSequence((? extends T[])declaredConstructors), (Function1<? super Object, Boolean>)ReflectJavaClass$constructors.ReflectJavaClass$constructors$1.INSTANCE), (Function1<? super Object, ?>)ReflectJavaClass$constructors.ReflectJavaClass$constructors$2.INSTANCE));
    }
    
    @Override
    public boolean hasDefaultConstructor() {
        return false;
    }
    
    @Nullable
    @Override
    public LightClassOriginKind getLightClassOriginKind() {
        return null;
    }
    
    @NotNull
    @Override
    public Name getName() {
        Name name2;
        if (this.klass.isAnonymousClass()) {
            final String name = this.klass.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            final Name identifier = Name.identifier(StringsKt__StringsKt.substringAfterLast$default(name, ".", null, 2, null));
            Intrinsics.checkNotNull(identifier);
            name2 = identifier;
        }
        else {
            final Name identifier2 = Name.identifier(this.klass.getSimpleName());
            Intrinsics.checkNotNull(identifier2);
            name2 = identifier2;
        }
        return name2;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     4: invokevirtual   java/lang/Class.getTypeParameters:()[Ljava/lang/reflect/TypeVariable;
        //     7: dup            
        //     8: ldc_w           "getTypeParameters(...)"
        //    11: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: checkcast       [Ljava/lang/Object;
        //    17: astore_1        /* $this$map$iv */
        //    18: iconst_0       
        //    19: istore_2        /* $i$f$map */
        //    20: aload_1         /* $this$map$iv */
        //    21: astore_3       
        //    22: new             Ljava/util/ArrayList;
        //    25: dup            
        //    26: aload_1         /* $this$map$iv */
        //    27: arraylength    
        //    28: invokespecial   java/util/ArrayList.<init>:(I)V
        //    31: checkcast       Ljava/util/Collection;
        //    34: astore          destination$iv$iv
        //    36: iconst_0       
        //    37: istore          $i$f$mapTo
        //    39: iconst_0       
        //    40: istore          6
        //    42: aload_3         /* $this$mapTo$iv$iv */
        //    43: arraylength    
        //    44: istore          7
        //    46: iload           6
        //    48: iload           7
        //    50: if_icmpge       97
        //    53: aload_3         /* $this$mapTo$iv$iv */
        //    54: iload           6
        //    56: aaload         
        //    57: astore          item$iv$iv
        //    59: aload           destination$iv$iv
        //    61: aload           item$iv$iv
        //    63: checkcast       Ljava/lang/reflect/TypeVariable;
        //    66: astore          9
        //    68: astore          11
        //    70: iconst_0       
        //    71: istore          $i$a$-map-ReflectJavaClass$typeParameters$1
        //    73: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter;
        //    76: dup            
        //    77: aload           p0
        //    79: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter.<init>:(Ljava/lang/reflect/TypeVariable;)V
        //    82: aload           11
        //    84: swap           
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: iinc            6, 1
        //    94: goto            46
        //    97: aload           destination$iv$iv
        //    99: checkcast       Ljava/util/List;
        //   102: nop            
        //   103: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaTypeParameter;>;
        //    StackMapTable: 00 02 FF 00 2E 00 08 00 00 00 07 00 44 07 00 8A 00 01 01 00 00 FF 00 32 00 05 00 00 00 00 07 00 8A 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isInterface() {
        return this.klass.isInterface();
    }
    
    @Override
    public boolean isAnnotationType() {
        return this.klass.isAnnotation();
    }
    
    @Override
    public boolean isEnum() {
        return this.klass.isEnum();
    }
    
    @Override
    public boolean isRecord() {
        final Boolean loadIsRecord = Java16SealedRecordLoader.INSTANCE.loadIsRecord(this.klass);
        return loadIsRecord != null && loadIsRecord;
    }
    
    @NotNull
    @Override
    public Collection<JavaRecordComponent> getRecordComponents() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java16SealedRecordLoader.loadGetRecordComponents:(Ljava/lang/Class;)[Ljava/lang/Object;
        //    10: dup            
        //    11: ifnonnull       19
        //    14: pop            
        //    15: iconst_0       
        //    16: anewarray       Ljava/lang/Object;
        //    19: astore_1        /* $this$map$iv */
        //    20: iconst_0       
        //    21: istore_2        /* $i$f$map */
        //    22: aload_1         /* $this$map$iv */
        //    23: astore_3       
        //    24: new             Ljava/util/ArrayList;
        //    27: dup            
        //    28: aload_1         /* $this$map$iv */
        //    29: arraylength    
        //    30: invokespecial   java/util/ArrayList.<init>:(I)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore          destination$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$mapTo
        //    41: iconst_0       
        //    42: istore          6
        //    44: aload_3         /* $this$mapTo$iv$iv */
        //    45: arraylength    
        //    46: istore          7
        //    48: iload           6
        //    50: iload           7
        //    52: if_icmpge       96
        //    55: aload_3         /* $this$mapTo$iv$iv */
        //    56: iload           6
        //    58: aaload         
        //    59: astore          item$iv$iv
        //    61: aload           destination$iv$iv
        //    63: aload           item$iv$iv
        //    65: astore          9
        //    67: astore          11
        //    69: iconst_0       
        //    70: istore          $i$a$-map-ReflectJavaClass$recordComponents$1
        //    72: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaRecordComponent;
        //    75: dup            
        //    76: aload           p0
        //    78: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaRecordComponent.<init>:(Ljava/lang/Object;)V
        //    81: aload           11
        //    83: swap           
        //    84: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    89: pop            
        //    90: iinc            6, 1
        //    93: goto            48
        //    96: aload           destination$iv$iv
        //    98: checkcast       Ljava/util/List;
        //   101: nop            
        //   102: checkcast       Ljava/util/Collection;
        //   105: areturn        
        //    Signature:
        //  ()Ljava/util/Collection<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaRecordComponent;>;
        //    StackMapTable: 00 03 FF 00 13 00 00 00 01 07 00 44 FF 00 1C 00 08 00 00 00 07 00 44 07 00 8A 00 01 01 00 00 FF 00 2F 00 05 00 00 00 00 07 00 8A 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean isSealed() {
        final Boolean loadIsSealed = Java16SealedRecordLoader.INSTANCE.loadIsSealed(this.klass);
        return loadIsSealed != null && loadIsSealed;
    }
    
    @NotNull
    @Override
    public Sequence<JavaClassifierType> getPermittedTypes() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* this */
        //     4: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClass.klass:Ljava/lang/Class;
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/Java16SealedRecordLoader.loadGetPermittedSubclasses:(Ljava/lang/Class;)[Ljava/lang/Class;
        //    10: astore_1       
        //    11: aload_1        
        //    12: ifnull          121
        //    15: aload_1        
        //    16: astore_2       
        //    17: nop            
        //    18: iconst_0       
        //    19: istore_3        /* $i$f$map */
        //    20: aload_2         /* $this$map$iv */
        //    21: astore          4
        //    23: new             Ljava/util/ArrayList;
        //    26: dup            
        //    27: aload_2         /* $this$map$iv */
        //    28: arraylength    
        //    29: invokespecial   java/util/ArrayList.<init>:(I)V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore          destination$iv$iv
        //    37: iconst_0       
        //    38: istore          $i$f$mapTo
        //    40: iconst_0       
        //    41: istore          7
        //    43: aload           $this$mapTo$iv$iv
        //    45: arraylength    
        //    46: istore          8
        //    48: iload           7
        //    50: iload           8
        //    52: if_icmpge       100
        //    55: aload           $this$mapTo$iv$iv
        //    57: iload           7
        //    59: aaload         
        //    60: astore          item$iv$iv
        //    62: aload           destination$iv$iv
        //    64: aload           item$iv$iv
        //    66: checkcast       Ljava/lang/reflect/Type;
        //    69: astore          10
        //    71: astore          12
        //    73: iconst_0       
        //    74: istore          $i$a$-map-ReflectJavaClass$permittedTypes$1
        //    76: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType;
        //    79: dup            
        //    80: aload           p0
        //    82: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/runtime/structure/ReflectJavaClassifierType.<init>:(Ljava/lang/reflect/Type;)V
        //    85: aload           12
        //    87: swap           
        //    88: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    93: pop            
        //    94: iinc            7, 1
        //    97: goto            48
        //   100: aload           destination$iv$iv
        //   102: checkcast       Ljava/util/List;
        //   105: nop            
        //   106: checkcast       Ljava/lang/Iterable;
        //   109: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   112: astore_2       
        //   113: aload_2        
        //   114: ifnull          121
        //   117: aload_2        
        //   118: goto            124
        //   121: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.emptySequence:()Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   124: areturn        
        //    Signature:
        //  ()Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClassifierType;>;
        //    StackMapTable: 00 04 FF 00 30 00 09 00 00 00 00 07 01 85 07 00 8A 00 01 01 00 00 FF 00 33 00 06 00 00 00 00 00 07 00 8A 00 00 FF 00 14 00 00 00 00 42 07 01 8D
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof ReflectJavaClass && Intrinsics.areEqual(this.klass, ((ReflectJavaClass)other).klass);
    }
    
    @Override
    public int hashCode() {
        return this.klass.hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getClass().getName() + ": " + this.klass;
    }
    
    private static final boolean _get_innerClassNames_$lambda$0(final Class it) {
        final String simpleName = it.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }
    
    private static final Name _get_innerClassNames_$lambda$2(final Class it) {
        String p0 = it.getSimpleName();
        final int n = 0;
        final String s = Name.isValidIdentifier(p0) ? p0 : null;
        Name identifier;
        if (s != null) {
            p0 = s;
            final int n2 = 0;
            identifier = Name.identifier(p0);
        }
        else {
            identifier = null;
        }
        return identifier;
    }
    
    private static final boolean _get_methods_$lambda$7(final ReflectJavaClass this$0, final Method method) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        boolean b;
        if (method.isSynthetic()) {
            b = false;
        }
        else if (this$0.isEnum()) {
            Intrinsics.checkNotNull(method);
            b = !this$0.isEnumValuesOrValueOf(method);
        }
        else {
            b = true;
        }
        return b;
    }
    
    @NotNull
    @Override
    public List<ReflectJavaAnnotation> getAnnotations() {
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            final Object o;
            if (declaredAnnotations != null && (o = ReflectJavaAnnotationOwnerKt.getAnnotations(declaredAnnotations)) != null) {
                return (List<ReflectJavaAnnotation>)o;
            }
        }
        Object o = CollectionsKt__CollectionsKt.emptyList();
        return (List<ReflectJavaAnnotation>)o;
    }
    
    @Nullable
    @Override
    public ReflectJavaAnnotation findAnnotation(final FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        final AnnotatedElement element = this.getElement();
        if (element != null) {
            final Annotation[] declaredAnnotations = element.getDeclaredAnnotations();
            if (declaredAnnotations != null) {
                return ReflectJavaAnnotationOwnerKt.findAnnotation(declaredAnnotations, fqName);
            }
        }
        return null;
    }
    
    @Override
    public boolean isDeprecatedInJavaDoc() {
        return false;
    }
    
    @Override
    public boolean isAbstract() {
        return Modifier.isAbstract(this.getModifiers());
    }
    
    @Override
    public boolean isStatic() {
        return Modifier.isStatic(this.getModifiers());
    }
    
    @Override
    public boolean isFinal() {
        return Modifier.isFinal(this.getModifiers());
    }
    
    @NotNull
    @Override
    public Visibility getVisibility() {
        final int modifiers = this.getModifiers();
        final int n = 0;
        return Modifier.isPublic(modifiers) ? Visibilities.Public.INSTANCE : (Modifier.isPrivate(modifiers) ? Visibilities.Private.INSTANCE : (Modifier.isProtected(modifiers) ? (Modifier.isStatic(modifiers) ? JavaVisibilities.ProtectedStaticVisibility.INSTANCE : ((Visibility)JavaVisibilities.ProtectedAndPackage.INSTANCE)) : JavaVisibilities.PackageVisibility.INSTANCE));
    }
}
