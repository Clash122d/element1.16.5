// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.generator.values;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.values.internal.GeneratedValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;

public abstract class AbstractGeneratedValuesMutationDelegate implements GeneratedValuesMutationDelegate
{
    protected final EntityPersister persister;
    private final EventType timing;
    private final boolean supportsArbitraryValues;
    private final boolean supportsRowId;
    protected final GeneratedValuesMappingProducer jdbcValuesMappingProducer;
    
    public AbstractGeneratedValuesMutationDelegate(final EntityPersister persister, final EventType timing) {
        this(persister, timing, true, true);
    }
    
    public AbstractGeneratedValuesMutationDelegate(final EntityPersister persister, final EventType timing, final boolean supportsArbitraryValues, final boolean supportsRowId) {
        this.persister = persister;
        this.timing = timing;
        this.supportsArbitraryValues = supportsArbitraryValues;
        this.supportsRowId = supportsRowId;
        this.jdbcValuesMappingProducer = GeneratedValuesHelper.createMappingProducer(persister, timing, supportsArbitraryValues, supportsRowId);
    }
    
    @Override
    public EventType getTiming() {
        return this.timing;
    }
    
    @Override
    public final boolean supportsArbitraryValues() {
        return this.supportsArbitraryValues;
    }
    
    @Override
    public final boolean supportsRowId() {
        return this.supportsRowId;
    }
    
    @Override
    public JdbcValuesMappingProducer getGeneratedValuesMappingProducer() {
        return this.jdbcValuesMappingProducer;
    }
    
    protected Dialect dialect() {
        return this.persister.getFactory().getJdbcServices().getDialect();
    }
}
