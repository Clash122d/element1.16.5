// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerArrayImpl implements RowTransformer<Object[]>
{
    public static final RowTransformerArrayImpl INSTANCE;
    
    public static RowTransformerArrayImpl instance() {
        return RowTransformerArrayImpl.INSTANCE;
    }
    
    @Override
    public Object[] transformRow(final Object[] row) {
        return row;
    }
    
    static {
        INSTANCE = new RowTransformerArrayImpl();
    }
}
