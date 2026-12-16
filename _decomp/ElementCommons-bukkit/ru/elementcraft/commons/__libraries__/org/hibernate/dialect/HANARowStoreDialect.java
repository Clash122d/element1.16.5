// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

@Deprecated(forRemoval = true)
public class HANARowStoreDialect extends AbstractHANADialect
{
    public HANARowStoreDialect(final DialectResolutionInfo info) {
        this(HANAServerConfiguration.fromDialectResolutionInfo(info));
        this.registerKeywords(info);
    }
    
    public HANARowStoreDialect() {
        this(DatabaseVersion.make(1, 0, 120));
    }
    
    public HANARowStoreDialect(final DatabaseVersion version) {
        this(new HANAServerConfiguration(version));
    }
    
    public HANARowStoreDialect(final HANAServerConfiguration configuration) {
        super(configuration, false);
    }
}
