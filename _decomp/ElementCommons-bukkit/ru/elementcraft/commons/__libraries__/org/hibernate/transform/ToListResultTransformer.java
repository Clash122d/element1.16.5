// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedTupleTransformer;
import java.util.List;

@Deprecated
public class ToListResultTransformer implements ResultTransformer<List<Object>>, TypedTupleTransformer<List<Object>>
{
    public static final ToListResultTransformer INSTANCE;
    
    private ToListResultTransformer() {
    }
    
    @Override
    public Class<List<Object>> getTransformedType() {
        return (Class<List<Object>>)List.class;
    }
    
    @Override
    public List<Object> transformTuple(final Object[] tuple, final String[] aliases) {
        return Arrays.asList(tuple);
    }
    
    private Object readResolve() {
        return ToListResultTransformer.INSTANCE;
    }
    
    static {
        INSTANCE = new ToListResultTransformer();
    }
}
