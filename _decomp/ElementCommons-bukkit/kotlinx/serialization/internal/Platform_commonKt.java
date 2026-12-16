// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KTypeParameter;
import kotlin.reflect.KType;
import kotlinx.serialization.SerializationException;
import kotlin.reflect.KClass;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.SerializationStrategy;
import kotlin.PublishedApi;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.Nullable;
import java.util.List;
import java.util.Collection;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000^\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0000\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bH\u0000¢\u0006\u0002\u0010\t\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000b\"\u0004\b\u0000\u0010\f*\u0006\u0012\u0002\b\u00030\u000bH\u0081\b\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\r\"\u0004\b\u0000\u0010\f*\u0006\u0012\u0002\b\u00030\rH\u0081\b\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\f0\u000e\"\u0004\b\u0000\u0010\f*\u0006\u0012\u0002\b\u00030\u000eH\u0081\b\u001a\u0010\u0010\u000f\u001a\u00020\u0010*\u0006\u0012\u0002\b\u00030\u0011H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u0002*\u0006\u0012\u0002\b\u00030\u0011H\u0000\u001a\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0002H\u0000\u001a\u0012\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011*\u00020\u0016H\u0000\u001a\f\u0010\u0017\u001a\u00020\u0016*\u00020\u0018H\u0000\u001a6\u0010\u0019\u001a\u00020\u001a\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\u001b*\b\u0012\u0004\u0012\u0002H\f0\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\u001b0\u001eH\u0080\b\u00f8\u0001\u0000\"\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001f" }, d2 = { "cachedSerialNames", "", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "EMPTY_DESCRIPTOR_ARRAY", "", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "compactArray", "", "(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;", "cast", "Lkotlinx/serialization/KSerializer;", "T", "Lkotlinx/serialization/SerializationStrategy;", "Lkotlinx/serialization/DeserializationStrategy;", "serializerNotRegistered", "", "Lkotlin/reflect/KClass;", "notRegisteredMessage", "className", "kclass", "", "Lkotlin/reflect/KType;", "typeOrThrow", "Lkotlin/reflect/KTypeProjection;", "elementsHashCodeBy", "", "K", "", "selector", "Lkotlin/Function1;", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nPlatform.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,190:1\n1#2:191\n37#3,2:192\n1797#4,3:194\n*S KotlinDebug\n*F\n+ 1 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n74#1:192,2\n160#1:194,3\n*E\n" })
public final class Platform_commonKt
{
    @NotNull
    private static final SerialDescriptor[] EMPTY_DESCRIPTOR_ARRAY;
    
    @NotNull
    public static final Set<String> cachedSerialNames(@NotNull final SerialDescriptor $this$cachedSerialNames) {
        Intrinsics.checkNotNullParameter($this$cachedSerialNames, "<this>");
        if ($this$cachedSerialNames instanceof CachedNames) {
            return ((CachedNames)$this$cachedSerialNames).getSerialNames();
        }
        final HashSet result = new HashSet($this$cachedSerialNames.getElementsCount());
        for (int i = 0; i < $this$cachedSerialNames.getElementsCount(); ++i) {
            result.add($this$cachedSerialNames.getElementName(i));
        }
        return result;
    }
    
    @NotNull
    public static final SerialDescriptor[] compactArray(@Nullable final List<? extends SerialDescriptor> $this$compactArray) {
        final List it = $this$compactArray;
        final int n = 0;
        final Collection collection = it;
        List<? extends SerialDescriptor> list;
        List<? extends SerialDescriptor> list2;
        if (collection != null && !collection.isEmpty()) {
            list = $this$compactArray;
            list2 = $this$compactArray;
        }
        else {
            list = (list2 = null);
        }
        if (list2 != null) {
            final Collection $this$toTypedArray$iv = list;
            final int $i$f$toTypedArray = 0;
            final Collection thisCollection$iv = $this$toTypedArray$iv;
            final SerialDescriptor[] empty_DESCRIPTOR_ARRAY;
            if ((empty_DESCRIPTOR_ARRAY = thisCollection$iv.toArray(new SerialDescriptor[0])) != null) {
                return empty_DESCRIPTOR_ARRAY;
            }
        }
        return Platform_commonKt.EMPTY_DESCRIPTOR_ARRAY;
    }
    
    @PublishedApi
    @NotNull
    public static final <T> KSerializer<T> cast(@NotNull final KSerializer<?> $this$cast) {
        Intrinsics.checkNotNullParameter($this$cast, "<this>");
        final int $i$f$cast = 0;
        return (KSerializer<T>)$this$cast;
    }
    
    @PublishedApi
    @NotNull
    public static final <T> SerializationStrategy<T> cast(@NotNull final SerializationStrategy<?> $this$cast) {
        Intrinsics.checkNotNullParameter($this$cast, "<this>");
        final int $i$f$cast = 0;
        return (SerializationStrategy<T>)$this$cast;
    }
    
    @PublishedApi
    @NotNull
    public static final <T> DeserializationStrategy<T> cast(@NotNull final DeserializationStrategy<?> $this$cast) {
        Intrinsics.checkNotNullParameter($this$cast, "<this>");
        final int $i$f$cast = 0;
        return (DeserializationStrategy<T>)$this$cast;
    }
    
    @NotNull
    public static final Void serializerNotRegistered(@NotNull final KClass<?> $this$serializerNotRegistered) {
        Intrinsics.checkNotNullParameter($this$serializerNotRegistered, "<this>");
        throw new SerializationException(notRegisteredMessage($this$serializerNotRegistered));
    }
    
    @NotNull
    public static final String notRegisteredMessage(@NotNull final KClass<?> $this$notRegisteredMessage) {
        Intrinsics.checkNotNullParameter($this$notRegisteredMessage, "<this>");
        String simpleName;
        if ((simpleName = $this$notRegisteredMessage.getSimpleName()) == null) {
            simpleName = "<local class name not available>";
        }
        return notRegisteredMessage(simpleName);
    }
    
    @NotNull
    public static final String notRegisteredMessage(@NotNull final String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return "Serializer for class '" + className + "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n";
    }
    
    @NotNull
    public static final KClass<Object> kclass(@NotNull final KType $this$kclass) {
        Intrinsics.checkNotNullParameter($this$kclass, "<this>");
        final KClassifier t = $this$kclass.getClassifier();
        if (t instanceof KClass) {
            return (KClass)t;
        }
        if (t instanceof KTypeParameter) {
            throw new IllegalArgumentException("Captured type parameter " + t + " from generic non-reified function. Such functionality cannot be supported because " + t + " is erased, either specify serializer explicitly or make calling function inline with reified " + t + '.');
        }
        throw new IllegalArgumentException("Only KClass supported as classifier, got " + t);
    }
    
    @NotNull
    public static final KType typeOrThrow(@NotNull final KTypeProjection $this$typeOrThrow) {
        Intrinsics.checkNotNullParameter($this$typeOrThrow, "<this>");
        final KType type = $this$typeOrThrow.getType();
        if (type == null) {
            final int n = 0;
            throw new IllegalArgumentException(("Star projections in type arguments are not allowed, but had " + $this$typeOrThrow.getType()).toString());
        }
        return type;
    }
    
    public static final <T, K> int elementsHashCodeBy(@NotNull final Iterable<? extends T> $this$elementsHashCodeBy, @NotNull final Function1<? super T, ? extends K> selector) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* selector */
        //     7: ldc             "selector"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: iconst_0       
        //    13: istore_2        /* $i$f$elementsHashCodeBy */
        //    14: aload_0         /* $this$elementsHashCodeBy */
        //    15: astore_3       
        //    16: iconst_1       
        //    17: istore          initial$iv
        //    19: iconst_0       
        //    20: istore          $i$f$fold
        //    22: iload           initial$iv
        //    24: istore          accumulator$iv
        //    26: aload_3         /* $this$fold$iv */
        //    27: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    32: astore          7
        //    34: aload           7
        //    36: invokeinterface java/util/Iterator.hasNext:()Z
        //    41: ifeq            95
        //    44: aload           7
        //    46: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    51: astore          element$iv
        //    53: iload           accumulator$iv
        //    55: aload           element$iv
        //    57: astore          9
        //    59: istore          hash
        //    61: iconst_0       
        //    62: istore          $i$a$-fold-Platform_commonKt$elementsHashCodeBy$1
        //    64: bipush          31
        //    66: iload           hash
        //    68: imul           
        //    69: aload_1         /* selector */
        //    70: aload           element
        //    72: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
        //    77: dup            
        //    78: ifnull          87
        //    81: invokevirtual   java/lang/Object.hashCode:()I
        //    84: goto            89
        //    87: pop            
        //    88: iconst_0       
        //    89: iadd           
        //    90: istore          accumulator$iv
        //    92: goto            34
        //    95: iload           accumulator$iv
        //    97: ireturn        
        //    Signature:
        //  <T:Ljava/lang/Object;K:Ljava/lang/Object;>(Ljava/lang/Iterable<+TT;>;Lkotlin/jvm/functions/Function1<-TT;+TK;>;)I
        //    StackMapTable: 00 04 FF 00 22 00 08 07 00 D6 07 00 DC 01 07 00 D6 01 01 01 07 00 DE 00 00 FF 00 34 00 0C 07 00 D6 07 00 DC 01 07 00 D6 01 01 01 07 00 DE 07 00 04 07 00 04 01 01 00 02 01 07 00 04 FF 00 01 00 0C 07 00 D6 07 00 DC 01 07 00 D6 01 01 01 07 00 DE 07 00 04 07 00 04 01 01 00 02 01 01 FF 00 05 00 08 07 00 D6 07 00 DC 01 07 00 D6 01 01 01 07 00 DE 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        EMPTY_DESCRIPTOR_ARRAY = new SerialDescriptor[0];
    }
}
