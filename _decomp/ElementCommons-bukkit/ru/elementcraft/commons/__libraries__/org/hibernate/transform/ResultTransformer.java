// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.transform;

import java.util.List;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ResultListTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TupleTransformer;

@Deprecated(since = "6.0")
public interface ResultTransformer<T> extends TupleTransformer<T>, ResultListTransformer<T>, Serializable
{
    default List<T> transformList(final List<T> resultList) {
        return resultList;
    }
}
