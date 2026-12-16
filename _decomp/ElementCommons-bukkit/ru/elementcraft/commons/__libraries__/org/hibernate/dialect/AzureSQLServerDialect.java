// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class AzureSQLServerDialect extends SQLServerDialect
{
    public AzureSQLServerDialect() {
        super(DatabaseVersion.make(Integer.MAX_VALUE));
    }
    
    public AzureSQLServerDialect(final DialectResolutionInfo info) {
        this();
        this.registerKeywords(info);
    }
}
