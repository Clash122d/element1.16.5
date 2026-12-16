// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;

@Incubating
public interface UpdateValuesAnalysis extends ValuesAnalysis
{
    Object[] getValues();
    
    TableSet getTablesNeedingUpdate();
    
    TableSet getTablesWithNonNullValues();
    
    TableSet getTablesWithPreviousNonNullValues();
    
    TableSet getTablesNeedingDynamicUpdate();
    
    List<AttributeAnalysis> getAttributeAnalyses();
}
