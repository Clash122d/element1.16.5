// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.text3.feature.pagination;

import java.util.Iterator;
import java.util.RandomAccess;
import java.util.List;
import java.util.function.ObjIntConsumer;
import java.util.Collection;

interface Paginator
{
    default <T> void forEachPageEntry(final Collection<? extends T> content, final int pageSize, final int page, final ObjIntConsumer<? super T> consumer) {
        final int size = content.size();
        final int start = pageSize * (page - 1);
        final int end = pageSize * page;
        if (content instanceof List && content instanceof RandomAccess) {
            final List<? extends T> list = (List)content;
            for (int i = start; i < end && i < size; ++i) {
                consumer.accept((Object)list.get(i), i);
            }
        }
        else {
            final Iterator<? extends T> it = content.iterator();
            for (int i = 0; i < start; ++i) {
                it.next();
            }
            for (int i = start; i < end && i < size; ++i) {
                consumer.accept((Object)it.next(), i);
            }
        }
    }
}
