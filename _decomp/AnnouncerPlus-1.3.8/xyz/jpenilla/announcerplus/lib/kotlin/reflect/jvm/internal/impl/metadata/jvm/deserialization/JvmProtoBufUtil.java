// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nJvmProtoBufUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,141:1\n1557#2:142\n1628#2,3:143\n1557#2:146\n1628#2,3:147\n1557#2:150\n1628#2,3:151\n1#3:154\n*S KotlinDebug\n*F\n+ 1 JvmProtoBufUtil.kt\norg/jetbrains/kotlin/metadata/jvm/deserialization/JvmProtoBufUtil\n*L\n79#1:142\n79#1:143,3\n81#1:146\n81#1:147,3\n103#1:150\n103#1:151,3\n*E\n" })
public final class JvmProtoBufUtil
{
    @NotNull
    public static final JvmProtoBufUtil INSTANCE;
    @NotNull
    private static final ExtensionRegistryLite EXTENSION_REGISTRY;
    
    private JvmProtoBufUtil() {
    }
    
    @NotNull
    public final ExtensionRegistryLite getEXTENSION_REGISTRY() {
        return JvmProtoBufUtil.EXTENSION_REGISTRY;
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        final JvmProtoBufUtil instance = JvmProtoBufUtil.INSTANCE;
        final byte[] decodeBytes = BitEncoding.decodeBytes(data);
        Intrinsics.checkNotNullExpressionValue(decodeBytes, "decodeBytes(...)");
        return readClassDataFrom(decodeBytes, strings);
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Class> readClassDataFrom(@NotNull final byte[] bytes, @NotNull final String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(bytes);
        final JvmNameResolver nameResolver = JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings);
        final InputStream input2 = input;
        final JvmProtoBufUtil instance = JvmProtoBufUtil.INSTANCE;
        return new Pair<JvmNameResolver, ProtoBuf.Class>(nameResolver, ProtoBuf.Class.parseFrom(input2, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        final JvmProtoBufUtil instance = JvmProtoBufUtil.INSTANCE;
        final byte[] decodeBytes = BitEncoding.decodeBytes(data);
        Intrinsics.checkNotNullExpressionValue(decodeBytes, "decodeBytes(...)");
        return readPackageDataFrom(decodeBytes, strings);
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Package> readPackageDataFrom(@NotNull final byte[] bytes, @NotNull final String[] strings) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(bytes);
        final JvmNameResolver nameResolver = JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings);
        final InputStream input2 = input;
        final JvmProtoBufUtil instance = JvmProtoBufUtil.INSTANCE;
        return new Pair<JvmNameResolver, ProtoBuf.Package>(nameResolver, ProtoBuf.Package.parseFrom(input2, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    @JvmStatic
    @NotNull
    public static final Pair<JvmNameResolver, ProtoBuf.Function> readFunctionDataFrom(@NotNull final String[] data, @NotNull final String[] strings) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(strings, "strings");
        final ByteArrayInputStream input = new ByteArrayInputStream(BitEncoding.decodeBytes(data));
        final JvmNameResolver nameResolver = JvmProtoBufUtil.INSTANCE.readNameResolver(input, strings);
        final InputStream input2 = input;
        final JvmProtoBufUtil instance = JvmProtoBufUtil.INSTANCE;
        return new Pair<JvmNameResolver, ProtoBuf.Function>(nameResolver, ProtoBuf.Function.parseFrom(input2, JvmProtoBufUtil.EXTENSION_REGISTRY));
    }
    
    private final JvmNameResolver readNameResolver(final InputStream $this$readNameResolver, final String[] strings) {
        final JvmProtoBuf.StringTableTypes delimited = JvmProtoBuf.StringTableTypes.parseDelimitedFrom($this$readNameResolver, JvmProtoBufUtil.EXTENSION_REGISTRY);
        Intrinsics.checkNotNullExpressionValue(delimited, "parseDelimitedFrom(...)");
        return new JvmNameResolver(delimited, strings);
    }
    
    @Nullable
    public final JvmMemberSignature.Method getJvmMethodSignature(@NotNull final ProtoBuf.Function proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable) {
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
        //    12: aload_3         /* typeTable */
        //    13: ldc             "typeTable"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_1         /* proto */
        //    19: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.methodSignature:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    25: dup            
        //    26: ldc             "methodSignature"
        //    28: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    34: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
        //    37: astore          signature
        //    39: aload           signature
        //    41: ifnull          60
        //    44: aload           signature
        //    46: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasName:()Z
        //    49: ifeq            60
        //    52: aload           signature
        //    54: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getName:()I
        //    57: goto            64
        //    60: aload_1         /* proto */
        //    61: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getName:()I
        //    64: istore          name
        //    66: aload           signature
        //    68: ifnull          93
        //    71: aload           signature
        //    73: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasDesc:()Z
        //    76: ifeq            93
        //    79: aload_2         /* nameResolver */
        //    80: aload           signature
        //    82: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getDesc:()I
        //    85: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    90: goto            415
        //    93: aload_1         /* proto */
        //    94: aload_3         /* typeTable */
        //    95: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.receiverType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //    98: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.listOfNotNull:(Ljava/lang/Object;)Ljava/util/List;
        //   101: checkcast       Ljava/util/Collection;
        //   104: aload_1         /* proto */
        //   105: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function.getValueParameterList:()Ljava/util/List;
        //   108: dup            
        //   109: ldc             "getValueParameterList(...)"
        //   111: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   114: checkcast       Ljava/lang/Iterable;
        //   117: astore          8
        //   119: astore          18
        //   121: iconst_0       
        //   122: istore          $i$f$map
        //   124: aload           $this$map$iv
        //   126: astore          10
        //   128: new             Ljava/util/ArrayList;
        //   131: dup            
        //   132: aload           $this$map$iv
        //   134: bipush          10
        //   136: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   139: invokespecial   java/util/ArrayList.<init>:(I)V
        //   142: checkcast       Ljava/util/Collection;
        //   145: astore          destination$iv$iv
        //   147: iconst_0       
        //   148: istore          $i$f$mapTo
        //   150: aload           $this$mapTo$iv$iv
        //   152: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   157: astore          13
        //   159: aload           13
        //   161: invokeinterface java/util/Iterator.hasNext:()Z
        //   166: ifeq            215
        //   169: aload           13
        //   171: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   176: astore          item$iv$iv
        //   178: aload           destination$iv$iv
        //   180: aload           item$iv$iv
        //   182: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   185: astore          15
        //   187: astore          19
        //   189: iconst_0       
        //   190: istore          $i$a$-map-JvmProtoBufUtil$getJvmMethodSignature$desc$parameterTypes$1
        //   192: aload           it
        //   194: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   197: aload           it
        //   199: aload_3         /* typeTable */
        //   200: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   203: aload           19
        //   205: swap           
        //   206: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   211: pop            
        //   212: goto            159
        //   215: aload           destination$iv$iv
        //   217: checkcast       Ljava/util/List;
        //   220: nop            
        //   221: aload           18
        //   223: swap           
        //   224: checkcast       Ljava/lang/Iterable;
        //   227: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.plus:(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;
        //   230: astore          parameterTypes
        //   232: aload           parameterTypes
        //   234: checkcast       Ljava/lang/Iterable;
        //   237: astore          $this$map$iv
        //   239: iconst_0       
        //   240: istore          $i$f$map
        //   242: aload           $this$map$iv
        //   244: astore          11
        //   246: new             Ljava/util/ArrayList;
        //   249: dup            
        //   250: aload           $this$map$iv
        //   252: bipush          10
        //   254: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   257: invokespecial   java/util/ArrayList.<init>:(I)V
        //   260: checkcast       Ljava/util/Collection;
        //   263: astore          destination$iv$iv
        //   265: iconst_0       
        //   266: istore          $i$f$mapTo
        //   268: aload           $this$mapTo$iv$iv
        //   270: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   275: astore          14
        //   277: aload           14
        //   279: invokeinterface java/util/Iterator.hasNext:()Z
        //   284: ifeq            338
        //   287: aload           14
        //   289: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   294: astore          item$iv$iv
        //   296: aload           destination$iv$iv
        //   298: aload           item$iv$iv
        //   300: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   303: astore          16
        //   305: astore          18
        //   307: iconst_0       
        //   308: istore          $i$a$-map-JvmProtoBufUtil$getJvmMethodSignature$desc$parametersDesc$1
        //   310: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;
        //   313: aload           it
        //   315: aload_2         /* nameResolver */
        //   316: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   319: dup            
        //   320: ifnonnull       326
        //   323: pop            
        //   324: aconst_null    
        //   325: areturn        
        //   326: aload           18
        //   328: swap           
        //   329: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   334: pop            
        //   335: goto            277
        //   338: aload           destination$iv$iv
        //   340: checkcast       Ljava/util/List;
        //   343: nop            
        //   344: astore          parametersDesc
        //   346: aload_0         /* this */
        //   347: aload_1         /* proto */
        //   348: aload_3         /* typeTable */
        //   349: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.returnType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Function;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   352: aload_2         /* nameResolver */
        //   353: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   356: dup            
        //   357: ifnonnull       363
        //   360: pop            
        //   361: aconst_null    
        //   362: areturn        
        //   363: astore          returnTypeDesc
        //   365: new             Ljava/lang/StringBuilder;
        //   368: dup            
        //   369: invokespecial   java/lang/StringBuilder.<init>:()V
        //   372: aload           parametersDesc
        //   374: checkcast       Ljava/lang/Iterable;
        //   377: ldc_w           ""
        //   380: checkcast       Ljava/lang/CharSequence;
        //   383: ldc_w           "("
        //   386: checkcast       Ljava/lang/CharSequence;
        //   389: ldc_w           ")"
        //   392: checkcast       Ljava/lang/CharSequence;
        //   395: iconst_0       
        //   396: aconst_null    
        //   397: aconst_null    
        //   398: bipush          56
        //   400: aconst_null    
        //   401: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   404: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   407: aload           returnTypeDesc
        //   409: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   412: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   415: astore          desc
        //   417: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;
        //   420: dup            
        //   421: aload_2         /* nameResolver */
        //   422: iload           name
        //   424: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //   429: aload           desc
        //   431: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   434: areturn        
        //    StackMapTable: 00 0A FC 00 3C 07 00 2B 43 01 FF 00 1C 00 06 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 FF 00 41 00 13 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 00 00 00 07 00 DC 00 07 00 F3 00 00 00 00 07 00 DC 00 00 FF 00 37 00 13 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 00 00 00 07 00 DC 00 00 00 00 00 00 07 00 DC 00 00 FF 00 3D 00 0F 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 00 00 00 00 07 00 DC 00 07 00 F3 00 00 FF 00 30 00 13 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 00 00 00 00 07 00 DC 00 07 00 F3 00 00 00 07 00 DC 00 01 07 01 12 FF 00 0B 00 0D 07 00 02 07 00 12 07 00 C8 07 00 CE 00 01 00 00 00 00 00 00 07 00 DC 00 00 FF 00 18 00 09 00 00 07 00 C8 00 00 01 00 00 07 01 08 00 01 07 01 12 FF 00 33 00 06 00 00 07 00 C8 00 00 01 00 01 07 01 12
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final JvmMemberSignature.Method getJvmConstructorSignature(@NotNull final ProtoBuf.Constructor proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable) {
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
        //    12: aload_3         /* typeTable */
        //    13: ldc             "typeTable"
        //    15: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_1         /* proto */
        //    19: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;
        //    22: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf.constructorSignature:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;
        //    25: dup            
        //    26: ldc_w           "constructorSignature"
        //    29: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    32: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoBufUtilKt.getExtensionOrNull:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$ExtendableMessage;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/protobuf/GeneratedMessageLite$GeneratedExtension;)Ljava/lang/Object;
        //    35: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature;
        //    38: astore          signature
        //    40: aload           signature
        //    42: ifnull          67
        //    45: aload           signature
        //    47: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasName:()Z
        //    50: ifeq            67
        //    53: aload_2         /* nameResolver */
        //    54: aload           signature
        //    56: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getName:()I
        //    59: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    64: goto            70
        //    67: ldc_w           "<init>"
        //    70: astore          name
        //    72: aload           signature
        //    74: ifnull          99
        //    77: aload           signature
        //    79: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.hasDesc:()Z
        //    82: ifeq            99
        //    85: aload_2         /* nameResolver */
        //    86: aload           signature
        //    88: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/JvmProtoBuf$JvmMethodSignature.getDesc:()I
        //    91: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver.getString:(I)Ljava/lang/String;
        //    96: goto            258
        //    99: aload_1         /* proto */
        //   100: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Constructor.getValueParameterList:()Ljava/util/List;
        //   103: dup            
        //   104: ldc             "getValueParameterList(...)"
        //   106: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   109: checkcast       Ljava/lang/Iterable;
        //   112: astore          $this$map$iv
        //   114: iconst_0       
        //   115: istore          $i$f$map
        //   117: aload           $this$map$iv
        //   119: astore          9
        //   121: new             Ljava/util/ArrayList;
        //   124: dup            
        //   125: aload           $this$map$iv
        //   127: bipush          10
        //   129: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   132: invokespecial   java/util/ArrayList.<init>:(I)V
        //   135: checkcast       Ljava/util/Collection;
        //   138: astore          destination$iv$iv
        //   140: iconst_0       
        //   141: istore          $i$f$mapTo
        //   143: aload           $this$mapTo$iv$iv
        //   145: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   150: astore          12
        //   152: aload           12
        //   154: invokeinterface java/util/Iterator.hasNext:()Z
        //   159: ifeq            222
        //   162: aload           12
        //   164: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   169: astore          item$iv$iv
        //   171: aload           destination$iv$iv
        //   173: aload           item$iv$iv
        //   175: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;
        //   178: astore          14
        //   180: astore          16
        //   182: iconst_0       
        //   183: istore          $i$a$-map-JvmProtoBufUtil$getJvmConstructorSignature$desc$1
        //   185: getstatic       xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.INSTANCE:Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil;
        //   188: aload           it
        //   190: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNull:(Ljava/lang/Object;)V
        //   193: aload           it
        //   195: aload_3         /* typeTable */
        //   196: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/ProtoTypeTableUtilKt.type:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$ValueParameter;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/TypeTable;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;
        //   199: aload_2         /* nameResolver */
        //   200: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmProtoBufUtil.mapTypeDefault:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/ProtoBuf$Type;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/deserialization/NameResolver;)Ljava/lang/String;
        //   203: dup            
        //   204: ifnonnull       210
        //   207: pop            
        //   208: aconst_null    
        //   209: areturn        
        //   210: aload           16
        //   212: swap           
        //   213: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   218: pop            
        //   219: goto            152
        //   222: aload           destination$iv$iv
        //   224: checkcast       Ljava/util/List;
        //   227: nop            
        //   228: checkcast       Ljava/lang/Iterable;
        //   231: ldc_w           ""
        //   234: checkcast       Ljava/lang/CharSequence;
        //   237: ldc_w           "("
        //   240: checkcast       Ljava/lang/CharSequence;
        //   243: ldc_w           ")V"
        //   246: checkcast       Ljava/lang/CharSequence;
        //   249: iconst_0       
        //   250: aconst_null    
        //   251: aconst_null    
        //   252: bipush          56
        //   254: aconst_null    
        //   255: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.joinToString$default:(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;
        //   258: astore          desc
        //   260: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method;
        //   263: dup            
        //   264: aload           name
        //   266: aload           desc
        //   268: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/metadata/jvm/deserialization/JvmMemberSignature$Method.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   271: areturn        
        //    StackMapTable: 00 07 FF 00 43 00 05 00 07 00 0F 07 00 C8 07 00 CE 07 00 2B 00 00 42 07 01 12 FF 00 1C 00 06 00 07 00 0F 07 00 C8 07 00 CE 00 07 01 12 00 00 FF 00 34 00 0D 00 00 07 00 C8 07 00 CE 00 07 01 12 00 00 00 00 07 00 DC 00 07 00 F3 00 00 FF 00 39 00 11 00 00 07 00 C8 07 00 CE 00 07 01 12 00 00 00 00 07 00 DC 00 07 00 F3 00 00 00 07 00 DC 00 01 07 01 12 FF 00 0B 00 0B 00 00 00 00 00 07 01 12 00 00 00 00 07 00 DC 00 00 FF 00 23 00 06 00 00 00 00 00 07 01 12 00 01 07 01 12
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    public final JvmMemberSignature.Field getJvmFieldSignature(@NotNull final ProtoBuf.Property proto, @NotNull final NameResolver nameResolver, @NotNull final TypeTable typeTable, final boolean requireHasFieldFlag) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        final GeneratedMessageLite.ExtendableMessage $this$getExtensionOrNull = proto;
        final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmProtoBuf.JvmPropertySignature> propertySignature = JvmProtoBuf.propertySignature;
        Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
        final JvmProtoBuf.JvmPropertySignature jvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull($this$getExtensionOrNull, (GeneratedMessageLite.GeneratedExtension<GeneratedMessageLite.ExtendableMessage, JvmProtoBuf.JvmPropertySignature>)propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        final JvmProtoBuf.JvmPropertySignature signature = jvmPropertySignature;
        final JvmProtoBuf.JvmFieldSignature field = signature.hasField() ? signature.getField() : null;
        if (field == null && requireHasFieldFlag) {
            return null;
        }
        final int name = (field != null && field.hasName()) ? field.getName() : proto.getName();
        String s;
        if (field != null && field.hasDesc()) {
            s = nameResolver.getString(field.getDesc());
        }
        else if ((s = this.mapTypeDefault(ProtoTypeTableUtilKt.returnType(proto, typeTable), nameResolver)) == null) {
            return null;
        }
        final String desc = s;
        return new JvmMemberSignature.Field(nameResolver.getString(name), desc);
    }
    
    private final String mapTypeDefault(final ProtoBuf.Type type, final NameResolver nameResolver) {
        return type.hasClassName() ? ClassMapperLite.mapClass(nameResolver.getQualifiedClassName(type.getClassName())) : null;
    }
    
    @JvmStatic
    public static final boolean isMovedFromInterfaceCompanion(@NotNull final ProtoBuf.Property proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        final Flags.BooleanFlagField is_MOVED_FROM_INTERFACE_COMPANION = JvmFlags.INSTANCE.getIS_MOVED_FROM_INTERFACE_COMPANION();
        final Integer extension = proto.getExtension(JvmProtoBuf.flags);
        Intrinsics.checkNotNullExpressionValue(extension, "getExtension(...)");
        final Boolean value = is_MOVED_FROM_INTERFACE_COMPANION.get(extension.intValue());
        Intrinsics.checkNotNullExpressionValue(value, "get(...)");
        return value;
    }
    
    static {
        INSTANCE = new JvmProtoBufUtil();
        final ExtensionRegistryLite p0 = ExtensionRegistryLite.newInstance();
        final int n = 0;
        JvmProtoBuf.registerAllExtensions(p0);
        final ExtensionRegistryLite extensionRegistryLite = p0;
        Intrinsics.checkNotNullExpressionValue(extensionRegistryLite, "apply(...)");
        EXTENSION_REGISTRY = extensionRegistryLite;
    }
}
