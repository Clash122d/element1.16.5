// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.boot.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import javax.sql.DataSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.process.spi.ManagedResources;

public interface EntityManagerFactoryBuilder
{
    ManagedResources getManagedResources();
    
    MetadataImplementor metadata();
    
    EntityManagerFactoryBuilder withValidatorFactory(final Object p0);
    
    EntityManagerFactoryBuilder withDataSource(final DataSource p0);
    
    EntityManagerFactory build();
    
    void cancel();
    
    void generateSchema();
}
