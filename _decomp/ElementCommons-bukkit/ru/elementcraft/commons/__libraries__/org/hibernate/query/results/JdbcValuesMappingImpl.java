// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.results;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlSelection;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockMode;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.internal.StandardJdbcValuesMapping;

@Internal
public class JdbcValuesMappingImpl extends StandardJdbcValuesMapping
{
    private final int rowSize;
    private final Map<String, LockMode> registeredLockModes;
    
    public JdbcValuesMappingImpl(final List<SqlSelection> sqlSelections, final List<DomainResult<?>> domainResults, final int rowSize, final Map<String, LockMode> registeredLockModes) {
        super(sqlSelections, domainResults);
        this.rowSize = rowSize;
        this.registeredLockModes = registeredLockModes;
    }
    
    @Override
    public int getRowSize() {
        return this.rowSize;
    }
    
    @Override
    public LockMode determineDefaultLockMode(final String alias, final LockMode defaultLockMode) {
        return (this.registeredLockModes == null) ? defaultLockMode : this.registeredLockModes.getOrDefault(alias, defaultLockMode);
    }
}
