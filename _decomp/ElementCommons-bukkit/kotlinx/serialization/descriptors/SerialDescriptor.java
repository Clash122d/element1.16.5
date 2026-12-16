// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.descriptors;

import kotlinx.serialization.ExperimentalSerializationApi;
import java.lang.annotation.Annotation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0013H'J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u0003H'J\u0016\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u001e\u001a\u00020\u0013H'J\u0010\u0010\"\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0013H'J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0013H'R\u001a\u0010\u0002\u001a\u00020\u00038&X§\u0004¢\u0006\f\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\t8&X§\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000e8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u000f\u0010\u0005\u001a\u0004\b\r\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00138&X§\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0005\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u001a\u0010\u0005\u001a\u0004\b\u001b\u0010\u001c¨\u0006$" }, d2 = { "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "serialName", "", "getSerialName$annotations", "()V", "getSerialName", "()Ljava/lang/String;", "kind", "Lkotlinx/serialization/descriptors/SerialKind;", "getKind$annotations", "getKind", "()Lkotlinx/serialization/descriptors/SerialKind;", "isNullable", "", "isNullable$annotations", "()Z", "isInline", "elementsCount", "", "getElementsCount$annotations", "getElementsCount", "()I", "annotations", "", "", "getAnnotations$annotations", "getAnnotations", "()Ljava/util/List;", "getElementName", "index", "getElementIndex", "name", "getElementAnnotations", "getElementDescriptor", "isElementOptional", "kotlinx-serialization-core" })
public interface SerialDescriptor
{
    @NotNull
    String getSerialName();
    
    @NotNull
    SerialKind getKind();
    
    boolean isNullable();
    
    boolean isInline();
    
    int getElementsCount();
    
    @NotNull
    List<Annotation> getAnnotations();
    
    @ExperimentalSerializationApi
    @NotNull
    String getElementName(final int p0);
    
    @ExperimentalSerializationApi
    int getElementIndex(@NotNull final String p0);
    
    @ExperimentalSerializationApi
    @NotNull
    List<Annotation> getElementAnnotations(final int p0);
    
    @ExperimentalSerializationApi
    @NotNull
    SerialDescriptor getElementDescriptor(final int p0);
    
    @ExperimentalSerializationApi
    boolean isElementOptional(final int p0);
    
    @Metadata(mv = { 2, 0, 0 }, k = 3, xi = 48)
    public static final class DefaultImpls
    {
        public static boolean isNullable(@NotNull final SerialDescriptor $this) {
            return false;
        }
        
        public static boolean isInline(@NotNull final SerialDescriptor $this) {
            return false;
        }
        
        @NotNull
        public static List<Annotation> getAnnotations(@NotNull final SerialDescriptor $this) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
