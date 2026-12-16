// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sql.spi;

import java.util.HashSet;
import java.util.Collections;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryInterpretationCache;

public class NonSelectInterpretationsKey implements QueryInterpretationCache.Key
{
    private final String sql;
    private final Collection<String> querySpaces;
    
    public NonSelectInterpretationsKey(final String sql, final Collection<String> querySpaces) {
        this.sql = sql;
        this.querySpaces = (Collection<String>)((querySpaces == null) ? Collections.emptySet() : querySpaces);
    }
    
    @Override
    public String getQueryString() {
        return this.sql;
    }
    
    @Override
    public QueryInterpretationCache.Key prepareForStore() {
        return new NonSelectInterpretationsKey(this.sql, (Collection<String>)(this.querySpaces.isEmpty() ? Collections.emptySet() : new HashSet<Object>(this.querySpaces)));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final NonSelectInterpretationsKey that = (NonSelectInterpretationsKey)o;
        return this.sql.equals(that.sql) && this.querySpaces.equals(that.querySpaces);
    }
    
    @Override
    public int hashCode() {
        int result = this.sql.hashCode();
        result = 31 * result + this.querySpaces.hashCode();
        return result;
    }
}
