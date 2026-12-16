// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.mapping.JaxbEntityMappings;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmHibernateMapping;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AdditionalMappingContributions
{
    void contributeEntity(final Class<?> p0);
    
    void contributeBinding(final InputStream p0);
    
    @Deprecated
    void contributeBinding(final JaxbHbmHibernateMapping p0);
    
    void contributeBinding(final JaxbEntityMappings p0);
    
    void contributeTable(final Table p0);
    
    void contributeSequence(final Sequence p0);
    
    void contributeAuxiliaryDatabaseObject(final AuxiliaryDatabaseObject p0);
}
