// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import java.lang.reflect.Method;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class EnhancedGetterFieldImpl extends GetterFieldImpl
{
    public EnhancedGetterFieldImpl(final Class<?> containerClass, final String propertyName, final Field field, final Method getterMethod) {
        super(containerClass, propertyName, field, getterMethod);
        assert getterMethod != null;
    }
    
    @Override
    public Method getMethod() {
        return NullnessUtil.castNonNull(super.getMethod());
    }
    
    @Override
    public Member getMember() {
        return this.getMethod();
    }
}
