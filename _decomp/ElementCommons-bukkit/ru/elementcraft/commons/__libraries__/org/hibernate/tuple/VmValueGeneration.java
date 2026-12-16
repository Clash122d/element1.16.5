// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.Session;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.lang.reflect.Constructor;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.GeneratorType;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import java.util.EnumSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.BeforeExecutionGenerator;

@Internal
@Deprecated(since = "6.2")
public class VmValueGeneration implements BeforeExecutionGenerator
{
    private final EnumSet<EventType> eventTypes;
    private final ValueGenerator<?> generator;
    
    public VmValueGeneration(final GeneratorType annotation) {
        final Constructor<? extends ValueGenerator<?>> constructor = ReflectHelper.getDefaultConstructor(annotation.type());
        try {
            this.generator = (ValueGenerator)constructor.newInstance(new Object[0]);
        }
        catch (final Exception e) {
            throw new HibernateException("Couldn't instantiate value generator", e);
        }
        this.eventTypes = annotation.when().eventTypes();
    }
    
    @Override
    public EnumSet<EventType> getEventTypes() {
        return this.eventTypes;
    }
    
    @Override
    public Object generate(final SharedSessionContractImplementor session, final Object owner, final Object currentValue, final EventType eventType) {
        return this.generator.generateValue(session.asSessionImplementor(), owner, currentValue);
    }
}
