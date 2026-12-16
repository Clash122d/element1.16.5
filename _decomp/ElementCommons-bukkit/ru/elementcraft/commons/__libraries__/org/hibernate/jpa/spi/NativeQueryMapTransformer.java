// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

import java.util.Locale;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;

public class NativeQueryMapTransformer implements TupleTransformer<Map<String, Object>>
{
    public static final NativeQueryMapTransformer INSTANCE;
    
    @Override
    public Map<String, Object> transformTuple(final Object[] tuple, final String[] aliases) {
        final Map<String, Object> map = new HashMap<String, Object>(aliases.length);
        for (int i = 0; i < aliases.length; ++i) {
            map.put(aliases[i].toLowerCase(Locale.ROOT), tuple[i]);
        }
        return map;
    }
    
    static {
        INSTANCE = new NativeQueryMapTransformer();
    }
}
