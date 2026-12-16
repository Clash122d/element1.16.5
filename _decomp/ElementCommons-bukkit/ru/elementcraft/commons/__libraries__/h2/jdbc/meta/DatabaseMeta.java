// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc.meta;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;

public abstract class DatabaseMeta
{
    public abstract DefaultNullOrdering defaultNullOrdering();
    
    public abstract String getDatabaseProductVersion();
    
    public abstract String getSQLKeywords();
    
    public abstract String getNumericFunctions();
    
    public abstract String getStringFunctions();
    
    public abstract String getSystemFunctions();
    
    public abstract String getTimeDateFunctions();
    
    public abstract String getSearchStringEscape();
    
    public abstract ResultInterface getProcedures(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getProcedureColumns(final String p0, final String p1, final String p2, final String p3);
    
    public abstract ResultInterface getTables(final String p0, final String p1, final String p2, final String[] p3);
    
    public abstract ResultInterface getSchemas();
    
    public abstract ResultInterface getCatalogs();
    
    public abstract ResultInterface getTableTypes();
    
    public abstract ResultInterface getColumns(final String p0, final String p1, final String p2, final String p3);
    
    public abstract ResultInterface getColumnPrivileges(final String p0, final String p1, final String p2, final String p3);
    
    public abstract ResultInterface getTablePrivileges(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getBestRowIdentifier(final String p0, final String p1, final String p2, final int p3, final boolean p4);
    
    public abstract ResultInterface getVersionColumns(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getPrimaryKeys(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getImportedKeys(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getExportedKeys(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getCrossReference(final String p0, final String p1, final String p2, final String p3, final String p4, final String p5);
    
    public abstract ResultInterface getTypeInfo();
    
    public abstract ResultInterface getIndexInfo(final String p0, final String p1, final String p2, final boolean p3, final boolean p4);
    
    public abstract ResultInterface getUDTs(final String p0, final String p1, final String p2, final int[] p3);
    
    public abstract ResultInterface getSuperTypes(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getSuperTables(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getAttributes(final String p0, final String p1, final String p2, final String p3);
    
    public abstract int getDatabaseMajorVersion();
    
    public abstract int getDatabaseMinorVersion();
    
    public abstract ResultInterface getSchemas(final String p0, final String p1);
    
    public abstract ResultInterface getFunctions(final String p0, final String p1, final String p2);
    
    public abstract ResultInterface getFunctionColumns(final String p0, final String p1, final String p2, final String p3);
    
    public abstract ResultInterface getPseudoColumns(final String p0, final String p1, final String p2, final String p3);
}
