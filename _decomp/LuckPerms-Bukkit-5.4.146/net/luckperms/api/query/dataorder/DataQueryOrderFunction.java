// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query.dataorder;

import net.luckperms.api.model.PermissionHolder;
import java.util.Objects;
import net.luckperms.api.model.data.DataType;
import java.util.Comparator;
import net.luckperms.api.query.OptionKey;

public interface DataQueryOrderFunction
{
    public static final OptionKey<DataQueryOrderFunction> KEY = OptionKey.of("dataqueryorderfunction", DataQueryOrderFunction.class);
    
    default DataQueryOrderFunction always(final Comparator<DataType> comparator) {
        Objects.requireNonNull(comparator, "comparator");
        return id -> comparator;
    }
    
    Comparator<DataType> getOrderComparator(final PermissionHolder.Identifier p0);
}
