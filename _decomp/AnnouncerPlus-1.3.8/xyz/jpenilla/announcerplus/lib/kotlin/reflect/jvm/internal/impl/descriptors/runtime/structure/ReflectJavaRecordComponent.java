// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.Method;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;

@SourceDebugExtension({ "SMAP\nReflectJavaRecordComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaRecordComponent.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaRecordComponent\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n" })
public final class ReflectJavaRecordComponent extends ReflectJavaMember implements JavaRecordComponent
{
    @NotNull
    private final Object recordComponent;
    
    public ReflectJavaRecordComponent(@NotNull final Object recordComponent) {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        this.recordComponent = recordComponent;
    }
    
    @NotNull
    @Override
    public JavaType getType() {
        final Class<?> loadGetType = Java16RecordComponentsLoader.INSTANCE.loadGetType(this.recordComponent);
        if (loadGetType != null) {
            final Class it = loadGetType;
            final int n = 0;
            return new ReflectJavaClassifierType(it);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }
    
    @Override
    public boolean isVararg() {
        return false;
    }
    
    @NotNull
    @Override
    public Member getMember() {
        final Method loadGetAccessor = Java16RecordComponentsLoader.INSTANCE.loadGetAccessor(this.recordComponent);
        if (loadGetAccessor == null) {
            throw new NoSuchMethodError("Can't find `getAccessor` method");
        }
        return loadGetAccessor;
    }
}
