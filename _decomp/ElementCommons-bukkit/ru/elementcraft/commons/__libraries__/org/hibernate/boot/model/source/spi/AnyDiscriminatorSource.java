// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ImplicitAnyDiscriminatorColumnNameSource;

public interface AnyDiscriminatorSource extends ImplicitAnyDiscriminatorColumnNameSource
{
    HibernateTypeSource getTypeSource();
    
    RelationalValueSource getRelationalValueSource();
    
    Map<String, String> getValueMappings();
}
