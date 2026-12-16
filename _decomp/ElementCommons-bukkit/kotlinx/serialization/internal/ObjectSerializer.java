// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.descriptors.SerialKind;
import kotlin.Unit;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0007\u0010\bB'\b\u0011\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0007\u0010\fJ\u001d\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u001bJ\u0015\u0010\u001c\u001a\u00028\u00002\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fR\u0010\u0010\u0006\u001a\u00028\u0000X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006 " }, d2 = { "Lkotlinx/serialization/internal/ObjectSerializer;", "T", "", "Lkotlinx/serialization/KSerializer;", "serialName", "", "objectInstance", "<init>", "(Ljava/lang/String;Ljava/lang/Object;)V", "classAnnotations", "", "", "(Ljava/lang/String;Ljava/lang/Object;[Ljava/lang/annotation/Annotation;)V", "Ljava/lang/Object;", "_annotations", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor$delegate", "Lkotlin/Lazy;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)V", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "(Lkotlinx/serialization/encoding/Decoder;)Ljava/lang/Object;", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nObjectSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n+ 2 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,57:1\n570#2,4:58\n*S KotlinDebug\n*F\n+ 1 ObjectSerializer.kt\nkotlinx/serialization/internal/ObjectSerializer\n*L\n43#1:58,4\n*E\n" })
public final class ObjectSerializer<T> implements KSerializer<T>
{
    @NotNull
    private final T objectInstance;
    @NotNull
    private List<? extends Annotation> _annotations;
    @NotNull
    private final Lazy descriptor$delegate;
    
    public ObjectSerializer(@NotNull final String serialName, @NotNull final T objectInstance) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        this.objectInstance = objectInstance;
        this._annotations = CollectionsKt__CollectionsKt.emptyList();
        this.descriptor$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)ObjectSerializer::descriptor_delegate$lambda$1);
    }
    
    @PublishedApi
    public ObjectSerializer(@NotNull final String serialName, @NotNull final T objectInstance, @NotNull final Annotation[] classAnnotations) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(objectInstance, "objectInstance");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this(serialName, objectInstance);
        this._annotations = ArraysKt___ArraysJvmKt.asList(classAnnotations);
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor$delegate.getValue();
    }
    
    @Override
    public void serialize(@NotNull final Encoder encoder, @NotNull final T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        encoder.beginStructure(this.getDescriptor()).endStructure(this.getDescriptor());
    }
    
    @NotNull
    @Override
    public T deserialize(@NotNull final Decoder decoder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "decoder"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* decoder */
        //     7: astore_2       
        //     8: aload_0         /* this */
        //     9: invokevirtual   kotlinx/serialization/internal/ObjectSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    12: astore_3        /* descriptor$iv */
        //    13: iconst_0       
        //    14: istore          $i$f$decodeStructure
        //    16: aload_2         /* $this$decodeStructure$iv */
        //    17: aload_3         /* descriptor$iv */
        //    18: invokeinterface kotlinx/serialization/encoding/Decoder.beginStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/CompositeDecoder;
        //    23: astore          composite$iv
        //    25: aload           composite$iv
        //    27: astore          $this$deserialize_u24lambda_u242
        //    29: iconst_0       
        //    30: istore          $i$a$-decodeStructure-ObjectSerializer$deserialize$1
        //    32: aload           $this$deserialize_u24lambda_u242
        //    34: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeSequentially:()Z
        //    39: ifeq            45
        //    42: goto            95
        //    45: aload           $this$deserialize_u24lambda_u242
        //    47: aload_0         /* this */
        //    48: invokevirtual   kotlinx/serialization/internal/ObjectSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    51: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.decodeElementIndex:(Lkotlinx/serialization/descriptors/SerialDescriptor;)I
        //    56: istore          index
        //    58: iload           index
        //    60: iconst_m1      
        //    61: if_icmpne       67
        //    64: goto            95
        //    67: new             Lkotlinx/serialization/SerializationException;
        //    70: dup            
        //    71: new             Ljava/lang/StringBuilder;
        //    74: dup            
        //    75: invokespecial   java/lang/StringBuilder.<init>:()V
        //    78: ldc             "Unexpected index "
        //    80: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    83: iload           index
        //    85: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //    88: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    91: invokespecial   kotlinx/serialization/SerializationException.<init>:(Ljava/lang/String;)V
        //    94: athrow         
        //    95: getstatic       kotlin/Unit.INSTANCE:Lkotlin/Unit;
        //    98: astore          result$iv
        //   100: aload           composite$iv
        //   102: aload_3         /* descriptor$iv */
        //   103: invokeinterface kotlinx/serialization/encoding/CompositeDecoder.endStructure:(Lkotlinx/serialization/descriptors/SerialDescriptor;)V
        //   108: nop            
        //   109: aload_0         /* this */
        //   110: getfield        kotlinx/serialization/internal/ObjectSerializer.objectInstance:Ljava/lang/Object;
        //   113: areturn        
        //    Signature:
        //  (Lkotlinx/serialization/encoding/Decoder;)TT;
        //    StackMapTable: 00 03 FF 00 2D 00 08 07 00 02 07 00 9B 07 00 9B 07 00 86 01 07 00 A0 07 00 A0 01 00 00 FC 00 15 01 FA 00 1B
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final Unit descriptor_delegate$lambda$1$lambda$0(final ObjectSerializer this$0, final ClassSerialDescriptorBuilder $this$buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$buildSerialDescriptor, "$this$buildSerialDescriptor");
        $this$buildSerialDescriptor.setAnnotations(this$0._annotations);
        return Unit.INSTANCE;
    }
    
    private static final SerialDescriptor descriptor_delegate$lambda$1(final String $serialName, final ObjectSerializer this$0) {
        Intrinsics.checkNotNullParameter($serialName, "$serialName");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return SerialDescriptorsKt.buildSerialDescriptor($serialName, StructureKind.OBJECT.INSTANCE, new SerialDescriptor[0], ObjectSerializer::descriptor_delegate$lambda$1$lambda$0);
    }
}
