// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nProtoBasedClassDataFinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n1202#2,2:44\n1230#2,4:46\n*S KotlinDebug\n*F\n+ 1 ProtoBasedClassDataFinder.kt\norg/jetbrains/kotlin/serialization/deserialization/ProtoBasedClassDataFinder\n*L\n32#1:44,2\n32#1:46,4\n*E\n" })
public final class ProtoBasedClassDataFinder implements ClassDataFinder
{
    @NotNull
    private final NameResolver nameResolver;
    @NotNull
    private final BinaryVersion metadataVersion;
    @NotNull
    private final Function1<ClassId, SourceElement> classSource;
    @NotNull
    private final Map<ClassId, ProtoBuf.Class> classIdToProto;
    
    public ProtoBasedClassDataFinder(@NotNull final ProtoBuf.PackageFragment proto, @NotNull final NameResolver nameResolver, @NotNull final BinaryVersion metadataVersion, @NotNull final Function1<? super ClassId, ? extends SourceElement> classSource) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc             "nameResolver"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* metadataVersion */
        //    13: ldc             "metadataVersion"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           classSource
        //    20: ldc             "classSource"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload_0         /* this */
        //    26: invokespecial   java/lang/Object.<init>:()V
        //    29: aload_0         /* this */
        //    30: aload_2         /* nameResolver */
        //    31: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.nameResolver:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //    34: aload_0         /* this */
        //    35: aload_3         /* metadataVersion */
        //    36: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.metadataVersion:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;
        //    39: aload_0         /* this */
        //    40: aload           classSource
        //    42: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.classSource:Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;
        //    45: aload_0         /* this */
        //    46: aload_1         /* proto */
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment.getClass_List:()Ljava/util/List;
        //    50: dup            
        //    51: ldc             "getClass_List(...)"
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    56: checkcast       Ljava/lang/Iterable;
        //    59: astore          5
        //    61: astore          15
        //    63: iconst_0       
        //    64: istore          $i$f$associateBy
        //    66: aload           $this$associateBy$iv
        //    68: bipush          10
        //    70: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    73: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/MapsKt.mapCapacity:(I)I
        //    76: bipush          16
        //    78: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/ranges/RangesKt.coerceAtLeast:(II)I
        //    81: istore          capacity$iv
        //    83: aload           $this$associateBy$iv
        //    85: astore          8
        //    87: new             Ljava/util/LinkedHashMap;
        //    90: dup            
        //    91: iload           capacity$iv
        //    93: invokespecial   java/util/LinkedHashMap.<init>:(I)V
        //    96: checkcast       Ljava/util/Map;
        //    99: astore          destination$iv$iv
        //   101: iconst_0       
        //   102: istore          $i$f$associateByTo
        //   104: aload           $this$associateByTo$iv$iv
        //   106: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   111: astore          11
        //   113: aload           11
        //   115: invokeinterface java/util/Iterator.hasNext:()Z
        //   120: ifeq            172
        //   123: aload           11
        //   125: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   130: astore          element$iv$iv
        //   132: aload           destination$iv$iv
        //   134: aload           element$iv$iv
        //   136: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //   139: astore          13
        //   141: astore          16
        //   143: iconst_0       
        //   144: istore          $i$a$-associateBy-ProtoBasedClassDataFinder$classIdToProto$1
        //   146: aload_0         /* this */
        //   147: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.nameResolver:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   150: aload           klass
        //   152: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getFqName:()I
        //   155: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/NameResolverUtilKt.getClassId:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;I)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;
        //   158: aload           16
        //   160: swap           
        //   161: aload           element$iv$iv
        //   163: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   168: pop            
        //   169: goto            113
        //   172: aload           destination$iv$iv
        //   174: nop            
        //   175: aload           15
        //   177: swap           
        //   178: putfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoBasedClassDataFinder.classIdToProto:Ljava/util/Map;
        //   181: return         
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$PackageFragment;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/BinaryVersion;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1<-Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/name/ClassId;+Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/SourceElement;>;)V
        //    StackMapTable: 00 02 FF 00 71 00 10 07 00 02 00 00 00 00 00 00 00 00 07 00 58 00 07 00 5E 00 00 00 07 00 02 00 00 FF 00 3A 00 10 00 00 00 00 00 00 00 00 00 07 00 58 00 00 00 00 00 07 00 02 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public final Collection<ClassId> getAllClassIds() {
        return this.classIdToProto.keySet();
    }
    
    @Nullable
    @Override
    public ClassData findClassData(@NotNull final ClassId classId) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        final ProtoBuf.Class class1 = this.classIdToProto.get(classId);
        if (class1 == null) {
            return null;
        }
        final ProtoBuf.Class classProto = class1;
        return new ClassData(this.nameResolver, classProto, this.metadataVersion, this.classSource.invoke(classId));
    }
}
