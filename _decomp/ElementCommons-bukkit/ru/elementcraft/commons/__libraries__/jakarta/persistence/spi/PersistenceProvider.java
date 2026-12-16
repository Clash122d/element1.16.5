// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.EntityManagerFactory;
import java.util.Map;

public interface PersistenceProvider
{
    EntityManagerFactory createEntityManagerFactory(final String p0, final Map p1);
    
    EntityManagerFactory createContainerEntityManagerFactory(final PersistenceUnitInfo p0, final Map p1);
    
    void generateSchema(final PersistenceUnitInfo p0, final Map p1);
    
    boolean generateSchema(final String p0, final Map p1);
    
    ProviderUtil getProviderUtil();
}
