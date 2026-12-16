// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;

public interface RowReader<R>
{
    Class<R> getDomainResultResultJavaType();
    
    List<JavaType<?>> getResultJavaTypes();
    
    int getInitializerCount();
    
    void startLoading(final RowProcessingState p0);
    
    R readRow(final RowProcessingState p0);
    
    void finishUp(final RowProcessingState p0);
    
    EntityKey resolveSingleResultEntityKey(final RowProcessingState p0);
    
    boolean hasCollectionInitializers();
}
