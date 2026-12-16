// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import kotlinx.serialization.KSerializer;
import java.util.List;
import kotlinx.serialization.modules.SerializersModule;
import kotlinx.serialization.ExperimentalSerializationApi;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.internal.SerialDescriptorForNullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0002*\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0007\u001a\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b*\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0007\u001a\u0018\u0010\f\u001a\u00020\u0002*\u00020\u00022\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0001H\u0000\"$\u0010\u0000\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u00028FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e" }, d2 = { "capturedKClass", "Lkotlin/reflect/KClass;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getCapturedKClass$annotations", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "getCapturedKClass", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlin/reflect/KClass;", "getContextualDescriptor", "Lkotlinx/serialization/modules/SerializersModule;", "descriptor", "getPolymorphicDescriptors", "", "withContext", "context", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nContextAware.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1#2:112\n1557#3:113\n1628#3,3:114\n*S KotlinDebug\n*F\n+ 1 ContextAware.kt\nkotlinx/serialization/descriptors/ContextAwareKt\n*L\n76#1:113\n76#1:114,3\n*E\n" })
public final class ContextAwareKt
{
    @Nullable
    public static final KClass<?> getCapturedKClass(@NotNull final SerialDescriptor $this$capturedKClass) {
        Intrinsics.checkNotNullParameter($this$capturedKClass, "<this>");
        return ($this$capturedKClass instanceof ContextDescriptor) ? ((ContextDescriptor)$this$capturedKClass).kClass : (($this$capturedKClass instanceof SerialDescriptorForNullable) ? getCapturedKClass(((SerialDescriptorForNullable)$this$capturedKClass).getOriginal$kotlinx_serialization_core()) : null);
    }
    
    @ExperimentalSerializationApi
    @Nullable
    public static final SerialDescriptor getContextualDescriptor(@NotNull final SerializersModule $this$getContextualDescriptor, @NotNull final SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter($this$getContextualDescriptor, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        final KClass<?> capturedKClass = getCapturedKClass(descriptor);
        SerialDescriptor serialDescriptor;
        if (capturedKClass != null) {
            final KClass klass = capturedKClass;
            final int n = 0;
            final KSerializer contextual$default = SerializersModule.getContextual$default($this$getContextualDescriptor, klass, null, 2, null);
            serialDescriptor = ((contextual$default != null) ? contextual$default.getDescriptor() : null);
        }
        else {
            serialDescriptor = null;
        }
        return serialDescriptor;
    }
    
    @ExperimentalSerializationApi
    @NotNull
    public static final List<SerialDescriptor> getPolymorphicDescriptors(@NotNull final SerializersModule $this$getPolymorphicDescriptors, @NotNull final SerialDescriptor descriptor) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "<this>"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* descriptor */
        //     7: ldc             "descriptor"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_1         /* descriptor */
        //    13: invokestatic    kotlinx/serialization/descriptors/ContextAwareKt.getCapturedKClass:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlin/reflect/KClass;
        //    16: dup            
        //    17: ifnonnull       25
        //    20: pop            
        //    21: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    24: areturn        
        //    25: astore_2        /* kClass */
        //    26: aload_0         /* $this$getPolymorphicDescriptors */
        //    27: checkcast       Lkotlinx/serialization/modules/SerialModuleImpl;
        //    30: getfield        kotlinx/serialization/modules/SerialModuleImpl.polyBase2Serializers:Ljava/util/Map;
        //    33: aload_2         /* kClass */
        //    34: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    39: checkcast       Ljava/util/Map;
        //    42: dup            
        //    43: ifnull          54
        //    46: invokeinterface java/util/Map.values:()Ljava/util/Collection;
        //    51: goto            56
        //    54: pop            
        //    55: aconst_null    
        //    56: dup            
        //    57: ifnonnull       67
        //    60: pop            
        //    61: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //    64: checkcast       Ljava/util/Collection;
        //    67: checkcast       Ljava/lang/Iterable;
        //    70: astore_3       
        //    71: nop            
        //    72: iconst_0       
        //    73: istore          $i$f$map
        //    75: aload_3         /* $this$map$iv */
        //    76: astore          5
        //    78: new             Ljava/util/ArrayList;
        //    81: dup            
        //    82: aload_3         /* $this$map$iv */
        //    83: bipush          10
        //    85: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    88: invokespecial   java/util/ArrayList.<init>:(I)V
        //    91: checkcast       Ljava/util/Collection;
        //    94: astore          destination$iv$iv
        //    96: iconst_0       
        //    97: istore          $i$f$mapTo
        //    99: aload           $this$mapTo$iv$iv
        //   101: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   106: astore          8
        //   108: aload           8
        //   110: invokeinterface java/util/Iterator.hasNext:()Z
        //   115: ifeq            160
        //   118: aload           8
        //   120: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   125: astore          item$iv$iv
        //   127: aload           destination$iv$iv
        //   129: aload           item$iv$iv
        //   131: checkcast       Lkotlinx/serialization/KSerializer;
        //   134: astore          10
        //   136: astore          12
        //   138: iconst_0       
        //   139: istore          $i$a$-map-ContextAwareKt$getPolymorphicDescriptors$1
        //   141: aload           it
        //   143: invokeinterface kotlinx/serialization/KSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   148: aload           12
        //   150: swap           
        //   151: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   156: pop            
        //   157: goto            108
        //   160: aload           destination$iv$iv
        //   162: checkcast       Ljava/util/List;
        //   165: nop            
        //   166: areturn        
        //    Signature:
        //  (Lkotlinx/serialization/modules/SerializersModule;Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/util/List<Lkotlinx/serialization/descriptors/SerialDescriptor;>;
        //    StackMapTable: 00 06 59 07 00 3D FF 00 1C 00 03 07 00 43 07 00 33 07 00 3D 00 01 07 00 60 41 07 00 6A 4A 07 00 6A FF 00 28 00 09 07 00 43 07 00 33 07 00 3D 07 00 6C 01 07 00 6C 07 00 6A 01 07 00 7C 00 00 33
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    public static final SerialDescriptor withContext(@NotNull final SerialDescriptor $this$withContext, @NotNull final KClass<?> context) {
        Intrinsics.checkNotNullParameter($this$withContext, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new ContextDescriptor($this$withContext, context);
    }
}
