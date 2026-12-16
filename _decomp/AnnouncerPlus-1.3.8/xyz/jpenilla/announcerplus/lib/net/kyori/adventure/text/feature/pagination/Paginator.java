// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.feature.pagination;

import java.util.Iterator;
import java.util.RandomAccess;
import java.util.List;
import java.util.function.ObjIntConsumer;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

interface Paginator
{
    default <T> void forEachPageEntry(@NotNull final Collection<? extends T> content, final int pageSize, final int page, @NotNull final ObjIntConsumer<? super T> consumer) {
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
