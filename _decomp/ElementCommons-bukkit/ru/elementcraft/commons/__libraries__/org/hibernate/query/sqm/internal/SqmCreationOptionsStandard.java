// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngineOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationOptions;

public class SqmCreationOptionsStandard implements SqmCreationOptions
{
    private final QueryEngineOptions queryEngineOptions;
    
    public SqmCreationOptionsStandard(final QueryEngineOptions queryEngineOptions) {
        this.queryEngineOptions = queryEngineOptions;
    }
    
    @Override
    public boolean useStrictJpaCompliance() {
        return this.queryEngineOptions.getJpaCompliance().isJpaQueryComplianceEnabled();
    }
    
    @Override
    public boolean isPortableIntegerDivisionEnabled() {
        return this.queryEngineOptions.isPortableIntegerDivisionEnabled();
    }
}
