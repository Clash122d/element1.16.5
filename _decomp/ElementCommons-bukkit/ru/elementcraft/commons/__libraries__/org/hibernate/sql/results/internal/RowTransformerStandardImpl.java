// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

@Incubating
public class RowTransformerStandardImpl<T> implements RowTransformer<T>
{
    public static final RowTransformerStandardImpl INSTANCE;
    
    public static <T> RowTransformer<T> instance() {
        return RowTransformerStandardImpl.INSTANCE;
    }
    
    private RowTransformerStandardImpl() {
    }
    
    @Override
    public T transformRow(final Object[] row) {
        return (T)((row.length == 1) ? row[0] : row);
    }
    
    static {
        INSTANCE = new RowTransformerStandardImpl();
    }
}
