// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.SessionFactoryServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import java.util.Set;

public interface ActivationContext
{
    Set<ValidationMode> getValidationModes();
    
    Metadata getMetadata();
    
    SessionFactoryImplementor getSessionFactory();
    
    SessionFactoryServiceRegistry getServiceRegistry();
}
