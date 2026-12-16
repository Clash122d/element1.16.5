// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.internal;

import kotlin.jvm.functions.Function1;
import java.util.Arrays;
import java.util.HashMap;
import java.util.ArrayList;
import kotlinx.serialization.KSerializer;
import java.util.Set;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.descriptors.SerialKind;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.functions.Function0;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import java.util.Map;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.PublishedApi;
import kotlin.Metadata;
import kotlinx.serialization.descriptors.SerialDescriptor;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0018\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0018\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00042\b\b\u0002\u00108\u001a\u000209J\u000e\u0010:\u001a\u0002062\u0006\u0010;\u001a\u00020\u0015J\u000e\u0010<\u001a\u0002062\u0006\u0010=\u001a\u00020\u0015J\u0010\u0010>\u001a\u00020\u00012\u0006\u0010?\u001a\u00020\bH\u0016J\u0010\u0010@\u001a\u0002092\u0006\u0010?\u001a\u00020\bH\u0016J\u0016\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010?\u001a\u00020\bH\u0016J\u0010\u0010B\u001a\u00020\u00042\u0006\u0010?\u001a\u00020\bH\u0016J\u0010\u0010C\u001a\u00020\b2\u0006\u00107\u001a\u00020\u0004H\u0016J\u0014\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0'H\u0002J\u0013\u0010E\u001a\u0002092\b\u0010F\u001a\u0004\u0018\u00010GH\u0096\u0002J\b\u0010H\u001a\u00020\bH\u0016J\b\u0010I\u001a\u00020\u0004H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u001e\u0010\u001c\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001d0\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00040#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u001a\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0'X\u0082\u000e¢\u0006\u0002\n\u0000R%\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b*\u0010+R!\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b/\u00100R\u001b\u00102\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010-\u001a\u0004\b3\u0010\u000e¨\u0006J" }, d2 = { "Lkotlinx/serialization/internal/PluginGeneratedSerialDescriptor;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlinx/serialization/internal/CachedNames;", "serialName", "", "generatedSerializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "elementsCount", "", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/internal/GeneratedSerializer;I)V", "getSerialName", "()Ljava/lang/String;", "getElementsCount", "()I", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "annotations", "", "", "getAnnotations", "()Ljava/util/List;", "added", "names", "", "[Ljava/lang/String;", "propertiesAnnotations", "", "[Ljava/util/List;", "classAnnotations", "elementsOptionality", "", "serialNames", "", "getSerialNames", "()Ljava/util/Set;", "indices", "", "childSerializers", "Lkotlinx/serialization/KSerializer;", "getChildSerializers", "()[Lkotlinx/serialization/KSerializer;", "childSerializers$delegate", "Lkotlin/Lazy;", "typeParameterDescriptors", "getTypeParameterDescriptors$kotlinx_serialization_core", "()[Lkotlinx/serialization/descriptors/SerialDescriptor;", "typeParameterDescriptors$delegate", "_hashCode", "get_hashCode", "_hashCode$delegate", "addElement", "", "name", "isOptional", "", "pushAnnotation", "annotation", "pushClassAnnotation", "a", "getElementDescriptor", "index", "isElementOptional", "getElementAnnotations", "getElementName", "getElementIndex", "buildIndices", "equals", "other", "", "hashCode", "toString", "kotlinx-serialization-core" })
@PublishedApi
@SourceDebugExtension({ "SMAP\nPluginGeneratedSerialDescriptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n+ 2 Platform.kt\nkotlinx/serialization/internal/PlatformKt\n+ 3 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptorKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,134:1\n13#2:135\n18#2:136\n13#2:137\n13#2:138\n111#3,10:139\n11102#4:149\n11437#4,3:150\n*S KotlinDebug\n*F\n+ 1 PluginGeneratedSerialDescriptor.kt\nkotlinx/serialization/internal/PluginGeneratedSerialDescriptor\n*L\n76#1:135\n79#1:136\n81#1:137\n82#1:138\n93#1:139,10\n40#1:149\n40#1:150,3\n*E\n" })
public class PluginGeneratedSerialDescriptor implements SerialDescriptor, CachedNames
{
    @NotNull
    private final String serialName;
    @Nullable
    private final GeneratedSerializer<?> generatedSerializer;
    private final int elementsCount;
    private int added;
    @NotNull
    private final String[] names;
    @NotNull
    private final List<Annotation>[] propertiesAnnotations;
    @Nullable
    private List<Annotation> classAnnotations;
    @NotNull
    private final boolean[] elementsOptionality;
    @NotNull
    private Map<String, Integer> indices;
    @NotNull
    private final Lazy childSerializers$delegate;
    @NotNull
    private final Lazy typeParameterDescriptors$delegate;
    @NotNull
    private final Lazy _hashCode$delegate;
    
    public PluginGeneratedSerialDescriptor(@NotNull final String serialName, @Nullable final GeneratedSerializer<?> generatedSerializer, final int elementsCount) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.serialName = serialName;
        this.generatedSerializer = generatedSerializer;
        this.elementsCount = elementsCount;
        this.added = -1;
        int i = 0;
        final int elementsCount2 = this.elementsCount;
        final String[] names = new String[elementsCount2];
        while (i < elementsCount2) {
            names[i] = "[UNINITIALIZED]";
            ++i;
        }
        this.names = names;
        this.propertiesAnnotations = new List[this.elementsCount];
        this.elementsOptionality = new boolean[this.elementsCount];
        this.indices = MapsKt__MapsKt.emptyMap();
        this.childSerializers$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)PluginGeneratedSerialDescriptor::childSerializers_delegate$lambda$0);
        this.typeParameterDescriptors$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)PluginGeneratedSerialDescriptor::typeParameterDescriptors_delegate$lambda$2);
        this._hashCode$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0<?>)PluginGeneratedSerialDescriptor::_hashCode_delegate$lambda$3);
    }
    
    @NotNull
    @Override
    public String getSerialName() {
        return this.serialName;
    }
    
    @Override
    public final int getElementsCount() {
        return this.elementsCount;
    }
    
    @NotNull
    @Override
    public SerialKind getKind() {
        return StructureKind.CLASS.INSTANCE;
    }
    
    @NotNull
    @Override
    public List<Annotation> getAnnotations() {
        Object o;
        if ((o = this.classAnnotations) == null) {
            o = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<Annotation>)o;
    }
    
    @NotNull
    @Override
    public Set<String> getSerialNames() {
        return this.indices.keySet();
    }
    
    private final KSerializer<?>[] getChildSerializers() {
        return this.childSerializers$delegate.getValue();
    }
    
    @NotNull
    public final SerialDescriptor[] getTypeParameterDescriptors$kotlinx_serialization_core() {
        return this.typeParameterDescriptors$delegate.getValue();
    }
    
    private final int get_hashCode() {
        return this._hashCode$delegate.getValue().intValue();
    }
    
    public final void addElement(@NotNull final String name, final boolean isOptional) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.names[++this.added] = name;
        this.elementsOptionality[this.added] = isOptional;
        this.propertiesAnnotations[this.added] = null;
        if (this.added == this.elementsCount - 1) {
            this.indices = this.buildIndices();
        }
    }
    
    public final void pushAnnotation(@NotNull final Annotation annotation) {
        Intrinsics.checkNotNullParameter(annotation, "annotation");
        final List it = this.propertiesAnnotations[this.added];
        final int n = 0;
        List list2;
        if (it == null) {
            final ArrayList result = new ArrayList(1);
            this.propertiesAnnotations[this.added] = result;
            list2 = result;
        }
        else {
            list2 = it;
        }
        final List list = list2;
        list.add(annotation);
    }
    
    public final void pushClassAnnotation(@NotNull final Annotation a) {
        Intrinsics.checkNotNullParameter(a, "a");
        if (this.classAnnotations == null) {
            this.classAnnotations = new ArrayList<Annotation>(1);
        }
        final List<Annotation> classAnnotations = this.classAnnotations;
        Intrinsics.checkNotNull(classAnnotations);
        classAnnotations.add(a);
    }
    
    @NotNull
    @Override
    public SerialDescriptor getElementDescriptor(final int index) {
        final Object[] $this$getChecked$iv = this.getChildSerializers();
        final int $i$f$getChecked = 0;
        return ((KSerializer)$this$getChecked$iv[index]).getDescriptor();
    }
    
    @Override
    public boolean isElementOptional(final int index) {
        final boolean[] $this$getChecked$iv = this.elementsOptionality;
        final int $i$f$getChecked = 0;
        return $this$getChecked$iv[index];
    }
    
    @NotNull
    @Override
    public List<Annotation> getElementAnnotations(final int index) {
        final Object[] $this$getChecked$iv = this.propertiesAnnotations;
        final int $i$f$getChecked = 0;
        Object emptyList;
        if ((emptyList = $this$getChecked$iv[index]) == null) {
            emptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return (List<Annotation>)emptyList;
    }
    
    @NotNull
    @Override
    public String getElementName(final int index) {
        final Object[] $this$getChecked$iv = this.names;
        final int $i$f$getChecked = 0;
        return (String)$this$getChecked$iv[index];
    }
    
    @Override
    public int getElementIndex(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final Integer n = this.indices.get(name);
        return (n != null) ? n : -3;
    }
    
    private final Map<String, Integer> buildIndices() {
        final HashMap indices = new HashMap();
        for (int i = 0; i < this.names.length; ++i) {
            indices.put(this.names[i], i);
        }
        return indices;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        final SerialDescriptor $this$equalsImpl$iv = this;
        final int $i$f$equalsImpl = 0;
        boolean b;
        if ($this$equalsImpl$iv == other) {
            b = true;
        }
        else if (!(other instanceof PluginGeneratedSerialDescriptor)) {
            b = false;
        }
        else if (!Intrinsics.areEqual($this$equalsImpl$iv.getSerialName(), ((SerialDescriptor)other).getSerialName())) {
            b = false;
        }
        else {
            final PluginGeneratedSerialDescriptor otherDescriptor = (PluginGeneratedSerialDescriptor)other;
            final int n = 0;
            if (!Arrays.equals(this.getTypeParameterDescriptors$kotlinx_serialization_core(), otherDescriptor.getTypeParameterDescriptors$kotlinx_serialization_core())) {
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
        return CollectionsKt___CollectionsKt.joinToString$default(RangesKt___RangesKt.until(0, this.elementsCount), ", ", this.getSerialName() + '(', ")", 0, null, PluginGeneratedSerialDescriptor::toString$lambda$6, 24, null);
    }
    
    @Override
    public boolean isNullable() {
        return DefaultImpls.isNullable(this);
    }
    
    @Override
    public boolean isInline() {
        return DefaultImpls.isInline(this);
    }
    
    private static final KSerializer[] childSerializers_delegate$lambda$0(final PluginGeneratedSerialDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final GeneratedSerializer<?> generatedSerializer = this$0.generatedSerializer;
        KSerializer<?>[] array;
        if (generatedSerializer == null || (array = generatedSerializer.childSerializers()) == null) {
            array = PluginHelperInterfacesKt.EMPTY_SERIALIZER_ARRAY;
        }
        return array;
    }
    
    private static final SerialDescriptor[] typeParameterDescriptors_delegate$lambda$2(final PluginGeneratedSerialDescriptor this$0) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "this$0"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_0         /* this$0 */
        //     8: getfield        kotlinx/serialization/internal/PluginGeneratedSerialDescriptor.generatedSerializer:Lkotlinx/serialization/internal/GeneratedSerializer;
        //    11: dup            
        //    12: ifnull          108
        //    15: invokeinterface kotlinx/serialization/internal/GeneratedSerializer.typeParametersSerializers:()[Lkotlinx/serialization/KSerializer;
        //    20: dup            
        //    21: ifnull          108
        //    24: astore_1        /* $this$map$iv */
        //    25: iconst_0       
        //    26: istore_2        /* $i$f$map */
        //    27: aload_1         /* $this$map$iv */
        //    28: astore_3       
        //    29: new             Ljava/util/ArrayList;
        //    32: dup            
        //    33: aload_1         /* $this$map$iv */
        //    34: arraylength    
        //    35: invokespecial   java/util/ArrayList.<init>:(I)V
        //    38: checkcast       Ljava/util/Collection;
        //    41: astore          destination$iv$iv
        //    43: iconst_0       
        //    44: istore          $i$f$mapTo
        //    46: iconst_0       
        //    47: istore          6
        //    49: aload_3         /* $this$mapTo$iv$iv */
        //    50: arraylength    
        //    51: istore          7
        //    53: iload           6
        //    55: iload           7
        //    57: if_icmpge       99
        //    60: aload_3         /* $this$mapTo$iv$iv */
        //    61: iload           6
        //    63: aaload         
        //    64: astore          item$iv$iv
        //    66: aload           destination$iv$iv
        //    68: aload           item$iv$iv
        //    70: astore          9
        //    72: astore          11
        //    74: iconst_0       
        //    75: istore          $i$a$-map-PluginGeneratedSerialDescriptor$typeParameterDescriptors$2$1
        //    77: aload           it
        //    79: invokeinterface kotlinx/serialization/KSerializer.getDescriptor:()Lkotlinx/serialization/descriptors/SerialDescriptor;
        //    84: aload           11
        //    86: swap           
        //    87: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    92: pop            
        //    93: iinc            6, 1
        //    96: goto            53
        //    99: aload           destination$iv$iv
        //   101: checkcast       Ljava/util/List;
        //   104: nop            
        //   105: goto            110
        //   108: pop            
        //   109: aconst_null    
        //   110: invokestatic    kotlinx/serialization/internal/Platform_commonKt.compactArray:(Ljava/util/List;)[Lkotlinx/serialization/descriptors/SerialDescriptor;
        //   113: areturn        
        //    StackMapTable: 00 04 FF 00 35 00 08 07 00 02 07 00 E9 01 07 00 E9 07 01 98 01 01 01 00 00 2D FF 00 08 00 01 07 00 02 00 01 07 00 04 41 07 00 89
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static final int _hashCode_delegate$lambda$3(final PluginGeneratedSerialDescriptor this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return PluginGeneratedSerialDescriptorKt.hashCodeImpl(this$0, this$0.getTypeParameterDescriptors$kotlinx_serialization_core());
    }
    
    private static final CharSequence toString$lambda$6(final PluginGeneratedSerialDescriptor this$0, final int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.getElementName(i) + ": " + this$0.getElementDescriptor(i).getSerialName();
    }
}
