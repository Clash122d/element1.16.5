// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerListImpl<T> implements RowTransformer<List<Object>>
{
    public static final RowTransformerListImpl INSTANCE;
    
    public static RowTransformerListImpl instance() {
        return RowTransformerListImpl.INSTANCE;
    }
    
    @Override
    public List<Object> transformRow(final Object[] row) {
        return List.of(row);
    }
    
    static {
        INSTANCE = new RowTransformerListImpl();
    }
}
