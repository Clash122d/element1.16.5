// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public interface JdbcValuesMappingResolution
{
    DomainResultAssembler<?>[] getDomainResultAssemblers();
    
    Initializer<?>[] getResultInitializers();
    
    Initializer<?>[] getInitializers();
    
    Initializer<?>[] getSortedForResolveInstance();
    
    boolean hasCollectionInitializers();
}
