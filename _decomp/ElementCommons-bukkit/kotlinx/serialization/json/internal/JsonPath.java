// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import java.util.Arrays;
import kotlinx.serialization.descriptors.StructureKind;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\nJ\u0010\u0010\u0011\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001J\u0006\u0010\u0013\u001a\u00020\fJ\u0006\u0010\u0014\u001a\u00020\fJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0019\u001a\u00020\fH\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0016R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c" }, d2 = { "Lkotlinx/serialization/json/internal/JsonPath;", "", "<init>", "()V", "currentObjectPath", "", "[Ljava/lang/Object;", "indicies", "", "currentDepth", "", "pushDescriptor", "", "sd", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "updateDescriptorIndex", "index", "updateCurrentMapKey", "key", "resetCurrentMapKey", "popDescriptor", "getPath", "", "prettyString", "it", "resize", "toString", "Tombstone", "kotlinx-serialization-json" })
public final class JsonPath
{
    @NotNull
    private Object[] currentObjectPath;
    @NotNull
    private int[] indicies;
    private int currentDepth;
    
    public JsonPath() {
        this.currentObjectPath = new Object[8];
        int i = 0;
        final int[] indicies = new int[8];
        while (i < 8) {
            indicies[i] = -1;
            ++i;
        }
        this.indicies = indicies;
        this.currentDepth = -1;
    }
    
    public final void pushDescriptor(@NotNull final SerialDescriptor sd) {
        Intrinsics.checkNotNullParameter(sd, "sd");
        ++this.currentDepth;
        final int depth = this.currentDepth;
        if (depth == this.currentObjectPath.length) {
            this.resize();
        }
        this.currentObjectPath[depth] = sd;
    }
    
    public final void updateDescriptorIndex(final int index) {
        this.indicies[this.currentDepth] = index;
    }
    
    public final void updateCurrentMapKey(@Nullable final Object key) {
        if (this.indicies[this.currentDepth] != -2) {
            ++this.currentDepth;
            if (this.currentDepth == this.currentObjectPath.length) {
                this.resize();
            }
        }
        this.currentObjectPath[this.currentDepth] = key;
        this.indicies[this.currentDepth] = -2;
    }
    
    public final void resetCurrentMapKey() {
        if (this.indicies[this.currentDepth] == -2) {
            this.currentObjectPath[this.currentDepth] = Tombstone.INSTANCE;
        }
    }
    
    public final void popDescriptor() {
        final int depth = this.currentDepth;
        if (this.indicies[depth] == -2) {
            this.indicies[depth] = -1;
            --this.currentDepth;
        }
        if (this.currentDepth != -1) {
            --this.currentDepth;
        }
    }
    
    @NotNull
    public final String getPath() {
        final StringBuilder $this$getPath_u24lambda_u241;
        final StringBuilder sb = $this$getPath_u24lambda_u241 = new StringBuilder();
        final int n = 0;
        $this$getPath_u24lambda_u241.append("$");
        for (int n2 = this.currentDepth + 1, i = 0; i < n2; ++i) {
            final int it = i;
            final int n3 = 0;
            final Object element = this.currentObjectPath[it];
            if (element instanceof SerialDescriptor) {
                if (Intrinsics.areEqual(((SerialDescriptor)element).getKind(), StructureKind.LIST.INSTANCE)) {
                    if (this.indicies[it] != -1) {
                        $this$getPath_u24lambda_u241.append("[");
                        $this$getPath_u24lambda_u241.append(this.indicies[it]);
                        $this$getPath_u24lambda_u241.append("]");
                    }
                }
                else {
                    final int idx = this.indicies[it];
                    if (idx >= 0) {
                        $this$getPath_u24lambda_u241.append(".");
                        $this$getPath_u24lambda_u241.append(((SerialDescriptor)element).getElementName(idx));
                    }
                }
            }
            else if (element != Tombstone.INSTANCE) {
                $this$getPath_u24lambda_u241.append("[");
                $this$getPath_u24lambda_u241.append("'");
                $this$getPath_u24lambda_u241.append(element);
                $this$getPath_u24lambda_u241.append("'");
                $this$getPath_u24lambda_u241.append("]");
            }
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    private final String prettyString(final Object it) {
        final SerialDescriptor serialDescriptor = (it instanceof SerialDescriptor) ? ((SerialDescriptor)it) : null;
        String s;
        if (serialDescriptor == null || (s = serialDescriptor.getSerialName()) == null) {
            s = String.valueOf(it);
        }
        return s;
    }
    
    private final void resize() {
        final int newSize = this.currentDepth * 2;
        final Object[] copy = Arrays.copyOf(this.currentObjectPath, newSize);
        Intrinsics.checkNotNullExpressionValue(copy, "copyOf(...)");
        this.currentObjectPath = copy;
        final int[] copy2 = Arrays.copyOf(this.indicies, newSize);
        Intrinsics.checkNotNullExpressionValue(copy2, "copyOf(...)");
        this.indicies = copy2;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.getPath();
    }
    
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004" }, d2 = { "Lkotlinx/serialization/json/internal/JsonPath$Tombstone;", "", "<init>", "()V", "kotlinx-serialization-json" })
    private static final class Tombstone
    {
        @NotNull
        public static final Tombstone INSTANCE;
        
        static {
            INSTANCE = new Tombstone();
        }
    }
}
