// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import java.util.List;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;
import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;

public class RowTransformerMapImpl implements RowTransformer<Map<String, Object>>
{
    private final TupleMetadata tupleMetadata;
    
    public RowTransformerMapImpl(final TupleMetadata tupleMetadata) {
        this.tupleMetadata = tupleMetadata;
    }
    
    @Override
    public Map<String, Object> transformRow(final Object[] row) {
        final Map<String, Object> map = new HashMap<String, Object>(row.length);
        final List<TupleElement<?>> list = this.tupleMetadata.getList();
        for (int i = 0; i < row.length; ++i) {
            String alias = list.get(i).getAlias();
            if (alias == null) {
                alias = Integer.toString(i);
            }
            map.put(alias, row[i]);
        }
        return map;
    }
    
    @Override
    public int determineNumberOfResultElements(final int rawElementCount) {
        return 1;
    }
}
