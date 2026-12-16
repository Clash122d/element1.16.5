// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.ParameterMetadataImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.List;

public interface ParameterInterpretation
{
    List<ParameterOccurrence> getOrderedParameterOccurrences();
    
    ParameterMetadataImplementor toParameterMetadata(final SharedSessionContractImplementor p0);
    
    String getAdjustedSqlString();
}
