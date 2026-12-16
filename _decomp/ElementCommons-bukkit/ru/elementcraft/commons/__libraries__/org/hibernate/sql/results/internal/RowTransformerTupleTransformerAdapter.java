// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerTupleTransformerAdapter<T> implements RowTransformer<T>
{
    private final String[] aliases;
    private final TupleTransformer<T> tupleTransformer;
    
    public RowTransformerTupleTransformerAdapter(final String[] aliases, final TupleTransformer<T> tupleTransformer) {
        this.aliases = aliases;
        this.tupleTransformer = tupleTransformer;
    }
    
    @Override
    public T transformRow(final Object[] row) {
        assert row.length == this.aliases.length;
        return this.tupleTransformer.transformTuple(row, this.aliases);
    }
}
