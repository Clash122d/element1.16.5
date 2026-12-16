// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedTupleTransformer;
import java.util.Map;

@Deprecated
public class AliasToEntityMapResultTransformer implements ResultTransformer<Map<String, Object>>, TypedTupleTransformer<Map<String, Object>>
{
    public static final AliasToEntityMapResultTransformer INSTANCE;
    
    private AliasToEntityMapResultTransformer() {
    }
    
    @Override
    public Class getTransformedType() {
        return Map.class;
    }
    
    @Override
    public Map<String, Object> transformTuple(final Object[] tuple, final String[] aliases) {
        final Map<String, Object> result = (Map<String, Object>)CollectionHelper.mapOfSize(tuple.length);
        for (int i = 0; i < tuple.length; ++i) {
            final String alias = aliases[i];
            if (alias != null) {
                result.put(alias, tuple[i]);
            }
        }
        return result;
    }
    
    private Object readResolve() {
        return AliasToEntityMapResultTransformer.INSTANCE;
    }
    
    static {
        INSTANCE = new AliasToEntityMapResultTransformer();
    }
}
