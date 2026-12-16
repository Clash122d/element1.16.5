// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@FunctionalInterface
public interface ResultListTransformer<T>
{
    List<T> transformList(final List<T> p0);
}
