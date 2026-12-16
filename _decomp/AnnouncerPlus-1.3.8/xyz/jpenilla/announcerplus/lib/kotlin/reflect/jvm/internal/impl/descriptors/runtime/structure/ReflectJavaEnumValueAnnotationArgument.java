// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;

public final class ReflectJavaEnumValueAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaEnumValueAnnotationArgument
{
    @NotNull
    private final Enum<?> value;
    
    public ReflectJavaEnumValueAnnotationArgument(@Nullable final Name name, @NotNull final Enum<?> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        super(name, null);
        this.value = value;
    }
    
    @Nullable
    @Override
    public ClassId getEnumClassId() {
        final Class clazz = this.value.getClass();
        final Class enumClass = clazz.isEnum() ? clazz : clazz.getEnclosingClass();
        Intrinsics.checkNotNull(enumClass);
        return ReflectClassUtilKt.getClassId(enumClass);
    }
    
    @Nullable
    @Override
    public Name getEntryName() {
        return Name.identifier(this.value.name());
    }
}
