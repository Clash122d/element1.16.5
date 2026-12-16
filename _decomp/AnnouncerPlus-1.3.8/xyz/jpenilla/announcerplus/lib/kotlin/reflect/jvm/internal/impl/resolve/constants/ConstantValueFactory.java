// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nConstantValueFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,103:1\n1611#2,9:104\n1863#2:113\n1864#2:115\n1620#2:116\n1#3:114\n*S KotlinDebug\n*F\n+ 1 ConstantValueFactory.kt\norg/jetbrains/kotlin/resolve/constants/ConstantValueFactory\n*L\n64#1:104,9\n64#1:113\n64#1:115\n64#1:116\n64#1:114\n*E\n" })
public final class ConstantValueFactory
{
    @NotNull
    public static final ConstantValueFactory INSTANCE;
    
    private ConstantValueFactory() {
    }
    
    @NotNull
    public final ArrayValue createArrayValue(@NotNull final List<? extends ConstantValue<?>> value, @NotNull final KotlinType type) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(type, "type");
        return new TypedArrayValue(value, type);
    }
    
    @Nullable
    public final ConstantValue<?> createConstantValue(@Nullable final Object value, @Nullable final ModuleDescriptor module) {
        return (value instanceof Byte) ? new ByteValue(((Number)value).byteValue()) : ((value instanceof Short) ? new ShortValue(((Number)value).shortValue()) : ((value instanceof Integer) ? new IntValue(((Number)value).intValue()) : ((value instanceof Long) ? new LongValue(((Number)value).longValue()) : ((value instanceof Character) ? new CharValue((char)value) : ((value instanceof Float) ? new FloatValue(((Number)value).floatValue()) : ((value instanceof Double) ? new DoubleValue(((Number)value).doubleValue()) : ((value instanceof Boolean) ? new BooleanValue((boolean)value) : ((value instanceof String) ? new StringValue((String)value) : ((value instanceof byte[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((byte[])value), module, PrimitiveType.BYTE) : ((value instanceof short[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((short[])value), module, PrimitiveType.SHORT) : ((value instanceof int[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((int[])value), module, PrimitiveType.INT) : ((value instanceof long[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((long[])value), module, PrimitiveType.LONG) : ((value instanceof char[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((char[])value), module, PrimitiveType.CHAR) : ((value instanceof float[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((float[])value), module, PrimitiveType.FLOAT) : ((value instanceof double[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((double[])value), module, PrimitiveType.DOUBLE) : ((value instanceof boolean[]) ? this.createArrayValue(ArraysKt___ArraysKt.toList((boolean[])value), module, PrimitiveType.BOOLEAN) : ((value == null) ? ((ConstantValue)new NullValue()) : null)))))))))))))))));
    }
    
    private final ArrayValue createArrayValue(final List<?> value, final ModuleDescriptor module, final PrimitiveType componentType) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: checkcast       Ljava/lang/Iterable;
        //     4: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //     7: checkcast       Ljava/lang/Iterable;
        //    10: astore          $this$mapNotNull$iv
        //    12: iconst_0       
        //    13: istore          $i$f$mapNotNull
        //    15: aload           $this$mapNotNull$iv
        //    17: astore          7
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: invokespecial   java/util/ArrayList.<init>:()V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$mapNotNullTo
        //    34: aload           $this$mapNotNullTo$iv$iv
        //    36: astore          $this$forEach$iv$iv$iv
        //    38: iconst_0       
        //    39: istore          $i$f$forEach
        //    41: aload           $this$forEach$iv$iv$iv
        //    43: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    48: astore          12
        //    50: aload           12
        //    52: invokeinterface java/util/Iterator.hasNext:()Z
        //    57: ifeq            119
        //    60: aload           12
        //    62: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    67: astore          element$iv$iv$iv
        //    69: aload           element$iv$iv$iv
        //    71: astore          element$iv$iv
        //    73: iconst_0       
        //    74: istore          $i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv
        //    76: aload           element$iv$iv
        //    78: astore          p0
        //    80: iconst_0       
        //    81: istore          $i$a$-mapNotNull-ConstantValueFactory$createArrayValue$elements$1
        //    83: aload_0         /* this */
        //    84: aload           p0
        //    86: aconst_null    
        //    87: iconst_2       
        //    88: aconst_null    
        //    89: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory.createConstantValue$default:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory;Ljava/lang/Object;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;ILjava/lang/Object;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValue;
        //    92: dup            
        //    93: ifnull          114
        //    96: astore          it$iv$iv
        //    98: iconst_0       
        //    99: istore          $i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv
        //   101: aload           destination$iv$iv
        //   103: aload           it$iv$iv
        //   105: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   110: pop            
        //   111: goto            115
        //   114: pop            
        //   115: nop            
        //   116: goto            50
        //   119: nop            
        //   120: aload           destination$iv$iv
        //   122: checkcast       Ljava/util/List;
        //   125: nop            
        //   126: astore          elements
        //   128: aload_2         /* module */
        //   129: ifnull          167
        //   132: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/TypedArrayValue;
        //   135: dup            
        //   136: aload           elements
        //   138: aload_2         /* module */
        //   139: invokeinterface xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor.getBuiltIns:()Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns;
        //   144: aload_3         /* componentType */
        //   145: invokevirtual   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns.getPrimitiveArrayKotlinType:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/SimpleType;
        //   148: dup            
        //   149: ldc_w           "getPrimitiveArrayKotlinType(...)"
        //   152: invokestatic    xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //   155: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;
        //   158: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/TypedArrayValue.<init>:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/types/KotlinType;)V
        //   161: checkcast       Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   164: goto            188
        //   167: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //   170: dup            
        //   171: aload           elements
        //   173: aload_3         /* componentType */
        //   174: astore          20
        //   176: new             Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory$$Lambda$0;
        //   179: dup            
        //   180: aload           20
        //   182: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ConstantValueFactory$$Lambda$0.<init>:(Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)V
        //   185: invokespecial   xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue.<init>:(Ljava/util/List;Lxyz/jpenilla/announcerplus/lib/kotlin/jvm/functions/Function1;)V
        //   188: areturn        
        //    Signature:
        //  (Ljava/util/List<*>;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/ModuleDescriptor;Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/builtins/PrimitiveType;)Lxyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/resolve/constants/ArrayValue;
        //    StackMapTable: 00 06 FF 00 32 00 0D 07 00 02 00 07 00 F2 07 00 96 00 00 00 00 07 00 EC 00 00 00 07 00 F4 00 00 F7 00 3F 07 00 38 00 FF 00 03 00 09 00 00 07 00 F2 07 00 96 00 00 00 00 07 00 EC 00 00 FF 00 2F 00 05 00 00 00 07 00 96 07 01 03 00 00 FF 00 14 00 00 00 01 07 00 23
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final KotlinType createArrayValue$lambda$0(final PrimitiveType $componentType, final ModuleDescriptor it) {
        Intrinsics.checkNotNullParameter($componentType, "$componentType");
        Intrinsics.checkNotNullParameter(it, "it");
        final SimpleType primitiveArrayKotlinType = it.getBuiltIns().getPrimitiveArrayKotlinType($componentType);
        Intrinsics.checkNotNullExpressionValue(primitiveArrayKotlinType, "getPrimitiveArrayKotlinType(...)");
        return primitiveArrayKotlinType;
    }
    
    static {
        INSTANCE = new ConstantValueFactory();
    }
}
