// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AbstractFieldSerialForm;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.AccessStrategyHelper;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class EnhancedSetterImpl extends SetterFieldImpl
{
    private final String propertyName;
    private final int enhancementState;
    
    public EnhancedSetterImpl(final Class<?> containerClass, final String propertyName, final Field field) {
        super(containerClass, propertyName, field);
        this.propertyName = propertyName;
        this.enhancementState = AccessStrategyHelper.determineEnhancementState(containerClass, field.getType());
    }
    
    @Override
    public void set(final Object target, final Object value) {
        super.set(target, value);
        AccessStrategyHelper.handleEnhancedInjection(target, value, this.enhancementState, this.propertyName);
    }
    
    private Object writeReplace() {
        return new SerialForm(this.getContainerClass(), this.propertyName, this.getField());
    }
    
    private static class SerialForm extends AbstractFieldSerialForm implements Serializable
    {
        private final Class<?> containerClass;
        private final String propertyName;
        
        private SerialForm(final Class<?> containerClass, final String propertyName, final Field field) {
            super(field);
            this.containerClass = containerClass;
            this.propertyName = propertyName;
        }
        
        private Object readResolve() {
            return new EnhancedSetterImpl(this.containerClass, this.propertyName, this.resolveField());
        }
    }
}
