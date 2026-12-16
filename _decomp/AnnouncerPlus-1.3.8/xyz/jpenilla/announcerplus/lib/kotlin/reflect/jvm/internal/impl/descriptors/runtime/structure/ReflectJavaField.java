// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import java.lang.reflect.Member;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.lang.reflect.Field;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;

public final class ReflectJavaField extends ReflectJavaMember implements JavaField
{
    @NotNull
    private final Field member;
    
    public ReflectJavaField(@NotNull final Field member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.member = member;
    }
    
    @NotNull
    @Override
    public Field getMember() {
        return this.member;
    }
    
    @Override
    public boolean isEnumEntry() {
        return this.getMember().isEnumConstant();
    }
    
    @NotNull
    @Override
    public ReflectJavaType getType() {
        final ReflectJavaType.Factory factory = ReflectJavaType.Factory;
        final Type genericType = this.getMember().getGenericType();
        Intrinsics.checkNotNullExpressionValue(genericType, "getGenericType(...)");
        return factory.create(genericType);
    }
    
    @Override
    public boolean getHasConstantNotNullInitializer() {
        return false;
    }
}
