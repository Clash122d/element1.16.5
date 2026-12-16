// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerJpaTupleImpl implements RowTransformer<Tuple>
{
    private final TupleMetadata tupleMetadata;
    
    public RowTransformerJpaTupleImpl(final TupleMetadata tupleMetadata) {
        this.tupleMetadata = tupleMetadata;
    }
    
    @Override
    public Tuple transformRow(final Object[] row) {
        return new TupleImpl(this.tupleMetadata, row);
    }
    
    @Override
    public int determineNumberOfResultElements(final int rawElementCount) {
        return 1;
    }
}
