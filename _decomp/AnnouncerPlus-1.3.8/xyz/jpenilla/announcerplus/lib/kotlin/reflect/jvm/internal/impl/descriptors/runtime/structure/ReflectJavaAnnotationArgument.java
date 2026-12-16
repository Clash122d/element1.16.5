// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;

public abstract class ReflectJavaAnnotationArgument implements JavaAnnotationArgument
{
    @NotNull
    public static final Factory Factory;
    @Nullable
    private final Name name;
    
    private ReflectJavaAnnotationArgument(final Name name) {
        this.name = name;
    }
    
    @Nullable
    @Override
    public Name getName() {
        return this.name;
    }
    
    static {
        Factory = new Factory(null);
    }
    
    public static final class Factory
    {
        private Factory() {
        }
        
        @NotNull
        public final ReflectJavaAnnotationArgument create(@NotNull final Object value, @Nullable final Name name) {
            Intrinsics.checkNotNullParameter(value, "value");
            return ReflectClassUtilKt.isEnumClassOrSpecializedEnumEntryClass(value.getClass()) ? new ReflectJavaEnumValueAnnotationArgument(name, (Enum<?>)value) : ((value instanceof Annotation) ? new ReflectJavaAnnotationAsAnnotationArgument(name, (Annotation)value) : ((value instanceof Object[]) ? new ReflectJavaArrayAnnotationArgument(name, (Object[])value) : ((value instanceof Class) ? new ReflectJavaClassObjectAnnotationArgument(name, (Class<?>)value) : new ReflectJavaLiteralAnnotationArgument(name, value))));
        }
    }
}
