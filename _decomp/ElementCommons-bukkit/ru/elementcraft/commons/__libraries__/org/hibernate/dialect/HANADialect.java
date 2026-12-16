// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class HANADialect extends AbstractHANADialect
{
    static final DatabaseVersion MINIMUM_VERSION;
    
    public HANADialect(final DialectResolutionInfo info) {
        this(HANAServerConfiguration.fromDialectResolutionInfo(info), true);
        this.registerKeywords(info);
    }
    
    public HANADialect() {
        this(HANADialect.MINIMUM_VERSION);
    }
    
    public HANADialect(final DatabaseVersion version) {
        this(new HANAServerConfiguration(version), true);
    }
    
    public HANADialect(final DatabaseVersion version, final boolean defaultTableTypeColumn) {
        this(new HANAServerConfiguration(version), defaultTableTypeColumn);
    }
    
    public HANADialect(final HANAServerConfiguration configuration, final boolean defaultTableTypeColumn) {
        super(configuration, defaultTableTypeColumn);
    }
    
    @Override
    protected DatabaseVersion getMinimumSupportedVersion() {
        return HANADialect.MINIMUM_VERSION;
    }
    
    static {
        MINIMUM_VERSION = DatabaseVersion.make(1, 0, 120);
    }
}
