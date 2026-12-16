// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.builtins;

import kotlinx.serialization.internal.NothingSerializer;
import kotlinx.serialization.internal.DurationSerializer;
import kotlin.time.Duration;
import kotlinx.serialization.internal.UShortSerializer;
import kotlin.UShort;
import kotlinx.serialization.internal.UByteSerializer;
import kotlin.UByte;
import kotlinx.serialization.internal.ULongSerializer;
import kotlin.ULong;
import kotlinx.serialization.internal.UIntSerializer;
import kotlin.UInt;
import kotlinx.serialization.internal.LinkedHashMapSerializer;
import kotlinx.serialization.internal.LinkedHashSetSerializer;
import java.util.Set;
import kotlinx.serialization.internal.ArrayListSerializer;
import java.util.List;
import kotlinx.serialization.internal.ReferenceArraySerializer;
import kotlin.reflect.KClass;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.internal.StringSerializer;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.serialization.internal.UnitSerializer;
import kotlin.Unit;
import kotlinx.serialization.internal.BooleanArraySerializer;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlinx.serialization.internal.DoubleArraySerializer;
import kotlinx.serialization.internal.DoubleSerializer;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlinx.serialization.internal.FloatArraySerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlinx.serialization.internal.ULongArraySerializer;
import kotlin.ULongArray;
import kotlinx.serialization.internal.LongArraySerializer;
import kotlinx.serialization.internal.LongSerializer;
import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.serialization.internal.UIntArraySerializer;
import kotlin.UIntArray;
import kotlinx.serialization.internal.IntArraySerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlin.jvm.internal.IntCompanionObject;
import kotlinx.serialization.internal.UShortArraySerializer;
import kotlin.UShortArray;
import kotlinx.serialization.internal.ShortArraySerializer;
import kotlinx.serialization.internal.ShortSerializer;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.ExperimentalUnsignedTypes;
import kotlinx.serialization.ExperimentalSerializationApi;
import kotlinx.serialization.internal.UByteArraySerializer;
import kotlin.UByteArray;
import kotlinx.serialization.internal.ByteArraySerializer;
import kotlinx.serialization.internal.ByteSerializer;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlinx.serialization.internal.CharArraySerializer;
import kotlinx.serialization.internal.CharSerializer;
import kotlin.jvm.internal.CharCompanionObject;
import kotlinx.serialization.internal.TripleSerializer;
import kotlin.Triple;
import kotlinx.serialization.internal.MapEntrySerializer;
import java.util.Map;
import kotlinx.serialization.internal.PairSerializer;
import kotlin.Pair;
import kotlinx.serialization.internal.NullableSerializer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.KSerializer;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u008e\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010&\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0019\n\u0002\u0010\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0013\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0000\u001a@\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u000b0\t0\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0001\u001a@\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u000b0\u000f0\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0001\u001aZ\u0010\u0010\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0012\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u0002H\u00140\u00110\u0001\"\u0004\b\u0000\u0010\u0012\"\u0004\b\u0001\u0010\u0013\"\u0004\b\u0002\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00120\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00130\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0001\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001*\u00020\u001a\u001a\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0001\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0001*\u00020\u001e\u001a\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0001\u001a\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0001H\u0007\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020#0\u0001*\u00020$\u001a\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0001\u001a\u000e\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u0001H\u0007\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020)0\u0001*\u00020*\u001a\f\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u0001\u001a\u000e\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u0001H\u0007\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020/0\u0001*\u000200\u001a\f\u00101\u001a\b\u0012\u0004\u0012\u0002020\u0001\u001a\u000e\u00103\u001a\b\u0012\u0004\u0012\u0002040\u0001H\u0007\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002050\u0001*\u000206\u001a\f\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0001\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002090\u0001*\u00020:\u001a\f\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0001\u001a\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020=0\u0001*\u00020>¢\u0006\u0002\u0010?\u001a\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u0001\u001a\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020B0\u0001*\u00020B¢\u0006\u0002\u0010C\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020D0\u0001*\u00020E\u001a=\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002HH0G0\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003\"\f\b\u0001\u0010H\u0018\u0001*\u0004\u0018\u0001H\u00022\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HH0\u0001H\u0087\b\u001aF\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002HH0G0\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003\"\n\b\u0001\u0010H*\u0004\u0018\u0001H\u00022\f\u0010J\u001a\b\u0012\u0004\u0012\u0002H\u00020K2\f\u0010I\u001a\b\u0012\u0004\u0012\u0002HH0\u0001H\u0007\u001a&\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020M0\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a&\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020O0\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010I\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a@\u0010P\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u0002H\u000b0Q0\u0001\"\u0004\b\u0000\u0010\n\"\u0004\b\u0001\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\n0\u00012\f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0001\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020R0\u0001*\u00020S\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020T0\u0001*\u00020U\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020V0\u0001*\u00020W\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020X0\u0001*\u00020Y\u001a\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020Z0\u0001*\u00020[\u001a\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0\u0001H\u0007\"3\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00018F¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006^" }, d2 = { "nullable", "Lkotlinx/serialization/KSerializer;", "T", "", "getNullable$annotations", "(Lkotlinx/serialization/KSerializer;)V", "getNullable", "(Lkotlinx/serialization/KSerializer;)Lkotlinx/serialization/KSerializer;", "PairSerializer", "Lkotlin/Pair;", "K", "V", "keySerializer", "valueSerializer", "MapEntrySerializer", "", "TripleSerializer", "Lkotlin/Triple;", "A", "B", "C", "aSerializer", "bSerializer", "cSerializer", "serializer", "", "Lkotlin/Char$Companion;", "CharArraySerializer", "", "", "Lkotlin/Byte$Companion;", "ByteArraySerializer", "", "UByteArraySerializer", "Lkotlin/UByteArray;", "", "Lkotlin/Short$Companion;", "ShortArraySerializer", "", "UShortArraySerializer", "Lkotlin/UShortArray;", "", "Lkotlin/Int$Companion;", "IntArraySerializer", "", "UIntArraySerializer", "Lkotlin/UIntArray;", "", "Lkotlin/Long$Companion;", "LongArraySerializer", "", "ULongArraySerializer", "Lkotlin/ULongArray;", "", "Lkotlin/Float$Companion;", "FloatArraySerializer", "", "", "Lkotlin/Double$Companion;", "DoubleArraySerializer", "", "", "Lkotlin/Boolean$Companion;", "(Lkotlin/jvm/internal/BooleanCompanionObject;)Lkotlinx/serialization/KSerializer;", "BooleanArraySerializer", "", "", "(Lkotlin/Unit;)Lkotlinx/serialization/KSerializer;", "", "Lkotlin/String$Companion;", "ArraySerializer", "", "E", "elementSerializer", "kClass", "Lkotlin/reflect/KClass;", "ListSerializer", "", "SetSerializer", "", "MapSerializer", "", "Lkotlin/UInt;", "Lkotlin/UInt$Companion;", "Lkotlin/ULong;", "Lkotlin/ULong$Companion;", "Lkotlin/UByte;", "Lkotlin/UByte$Companion;", "Lkotlin/UShort;", "Lkotlin/UShort$Companion;", "Lkotlin/time/Duration;", "Lkotlin/time/Duration$Companion;", "NothingSerializer", "", "kotlinx-serialization-core" })
public final class BuiltinSerializersKt
{
    @NotNull
    public static final <T> KSerializer<T> getNullable(@NotNull final KSerializer<T> $this$nullable) {
        Intrinsics.checkNotNullParameter($this$nullable, "<this>");
        return $this$nullable.getDescriptor().isNullable() ? $this$nullable : new NullableSerializer<T>($this$nullable);
    }
    
    @NotNull
    public static final <K, V> KSerializer<Pair<K, V>> PairSerializer(@NotNull final KSerializer<K> keySerializer, @NotNull final KSerializer<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return (KSerializer)new PairSerializer((KSerializer<Object>)keySerializer, (KSerializer<Object>)valueSerializer);
    }
    
    @NotNull
    public static final <K, V> KSerializer<Map.Entry<K, V>> MapEntrySerializer(@NotNull final KSerializer<K> keySerializer, @NotNull final KSerializer<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return (KSerializer)new MapEntrySerializer((KSerializer<Object>)keySerializer, (KSerializer<Object>)valueSerializer);
    }
    
    @NotNull
    public static final <A, B, C> KSerializer<Triple<A, B, C>> TripleSerializer(@NotNull final KSerializer<A> aSerializer, @NotNull final KSerializer<B> bSerializer, @NotNull final KSerializer<C> cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        return (KSerializer)new TripleSerializer((KSerializer<Object>)aSerializer, (KSerializer<Object>)bSerializer, (KSerializer<Object>)cSerializer);
    }
    
    @NotNull
    public static final KSerializer<Character> serializer(@NotNull final CharCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return CharSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<char[]> CharArraySerializer() {
        return CharArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Byte> serializer(@NotNull final ByteCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return ByteSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<byte[]> ByteArraySerializer() {
        return ByteArraySerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final KSerializer<UByteArray> UByteArraySerializer() {
        return UByteArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Short> serializer(@NotNull final ShortCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return ShortSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<short[]> ShortArraySerializer() {
        return ShortArraySerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final KSerializer<UShortArray> UShortArraySerializer() {
        return UShortArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Integer> serializer(@NotNull final IntCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return IntSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<int[]> IntArraySerializer() {
        return IntArraySerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final KSerializer<UIntArray> UIntArraySerializer() {
        return UIntArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Long> serializer(@NotNull final LongCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return LongSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<long[]> LongArraySerializer() {
        return LongArraySerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @ExperimentalUnsignedTypes
    @NotNull
    public static final KSerializer<ULongArray> ULongArraySerializer() {
        return ULongArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Float> serializer(@NotNull final FloatCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return FloatSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<float[]> FloatArraySerializer() {
        return FloatArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Double> serializer(@NotNull final DoubleCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return DoubleSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<double[]> DoubleArraySerializer() {
        return DoubleArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Boolean> serializer(@NotNull final BooleanCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return BooleanSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<boolean[]> BooleanArraySerializer() {
        return BooleanArraySerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Unit> serializer(@NotNull final Unit $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return UnitSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<String> serializer(@NotNull final StringCompanionObject $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return StringSerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final <T, E extends T> KSerializer<E[]> ArraySerializer(@NotNull final KClass<T> kClass, @NotNull final KSerializer<E> elementSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return (KSerializer)new ReferenceArraySerializer((KClass<Object>)kClass, (KSerializer<Object>)elementSerializer);
    }
    
    @NotNull
    public static final <T> KSerializer<List<T>> ListSerializer(@NotNull final KSerializer<T> elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return (KSerializer)new ArrayListSerializer((KSerializer<Object>)elementSerializer);
    }
    
    @NotNull
    public static final <T> KSerializer<Set<T>> SetSerializer(@NotNull final KSerializer<T> elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return (KSerializer)new LinkedHashSetSerializer((KSerializer<Object>)elementSerializer);
    }
    
    @NotNull
    public static final <K, V> KSerializer<Map<K, V>> MapSerializer(@NotNull final KSerializer<K> keySerializer, @NotNull final KSerializer<V> valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return (KSerializer)new LinkedHashMapSerializer((KSerializer<Object>)keySerializer, (KSerializer<Object>)valueSerializer);
    }
    
    @NotNull
    public static final KSerializer<UInt> serializer(@NotNull final UInt.Companion $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return UIntSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<ULong> serializer(@NotNull final ULong.Companion $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return ULongSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<UByte> serializer(@NotNull final UByte.Companion $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return UByteSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<UShort> serializer(@NotNull final UShort.Companion $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return UShortSerializer.INSTANCE;
    }
    
    @NotNull
    public static final KSerializer<Duration> serializer(@NotNull final Duration.Companion $this$serializer) {
        Intrinsics.checkNotNullParameter($this$serializer, "<this>");
        return DurationSerializer.INSTANCE;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final KSerializer NothingSerializer() {
        return NothingSerializer.INSTANCE;
    }
}
