// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.ExperimentalSerializationApi;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.DeserializationStrategy;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.SerializationException;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.modules.SerializersModuleBuildersKt;
import kotlinx.serialization.modules.SerializersModule;
import org.jetbrains.annotations.NotNull;
import java.util.ArrayList;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;

@InternalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b'\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u00028\u0000*\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH$¢\u0006\u0002\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0015J\u0017\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u0015J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010\u001fJ\u0015\u0010 \u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010!J\u0015\u0010\"\u001a\u00020#2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010$J\u0015\u0010%\u001a\u00020&2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010'J\u0015\u0010(\u001a\u00020)2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010*J\u0015\u0010+\u001a\u00020,2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u0010-J\u0015\u0010.\u001a\u00020/2\u0006\u0010\u0011\u001a\u00028\u0000H\u0014¢\u0006\u0002\u00100J\u001d\u00101\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u00102\u001a\u00020\fH\u0014¢\u0006\u0002\u00103J\u001d\u00104\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u00105\u001a\u00020\fH\u0014¢\u0006\u0002\u00106J1\u00107\u001a\u0002H8\"\n\b\u0001\u00108*\u0004\u0018\u00010\u00022\f\u00109\u001a\b\u0012\u0004\u0012\u0002H80:2\b\u0010;\u001a\u0004\u0018\u0001H8H\u0014¢\u0006\u0002\u0010<J\u0010\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\fH\u0016J\b\u0010?\u001a\u00020\u0014H\u0016J\b\u0010@\u001a\u0004\u0018\u00010\u0017J\u0006\u0010A\u001a\u00020\u0014J\u0006\u0010B\u001a\u00020\u001bJ\u0006\u0010C\u001a\u00020\u001eJ\u0006\u0010D\u001a\u00020\u000eJ\u0006\u0010E\u001a\u00020#J\u0006\u0010F\u001a\u00020&J\u0006\u0010G\u001a\u00020)J\u0006\u0010H\u001a\u00020,J\u0006\u0010I\u001a\u00020/J\u000e\u0010J\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\fJ\u0010\u0010K\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\fH\u0016J\u0010\u0010L\u001a\u00020M2\u0006\u0010>\u001a\u00020\fH\u0016J\u0016\u0010N\u001a\u00020\u00142\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010O\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010P\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010Q\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010R\u001a\u00020#2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010S\u001a\u00020&2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010T\u001a\u00020)2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010U\u001a\u00020,2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010V\u001a\u00020/2\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u0016\u0010W\u001a\u00020\u00032\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ?\u0010X\u001a\u0002H8\"\n\b\u0001\u00108*\u0004\u0018\u00010\u00022\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u00109\u001a\b\u0012\u0004\u0012\u0002H80:2\b\u0010;\u001a\u0004\u0018\u0001H8¢\u0006\u0002\u0010YJA\u0010Z\u001a\u0004\u0018\u0001H8\"\b\b\u0001\u00108*\u00020\u00022\u0006\u0010>\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u000e\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H80:2\b\u0010;\u001a\u0004\u0018\u0001H8¢\u0006\u0002\u0010YJ)\u0010[\u001a\u0002H\\\"\u0004\b\u0001\u0010\\2\u0006\u0010\u0011\u001a\u00028\u00002\f\u0010]\u001a\b\u0012\u0004\u0012\u0002H\\0^H\u0002¢\u0006\u0002\u0010_J\u0015\u0010k\u001a\u00020M2\u0006\u0010l\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010mJ\u0016\u0010n\u001a\u00020M2\f\u0010o\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0004J\r\u0010q\u001a\u00028\u0000H\u0004¢\u0006\u0002\u0010hR\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR&\u0010`\u001a\u0012\u0012\u0004\u0012\u00028\u00000bj\b\u0012\u0004\u0012\u00028\u0000`aX\u0080\u0004¢\u0006\n\n\u0002\u0010e\u001a\u0004\bc\u0010dR\u0014\u0010f\u001a\u00028\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bg\u0010hR\u0016\u0010i\u001a\u0004\u0018\u00018\u00008DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bj\u0010hR\u000e\u0010p\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006r" }, d2 = { "Lkotlinx/serialization/internal/TaggedDecoder;", "Tag", "", "Lkotlinx/serialization/encoding/Decoder;", "Lkotlinx/serialization/encoding/CompositeDecoder;", "<init>", "()V", "serializersModule", "Lkotlinx/serialization/modules/SerializersModule;", "getSerializersModule", "()Lkotlinx/serialization/modules/SerializersModule;", "getTag", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "index", "", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/Object;", "decodeTaggedValue", "tag", "(Ljava/lang/Object;)Ljava/lang/Object;", "decodeTaggedNotNullMark", "", "(Ljava/lang/Object;)Z", "decodeTaggedNull", "", "(Ljava/lang/Object;)Ljava/lang/Void;", "decodeTaggedBoolean", "decodeTaggedByte", "", "(Ljava/lang/Object;)B", "decodeTaggedShort", "", "(Ljava/lang/Object;)S", "decodeTaggedInt", "(Ljava/lang/Object;)I", "decodeTaggedLong", "", "(Ljava/lang/Object;)J", "decodeTaggedFloat", "", "(Ljava/lang/Object;)F", "decodeTaggedDouble", "", "(Ljava/lang/Object;)D", "decodeTaggedChar", "", "(Ljava/lang/Object;)C", "decodeTaggedString", "", "(Ljava/lang/Object;)Ljava/lang/String;", "decodeTaggedEnum", "enumDescriptor", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "decodeTaggedInline", "inlineDescriptor", "(Ljava/lang/Object;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/encoding/Decoder;", "decodeSerializableValue", "T", "deserializer", "Lkotlinx/serialization/DeserializationStrategy;", "previousValue", "(Lkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "decodeInline", "descriptor", "decodeNotNullMark", "decodeNull", "decodeBoolean", "decodeByte", "decodeShort", "decodeInt", "decodeLong", "decodeFloat", "decodeDouble", "decodeChar", "decodeString", "decodeEnum", "beginStructure", "endStructure", "", "decodeBooleanElement", "decodeByteElement", "decodeShortElement", "decodeIntElement", "decodeLongElement", "decodeFloatElement", "decodeDoubleElement", "decodeCharElement", "decodeStringElement", "decodeInlineElement", "decodeSerializableElement", "(Lkotlinx/serialization/descriptors/SerialDescriptor;ILkotlinx/serialization/DeserializationStrategy;Ljava/lang/Object;)Ljava/lang/Object;", "decodeNullableSerializableElement", "tagBlock", "E", "block", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "tagStack", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "getTagStack$kotlinx_serialization_core", "()Ljava/util/ArrayList;", "Ljava/util/ArrayList;", "currentTag", "getCurrentTag", "()Ljava/lang/Object;", "currentTagOrNull", "getCurrentTagOrNull", "pushTag", "name", "(Ljava/lang/Object;)V", "copyTagsTo", "other", "flag", "popTag", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nTagged.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n*L\n1#1,342:1\n1#2:343\n270#3,2:344\n*S KotlinDebug\n*F\n+ 1 Tagged.kt\nkotlinx/serialization/internal/TaggedDecoder\n*L\n287#1:344,2\n*E\n" })
public abstract class TaggedDecoder<Tag> implements Decoder, CompositeDecoder
{
    @NotNull
    private final ArrayList<Tag> tagStack;
    private boolean flag;
    
    public TaggedDecoder() {
        this.tagStack = new ArrayList<Tag>();
    }
    
    @NotNull
    @Override
    public SerializersModule getSerializersModule() {
        return SerializersModuleBuildersKt.EmptySerializersModule();
    }
    
    protected abstract Tag getTag(@NotNull final SerialDescriptor p0, final int p1);
    
    @NotNull
    protected Object decodeTaggedValue(final Tag tag) {
        throw new SerializationException(Reflection.getOrCreateKotlinClass(this.getClass()) + " can't retrieve untyped values");
    }
    
    protected boolean decodeTaggedNotNullMark(final Tag tag) {
        return true;
    }
    
    @Nullable
    protected Void decodeTaggedNull(final Tag tag) {
        return null;
    }
    
    protected boolean decodeTaggedBoolean(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Boolean");
        return (boolean)decodeTaggedValue;
    }
    
    protected byte decodeTaggedByte(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Byte");
        return (byte)decodeTaggedValue;
    }
    
    protected short decodeTaggedShort(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Short");
        return (short)decodeTaggedValue;
    }
    
    protected int decodeTaggedInt(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Int");
        return (int)decodeTaggedValue;
    }
    
    protected long decodeTaggedLong(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Long");
        return (long)decodeTaggedValue;
    }
    
    protected float decodeTaggedFloat(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Float");
        return (float)decodeTaggedValue;
    }
    
    protected double decodeTaggedDouble(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Double");
        return (double)decodeTaggedValue;
    }
    
    protected char decodeTaggedChar(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Char");
        return (char)decodeTaggedValue;
    }
    
    @NotNull
    protected String decodeTaggedString(final Tag tag) {
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.String");
        return (String)decodeTaggedValue;
    }
    
    protected int decodeTaggedEnum(final Tag tag, @NotNull final SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        final Object decodeTaggedValue = this.decodeTaggedValue(tag);
        Intrinsics.checkNotNull(decodeTaggedValue, "null cannot be cast to non-null type kotlin.Int");
        return (int)decodeTaggedValue;
    }
    
    @NotNull
    protected Decoder decodeTaggedInline(final Tag tag, @NotNull final SerialDescriptor inlineDescriptor) {
        Intrinsics.checkNotNullParameter(inlineDescriptor, "inlineDescriptor");
        final TaggedDecoder $this$decodeTaggedInline_u24lambda_u240 = this;
        final int n = 0;
        $this$decodeTaggedInline_u24lambda_u240.pushTag(tag);
        return this;
    }
    
    protected <T> T decodeSerializableValue(@NotNull final DeserializationStrategy<? extends T> deserializer, @Nullable final T previousValue) {
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return this.decodeSerializableValue(deserializer);
    }
    
    @NotNull
    @Override
    public Decoder decodeInline(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedInline(this.popTag(), descriptor);
    }
    
    @Override
    public boolean decodeNotNullMark() {
        final Tag currentTagOrNull = this.getCurrentTagOrNull();
        if (currentTagOrNull == null) {
            return false;
        }
        final Object currentTag = currentTagOrNull;
        return this.decodeTaggedNotNullMark(currentTag);
    }
    
    @Nullable
    @Override
    public final Void decodeNull() {
        return null;
    }
    
    @Override
    public final boolean decodeBoolean() {
        return this.decodeTaggedBoolean(this.popTag());
    }
    
    @Override
    public final byte decodeByte() {
        return this.decodeTaggedByte(this.popTag());
    }
    
    @Override
    public final short decodeShort() {
        return this.decodeTaggedShort(this.popTag());
    }
    
    @Override
    public final int decodeInt() {
        return this.decodeTaggedInt(this.popTag());
    }
    
    @Override
    public final long decodeLong() {
        return this.decodeTaggedLong(this.popTag());
    }
    
    @Override
    public final float decodeFloat() {
        return this.decodeTaggedFloat(this.popTag());
    }
    
    @Override
    public final double decodeDouble() {
        return this.decodeTaggedDouble(this.popTag());
    }
    
    @Override
    public final char decodeChar() {
        return this.decodeTaggedChar(this.popTag());
    }
    
    @NotNull
    @Override
    public final String decodeString() {
        return this.decodeTaggedString(this.popTag());
    }
    
    @Override
    public final int decodeEnum(@NotNull final SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumDescriptor, "enumDescriptor");
        return this.decodeTaggedEnum(this.popTag(), enumDescriptor);
    }
    
    @NotNull
    @Override
    public CompositeDecoder beginStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this;
    }
    
    @Override
    public void endStructure(@NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
    }
    
    @Override
    public final boolean decodeBooleanElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedBoolean(this.getTag(descriptor, index));
    }
    
    @Override
    public final byte decodeByteElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedByte(this.getTag(descriptor, index));
    }
    
    @Override
    public final short decodeShortElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedShort(this.getTag(descriptor, index));
    }
    
    @Override
    public final int decodeIntElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedInt(this.getTag(descriptor, index));
    }
    
    @Override
    public final long decodeLongElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedLong(this.getTag(descriptor, index));
    }
    
    @Override
    public final float decodeFloatElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedFloat(this.getTag(descriptor, index));
    }
    
    @Override
    public final double decodeDoubleElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedDouble(this.getTag(descriptor, index));
    }
    
    @Override
    public final char decodeCharElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedChar(this.getTag(descriptor, index));
    }
    
    @NotNull
    @Override
    public final String decodeStringElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedString(this.getTag(descriptor, index));
    }
    
    @NotNull
    @Override
    public final Decoder decodeInlineElement(@NotNull final SerialDescriptor descriptor, final int index) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return this.decodeTaggedInline(this.getTag(descriptor, index), descriptor.getElementDescriptor(index));
    }
    
    @Override
    public final <T> T decodeSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final DeserializationStrategy<? extends T> deserializer, @Nullable final T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return this.tagBlock(this.getTag(descriptor, index), (Function0<? extends T>)TaggedDecoder::decodeSerializableElement$lambda$1);
    }
    
    @Nullable
    @Override
    public final <T> T decodeNullableSerializableElement(@NotNull final SerialDescriptor descriptor, final int index, @NotNull final DeserializationStrategy<? extends T> deserializer, @Nullable final T previousValue) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        return this.tagBlock(this.getTag(descriptor, index), (Function0<? extends T>)TaggedDecoder::decodeNullableSerializableElement$lambda$3);
    }
    
    private final <E> E tagBlock(final Tag tag, final Function0<? extends E> block) {
        this.pushTag(tag);
        final Object r = block.invoke();
        if (!this.flag) {
            this.popTag();
        }
        this.flag = false;
        return (E)r;
    }
    
    @NotNull
    public final ArrayList<Tag> getTagStack$kotlinx_serialization_core() {
        return this.tagStack;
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
    
    protected final void copyTagsTo(@NotNull final TaggedDecoder<Tag> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        other.tagStack.addAll((Collection<? extends Tag>)this.tagStack);
    }
    
    protected final Tag popTag() {
        final Object r = this.tagStack.remove(CollectionsKt__CollectionsKt.getLastIndex((List<?>)this.tagStack));
        this.flag = true;
        return (Tag)r;
    }
    
    @Override
    public <T> T decodeSerializableValue(@NotNull final DeserializationStrategy<? extends T> deserializer) {
        return Decoder.DefaultImpls.decodeSerializableValue((Decoder)this, deserializer);
    }
    
    @ExperimentalSerializationApi
    @Nullable
    @Override
    public <T> T decodeNullableSerializableValue(@NotNull final DeserializationStrategy<? extends T> deserializer) {
        return Decoder.DefaultImpls.decodeNullableSerializableValue((Decoder)this, deserializer);
    }
    
    @ExperimentalSerializationApi
    @Override
    public boolean decodeSequentially() {
        return CompositeDecoder.DefaultImpls.decodeSequentially(this);
    }
    
    @Override
    public int decodeCollectionSize(@NotNull final SerialDescriptor descriptor) {
        return CompositeDecoder.DefaultImpls.decodeCollectionSize(this, descriptor);
    }
    
    private static final Object decodeSerializableElement$lambda$1(final TaggedDecoder this$0, final DeserializationStrategy $deserializer, final Object $previousValue) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($deserializer, "$deserializer");
        return this$0.decodeSerializableValue($deserializer, $previousValue);
    }
    
    private static final Object decodeNullableSerializableElement$lambda$3(final TaggedDecoder this$0, final DeserializationStrategy $deserializer, final Object $previousValue) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter($deserializer, "$deserializer");
        final Decoder $this$decodeIfNullable$iv = this$0;
        final int $i$f$decodeIfNullable = 0;
        final boolean isNullabilitySupported$iv = $deserializer.getDescriptor().isNullable();
        Object o;
        if (isNullabilitySupported$iv || $this$decodeIfNullable$iv.decodeNotNullMark()) {
            final int n = 0;
            o = this$0.decodeSerializableValue($deserializer, $previousValue);
        }
        else {
            o = $this$decodeIfNullable$iv.decodeNull();
        }
        return o;
    }
}
