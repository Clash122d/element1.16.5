// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query.dataorder;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import net.luckperms.api.model.data.DataType;
import java.util.function.Predicate;

public enum DataTypeFilter implements Predicate<DataType>
{
    ALL {
        @Override
        public boolean test(final DataType dataType) {
            return true;
        }
    }, 
    NONE {
        @Override
        public boolean test(final DataType dataType) {
            return false;
        }
    }, 
    NORMAL_ONLY {
        @Override
        public boolean test(final DataType dataType) {
            return dataType == DataType.NORMAL;
        }
    }, 
    TRANSIENT_ONLY {
        @Override
        public boolean test(final DataType dataType) {
            return dataType == DataType.TRANSIENT;
        }
    };
    
    private static final List<DataType> ALL_LIST;
    private static final List<DataType> NORMAL_ONLY_LIST;
    private static final List<DataType> TRANSIENT_ONLY_LIST;
    
    public static List<DataType> values(final Predicate<? super DataType> predicate) {
        final boolean normal = predicate.test(DataType.NORMAL);
        final boolean trans = predicate.test(DataType.TRANSIENT);
        if (normal && trans) {
            return DataTypeFilter.ALL_LIST;
        }
        if (normal) {
            return DataTypeFilter.NORMAL_ONLY_LIST;
        }
        if (trans) {
            return DataTypeFilter.TRANSIENT_ONLY_LIST;
        }
        return Collections.emptyList();
    }
    
    static {
        ALL_LIST = Collections.unmodifiableList((List<? extends DataType>)Arrays.asList(DataType.NORMAL, DataType.TRANSIENT));
        NORMAL_ONLY_LIST = Collections.singletonList(DataType.NORMAL);
        TRANSIENT_ONLY_LIST = Collections.singletonList(DataType.TRANSIENT);
    }
}
