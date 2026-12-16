// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import java.util.Collection;
import kotlin.DeprecationLevel;
import kotlin.Deprecated;
import kotlinx.serialization.ExperimentalSerializationApi;
import java.util.HashSet;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import java.util.Set;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u001d2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\b\u0002\u0010'\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\f\"\u0004\b\r\u0010\u000eR*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00030\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0014R \u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0014R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0014¨\u0006(" }, d2 = { "Lkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder;", "", "serialName", "", "<init>", "(Ljava/lang/String;)V", "getSerialName", "()Ljava/lang/String;", "isNullable", "", "isNullable$annotations", "()V", "()Z", "setNullable", "(Z)V", "annotations", "", "", "getAnnotations$annotations", "getAnnotations", "()Ljava/util/List;", "setAnnotations", "(Ljava/util/List;)V", "elementNames", "", "getElementNames$kotlinx_serialization_core", "uniqueNames", "", "elementDescriptors", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getElementDescriptors$kotlinx_serialization_core", "elementAnnotations", "getElementAnnotations$kotlinx_serialization_core", "elementOptionality", "getElementOptionality$kotlinx_serialization_core", "element", "", "elementName", "descriptor", "isOptional", "kotlinx-serialization-core" })
@SourceDebugExtension({ "SMAP\nSerialDescriptors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SerialDescriptors.kt\nkotlinx/serialization/descriptors/ClassSerialDescriptorBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,366:1\n1#2:367\n*E\n" })
public final class ClassSerialDescriptorBuilder
{
    @NotNull
    private final String serialName;
    @java.lang.Deprecated
    private boolean isNullable;
    @NotNull
    private List<? extends Annotation> annotations;
    @NotNull
    private final List<String> elementNames;
    @NotNull
    private final Set<String> uniqueNames;
    @NotNull
    private final List<SerialDescriptor> elementDescriptors;
    @NotNull
    private final List<List<Annotation>> elementAnnotations;
    @NotNull
    private final List<Boolean> elementOptionality;
    
    public ClassSerialDescriptorBuilder(@NotNull final String serialName) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        this.serialName = serialName;
        this.annotations = CollectionsKt__CollectionsKt.emptyList();
        this.elementNames = new ArrayList<String>();
        this.uniqueNames = new HashSet<String>();
        this.elementDescriptors = new ArrayList<SerialDescriptor>();
        this.elementAnnotations = new ArrayList<List<Annotation>>();
        this.elementOptionality = new ArrayList<Boolean>();
    }
    
    @NotNull
    public final String getSerialName() {
        return this.serialName;
    }
    
    @java.lang.Deprecated
    public final boolean isNullable() {
        return this.isNullable;
    }
    
    @java.lang.Deprecated
    public final void setNullable(final boolean <set-?>) {
        this.isNullable = <set-?>;
    }
    
    @NotNull
    public final List<Annotation> getAnnotations() {
        return (List<Annotation>)this.annotations;
    }
    
    public final void setAnnotations(@NotNull final List<? extends Annotation> <set-?>) {
        Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
        this.annotations = <set-?>;
    }
    
    @NotNull
    public final List<String> getElementNames$kotlinx_serialization_core() {
        return this.elementNames;
    }
    
    @NotNull
    public final List<SerialDescriptor> getElementDescriptors$kotlinx_serialization_core() {
        return this.elementDescriptors;
    }
    
    @NotNull
    public final List<List<Annotation>> getElementAnnotations$kotlinx_serialization_core() {
        return this.elementAnnotations;
    }
    
    @NotNull
    public final List<Boolean> getElementOptionality$kotlinx_serialization_core() {
        return this.elementOptionality;
    }
    
    public final void element(@NotNull final String elementName, @NotNull final SerialDescriptor descriptor, @NotNull final List<? extends Annotation> annotations, final boolean isOptional) {
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        if (!this.uniqueNames.add(elementName)) {
            final int n = 0;
            throw new IllegalArgumentException(("Element with name '" + elementName + "' is already registered in " + this.serialName).toString());
        }
        this.elementNames.add(elementName);
        this.elementDescriptors.add(descriptor);
        this.elementAnnotations.add(annotations);
        this.elementOptionality.add(isOptional);
    }
}
