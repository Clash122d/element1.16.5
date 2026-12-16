// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AbstractSetterMethodSerialForm;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AccessStrategyHelper;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class EnhancedSetterMethodImpl extends SetterMethodImpl
{
    private final String propertyName;
    private final int enhancementState;
    
    public EnhancedSetterMethodImpl(final Class<?> containerClass, final String propertyName, final Method setterMethod) {
        super(containerClass, propertyName, setterMethod);
        this.propertyName = propertyName;
        this.enhancementState = AccessStrategyHelper.determineEnhancementState(containerClass, setterMethod.getReturnType());
    }
    
    @Override
    public void set(final Object target, final Object value) {
        super.set(target, value);
        AccessStrategyHelper.handleEnhancedInjection(target, value, this.enhancementState, this.propertyName);
    }
    
    private Object writeReplace() {
        return new SerialForm(this.getContainerClass(), this.propertyName, this.getMethod());
    }
    
    private static class SerialForm extends AbstractSetterMethodSerialForm implements Serializable
    {
        private SerialForm(final Class<?> containerClass, final String propertyName, final Method method) {
            super(containerClass, propertyName, method);
        }
        
        private Object readResolve() {
            return new EnhancedSetterMethodImpl(this.getContainerClass(), this.getPropertyName(), this.resolveMethod());
        }
    }
}
