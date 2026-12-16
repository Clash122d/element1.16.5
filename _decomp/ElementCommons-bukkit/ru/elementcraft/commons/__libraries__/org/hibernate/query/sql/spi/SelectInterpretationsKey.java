// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import java.util.Objects;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;

public class SelectInterpretationsKey implements QueryInterpretationCache.Key
{
    private final String sql;
    private final JdbcValuesMappingProducer jdbcValuesMappingProducer;
    private final Collection<String> querySpaces;
    private final TupleTransformer tupleTransformer;
    private final ResultListTransformer resultListTransformer;
    private final int hash;
    
    public SelectInterpretationsKey(final String sql, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Collection<String> querySpaces, final TupleTransformer tupleTransformer, final ResultListTransformer resultListTransformer) {
        this.sql = sql;
        this.jdbcValuesMappingProducer = jdbcValuesMappingProducer;
        this.querySpaces = querySpaces;
        this.tupleTransformer = tupleTransformer;
        this.resultListTransformer = resultListTransformer;
        this.hash = this.generateHashCode();
    }
    
    private SelectInterpretationsKey(final String sql, final JdbcValuesMappingProducer jdbcValuesMappingProducer, final Collection<String> querySpaces, final TupleTransformer tupleTransformer, final ResultListTransformer resultListTransformer, final int hash) {
        this.sql = sql;
        this.jdbcValuesMappingProducer = jdbcValuesMappingProducer;
        this.querySpaces = querySpaces;
        this.tupleTransformer = tupleTransformer;
        this.resultListTransformer = resultListTransformer;
        this.hash = hash;
    }
    
    @Override
    public String getQueryString() {
        return this.sql;
    }
    
    @Override
    public QueryInterpretationCache.Key prepareForStore() {
        return new SelectInterpretationsKey(this.sql, this.jdbcValuesMappingProducer.cacheKeyInstance(), new HashSet<String>(this.querySpaces), this.tupleTransformer, this.resultListTransformer, this.hash);
    }
    
    private int generateHashCode() {
        return this.sql.hashCode();
    }
    
    @Override
    public int hashCode() {
        return this.hash;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SelectInterpretationsKey that = (SelectInterpretationsKey)o;
        return this.sql.equals(that.sql) && Objects.equals(this.jdbcValuesMappingProducer, that.jdbcValuesMappingProducer) && Objects.equals(this.querySpaces, that.querySpaces) && Objects.equals(this.tupleTransformer, that.tupleTransformer) && Objects.equals(this.resultListTransformer, that.resultListTransformer);
    }
}
