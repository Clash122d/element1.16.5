// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.AuxiliaryDatabaseObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardAuxiliaryDatabaseObjectExporter implements Exporter<AuxiliaryDatabaseObject>
{
    private final Dialect dialect;
    
    public StandardAuxiliaryDatabaseObjectExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final AuxiliaryDatabaseObject object, final Metadata metadata, final SqlStringGenerationContext context) {
        return object.sqlCreateStrings(context);
    }
    
    @Override
    public String[] getSqlDropStrings(final AuxiliaryDatabaseObject object, final Metadata metadata, final SqlStringGenerationContext context) {
        return object.sqlDropStrings(context);
    }
}
