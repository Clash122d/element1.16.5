// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryTypeMismatchException;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerCheckingImpl<R> implements RowTransformer<R>
{
    private final Class<R> type;
    
    public RowTransformerCheckingImpl(final Class<R> type) {
        this.type = type;
    }
    
    @Override
    public R transformRow(final Object[] row) {
        final Object result = row[0];
        if (result == null || this.type.isInstance(result)) {
            return (R)result;
        }
        throw new QueryTypeMismatchException("Result type is '" + this.type.getSimpleName() + "' but the query returned a '" + result.getClass().getSimpleName());
    }
    
    @Override
    public int determineNumberOfResultElements(final int rawElementCount) {
        return 1;
    }
}
