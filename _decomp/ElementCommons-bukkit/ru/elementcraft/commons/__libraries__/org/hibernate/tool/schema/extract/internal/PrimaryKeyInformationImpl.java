// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.PrimaryKeyInformation;

public class PrimaryKeyInformationImpl implements PrimaryKeyInformation
{
    private final Identifier identifier;
    private final Iterable<ColumnInformation> columns;
    
    public PrimaryKeyInformationImpl(final Identifier identifier, final Iterable<ColumnInformation> columns) {
        this.identifier = identifier;
        this.columns = columns;
    }
    
    @Override
    public Identifier getPrimaryKeyIdentifier() {
        return this.identifier;
    }
    
    @Override
    public Iterable<ColumnInformation> getColumns() {
        return this.columns;
    }
}
