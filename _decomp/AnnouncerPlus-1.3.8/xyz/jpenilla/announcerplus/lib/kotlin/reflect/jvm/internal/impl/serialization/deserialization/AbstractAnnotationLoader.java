// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nAbstractAnnotationLoader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractAnnotationLoader.kt\norg/jetbrains/kotlin/serialization/deserialization/AbstractAnnotationLoader\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1557#2:105\n1628#2,3:106\n1557#2:109\n1628#2,3:110\n1557#2:114\n1628#2,3:115\n1557#2:118\n1628#2,3:119\n1557#2:122\n1628#2,3:123\n1557#2:126\n1628#2,3:127\n1557#2:130\n1628#2,3:131\n1557#2:134\n1628#2,3:135\n1557#2:138\n1628#2,3:139\n1#3:113\n*S KotlinDebug\n*F\n+ 1 AbstractAnnotationLoader.kt\norg/jetbrains/kotlin/serialization/deserialization/AbstractAnnotationLoader\n*L\n18#1:105\n18#1:106,3\n37#1:109\n37#1:110,3\n44#1:114\n44#1:115,3\n51#1:118\n51#1:119,3\n58#1:122\n58#1:123,3\n71#1:126\n71#1:127,3\n91#1:130\n91#1:131,3\n97#1:134\n97#1:135,3\n101#1:138\n101#1:139,3\n*E\n" })
public abstract class AbstractAnnotationLoader<A> implements AnnotationLoader<A>
{
    @NotNull
    private final SerializerExtensionProtocol protocol;
    
    public AbstractAnnotationLoader(@NotNull final SerializerExtensionProtocol protocol) {
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        this.protocol = protocol;
    }
    
    @NotNull
    protected final SerializerExtensionProtocol getProtocol() {
        return this.protocol;
    }
    
    @NotNull
    @Override
    public List<A> loadClassAnnotations(@NotNull final ProtoContainer.Class container) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* container */
        //     7: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class.getClassProto:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class;
        //    10: aload_0         /* this */
        //    11: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    14: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getClassAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Class.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    20: checkcast       Ljava/util/List;
        //    23: dup            
        //    24: ifnonnull       31
        //    27: pop            
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    31: astore_2        /* annotations */
        //    32: aload_2         /* annotations */
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore_3        /* $this$map$iv */
        //    37: iconst_0       
        //    38: istore          $i$f$map
        //    40: aload_3         /* $this$map$iv */
        //    41: astore          5
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: aload_3         /* $this$map$iv */
        //    48: bipush          10
        //    50: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    53: invokespecial   java/util/ArrayList.<init>:(I)V
        //    56: checkcast       Ljava/util/Collection;
        //    59: astore          destination$iv$iv
        //    61: iconst_0       
        //    62: istore          $i$f$mapTo
        //    64: aload           $this$mapTo$iv$iv
        //    66: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    71: astore          8
        //    73: aload           8
        //    75: invokeinterface java/util/Iterator.hasNext:()Z
        //    80: ifeq            128
        //    83: aload           8
        //    85: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    90: astore          item$iv$iv
        //    92: aload           destination$iv$iv
        //    94: aload           item$iv$iv
        //    96: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //    99: astore          10
        //   101: astore          12
        //   103: iconst_0       
        //   104: istore          $i$a$-map-AbstractAnnotationLoader$loadClassAnnotations$1
        //   106: aload_0         /* this */
        //   107: aload           proto
        //   109: aload_1         /* container */
        //   110: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   116: aload           12
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            73
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer$Class;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 03 5F 07 00 5E FF 00 29 00 09 07 00 02 07 00 32 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 07 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadCallableAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* kind */
        //    13: ldc             "kind"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* proto */
        //    19: astore          5
        //    21: aload           5
        //    23: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    26: ifeq            49
        //    29: aload_2         /* proto */
        //    30: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor;
        //    33: aload_0         /* this */
        //    34: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    37: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getConstructorAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    40: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    43: checkcast       Ljava/util/List;
        //    46: goto            223
        //    49: aload           5
        //    51: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    54: ifeq            77
        //    57: aload_2         /* proto */
        //    58: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    61: aload_0         /* this */
        //    62: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    65: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getFunctionAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    68: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    71: checkcast       Ljava/util/List;
        //    74: goto            223
        //    77: aload           5
        //    79: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //    82: ifeq            193
        //    85: aload_3         /* kind */
        //    86: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader$WhenMappings.$EnumSwitchMapping$0:[I
        //    89: swap           
        //    90: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.ordinal:()I
        //    93: iaload         
        //    94: tableswitch {
        //                2: 120
        //                3: 140
        //                4: 160
        //          default: 180
        //        }
        //   120: aload_2         /* proto */
        //   121: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   124: aload_0         /* this */
        //   125: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   128: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   131: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   134: checkcast       Ljava/util/List;
        //   137: goto            223
        //   140: aload_2         /* proto */
        //   141: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   144: aload_0         /* this */
        //   145: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   148: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyGetterAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   151: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   154: checkcast       Ljava/util/List;
        //   157: goto            223
        //   160: aload_2         /* proto */
        //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   164: aload_0         /* this */
        //   165: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   168: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertySetterAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   171: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   174: checkcast       Ljava/util/List;
        //   177: goto            223
        //   180: new             Ljava/lang/IllegalStateException;
        //   183: dup            
        //   184: ldc             "Unsupported callable kind with property proto"
        //   186: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   189: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   192: athrow         
        //   193: new             Ljava/lang/IllegalStateException;
        //   196: dup            
        //   197: new             Ljava/lang/StringBuilder;
        //   200: dup            
        //   201: invokespecial   java/lang/StringBuilder.<init>:()V
        //   204: ldc             "Unknown message: "
        //   206: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   209: aload_2         /* proto */
        //   210: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   213: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   216: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   219: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   222: athrow         
        //   223: dup            
        //   224: ifnonnull       231
        //   227: pop            
        //   228: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   231: astore          annotations
        //   233: aload           annotations
        //   235: checkcast       Ljava/lang/Iterable;
        //   238: astore          $this$map$iv
        //   240: iconst_0       
        //   241: istore          $i$f$map
        //   243: aload           $this$map$iv
        //   245: astore          7
        //   247: new             Ljava/util/ArrayList;
        //   250: dup            
        //   251: aload           $this$map$iv
        //   253: bipush          10
        //   255: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   258: invokespecial   java/util/ArrayList.<init>:(I)V
        //   261: checkcast       Ljava/util/Collection;
        //   264: astore          destination$iv$iv
        //   266: iconst_0       
        //   267: istore          $i$f$mapTo
        //   269: aload           $this$mapTo$iv$iv
        //   271: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   276: astore          10
        //   278: aload           10
        //   280: invokeinterface java/util/Iterator.hasNext:()Z
        //   285: ifeq            333
        //   288: aload           10
        //   290: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   295: astore          item$iv$iv
        //   297: aload           destination$iv$iv
        //   299: aload           item$iv$iv
        //   301: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   304: astore          12
        //   306: astore          14
        //   308: iconst_0       
        //   309: istore          $i$a$-map-AbstractAnnotationLoader$loadCallableAnnotations$1
        //   311: aload_0         /* this */
        //   312: aload           annotationProto
        //   314: aload_1         /* container */
        //   315: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   318: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   321: aload           14
        //   323: swap           
        //   324: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   329: pop            
        //   330: goto            278
        //   333: aload           destination$iv$iv
        //   335: checkcast       Ljava/util/List;
        //   338: nop            
        //   339: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 0B FD 00 31 00 07 00 A7 1B F8 00 2A 13 13 F8 00 13 FE 00 0C 00 00 07 00 A7 FF 00 1D 00 02 07 00 02 07 00 34 00 01 07 00 5E 47 07 00 5E FF 00 2E 00 0B 07 00 02 07 00 34 00 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 09 00 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyBackingFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyBackingFieldAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    19: dup            
        //    20: ifnull          40
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-let-AbstractAnnotationLoader$loadPropertyBackingFieldAnnotations$annotations$1
        //    28: aload_2         /* proto */
        //    29: aload           it
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    34: checkcast       Ljava/util/List;
        //    37: goto            42
        //    40: pop            
        //    41: aconst_null    
        //    42: dup            
        //    43: ifnonnull       50
        //    46: pop            
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    50: astore_3        /* annotations */
        //    51: aload_3         /* annotations */
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: astore          $this$map$iv
        //    57: iconst_0       
        //    58: istore          $i$f$map
        //    60: aload           $this$map$iv
        //    62: astore          6
        //    64: new             Ljava/util/ArrayList;
        //    67: dup            
        //    68: aload           $this$map$iv
        //    70: bipush          10
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    75: invokespecial   java/util/ArrayList.<init>:(I)V
        //    78: checkcast       Ljava/util/Collection;
        //    81: astore          destination$iv$iv
        //    83: iconst_0       
        //    84: istore          $i$f$mapTo
        //    86: aload           $this$mapTo$iv$iv
        //    88: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    93: astore          9
        //    95: aload           9
        //    97: invokeinterface java/util/Iterator.hasNext:()Z
        //   102: ifeq            150
        //   105: aload           9
        //   107: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   112: astore          item$iv$iv
        //   114: aload           destination$iv$iv
        //   116: aload           item$iv$iv
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   121: astore          11
        //   123: astore          13
        //   125: iconst_0       
        //   126: istore          $i$a$-map-AbstractAnnotationLoader$loadPropertyBackingFieldAnnotations$1
        //   128: aload_0         /* this */
        //   129: aload           annotationProto
        //   131: aload_1         /* container */
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   138: aload           13
        //   140: swap           
        //   141: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   146: pop            
        //   147: goto            95
        //   150: aload           destination$iv$iv
        //   152: checkcast       Ljava/util/List;
        //   155: nop            
        //   156: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 05 FF 00 28 00 02 07 00 02 07 00 34 00 01 07 00 2A 41 07 00 5E 47 07 00 5E FF 00 2C 00 0A 07 00 02 07 00 34 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 08 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadPropertyDelegateFieldAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.Property proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_0         /* this */
        //    13: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    16: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyDelegatedFieldAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    19: dup            
        //    20: ifnull          40
        //    23: astore          it
        //    25: iconst_0       
        //    26: istore          $i$a$-let-AbstractAnnotationLoader$loadPropertyDelegateFieldAnnotations$annotations$1
        //    28: aload_2         /* proto */
        //    29: aload           it
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    34: checkcast       Ljava/util/List;
        //    37: goto            42
        //    40: pop            
        //    41: aconst_null    
        //    42: dup            
        //    43: ifnonnull       50
        //    46: pop            
        //    47: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    50: astore_3        /* annotations */
        //    51: aload_3         /* annotations */
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: astore          $this$map$iv
        //    57: iconst_0       
        //    58: istore          $i$f$map
        //    60: aload           $this$map$iv
        //    62: astore          6
        //    64: new             Ljava/util/ArrayList;
        //    67: dup            
        //    68: aload           $this$map$iv
        //    70: bipush          10
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    75: invokespecial   java/util/ArrayList.<init>:(I)V
        //    78: checkcast       Ljava/util/Collection;
        //    81: astore          destination$iv$iv
        //    83: iconst_0       
        //    84: istore          $i$f$mapTo
        //    86: aload           $this$mapTo$iv$iv
        //    88: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    93: astore          9
        //    95: aload           9
        //    97: invokeinterface java/util/Iterator.hasNext:()Z
        //   102: ifeq            150
        //   105: aload           9
        //   107: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   112: astore          item$iv$iv
        //   114: aload           destination$iv$iv
        //   116: aload           item$iv$iv
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   121: astore          11
        //   123: astore          13
        //   125: iconst_0       
        //   126: istore          $i$a$-map-AbstractAnnotationLoader$loadPropertyDelegateFieldAnnotations$1
        //   128: aload_0         /* this */
        //   129: aload           annotationProto
        //   131: aload_1         /* container */
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   138: aload           13
        //   140: swap           
        //   141: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   146: pop            
        //   147: goto            95
        //   150: aload           destination$iv$iv
        //   152: checkcast       Ljava/util/List;
        //   155: nop            
        //   156: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 05 FF 00 28 00 02 07 00 02 07 00 34 00 01 07 00 2A 41 07 00 5E 47 07 00 5E FF 00 2C 00 0A 07 00 02 07 00 34 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 08 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadEnumEntryAnnotations(@NotNull final ProtoContainer container, @NotNull final ProtoBuf.EnumEntry proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* proto */
        //    13: aload_0         /* this */
        //    14: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    17: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getEnumEntryAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    20: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    23: checkcast       Ljava/util/List;
        //    26: dup            
        //    27: ifnonnull       34
        //    30: pop            
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    34: astore_3        /* annotations */
        //    35: aload_3         /* annotations */
        //    36: checkcast       Ljava/lang/Iterable;
        //    39: astore          $this$map$iv
        //    41: iconst_0       
        //    42: istore          $i$f$map
        //    44: aload           $this$map$iv
        //    46: astore          6
        //    48: new             Ljava/util/ArrayList;
        //    51: dup            
        //    52: aload           $this$map$iv
        //    54: bipush          10
        //    56: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    59: invokespecial   java/util/ArrayList.<init>:(I)V
        //    62: checkcast       Ljava/util/Collection;
        //    65: astore          destination$iv$iv
        //    67: iconst_0       
        //    68: istore          $i$f$mapTo
        //    70: aload           $this$mapTo$iv$iv
        //    72: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    77: astore          9
        //    79: aload           9
        //    81: invokeinterface java/util/Iterator.hasNext:()Z
        //    86: ifeq            134
        //    89: aload           9
        //    91: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    96: astore          item$iv$iv
        //    98: aload           destination$iv$iv
        //   100: aload           item$iv$iv
        //   102: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   105: astore          11
        //   107: astore          13
        //   109: iconst_0       
        //   110: istore          $i$a$-map-AbstractAnnotationLoader$loadEnumEntryAnnotations$1
        //   112: aload_0         /* this */
        //   113: aload           annotationProto
        //   115: aload_1         /* container */
        //   116: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   119: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   122: aload           13
        //   124: swap           
        //   125: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   130: pop            
        //   131: goto            79
        //   134: aload           destination$iv$iv
        //   136: checkcast       Ljava/util/List;
        //   139: nop            
        //   140: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$EnumEntry;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 03 FF 00 22 00 02 07 00 02 07 00 34 00 01 07 00 5E FF 00 2C 00 0A 07 00 02 07 00 34 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 08 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadValueParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite callableProto, @NotNull final AnnotatedCallableKind kind, final int parameterIndex, @NotNull final ProtoBuf.ValueParameter proto) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* callableProto */
        //     7: ldc             "callableProto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* kind */
        //    13: ldc             "kind"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload           proto
        //    20: ldc             "proto"
        //    22: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    25: aload           proto
        //    27: aload_0         /* this */
        //    28: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    31: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getParameterAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    34: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    37: checkcast       Ljava/util/List;
        //    40: dup            
        //    41: ifnonnull       48
        //    44: pop            
        //    45: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    48: astore          annotations
        //    50: aload           annotations
        //    52: checkcast       Ljava/lang/Iterable;
        //    55: astore          $this$map$iv
        //    57: iconst_0       
        //    58: istore          $i$f$map
        //    60: aload           $this$map$iv
        //    62: astore          9
        //    64: new             Ljava/util/ArrayList;
        //    67: dup            
        //    68: aload           $this$map$iv
        //    70: bipush          10
        //    72: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    75: invokespecial   java/util/ArrayList.<init>:(I)V
        //    78: checkcast       Ljava/util/Collection;
        //    81: astore          destination$iv$iv
        //    83: iconst_0       
        //    84: istore          $i$f$mapTo
        //    86: aload           $this$mapTo$iv$iv
        //    88: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    93: astore          12
        //    95: aload           12
        //    97: invokeinterface java/util/Iterator.hasNext:()Z
        //   102: ifeq            150
        //   105: aload           12
        //   107: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   112: astore          item$iv$iv
        //   114: aload           destination$iv$iv
        //   116: aload           item$iv$iv
        //   118: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   121: astore          14
        //   123: astore          16
        //   125: iconst_0       
        //   126: istore          $i$a$-map-AbstractAnnotationLoader$loadValueParameterAnnotations$1
        //   128: aload_0         /* this */
        //   129: aload           annotationProto
        //   131: aload_1         /* container */
        //   132: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   135: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   138: aload           16
        //   140: swap           
        //   141: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   146: pop            
        //   147: goto            95
        //   150: aload           destination$iv$iv
        //   152: checkcast       Ljava/util/List;
        //   155: nop            
        //   156: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;ILxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 03 FF 00 30 00 02 07 00 02 07 00 34 00 01 07 00 5E FF 00 2E 00 0D 07 00 02 07 00 34 00 00 00 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 0B 00 00 00 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadExtensionReceiverParameterAnnotations(@NotNull final ProtoContainer container, @NotNull final MessageLite proto, @NotNull final AnnotatedCallableKind kind) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "container"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* proto */
        //     7: ldc             "proto"
        //     9: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* kind */
        //    13: ldc             "kind"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_2         /* proto */
        //    19: astore          5
        //    21: aload           5
        //    23: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    26: ifeq            65
        //    29: aload_0         /* this */
        //    30: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    33: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getFunctionExtensionReceiverAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    36: dup            
        //    37: ifnull          60
        //    40: astore          it
        //    42: iconst_0       
        //    43: istore          $i$a$-let-AbstractAnnotationLoader$loadExtensionReceiverParameterAnnotations$annotations$1
        //    45: aload_2         /* proto */
        //    46: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;
        //    49: aload           it
        //    51: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    54: checkcast       Ljava/util/List;
        //    57: goto            205
        //    60: pop            
        //    61: aconst_null    
        //    62: goto            205
        //    65: aload           5
        //    67: instanceof      Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //    70: ifeq            175
        //    73: aload_3         /* kind */
        //    74: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader$WhenMappings.$EnumSwitchMapping$0:[I
        //    77: swap           
        //    78: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind.ordinal:()I
        //    81: iaload         
        //    82: tableswitch {
        //                2: 108
        //                3: 108
        //                4: 108
        //          default: 144
        //        }
        //   108: aload_0         /* this */
        //   109: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //   112: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getPropertyExtensionReceiverAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //   115: dup            
        //   116: ifnull          139
        //   119: astore          it
        //   121: iconst_0       
        //   122: istore          $i$a$-let-AbstractAnnotationLoader$loadExtensionReceiverParameterAnnotations$annotations$2
        //   124: aload_2         /* proto */
        //   125: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property;
        //   128: aload           it
        //   130: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Property.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //   133: checkcast       Ljava/util/List;
        //   136: goto            205
        //   139: pop            
        //   140: aconst_null    
        //   141: goto            205
        //   144: new             Ljava/lang/IllegalStateException;
        //   147: dup            
        //   148: new             Ljava/lang/StringBuilder;
        //   151: dup            
        //   152: invokespecial   java/lang/StringBuilder.<init>:()V
        //   155: ldc_w           "Unsupported callable kind with property proto for receiver annotations: "
        //   158: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   161: aload_3         /* kind */
        //   162: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   165: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   168: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   171: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   174: athrow         
        //   175: new             Ljava/lang/IllegalStateException;
        //   178: dup            
        //   179: new             Ljava/lang/StringBuilder;
        //   182: dup            
        //   183: invokespecial   java/lang/StringBuilder.<init>:()V
        //   186: ldc             "Unknown message: "
        //   188: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   191: aload_2         /* proto */
        //   192: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   195: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   198: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   201: invokespecial   java/lang/IllegalStateException.<init>:(Ljava/lang/String;)V
        //   204: athrow         
        //   205: dup            
        //   206: ifnonnull       213
        //   209: pop            
        //   210: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   213: astore          annotations
        //   215: aload           annotations
        //   217: checkcast       Ljava/lang/Iterable;
        //   220: astore          $this$map$iv
        //   222: iconst_0       
        //   223: istore          $i$f$map
        //   225: aload           $this$map$iv
        //   227: astore          7
        //   229: new             Ljava/util/ArrayList;
        //   232: dup            
        //   233: aload           $this$map$iv
        //   235: bipush          10
        //   237: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   240: invokespecial   java/util/ArrayList.<init>:(I)V
        //   243: checkcast       Ljava/util/Collection;
        //   246: astore          destination$iv$iv
        //   248: iconst_0       
        //   249: istore          $i$f$mapTo
        //   251: aload           $this$mapTo$iv$iv
        //   253: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   258: astore          10
        //   260: aload           10
        //   262: invokeinterface java/util/Iterator.hasNext:()Z
        //   267: ifeq            315
        //   270: aload           10
        //   272: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   277: astore          item$iv$iv
        //   279: aload           destination$iv$iv
        //   281: aload           item$iv$iv
        //   283: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   286: astore          12
        //   288: astore          14
        //   290: iconst_0       
        //   291: istore          $i$a$-map-AbstractAnnotationLoader$loadExtensionReceiverParameterAnnotations$1
        //   293: aload_0         /* this */
        //   294: aload           annotationProto
        //   296: aload_1         /* container */
        //   297: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer.getNameResolver:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;
        //   300: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   303: aload           14
        //   305: swap           
        //   306: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   311: pop            
        //   312: goto            260
        //   315: aload           destination$iv$iv
        //   317: checkcast       Ljava/util/List;
        //   320: nop            
        //   321: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/ProtoContainer;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/MessageLite;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AnnotatedCallableKind;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 0A FF 00 3C 00 02 07 00 02 07 00 34 00 01 07 00 2A FF 00 04 00 06 07 00 02 07 00 34 07 00 A7 07 00 B1 00 07 00 A7 00 00 F8 00 2A FF 00 1E 00 02 07 00 02 07 00 34 00 01 07 00 2A FF 00 04 00 04 00 00 00 07 00 B1 00 00 FF 00 1E 00 03 00 00 07 00 A7 00 00 FF 00 1D 00 02 07 00 02 07 00 34 00 01 07 00 5E 47 07 00 5E FF 00 2E 00 0B 07 00 02 07 00 34 00 00 00 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 36 00 09 00 00 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadTypeAnnotations(@NotNull final ProtoBuf.Type proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: aload_0         /* this */
        //    15: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getTypeAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    24: checkcast       Ljava/util/List;
        //    27: dup            
        //    28: ifnonnull       35
        //    31: pop            
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore_3       
        //    39: nop            
        //    40: iconst_0       
        //    41: istore          $i$f$map
        //    43: aload_3         /* $this$map$iv */
        //    44: astore          5
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: aload_3         /* $this$map$iv */
        //    51: bipush          10
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    56: invokespecial   java/util/ArrayList.<init>:(I)V
        //    59: checkcast       Ljava/util/Collection;
        //    62: astore          destination$iv$iv
        //    64: iconst_0       
        //    65: istore          $i$f$mapTo
        //    67: aload           $this$mapTo$iv$iv
        //    69: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    74: astore          8
        //    76: aload           8
        //    78: invokeinterface java/util/Iterator.hasNext:()Z
        //    83: ifeq            128
        //    86: aload           8
        //    88: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    93: astore          item$iv$iv
        //    95: aload           destination$iv$iv
        //    97: aload           item$iv$iv
        //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   102: astore          10
        //   104: astore          12
        //   106: iconst_0       
        //   107: istore          $i$a$-map-AbstractAnnotationLoader$loadTypeAnnotations$1
        //   109: aload_0         /* this */
        //   110: aload           it
        //   112: aload_2         /* nameResolver */
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   116: aload           12
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            76
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 03 FF 00 23 00 03 07 00 02 00 07 01 1A 00 01 07 00 5E FF 00 28 00 09 07 00 02 00 07 01 1A 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 33 00 07 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public List<A> loadTypeParameterAnnotations(@NotNull final ProtoBuf.TypeParameter proto, @NotNull final NameResolver nameResolver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "proto"
        //     3: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* nameResolver */
        //     7: ldc_w           "nameResolver"
        //    10: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: aload_1         /* proto */
        //    14: aload_0         /* this */
        //    15: getfield        xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.protocol:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol;
        //    18: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/SerializerExtensionProtocol.getTypeParameterAnnotation:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    21: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter.getExtension:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    24: checkcast       Ljava/util/List;
        //    27: dup            
        //    28: ifnonnull       35
        //    31: pop            
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    35: checkcast       Ljava/lang/Iterable;
        //    38: astore_3       
        //    39: nop            
        //    40: iconst_0       
        //    41: istore          $i$f$map
        //    43: aload_3         /* $this$map$iv */
        //    44: astore          5
        //    46: new             Ljava/util/ArrayList;
        //    49: dup            
        //    50: aload_3         /* $this$map$iv */
        //    51: bipush          10
        //    53: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    56: invokespecial   java/util/ArrayList.<init>:(I)V
        //    59: checkcast       Ljava/util/Collection;
        //    62: astore          destination$iv$iv
        //    64: iconst_0       
        //    65: istore          $i$f$mapTo
        //    67: aload           $this$mapTo$iv$iv
        //    69: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    74: astore          8
        //    76: aload           8
        //    78: invokeinterface java/util/Iterator.hasNext:()Z
        //    83: ifeq            128
        //    86: aload           8
        //    88: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    93: astore          item$iv$iv
        //    95: aload           destination$iv$iv
        //    97: aload           item$iv$iv
        //    99: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;
        //   102: astore          10
        //   104: astore          12
        //   106: iconst_0       
        //   107: istore          $i$a$-map-AbstractAnnotationLoader$loadTypeParameterAnnotations$1
        //   109: aload_0         /* this */
        //   110: aload           it
        //   112: aload_2         /* nameResolver */
        //   113: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/serialization/deserialization/AbstractAnnotationLoader.loadAnnotation:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Annotation;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/Object;
        //   116: aload           12
        //   118: swap           
        //   119: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   124: pop            
        //   125: goto            76
        //   128: aload           destination$iv$iv
        //   130: checkcast       Ljava/util/List;
        //   133: nop            
        //   134: areturn        
        //    Signature:
        //  (Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$TypeParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/util/List<TA;>;
        //    StackMapTable: 00 03 FF 00 23 00 03 07 00 02 00 07 01 1A 00 01 07 00 5E FF 00 28 00 09 07 00 02 00 07 01 1A 00 00 00 07 00 71 00 07 00 77 00 00 FF 00 33 00 07 00 00 00 00 00 00 07 00 71 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
}
