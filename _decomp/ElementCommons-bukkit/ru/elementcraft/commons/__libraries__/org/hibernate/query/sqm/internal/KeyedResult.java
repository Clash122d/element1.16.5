// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.KeyedPage;
import java.util.List;

class KeyedResult<R>
{
    final R result;
    final List<Comparable<?>> key;
    
    public KeyedResult(final R result, final List<Comparable<?>> key) {
        this.result = result;
        this.key = key;
    }
    
    public R getResult() {
        return this.result;
    }
    
    public List<Comparable<?>> getKey() {
        return this.key;
    }
    
    static <R> List<R> collectResults(final List<KeyedResult<R>> executed, final int pageSize, final KeyedPage.KeyInterpretation interpretation) {
        final int size = executed.size();
        final List<R> resultList = new ArrayList<R>(size);
        switch (interpretation) {
            case NO_KEY:
            case KEY_OF_LAST_ON_PREVIOUS_PAGE: {
                for (int i = 0; i < size && i < pageSize; ++i) {
                    resultList.add(executed.get(i).getResult());
                }
                break;
            }
            case KEY_OF_FIRST_ON_NEXT_PAGE: {
                for (int i = pageSize - 1; i >= 0; --i) {
                    if (i < size) {
                        resultList.add(executed.get(i).getResult());
                    }
                }
                break;
            }
            default: {
                throw new AssertionFailure("Unrecognized KeyInterpretation");
            }
        }
        return resultList;
    }
    
    static List<List<?>> collectKeys(final List<? extends KeyedResult<?>> executed, final int pageSize) {
        final int size = executed.size();
        final List<List<?>> resultList = new ArrayList<List<?>>(size);
        for (int i = 0; i < size && i < pageSize; ++i) {
            final List<Comparable<?>> key = ((KeyedResult)executed.get(i)).getKey();
            if (key == null) {
                throw new IllegalArgumentException("Null keys in key-based pagination are not yet supported");
            }
            resultList.add(key);
        }
        return resultList;
    }
}
