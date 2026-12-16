// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerSingularReturnImpl<R> implements RowTransformer<R>
{
    public static final RowTransformerSingularReturnImpl INSTANCE;
    
    public static <R> RowTransformer<R> instance() {
        return RowTransformerSingularReturnImpl.INSTANCE;
    }
    
    @Override
    public R transformRow(final Object[] row) {
        assert row.length == 1;
        return (R)row[0];
    }
    
    @Override
    public int determineNumberOfResultElements(final int rawElementCount) {
        return 1;
    }
    
    static {
        INSTANCE = new RowTransformerSingularReturnImpl();
    }
}
