// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;

public class NativeQueryListTransformer implements TupleTransformer<List<Object>>
{
    public static final NativeQueryListTransformer INSTANCE;
    
    @Override
    public List<Object> transformTuple(final Object[] tuple, final String[] aliases) {
        return List.of(tuple);
    }
    
    static {
        INSTANCE = new NativeQueryListTransformer();
    }
}
