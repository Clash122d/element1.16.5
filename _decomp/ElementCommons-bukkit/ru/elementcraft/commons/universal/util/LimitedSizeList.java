// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.universal.util;

import org.jetbrains.annotations.NotNull;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000$
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0013\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010	\u001a\b\u0012\u0004\u0012\u00028\u00000
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/commons/universal/util/LimitedSizeList;", "T", "", "maxSize", "", "<init>", "(I)V", "getMaxSize", "()I", "list", "Ljava/util/LinkedList;", "getList", "()Ljava/util/LinkedList;", "add", "", "item", "(Ljava/lang/Object;)V", "universal" })
public final class LimitedSizeList<T>
{
    private final int maxSize;
    @NotNull
    private final LinkedList<T> list;
    
    public LimitedSizeList(final int maxSize) {
        this.maxSize = maxSize;
        this.list = new LinkedList<T>();
    }
    
    public final int getMaxSize() {
        return this.maxSize;
    }
    
    @NotNull
    public final LinkedList<T> getList() {
        return this.list;
    }
    
    public final void add(final T item) {
        this.list.add(item);
        if (this.list.size() > this.maxSize) {
            this.list.removeFirst();
        }
    }
}
