// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;

public interface ResultContext
{
    SharedSessionContractImplementor getSession();
    
    Set<String> getSynchronizedQuerySpaces();
    
    QueryOptions getQueryOptions();
}
