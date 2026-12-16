// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

@Deprecated(forRemoval = true)
public class HANAColumnStoreDialect extends AbstractHANADialect
{
    public HANAColumnStoreDialect(final DialectResolutionInfo info) {
        this(HANAServerConfiguration.fromDialectResolutionInfo(info));
        this.registerKeywords(info);
    }
    
    public HANAColumnStoreDialect() {
        this(DatabaseVersion.make(1, 0, 120));
    }
    
    public HANAColumnStoreDialect(final DatabaseVersion version) {
        this(new HANAServerConfiguration(version));
    }
    
    public HANAColumnStoreDialect(final HANAServerConfiguration configuration) {
        super(configuration, true);
    }
}
