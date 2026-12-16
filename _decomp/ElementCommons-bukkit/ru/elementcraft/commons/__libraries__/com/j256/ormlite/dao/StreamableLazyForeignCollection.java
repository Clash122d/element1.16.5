// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao;

import java.util.Spliterator;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.misc.IOUtils;
import java.util.stream.StreamSupport;
import java.util.Iterator;
import java.util.Spliterators;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.field.FieldType;

public class StreamableLazyForeignCollection<T, ID> extends LazyForeignCollection<T, ID>
{
    private static final long serialVersionUID = 1288122099601287859L;
    
    public StreamableLazyForeignCollection(final Dao<T, ID> dao, final Object parent, final Object parentId, final FieldType foreignFieldType, final String orderColumn, final boolean orderAscending) {
        super(dao, parent, parentId, foreignFieldType, orderColumn, orderAscending);
    }
    
    @Override
    public CloseableSpliterator<T> spliterator() {
        final CloseableIterator<T> iterator = this.closeableIterator();
        try {
            return new CloseableSpliteratorImpl<T>((CloseableIterator<? extends T>)iterator);
        }
        catch (final Error | RuntimeException e) {
            iterator.closeQuietly();
            throw e;
        }
    }
    
    @Override
    public Stream<T> stream() {
        final CloseableIterator<T> iterator = this.closeableIterator();
        try {
            return (Stream<T>)StreamSupport.stream(Spliterators.spliteratorUnknownSize((Iterator<?>)iterator, 0), false).onClose(new Runnable() {
                @Override
                public void run() {
                    IOUtils.closeQuietly(iterator);
                }
            });
        }
        catch (final Error | RuntimeException e) {
            iterator.closeQuietly();
            throw e;
        }
    }
}
