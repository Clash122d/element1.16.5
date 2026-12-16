// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.StructureKind;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import org.jetbrains.annotations.Nullable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;
import kotlinx.serialization.descriptors.SerialKind;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0005H\u0016J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096\u0002J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b" }, d2 = { "Lkotlinx/serialization/internal/EnumDescriptor;", "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "name", "", "elementsCount", "", "<init>", "(Ljava/lang/String;I)V", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "elementDescriptors", "", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getElementDescriptors", "()[Lkotlinx/serialization/descriptors/SerialDescriptor;", "elementDescriptors$delegate", "Lkotlin/Lazy;", "getElementDescriptor", "index", "equals", "", "other", "", "toString", "hashCode", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nEnums.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,148:1\n13#2:149\n160#3:150\n1797#4,3:151\n*S KotlinDebug\n*F\n+ 1 Enums.kt\nkotlinx/serialization/internal/EnumDescriptor\n*L\n28#1:149\n46#1:150\n46#1:151,3\n*E\n" })
public final class EnumDescriptor extends PluginGeneratedSerialDescriptor
{
    @NotNull
    private final SerialKind kind;
    @NotNull
    private final Lazy elementDescriptors$delegate;
    
    public EnumDescriptor(@NotNull final String name, final int elementsCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        super(name, null, elementsCount, 2, null);
        this.kind = SerialKind.ENUM.INSTANCE;
        this.elementDescriptors$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)EnumDescriptor::elementDescriptors_delegate$lambda$0);
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return this.kind;
    }
    
    private final SerialDescriptor[] getElementDescriptors() {
        return this.elementDescriptors$delegate.getValue();
    }
    
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        final Object[] $this$getChecked$iv = this.getElementDescriptors();
        final int $i$f$getChecked = 0;
        return (SerialDescriptor)$this$getChecked$iv[index];
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other != null && other instanceof SerialDescriptor && ((SerialDescriptor)other).getKind() == SerialKind.ENUM.INSTANCE && Intrinsics.areEqual(this.getSerialName(), ((SerialDescriptor)other).getSerialName()) && Intrinsics.areEqual(Platform_commonKt.cachedSerialNames(this), Platform_commonKt.cachedSerialNames((SerialDescriptor)other)));
    }
    
    @NotNull
    @Override
    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(SerialDescriptorKt.getElementNames(this), ", ", this.getSerialName() + '(', ")", 0, null, null, 56, null);
    }
    
    @Override
    public int hashCode() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   kotlinx/serialization/internal/EnumDescriptor.getSerialName:()Ljava/lang/String;
        //     4: invokevirtual   java/lang/String.hashCode:()I
        //     7: istore_1        /* result */
        //     8: aload_0         /* this */
        //     9: checkcast       Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    12: invokestatic    kotlinx/serialization/descriptors/SerialDescriptorKt.getElementNames:(Lkotlinx/serialization/descriptors/SerialDescriptor;)Ljava/lang/Iterable;
        //    15: astore_3        /* $this$elementsHashCodeBy$iv */
        //    16: iconst_0       
        //    17: istore          $i$f$elementsHashCodeBy
        //    19: aload_3         /* $this$elementsHashCodeBy$iv */
        //    20: astore          5
        //    22: iconst_1       
        //    23: istore          initial$iv$iv
        //    25: iconst_0       
        //    26: istore          $i$f$fold
        //    28: iload           initial$iv$iv
        //    30: istore          accumulator$iv$iv
        //    32: aload           $this$fold$iv$iv
        //    34: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    39: astore          9
        //    41: aload           9
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            114
        //    51: aload           9
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: astore          element$iv$iv
        //    60: iload           accumulator$iv$iv
        //    62: aload           element$iv$iv
        //    64: astore          11
        //    66: istore          hash$iv
        //    68: iconst_0       
        //    69: istore          $i$a$-fold-Platform_commonKt$elementsHashCodeBy$1$iv
        //    71: bipush          31
        //    73: iload           hash$iv
        //    75: imul           
        //    76: aload           element$iv
        //    78: checkcast       Ljava/lang/String;
        //    81: astore          14
        //    83: istore          16
        //    85: iconst_0       
        //    86: istore          $i$a$-elementsHashCodeBy-EnumDescriptor$hashCode$elementsHashCode$1
        //    88: aload           it
        //    90: astore          17
        //    92: iload           16
        //    94: aload           17
        //    96: dup            
        //    97: ifnull          106
        //   100: invokevirtual   java/lang/Object.hashCode:()I
        //   103: goto            108
        //   106: pop            
        //   107: iconst_0       
        //   108: iadd           
        //   109: istore          accumulator$iv$iv
        //   111: goto            41
        //   114: iload           accumulator$iv$iv
        //   116: nop            
        //   117: istore_2        /* elementsHashCode */
        //   118: bipush          31
        //   120: iload_1         /* result */
        //   121: imul           
        //   122: iload_2         /* elementsHashCode */
        //   123: iadd           
        //   124: istore_1        /* result */
        //   125: iload_1         /* result */
        //   126: ireturn        
        //    StackMapTable: 00 04 FF 00 29 00 0A 07 00 02 01 00 07 00 AF 01 07 00 AF 01 01 01 07 00 B5 00 00 FF 00 40 00 12 07 00 02 01 00 07 00 AF 01 07 00 AF 01 01 01 07 00 B5 07 00 BE 07 00 BE 01 01 07 00 AB 01 01 07 00 AB 00 02 01 07 00 AB FF 00 01 00 12 07 00 02 01 00 07 00 AF 01 07 00 AF 01 01 01 07 00 B5 07 00 BE 07 00 BE 01 01 07 00 AB 01 01 07 00 AB 00 02 01 01 FF 00 05 00 0A 07 00 02 01 00 07 00 AF 01 07 00 AF 01 01 01 07 00 B5 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final SerialDescriptor[] elementDescriptors_delegate$lambda$0(final int $elementsCount, final String $name, final EnumDescriptor this$0) {
        Intrinsics.checkNotNullParameter($name, "$name");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = 0;
        final SerialDescriptor[] array = new SerialDescriptor[$elementsCount];
        while (i < $elementsCount) {
            final int index = i;
            array[index] = SerialDescriptorsKt.buildSerialDescriptor$default($name + '.' + this$0.getElementName(index), StructureKind.OBJECT.INSTANCE, new SerialDescriptor[0], null, 8, null);
            ++i;
        }
        return array;
    }
}
