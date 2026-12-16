// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.SQLException;
import java.sql.ResultSetMetaData;

@FunctionalInterface
public interface ColumnAliasExtractor
{
    public static final ColumnAliasExtractor COLUMN_LABEL_EXTRACTOR = ResultSetMetaData::getColumnLabel;
    public static final ColumnAliasExtractor COLUMN_NAME_EXTRACTOR = ResultSetMetaData::getColumnName;
    
    String extractColumnAlias(final ResultSetMetaData p0, final int p1) throws SQLException;
}
