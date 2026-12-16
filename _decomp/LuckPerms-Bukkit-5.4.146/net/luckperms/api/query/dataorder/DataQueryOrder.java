// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.query.dataorder;

import java.util.Collections;
import java.util.Arrays;
import java.util.function.Consumer;
import java.util.List;
import net.luckperms.api.model.data.DataType;
import java.util.Comparator;

public enum DataQueryOrder implements Comparator<DataType>
{
    TRANSIENT_FIRST {
        @Override
        public int compare(final DataType o1, final DataType o2) {
            if (o1 == o2) {
                return 0;
            }
            return (o1 == DataType.TRANSIENT) ? 1 : -1;
        }
    }, 
    TRANSIENT_LAST {
        @Override
        public int compare(final DataType o1, final DataType o2) {
            if (o1 == o2) {
                return 0;
            }
            return (o1 == DataType.TRANSIENT) ? -1 : 1;
        }
    };
    
    private static final List<DataType> TRANSIENT_FIRST_LIST;
    private static final List<DataType> TRANSIENT_LAST_LIST;
    
    public static List<DataType> order(final Comparator<? super DataType> comparator) {
        final int compare = comparator.compare(DataType.TRANSIENT, DataType.NORMAL);
        if (compare > 0) {
            return DataQueryOrder.TRANSIENT_FIRST_LIST;
        }
        if (compare < 0) {
            return DataQueryOrder.TRANSIENT_LAST_LIST;
        }
        throw new IllegalStateException("Comparator " + comparator + " does not define an order between DataType.NORMAL and DataType.TRANSIENT!");
    }
    
    public static void queryInOrder(final Comparator<? super DataType> comparator, final Consumer<? super DataType> action) {
        order(comparator).forEach(action);
    }
    
    static {
        TRANSIENT_FIRST_LIST = Collections.unmodifiableList((List<? extends DataType>)Arrays.asList(DataType.TRANSIENT, DataType.NORMAL));
        TRANSIENT_LAST_LIST = Collections.unmodifiableList((List<? extends DataType>)Arrays.asList(DataType.NORMAL, DataType.TRANSIENT));
    }
}
