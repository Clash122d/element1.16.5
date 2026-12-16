// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import kotlinx.serialization.internal.PluginGeneratedSerialDescriptorKt;
import kotlin.jvm.functions.Function1;
import java.util.Arrays;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import java.util.Map;
import java.util.Set;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import kotlinx.serialization.internal.CachedNames;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010-\u001a\u00020\u00042\u0006\u0010.\u001a\u00020\bH\u0016J\u0010\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\u0004H\u0016J\u0016\u00101\u001a\b\u0012\u0004\u0012\u00020\u00160\n2\u0006\u0010.\u001a\u00020\bH\u0016J\u0010\u00102\u001a\u00020\u00012\u0006\u0010.\u001a\u00020\bH\u0016J\u0010\u00103\u001a\u0002042\u0006\u0010.\u001a\u00020\bH\u0016J\u0013\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u000107H\u0096\u0002J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001fR\u0016\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u001c\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\n0\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0'X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u001eX\u0082\u0004¢\u0006\u0004\n\u0002\u0010!R\u001b\u0010)\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b*\u0010\u0014¨\u0006:" }, d2 = { "Lkotlinx/serialization/descriptors/SerialDescriptorImpl;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "serialName", "", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "elementsCount", "", "typeParameters", "", "builder", "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialKind;ILjava/util/List;Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V", "getSerialName", "()Ljava/lang/String;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "getElementsCount", "()I", "annotations", "", "getAnnotations", "()Ljava/util/List;", "serialNames", "", "getSerialNames", "()Ljava/util/Set;", "elementNames", "", "[Ljava/lang/String;", "elementDescriptors", "[Lkotlinx/serialization/descriptors/SerialDescriptor;", "elementAnnotations", "[Ljava/util/List;", "elementOptionality", "", "name2Index", "", "typeParametersDescriptors", "_hashCode", "get_hashCode", "_hashCode$delegate", "Lkotlin/Lazy;", "getElementName", "index", "getElementIndex", "name", "getElementAnnotations", "getElementDescriptor", "isElementOptional", "", "equals", "other", "", "hashCode", "toString", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 5 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n*L\n1#1,366:1\n37#2,2:367\n37#2,2:369\n1557#3:371\n1628#3,3:372\n13#4:375\n13#4:376\n13#4:377\n18#4:378\n111#5,10:379\n*S KotlinDebug\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/SerialDescriptorImpl\n*L\n336#1:367,2\n338#1:369,2\n340#1:371\n340#1:372,3\n344#1:375\n346#1:376\n347#1:377\n348#1:378\n351#1:379,10\n*E\n" })
public final class SerialDescriptorImpl implements SerialDescriptor, CachedNames
{
    @NotNull
    private final String serialName;
    @NotNull
    private final SerialKind kind;
    private final int elementsCount;
    @NotNull
    private final List<Annotation> annotations;
    @NotNull
    private final Set<String> serialNames;
    @NotNull
    private final String[] elementNames;
    @NotNull
    private final SerialDescriptor[] elementDescriptors;
    @NotNull
    private final List<Annotation>[] elementAnnotations;
    @NotNull
    private final boolean[] elementOptionality;
    @NotNull
    private final Map<String, Integer> name2Index;
    @NotNull
    private final SerialDescriptor[] typeParametersDescriptors;
    @NotNull
    private final Lazy _hashCode$delegate;
    
    public SerialDescriptorImpl(@NotNull final String serialName, @NotNull final SerialKind kind, final int elementsCount, @NotNull final List<? extends SerialDescriptor> typeParameters, @NotNull final ClassSerialDescriptorBuilder builder) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "serialName"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* kind */
        //     7: ldc             "kind"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload           typeParameters
        //    14: ldc             "typeParameters"
        //    16: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: aload           builder
        //    21: ldc             "builder"
        //    23: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //    26: aload_0         /* this */
        //    27: invokespecial   java/lang/Object.<init>:()V
        //    30: aload_0         /* this */
        //    31: aload_1         /* serialName */
        //    32: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.serialName:Ljava/lang/String;
        //    35: aload_0         /* this */
        //    36: aload_2         /* kind */
        //    37: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.kind:Lkotlinx/serialization/descriptors/SerialKind;
        //    40: aload_0         /* this */
        //    41: iload_3         /* elementsCount */
        //    42: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementsCount:I
        //    45: aload_0         /* this */
        //    46: aload           builder
        //    48: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getAnnotations:()Ljava/util/List;
        //    51: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.annotations:Ljava/util/List;
        //    54: aload_0         /* this */
        //    55: aload           builder
        //    57: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getElementNames$kotlinx_serialization_core:()Ljava/util/List;
        //    60: checkcast       Ljava/lang/Iterable;
        //    63: invokestatic    kotlin/collections/CollectionsKt.toHashSet:(Ljava/lang/Iterable;)Ljava/util/HashSet;
        //    66: checkcast       Ljava/util/Set;
        //    69: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.serialNames:Ljava/util/Set;
        //    72: aload_0         /* this */
        //    73: aload           builder
        //    75: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getElementNames$kotlinx_serialization_core:()Ljava/util/List;
        //    78: checkcast       Ljava/util/Collection;
        //    81: astore          $this$toTypedArray$iv
        //    83: iconst_0       
        //    84: istore          $i$f$toTypedArray
        //    86: aload           $this$toTypedArray$iv
        //    88: astore          thisCollection$iv
        //    90: aload           thisCollection$iv
        //    92: iconst_0       
        //    93: anewarray       Ljava/lang/String;
        //    96: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   101: checkcast       [Ljava/lang/String;
        //   104: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementNames:[Ljava/lang/String;
        //   107: aload_0         /* this */
        //   108: aload           builder
        //   110: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getElementDescriptors$kotlinx_serialization_core:()Ljava/util/List;
        //   113: invokestatic    kotlinx/serialization/internal/Platform_commonKt.compactArray:(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   116: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementDescriptors:[Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   119: aload_0         /* this */
        //   120: aload           builder
        //   122: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getElementAnnotations$kotlinx_serialization_core:()Ljava/util/List;
        //   125: checkcast       Ljava/util/Collection;
        //   128: astore          $this$toTypedArray$iv
        //   130: iconst_0       
        //   131: istore          $i$f$toTypedArray
        //   133: aload           $this$toTypedArray$iv
        //   135: astore          thisCollection$iv
        //   137: aload           thisCollection$iv
        //   139: iconst_0       
        //   140: anewarray       Ljava/util/List;
        //   143: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   148: checkcast       [Ljava/util/List;
        //   151: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementAnnotations:[Ljava/util/List;
        //   154: aload_0         /* this */
        //   155: aload           builder
        //   157: invokevirtual   kotlinx/serialization/descriptors/ClassSerialDescriptorBuilder.getElementOptionality$kotlinx_serialization_core:()Ljava/util/List;
        //   160: checkcast       Ljava/util/Collection;
        //   163: invokestatic    kotlin/collections/CollectionsKt.toBooleanArray:(Ljava/util/Collection;)[Z
        //   166: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementOptionality:[Z
        //   169: aload_0         /* this */
        //   170: aload_0         /* this */
        //   171: getfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.elementNames:[Ljava/lang/String;
        //   174: invokestatic    kotlin/collections/ArraysKt.withIndex:([Ljava/lang/Object;)Ljava/lang/Iterable;
        //   177: astore          6
        //   179: astore          15
        //   181: iconst_0       
        //   182: istore          $i$f$map
        //   184: aload           $this$map$iv
        //   186: astore          8
        //   188: new             Ljava/util/ArrayList;
        //   191: dup            
        //   192: aload           $this$map$iv
        //   194: bipush          10
        //   196: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   199: invokespecial   java/util/ArrayList.<init>:(I)V
        //   202: checkcast       Ljava/util/Collection;
        //   205: astore          destination$iv$iv
        //   207: iconst_0       
        //   208: istore          $i$f$mapTo
        //   210: aload           $this$mapTo$iv$iv
        //   212: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   217: astore          11
        //   219: aload           11
        //   221: invokeinterface java/util/Iterator.hasNext:()Z
        //   226: ifeq            280
        //   229: aload           11
        //   231: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   236: astore          item$iv$iv
        //   238: aload           destination$iv$iv
        //   240: aload           item$iv$iv
        //   242: checkcast       Lkotlin/collections/IndexedValue;
        //   245: astore          13
        //   247: astore          16
        //   249: iconst_0       
        //   250: istore          $i$a$-map-SerialDescriptorImpl$name2Index$1
        //   252: aload           it
        //   254: invokevirtual   kotlin/collections/IndexedValue.getValue:()Ljava/lang/Object;
        //   257: aload           it
        //   259: invokevirtual   kotlin/collections/IndexedValue.getIndex:()I
        //   262: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   265: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   268: aload           16
        //   270: swap           
        //   271: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   276: pop            
        //   277: goto            219
        //   280: aload           destination$iv$iv
        //   282: checkcast       Ljava/util/List;
        //   285: nop            
        //   286: aload           15
        //   288: swap           
        //   289: checkcast       Ljava/lang/Iterable;
        //   292: invokestatic    kotlin/collections/MapsKt.toMap:(Ljava/lang/Iterable;)Ljava/util/Map;
        //   295: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.name2Index:Ljava/util/Map;
        //   298: aload_0         /* this */
        //   299: aload           typeParameters
        //   301: invokestatic    kotlinx/serialization/internal/Platform_commonKt.compactArray:(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   304: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl.typeParametersDescriptors:[Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   307: aload_0         /* this */
        //   308: aload_0         /* this */
        //   309: invokedynamic   BootstrapMethod #0, invoke:(Lkotlinx/serialization/descriptors/SerialDescriptorImpl;)Lkotlin/jvm/functions/Function0;
        //   314: invokestatic    kotlin/LazyKt.lazy:(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;
        //   317: putfield        kotlinx/serialization/descriptors/SerialDescriptorImpl._hashCode$delegate:Lkotlin/Lazy;
        //   320: return         
        //    Signature:
        //  (Ljava/lang/String;Lkotlinx/serialization/descriptors/SerialKind;ILjava/util/List<+Lkotlinx/serialization/descriptors/SerialDescriptor;>;Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;)V
        //    StackMapTable: 00 02 FF 00 DB 00 10 07 00 02 07 00 84 07 00 BC 01 07 00 9B 07 00 6D 07 00 76 01 07 00 76 07 00 82 01 07 00 BE 00 00 00 07 00 02 00 00 3C
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return this.kind;
    }
    
    @Override
    public int getElementsCount() {
        return this.elementsCount;
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        return this.annotations;
    }
    
    @NotNull
    @Override
    public Set<String> getSerialNames() {
        return this.serialNames;
    }
    
    private final int get_hashCode() {
        return this._hashCode$delegate.getValue().intValue();
    }
    
    @NotNull
    @Override
    public String getElementName(final int index) {
        final Object[] $this$getChecked$iv = this.elementNames;
        final int $i$f$getChecked = 0;
        return (String)$this$getChecked$iv[index];
    }
    
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final Integer n = this.name2Index.get(name);
        return (n != null) ? n : -3;
    }
    
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        final Object[] $this$getChecked$iv = this.elementAnnotations;
        final int $i$f$getChecked = 0;
        return (List<Annotation>)$this$getChecked$iv[index];
    }
    
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        final Object[] $this$getChecked$iv = this.elementDescriptors;
        final int $i$f$getChecked = 0;
        return (SerialDescriptor)$this$getChecked$iv[index];
    }
    
    @Override
    public boolean isElementOptional(final int index) {
        final boolean[] $this$getChecked$iv = this.elementOptionality;
        final int $i$f$getChecked = 0;
        return $this$getChecked$iv[index];
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final SerialDescriptor $this$equalsImpl$iv = this;
        final int $i$f$equalsImpl = 0;
        boolean b;
        if ($this$equalsImpl$iv == other) {
            b = true;
        }
        else if (!(other instanceof SerialDescriptorImpl)) {
            b = false;
        }
        else if (!Intrinsics.areEqual($this$equalsImpl$iv.getSerialName(), ((SerialDescriptor)other).getSerialName())) {
            b = false;
        }
        else {
            final SerialDescriptorImpl otherDescriptor = (SerialDescriptorImpl)other;
            final int n = 0;
            if (!Arrays.equals(this.typeParametersDescriptors, otherDescriptor.typeParametersDescriptors)) {
                b = false;
            }
            else if ($this$equalsImpl$iv.getElementsCount() != ((SerialDescriptor)other).getElementsCount()) {
                b = false;
            }
            else {
                for (int index$iv = 0; index$iv < $this$equalsImpl$iv.getElementsCount(); ++index$iv) {
                    if (!Intrinsics.areEqual($this$equalsImpl$iv.getElementDescriptor(index$iv).getSerialName(), ((SerialDescriptor)other).getElementDescriptor(index$iv).getSerialName())) {
                        b = false;
                        return b;
                    }
                    if (!Intrinsics.areEqual($this$equalsImpl$iv.getElementDescriptor(index$iv).getKind(), ((SerialDescriptor)other).getElementDescriptor(index$iv).getKind())) {
                        b = false;
                        return b;
                    }
                }
                b = true;
            }
        }
        return b;
    }
    
    @Override
    public int hashCode() {
        return this.get_hashCode();
    }
    
    @NotNull
    @Override
    public String toString() {
        return CollectionsKt___CollectionsKt.joinToString$default(RangesKt___RangesKt.until(0, this.getElementsCount()), ", ", this.getSerialName() + '(', ")", 0, null, SerialDescriptorImpl::toString$lambda$3, 24, null);
    }
    
    @Override
    public boolean isNullable() {
        return DefaultImpls.isNullable(this);
    }
    
    @Override
    public boolean isInline() {
        return DefaultImpls.isInline(this);
    }
    
    private static final int _hashCode_delegate$lambda$1(final SerialDescriptorImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return PluginGeneratedSerialDescriptorKt.hashCodeImpl(this$0, this$0.typeParametersDescriptors);
    }
    
    private static final CharSequence toString$lambda$3(final SerialDescriptorImpl this$0, final int it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.getElementName(it) + ": " + this$0.getElementDescriptor(it).getSerialName();
    }
}
