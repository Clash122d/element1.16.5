// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public class JvmDescriptorTypeWriter<T>
{
    @NotNull
    private final JvmTypeFactory<T> jvmTypeFactory;
    private int jvmCurrentTypeArrayLevel;
    @Nullable
    private T jvmCurrentType;
    
    public void writeArrayType() {
        if (this.jvmCurrentType == null) {
            ++this.jvmCurrentTypeArrayLevel;
            final int jvmCurrentTypeArrayLevel = this.jvmCurrentTypeArrayLevel;
        }
    }
    
    public void writeArrayEnd() {
    }
    
    public void writeClass(@NotNull final T objectType) {
        Intrinsics.checkNotNullParameter(objectType, "objectType");
        this.writeJvmTypeAsIs(objectType);
    }
    
    protected final void writeJvmTypeAsIs(@NotNull final T type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.jvmCurrentType == null) {
            this.jvmCurrentType = ((this.jvmCurrentTypeArrayLevel > 0) ? this.jvmTypeFactory.createFromString(StringsKt__StringsJVMKt.repeat("[", this.jvmCurrentTypeArrayLevel) + this.jvmTypeFactory.toString(type)) : type);
        }
    }
    
    public void writeTypeVariable(@NotNull final Name name, @NotNull final T type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.writeJvmTypeAsIs(type);
    }
}
