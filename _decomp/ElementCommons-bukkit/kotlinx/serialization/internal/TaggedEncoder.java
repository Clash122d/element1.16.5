// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.ExperimentalSerializationApi;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.SerializationStrategy;
import java.util.Collection;
import kotlinx.serialization.SerializationException;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.encoding.Encoder;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00028\u0000*\u00020\b2\u0006\u0010\t\u001a\u00020\nH$¢\u0006\u0002\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0002H\u0014¢\u0006\u0002\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\nH\u0014¢\u0006\u0002\u0010\u0019J\u001d\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u001bH\u0014¢\u0006\u0002\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u001eH\u0014¢\u0006\u0002\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020!H\u0014¢\u0006\u0002\u0010\"J\u001d\u0010#\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020$H\u0014¢\u0006\u0002\u0010%J\u001d\u0010&\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020'H\u0014¢\u0006\u0002\u0010(J\u001d\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020*H\u0014¢\u0006\u0002\u0010+J\u001d\u0010,\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020-H\u0014¢\u0006\u0002\u0010.J\u001d\u0010/\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u000200H\u0014¢\u0006\u0002\u00101J%\u00102\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u00103\u001a\u00020\b2\u0006\u00104\u001a\u00020\nH\u0014¢\u0006\u0002\u00105J\u001d\u00106\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00028\u00002\u0006\u00107\u001a\u00020\bH\u0014¢\u0006\u0002\u00108J\u0010\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\bH\u0016J\u0018\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010=\u001a\u00020\u0011H\u0016J\b\u0010>\u001a\u00020\u0011H\u0016J\u000e\u0010?\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020*J\u000e\u0010@\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u001bJ\u000e\u0010A\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u001eJ\u000e\u0010B\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\nJ\u000e\u0010C\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020!J\u000e\u0010D\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020$J\u000e\u0010E\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020'J\u000e\u0010F\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020-J\u000e\u0010G\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u000200J\u0016\u0010H\u001a\u00020\u00112\u0006\u00103\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010I\u001a\u00020\u00042\u0006\u0010:\u001a\u00020\bH\u0016J\u000e\u0010J\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\bJ\u0010\u0010K\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\bH\u0014J\u001e\u0010L\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020*J\u001e\u0010M\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001bJ\u001e\u0010N\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u001eJ\u001e\u0010O\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nJ\u001e\u0010P\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020!J\u001e\u0010Q\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020$J\u001e\u0010R\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020'J\u001e\u0010S\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020-J\u001e\u0010T\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u0013\u001a\u000200J\u0016\u0010U\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ?\u0010V\u001a\u00020\u0011\"\n\b\u0001\u0010W*\u0004\u0018\u00010\u00022\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010X\u001a\b\u0012\u0004\u0012\u0002HW0Y2\u0006\u0010\u0013\u001a\u0002HWH\u0016¢\u0006\u0002\u0010ZJ?\u0010[\u001a\u00020\u0011\"\b\b\u0001\u0010W*\u00020\u00022\u0006\u0010:\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\f\u0010X\u001a\b\u0012\u0004\u0012\u0002HW0Y2\b\u0010\u0013\u001a\u0004\u0018\u0001HWH\u0016¢\u0006\u0002\u0010ZJ\u0015\u0010c\u001a\u00020\u00112\u0006\u0010d\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010\u0016J\r\u0010e\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010`R\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\\\u001a\b\u0012\u0004\u0012\u00028\u00000]X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010^\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`R\u0016\u0010a\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bb\u0010`¨\u0006f" }, d2 = { "Lkotlinx/serialization/internal/TaggedEncoder;", "Tag", "", "Lkotlinx/serialization/encoding/Encoder;", "Lkotlinx/serialization/encoding/CompositeEncoder;", "<init>", "()V", "getTag", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "encodeTaggedValue", "", "tag", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "encodeTaggedNonNullMark", "(Ljava/lang/Object;)V", "encodeTaggedNull", "encodeTaggedInt", "(Ljava/lang/Object;I)V", "encodeTaggedByte", "", "(Ljava/lang/Object;B)V", "encodeTaggedShort", "", "(Ljava/lang/Object;S)V", "encodeTaggedLong", "", "(Ljava/lang/Object;J)V", "encodeTaggedFloat", "", "(Ljava/lang/Object;F)V", "encodeTaggedDouble", "", "(Ljava/lang/Object;D)V", "encodeTaggedBoolean", "", "(Ljava/lang/Object;Z)V", "encodeTaggedChar", "", "(Ljava/lang/Object;C)V", "encodeTaggedString", "", "(Ljava/lang/Object;Ljava/lang/String;)V", "encodeTaggedEnum", "enumDescriptor", "ordinal", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;I)V", "encodeTaggedInline", "inlineDescriptor", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Encoder;", "encodeInline", "descriptor", "encodeElement", "desc", "encodeNotNullMark", "encodeNull", "encodeBoolean", "encodeByte", "encodeShort", "encodeInt", "encodeLong", "encodeFloat", "encodeDouble", "encodeChar", "encodeString", "encodeEnum", "beginStructure", "endStructure", "endEncode", "encodeBooleanElement", "encodeByteElement", "encodeShortElement", "encodeIntElement", "encodeLongElement", "encodeFloatElement", "encodeDoubleElement", "encodeCharElement", "encodeStringElement", "encodeInlineElement", "encodeSerializableElement", "T", "serializer", "Lkotlinx/serialization/SerializationStrategy;", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/SerializationStrategy;Ljava/lang/Object;)V", "encodeNullableSerializableElement", "tagStack", "Ljava/util/ArrayList;", "currentTag", "getCurrentTag", "()Ljava/lang/Object;", "currentTagOrNull", "getCurrentTagOrNull", "pushTag", "name", "popTag", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedEncoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,342:1\n1#2:343\n*E\n" })
public abstract class TaggedEncoder<Tag> implements Encoder, CompositeEncoder
{
    @NotNull
    private final ArrayList<Tag> tagStack;
    
    public TaggedEncoder() {
        this.tagStack = new ArrayList<Tag>();
    }
    
    protected abstract Tag getTag(@NotNull final SerialDescriptor p0, final int p1);
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return SerializersModuleBuildersKt.EmptySerializersModule();
    }
    
    protected void encodeTaggedValue(final Tag tag, @NotNull final Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        throw new SerializationException("Non-serializable " + Reflection.getOrCreateKotlinClass(value.getClass()) + " is not supported by " + Reflection.getOrCreateKotlinClass(this.getClass()) + " encoder");
    }
    
    protected void encodeTaggedNonNullMark(final Tag tag) {
    }
    
    protected void encodeTaggedNull(final Tag tag) {
        throw new SerializationException("null is not supported");
    }
    
    protected void encodeTaggedInt(final Tag tag, final int value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedByte(final Tag tag, final byte value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedShort(final Tag tag, final short value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedLong(final Tag tag, final long value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedFloat(final Tag tag, final float value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedDouble(final Tag tag, final double value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedBoolean(final Tag tag, final boolean value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedChar(final Tag tag, final char value) {
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedString(final Tag tag, @NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.encodeTaggedValue(tag, value);
    }
    
    protected void encodeTaggedEnum(final Tag tag, @NotNull final SerialDescriptor enumDescriptor, final int ordinal) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        this.encodeTaggedValue(tag, ordinal);
    }
    
    @NotNull
    protected Encoder encodeTaggedInline(final Tag tag, @NotNull final SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        final TaggedEncoder $this$encodeTaggedInline_u24lambda_u240 = this;
        final int n = 0;
        $this$encodeTaggedInline_u24lambda_u240.pushTag(tag);
        return this;
    }
    
    @NotNull
    @Override
    public Encoder encodeInline(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.encodeTaggedInline(this.popTag(), descriptor);
    }
    
    private final boolean encodeElement(final SerialDescriptor desc, final int index) {
        final Object tag = this.getTag(desc, index);
        this.pushTag(tag);
        return true;
    }
    
    @Override
    public void encodeNotNullMark() {
        this.encodeTaggedNonNullMark(this.getCurrentTag());
    }
    
    @Override
    public void encodeNull() {
        this.encodeTaggedNull(this.popTag());
    }
    
    @Override
    public final void encodeBoolean(final boolean value) {
        this.encodeTaggedBoolean(this.popTag(), value);
    }
    
    @Override
    public final void encodeByte(final byte value) {
        this.encodeTaggedByte(this.popTag(), value);
    }
    
    @Override
    public final void encodeShort(final short value) {
        this.encodeTaggedShort(this.popTag(), value);
    }
    
    @Override
    public final void encodeInt(final int value) {
        this.encodeTaggedInt(this.popTag(), value);
    }
    
    @Override
    public final void encodeLong(final long value) {
        this.encodeTaggedLong(this.popTag(), value);
    }
    
    @Override
    public final void encodeFloat(final float value) {
        this.encodeTaggedFloat(this.popTag(), value);
    }
    
    @Override
    public final void encodeDouble(final double value) {
        this.encodeTaggedDouble(this.popTag(), value);
    }
    
    @Override
    public final void encodeChar(final char value) {
        this.encodeTaggedChar(this.popTag(), value);
    }
    
    @Override
    public final void encodeString(@NotNull final String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.encodeTaggedString(this.popTag(), value);
    }
    
    @Override
    public final void encodeEnum(@NotNull final SerialDescriptor enumDescriptor, final int index) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        this.encodeTaggedEnum(this.popTag(), enumDescriptor, index);
    }
    
    @NotNull
    @Override
    public CompositeEncoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }
    
    @Override
    public final void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!this.tagStack.isEmpty()) {
            this.popTag();
        }
        this.endEncode(descriptor);
    }
    
    protected void endEncode(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
    
    @Override
    public final void encodeBooleanElement(@NotNull final SerialDescriptor descriptor, final int index, final boolean value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedBoolean(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeByteElement(@NotNull final SerialDescriptor descriptor, final int index, final byte value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedByte(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeShortElement(@NotNull final SerialDescriptor descriptor, final int index, final short value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedShort(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeIntElement(@NotNull final SerialDescriptor descriptor, final int index, final int value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedInt(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeLongElement(@NotNull final SerialDescriptor descriptor, final int index, final long value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedLong(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeFloatElement(@NotNull final SerialDescriptor descriptor, final int index, final float value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedFloat(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeDoubleElement(@NotNull final SerialDescriptor descriptor, final int index, final double value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedDouble(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeCharElement(@NotNull final SerialDescriptor descriptor, final int index, final char value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        this.encodeTaggedChar(this.getTag(descriptor, index), value);
    }
    
    @Override
    public final void encodeStringElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final String value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(value, "value");
        this.encodeTaggedString(this.getTag(descriptor, index), value);
    }
    
    @NotNull
    @Override
    public final Encoder encodeInlineElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.encodeTaggedInline(this.getTag(descriptor, index), descriptor.getElementDescriptor(index));
    }
    
    @Override
    public <T> void encodeSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final SerializationStrategy<? super T> serializer, final T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (this.encodeElement(descriptor, index)) {
            this.encodeSerializableValue(serializer, value);
        }
    }
    
    @Override
    public <T> void encodeNullableSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final SerializationStrategy<? super T> serializer, @Nullable final T value) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        if (this.encodeElement(descriptor, index)) {
            this.encodeNullableSerializableValue(serializer, value);
        }
    }
    
    protected final Tag getCurrentTag() {
        return CollectionsKt___CollectionsKt.last((List<? extends Tag>)this.tagStack);
    }
    
    @Nullable
    protected final Tag getCurrentTagOrNull() {
        return CollectionsKt___CollectionsKt.lastOrNull((List<? extends Tag>)this.tagStack);
    }
    
    protected final void pushTag(final Tag name) {
        this.tagStack.add(name);
    }
    
    protected final Tag popTag() {
        if (!this.tagStack.isEmpty()) {
            return this.tagStack.remove(CollectionsKt__CollectionsKt.getLastIndex((List<?>)this.tagStack));
        }
        throw new SerializationException("No tag in stack for requested element");
    }
    
    @NotNull
    @Override
    public CompositeEncoder beginCollection(@NotNull final SerialDescriptor descriptor, final int collectionSize) {
        return Encoder.DefaultImpls.beginCollection(this, descriptor, collectionSize);
    }
    
    @Override
    public <T> void encodeSerializableValue(@NotNull final SerializationStrategy<? super T> serializer, final T value) {
        Encoder.DefaultImpls.encodeSerializableValue(this, serializer, value);
    }
    
    @ExperimentalSerializationApi
    @Override
    public <T> void encodeNullableSerializableValue(@NotNull final SerializationStrategy<? super T> serializer, @Nullable final T value) {
        Encoder.DefaultImpls.encodeNullableSerializableValue(this, serializer, value);
    }
    
    @ExperimentalSerializationApi
    @Override
    public boolean shouldEncodeElementDefault(@NotNull final SerialDescriptor descriptor, final int index) {
        return CompositeEncoder.DefaultImpls.shouldEncodeElementDefault(this, descriptor, index);
    }
}
