// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.BootstrapContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

@Deprecated
public interface PersisterCreationContext
{
    SessionFactoryImplementor getSessionFactory();
    
    BootstrapContext getBootstrapContext();
    
    default TypeConfiguration getTypeConfiguration() {
        return this.getBootstrapContext().getTypeConfiguration();
    }
    
    MetadataImplementor getMetadata();
    
    default JavaTypeRegistry getJavaTypeRegistry() {
        return this.getTypeConfiguration().getJavaTypeRegistry();
    }
}
