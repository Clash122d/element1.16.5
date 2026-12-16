// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.result.internal;

import java.util.List;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.result.ResultSetOutput;

class ResultSetOutputImpl implements ResultSetOutput
{
    private final Supplier<List<?>> resultSetSupplier;
    
    public ResultSetOutputImpl(final List<?> results) {
        this.resultSetSupplier = (Supplier<List<?>>)(() -> results);
    }
    
    public ResultSetOutputImpl(final Supplier<List<?>> resultSetSupplier) {
        this.resultSetSupplier = resultSetSupplier;
    }
    
    @Override
    public boolean isResultSet() {
        return true;
    }
    
    @Override
    public List<?> getResultList() {
        return this.resultSetSupplier.get();
    }
    
    @Override
    public Object getSingleResult() {
        final List<?> results = this.getResultList();
        if (results == null || results.isEmpty()) {
            return null;
        }
        return results.get(0);
    }
}
