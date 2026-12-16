// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import java.util.List;

public interface SecondaryTableSource extends ForeignKeyContributingSource
{
    TableSpecificationSource getTableSource();
    
    List<ColumnSource> getPrimaryKeyColumnSources();
    
    String getLogicalTableNameForContainedColumns();
    
    String getComment();
    
    FetchStyle getFetchStyle();
    
    boolean isInverse();
    
    boolean isOptional();
    
    boolean isCascadeDeleteEnabled();
    
    CustomSql getCustomSqlInsert();
    
    CustomSql getCustomSqlUpdate();
    
    CustomSql getCustomSqlDelete();
}
