// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nDeclaredMemberIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,66:1\n992#2:67\n1021#2,3:68\n1024#2,3:78\n678#2:81\n708#2,4:82\n1159#2,3:95\n1159#2,3:98\n381#3,7:71\n774#4:86\n865#4,2:87\n1202#4,2:89\n1230#4,4:91\n*S KotlinDebug\n*F\n+ 1 DeclaredMemberIndex.kt\norg/jetbrains/kotlin/load/java/lazy/descriptors/ClassDeclaredMemberIndex\n*L\n52#1:67\n52#1:68,3\n52#1:78,3\n53#1:81\n53#1:82,4\n57#1:95,3\n60#1:98,3\n52#1:71,7\n54#1:86\n54#1:87,2\n54#1:89,2\n54#1:91,4\n*E\n" })
public class ClassDeclaredMemberIndex implements DeclaredMemberIndex
{
    @NotNull
    private final JavaClass jClass;
    @NotNull
    private final Function1<JavaMember, Boolean> memberFilter;
    @NotNull
    private final Function1<JavaMethod, Boolean> methodFilter;
    @NotNull
    private final Map<Name, List<JavaMethod>> methods;
    @NotNull
    private final Map<Name, JavaField> fields;
    @NotNull
    private final Map<Name, JavaRecordComponent> components;
    
    public ClassDeclaredMemberIndex(@NotNull final JavaClass jClass, @NotNull final Function1<? super JavaMember, Boolean> memberFilter) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "jClass"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* memberFilter */
        //     7: ldc             "memberFilter"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: invokespecial   java/lang/Object.<init>:()V
        //    16: aload_0         /* this */
        //    17: aload_1         /* jClass */
        //    18: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    21: aload_0         /* this */
        //    22: aload_2         /* memberFilter */
        //    23: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    26: aload_0         /* this */
        //    27: aload_0         /* this */
        //    28: astore          19
        //    30: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex$$Lambda$0;
        //    33: dup            
        //    34: aload           19
        //    36: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex;)V
        //    39: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    42: aload_0         /* this */
        //    43: aload_0         /* this */
        //    44: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //    47: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getMethods:()Ljava/util/Collection;
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    58: aload_0         /* this */
        //    59: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    62: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.filter:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    65: astore_3       
        //    66: astore          17
        //    68: iconst_0       
        //    69: istore          $i$f$groupBy
        //    71: aload_3         /* $this$groupBy$iv */
        //    72: astore          5
        //    74: new             Ljava/util/LinkedHashMap;
        //    77: dup            
        //    78: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    81: checkcast       Ljava/util/Map;
        //    84: astore          destination$iv$iv
        //    86: iconst_0       
        //    87: istore          $i$f$groupByTo
        //    89: aload           $this$groupByTo$iv$iv
        //    91: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    96: astore          8
        //    98: aload           8
        //   100: invokeinterface java/util/Iterator.hasNext:()Z
        //   105: ifeq            212
        //   108: aload           8
        //   110: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   115: astore          element$iv$iv
        //   117: aload           element$iv$iv
        //   119: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //   122: astore          m
        //   124: iconst_0       
        //   125: istore          $i$a$-groupBy-ClassDeclaredMemberIndex$methods$1
        //   127: aload           m
        //   129: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   134: astore          key$iv$iv
        //   136: aload           destination$iv$iv
        //   138: astore          $this$getOrPut$iv$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$getOrPut
        //   143: aload           $this$getOrPut$iv$iv$iv
        //   145: aload           key$iv$iv
        //   147: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   152: astore          value$iv$iv$iv
        //   154: aload           value$iv$iv$iv
        //   156: ifnonnull       191
        //   159: iconst_0       
        //   160: istore          $i$a$-getOrPut-SequencesKt___SequencesKt$groupByTo$list$1$iv$iv
        //   162: new             Ljava/util/ArrayList;
        //   165: dup            
        //   166: invokespecial   java/util/ArrayList.<init>:()V
        //   169: checkcast       Ljava/util/List;
        //   172: astore          answer$iv$iv$iv
        //   174: aload           $this$getOrPut$iv$iv$iv
        //   176: aload           key$iv$iv
        //   178: aload           answer$iv$iv$iv
        //   180: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   185: pop            
        //   186: aload           answer$iv$iv$iv
        //   188: goto            193
        //   191: aload           value$iv$iv$iv
        //   193: nop            
        //   194: checkcast       Ljava/util/List;
        //   197: astore          list$iv$iv
        //   199: aload           list$iv$iv
        //   201: aload           element$iv$iv
        //   203: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   208: pop            
        //   209: goto            98
        //   212: aload           destination$iv$iv
        //   214: nop            
        //   215: aload           17
        //   217: swap           
        //   218: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methods:Ljava/util/Map;
        //   221: aload_0         /* this */
        //   222: aload_0         /* this */
        //   223: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   226: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getFields:()Ljava/util/Collection;
        //   231: checkcast       Ljava/lang/Iterable;
        //   234: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   237: aload_0         /* this */
        //   238: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   241: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.filter:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //   244: astore_3       
        //   245: astore          17
        //   247: iconst_0       
        //   248: istore          $i$f$associateBy
        //   250: aload_3         /* $this$associateBy$iv */
        //   251: astore          5
        //   253: new             Ljava/util/LinkedHashMap;
        //   256: dup            
        //   257: invokespecial   java/util/LinkedHashMap.<init>:()V
        //   260: checkcast       Ljava/util/Map;
        //   263: astore          destination$iv$iv
        //   265: iconst_0       
        //   266: istore          $i$f$associateByTo
        //   268: aload           $this$associateByTo$iv$iv
        //   270: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //   275: astore          8
        //   277: aload           8
        //   279: invokeinterface java/util/Iterator.hasNext:()Z
        //   284: ifeq            331
        //   287: aload           8
        //   289: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   294: astore          element$iv$iv
        //   296: aload           destination$iv$iv
        //   298: aload           element$iv$iv
        //   300: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //   303: astore          10
        //   305: astore          18
        //   307: iconst_0       
        //   308: istore          $i$a$-associateBy-ClassDeclaredMemberIndex$fields$1
        //   310: aload           m
        //   312: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   317: aload           18
        //   319: swap           
        //   320: aload           element$iv$iv
        //   322: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   327: pop            
        //   328: goto            277
        //   331: aload           destination$iv$iv
        //   333: nop            
        //   334: aload           17
        //   336: swap           
        //   337: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.fields:Ljava/util/Map;
        //   340: aload_0         /* this */
        //   341: aload_0         /* this */
        //   342: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //   345: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getRecordComponents:()Ljava/util/Collection;
        //   350: checkcast       Ljava/lang/Iterable;
        //   353: astore_3       
        //   354: aload_0         /* this */
        //   355: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //   358: astore          4
        //   360: astore          17
        //   362: iconst_0       
        //   363: istore          $i$f$filter
        //   365: aload_3         /* $this$filter$iv */
        //   366: astore          6
        //   368: new             Ljava/util/ArrayList;
        //   371: dup            
        //   372: invokespecial   java/util/ArrayList.<init>:()V
        //   375: checkcast       Ljava/util/Collection;
        //   378: astore          destination$iv$iv
        //   380: iconst_0       
        //   381: istore          $i$f$filterTo
        //   383: aload           $this$filterTo$iv$iv
        //   385: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   390: astore          9
        //   392: aload           9
        //   394: invokeinterface java/util/Iterator.hasNext:()Z
        //   399: ifeq            442
        //   402: aload           9
        //   404: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   409: astore          element$iv$iv
        //   411: aload           predicate$iv
        //   413: aload           element$iv$iv
        //   415: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //   420: checkcast       Ljava/lang/Boolean;
        //   423: invokevirtual   java/lang/Boolean.booleanValue:()Z
        //   426: ifeq            392
        //   429: aload           destination$iv$iv
        //   431: aload           element$iv$iv
        //   433: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   438: pop            
        //   439: goto            392
        //   442: aload           destination$iv$iv
        //   444: checkcast       Ljava/util/List;
        //   447: nop            
        //   448: aload           17
        //   450: swap           
        //   451: checkcast       Ljava/lang/Iterable;
        //   454: astore_3       
        //   455: astore          17
        //   457: iconst_0       
        //   458: istore          $i$f$associateBy
        //   460: aload_3         /* $this$associateBy$iv */
        //   461: bipush          10
        //   463: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   466: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //   469: bipush          16
        //   471: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //   474: istore          capacity$iv
        //   476: aload_3         /* $this$associateBy$iv */
        //   477: astore          6
        //   479: new             Ljava/util/LinkedHashMap;
        //   482: dup            
        //   483: iload           capacity$iv
        //   485: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //   488: checkcast       Ljava/util/Map;
        //   491: astore          destination$iv$iv
        //   493: iconst_0       
        //   494: istore          $i$f$associateByTo
        //   496: aload           $this$associateByTo$iv$iv
        //   498: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   503: astore          9
        //   505: aload           9
        //   507: invokeinterface java/util/Iterator.hasNext:()Z
        //   512: ifeq            559
        //   515: aload           9
        //   517: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   522: astore          element$iv$iv
        //   524: aload           destination$iv$iv
        //   526: aload           element$iv$iv
        //   528: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaRecordComponent;
        //   531: astore          11
        //   533: astore          18
        //   535: iconst_0       
        //   536: istore          $i$a$-associateBy-ClassDeclaredMemberIndex$components$1
        //   538: aload           it
        //   540: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaRecordComponent.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //   545: aload           18
        //   547: swap           
        //   548: aload           element$iv$iv
        //   550: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   555: pop            
        //   556: goto            505
        //   559: aload           destination$iv$iv
        //   561: nop            
        //   562: aload           17
        //   564: swap           
        //   565: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.components:Ljava/util/Map;
        //   568: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMember;Ljava/lang/Boolean;>;)V
        //    StackMapTable: 00 0A FF 00 62 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 07 00 53 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 5C 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 07 00 53 07 00 04 00 00 00 00 00 07 00 04 00 07 00 02 00 00 FF 00 01 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 07 00 53 07 00 04 00 00 00 00 00 00 00 07 00 02 00 01 07 00 04 FF 00 12 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 40 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 07 00 53 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 35 00 12 07 00 02 00 00 00 00 00 07 00 4B 00 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3C 00 12 00 00 00 00 07 00 84 00 00 07 00 81 00 07 00 53 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 31 00 12 00 00 00 00 00 00 00 07 00 81 00 00 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 3E 00 12 00 00 00 00 00 00 00 07 00 4B 00 07 00 53 00 00 00 00 00 00 00 07 00 02 00 00 FF 00 35 00 12 00 00 00 00 00 00 00 07 00 4B 00 00 00 00 00 00 00 00 00 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Collection<JavaMethod> findMethodsByName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final List list = this.methods.get(name);
        return (list != null) ? list : ((Collection)CollectionsKt__CollectionsKt.emptyList());
    }
    
    @NotNull
    @Override
    public Set<Name> getMethodNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getMethods:()Ljava/util/Collection;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    15: aload_0         /* this */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.methodFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    19: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.filter:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    22: astore_1       
        //    23: new             Ljava/util/LinkedHashSet;
        //    26: dup            
        //    27: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    30: checkcast       Ljava/util/Set;
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore_2       
        //    37: nop            
        //    38: iconst_0       
        //    39: istore_3        /* $i$f$mapTo */
        //    40: aload_1         /* $this$mapTo$iv */
        //    41: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    46: astore          4
        //    48: aload           4
        //    50: invokeinterface java/util/Iterator.hasNext:()Z
        //    55: ifeq            99
        //    58: aload           4
        //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    65: astore          item$iv
        //    67: aload_2         /* destination$iv */
        //    68: aload           item$iv
        //    70: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod;
        //    73: astore          6
        //    75: astore          8
        //    77: iconst_0       
        //    78: istore          $i$a$-mapTo-ClassDeclaredMemberIndex$getMethodNames$1
        //    80: aload           p0
        //    82: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaMethod.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    87: aload           8
        //    89: swap           
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            48
        //    99: aload_2         /* destination$iv */
        //   100: checkcast       Ljava/util/Set;
        //   103: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 30 00 05 00 00 07 00 81 00 07 00 53 00 00 F9 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public JavaField findFieldByName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.fields.get(name);
    }
    
    @NotNull
    @Override
    public Set<Name> getFieldNames() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.jClass:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass;
        //     4: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaClass.getFields:()Ljava/util/Collection;
        //     9: checkcast       Ljava/lang/Iterable;
        //    12: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.asSequence:(Ljava/lang/Iterable;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    15: aload_0         /* this */
        //    16: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/lazy/descriptors/ClassDeclaredMemberIndex.memberFilter:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    19: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/sequences/SequencesKt.filter:(Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)Lxyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence;
        //    22: astore_1       
        //    23: new             Ljava/util/LinkedHashSet;
        //    26: dup            
        //    27: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    30: checkcast       Ljava/util/Set;
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore_2       
        //    37: nop            
        //    38: iconst_0       
        //    39: istore_3        /* $i$f$mapTo */
        //    40: aload_1         /* $this$mapTo$iv */
        //    41: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/sequences/Sequence.iterator:()Ljava/util/Iterator;
        //    46: astore          4
        //    48: aload           4
        //    50: invokeinterface java/util/Iterator.hasNext:()Z
        //    55: ifeq            99
        //    58: aload           4
        //    60: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    65: astore          item$iv
        //    67: aload_2         /* destination$iv */
        //    68: aload           item$iv
        //    70: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField;
        //    73: astore          6
        //    75: astore          8
        //    77: iconst_0       
        //    78: istore          $i$a$-mapTo-ClassDeclaredMemberIndex$getFieldNames$1
        //    80: aload           p0
        //    82: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/structure/JavaField.getName:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;
        //    87: aload           8
        //    89: swap           
        //    90: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    95: pop            
        //    96: goto            48
        //    99: aload_2         /* destination$iv */
        //   100: checkcast       Ljava/util/Set;
        //   103: areturn        
        //    Signature:
        //  ()Ljava/util/Set<Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/Name;>;
        //    StackMapTable: 00 02 FF 00 30 00 05 00 00 07 00 81 00 07 00 53 00 00 F9 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public Set<Name> getRecordComponentNames() {
        return this.components.keySet();
    }
    
    @Nullable
    @Override
    public JavaRecordComponent findRecordComponentByName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.components.get(name);
    }
    
    private static final boolean methodFilter$lambda$0(final ClassDeclaredMemberIndex this$0, final JavaMethod m) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(m, "m");
        return this$0.memberFilter.invoke(m) && !JavaLoadingKt.isObjectMethodInInterface(m);
    }
}
