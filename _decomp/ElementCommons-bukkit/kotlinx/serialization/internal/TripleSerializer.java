// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import java.util.List;
import kotlin.Unit;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlin.Triple;
import kotlinx.serialization.KSerializer;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004B1\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ*\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005H\u0016J\"\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\"\u0010\u0017\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b" }, d2 = { "Lkotlinx/serialization/internal/TripleSerializer;", "A", "B", "C", "Lkotlinx/serialization/KSerializer;", "Lkotlin/Triple;", "aSerializer", "bSerializer", "cSerializer", "<init>", "(Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;Lkotlinx/serialization/KSerializer;)V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "decodeSequentially", "composite", "Lkotlinx/serialization/encoding/CompositeDecoder;", "decodeStructure", "kotlinx-serialization-core" })
@PublishedApi
public final class TripleSerializer<A, B, C> implements KSerializer<Triple<? extends A, ? extends B, ? extends C>>
{
    @NotNull
    private final KSerializer<A> aSerializer;
    @NotNull
    private final KSerializer<B> bSerializer;
    @NotNull
    private final KSerializer<C> cSerializer;
    @NotNull
    private final SerialDescriptor descriptor;
    
    public TripleSerializer(@NotNull final KSerializer<A> aSerializer, @NotNull final KSerializer<B> bSerializer, @NotNull final KSerializer<C> cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        this.aSerializer = aSerializer;
        this.bSerializer = bSerializer;
        this.cSerializer = cSerializer;
        this.descriptor = SerialDescriptorsKt.buildClassSerialDescriptor("kotlin.Triple", new SerialDescriptor[0], TripleSerializer::descriptor$lambda$0);
    }
    
    @NotNull
    @Override
    public SerialDescriptor getDescriptor() {
        return this.descriptor;
    }
    
    @Override
    public void serialize(@NotNull final Encoder encoder, @NotNull final Triple<? extends A, ? extends B, ? extends C> value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        final CompositeEncoder structuredEncoder = encoder.beginStructure(this.getDescriptor());
        structuredEncoder.encodeSerializableElement(this.getDescriptor(), 0, this.aSerializer, value.getFirst());
        structuredEncoder.encodeSerializableElement(this.getDescriptor(), 1, this.bSerializer, value.getSecond());
        structuredEncoder.encodeSerializableElement(this.getDescriptor(), 2, this.cSerializer, value.getThird());
        structuredEncoder.endStructure(this.getDescriptor());
    }
    
    @NotNull
    @Override
    public Triple<A, B, C> deserialize(@NotNull final Decoder decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        final CompositeDecoder composite = decoder.beginStructure(this.getDescriptor());
        if (composite.decodeSequentially()) {
            return this.decodeSequentially(composite);
        }
        return this.decodeStructure(composite);
    }
    
    private final Triple<A, B, C> decodeSequentially(final CompositeDecoder composite) {
        final Object a = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 0, this.aSerializer, null, 8, null);
        final Object b = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 1, this.bSerializer, null, 8, null);
        final Object c = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 2, this.cSerializer, null, 8, null);
        composite.endStructure(this.getDescriptor());
        return new Triple<A, B, C>((A)a, (B)b, (C)c);
    }
    
    private final Triple<A, B, C> decodeStructure(final CompositeDecoder composite) {
        Object a = TuplesKt.access$getNULL$p();
        Object b = TuplesKt.access$getNULL$p();
        Object c = TuplesKt.access$getNULL$p();
        while (true) {
            final int index = composite.decodeElementIndex(this.getDescriptor());
            switch (index) {
                case -1: {
                    composite.endStructure(this.getDescriptor());
                    if (a == TuplesKt.access$getNULL$p()) {
                        throw new SerializationException("Element 'first' is missing");
                    }
                    if (b == TuplesKt.access$getNULL$p()) {
                        throw new SerializationException("Element 'second' is missing");
                    }
                    if (c == TuplesKt.access$getNULL$p()) {
                        throw new SerializationException("Element 'third' is missing");
                    }
                    return new Triple<A, B, C>((A)a, (B)b, (C)c);
                }
                case 0: {
                    a = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 0, this.aSerializer, null, 8, null);
                    continue;
                }
                case 1: {
                    b = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 1, this.bSerializer, null, 8, null);
                    continue;
                }
                case 2: {
                    c = CompositeDecoder.DefaultImpls.decodeSerializableElement$default(composite, this.getDescriptor(), 2, this.cSerializer, null, 8, null);
                    continue;
                }
                default: {
                    throw new SerializationException("Unexpected index " + index);
                }
            }
        }
    }
    
    private static final Unit descriptor$lambda$0(final TripleSerializer this$0, final ClassSerialDescriptorBuilder $this$buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($this$buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default($this$buildClassSerialDescriptor, "first", this$0.aSerializer.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default($this$buildClassSerialDescriptor, "second", this$0.bSerializer.getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default($this$buildClassSerialDescriptor, "third", this$0.cSerializer.getDescriptor(), null, false, 12, null);
        return Unit.INSTANCE;
    }
}
