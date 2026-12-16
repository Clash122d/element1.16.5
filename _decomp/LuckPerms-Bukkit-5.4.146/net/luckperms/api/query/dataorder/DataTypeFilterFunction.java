// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query.dataorder;

import net.luckperms.api.model.PermissionHolder;
import java.util.Objects;
import net.luckperms.api.model.data.DataType;
import java.util.function.Predicate;
import net.luckperms.api.query.OptionKey;

public interface DataTypeFilterFunction
{
    public static final OptionKey<DataTypeFilterFunction> KEY = OptionKey.of("datatypefilterfunction", DataTypeFilterFunction.class);
    
    default DataTypeFilterFunction always(final Predicate<DataType> predicate) {
        Objects.requireNonNull(predicate, "predicate");
        return id -> predicate;
    }
    
    Predicate<DataType> getTypeFilter(final PermissionHolder.Identifier p0);
}
