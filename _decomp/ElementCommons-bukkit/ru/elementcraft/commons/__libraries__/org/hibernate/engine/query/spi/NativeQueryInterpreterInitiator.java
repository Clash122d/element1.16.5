// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.query.internal.NativeQueryInterpreterStandardImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiatorContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceInitiator;

public class NativeQueryInterpreterInitiator implements SessionFactoryServiceInitiator<NativeQueryInterpreter>
{
    public static final NativeQueryInterpreterInitiator INSTANCE;
    
    @Override
    public NativeQueryInterpreter initiateService(final SessionFactoryServiceInitiatorContext context) {
        return new NativeQueryInterpreterStandardImpl(context.getSessionFactoryOptions().getNativeJdbcParametersIgnored());
    }
    
    @Override
    public Class<NativeQueryInterpreter> getServiceInitiated() {
        return NativeQueryInterpreter.class;
    }
    
    static {
        INSTANCE = new NativeQueryInterpreterInitiator();
    }
}
