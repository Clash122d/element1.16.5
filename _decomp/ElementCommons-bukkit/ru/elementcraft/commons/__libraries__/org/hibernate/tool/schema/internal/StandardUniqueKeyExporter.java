// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Exportable;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.UniqueKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.SqlStringGenerationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.Metadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Constraint;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.Exporter;

public class StandardUniqueKeyExporter implements Exporter<Constraint>
{
    private final Dialect dialect;
    
    public StandardUniqueKeyExporter(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public String[] getSqlCreateStrings(final Constraint constraint, final Metadata metadata, final SqlStringGenerationContext context) {
        return new String[] { this.dialect.getUniqueDelegate().getAlterTableToAddUniqueKeyCommand((UniqueKey)constraint, metadata, context) };
    }
    
    @Override
    public String[] getSqlDropStrings(final Constraint constraint, final Metadata metadata, final SqlStringGenerationContext context) {
        return new String[] { this.dialect.getUniqueDelegate().getAlterTableToDropUniqueKeyCommand((UniqueKey)constraint, metadata, context) };
    }
}
