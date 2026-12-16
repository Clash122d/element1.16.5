// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

import java.util.NoSuchElementException;
import java.util.Iterator;

public final class Cursor<K, V> implements Iterator<K>
{
    private final boolean reverse;
    private final K to;
    private CursorPos<K, V> cursorPos;
    private CursorPos<K, V> keeper;
    private K current;
    private K last;
    private V lastValue;
    private Page<K, V> lastPage;
    
    public Cursor(final RootReference<K, V> rootReference, final K k, final K i) {
        this((RootReference<Object, V>)rootReference, k, i, false);
    }
    
    public Cursor(final RootReference<K, V> rootReference, final K k, final K to, final boolean reverse) {
        this.lastPage = rootReference.root;
        this.cursorPos = traverseDown(this.lastPage, k, reverse);
        this.to = to;
        this.reverse = reverse;
    }
    
    @Override
    public boolean hasNext() {
        if (this.cursorPos != null) {
            final int n = this.reverse ? -1 : 1;
            while (this.current == null) {
                Page<K, V> page = this.cursorPos.page;
                int index = this.cursorPos.index;
                Label_0302: {
                    Label_0065: {
                        if (this.reverse) {
                            if (index < 0) {
                                break Label_0065;
                            }
                        }
                        else if (index >= upperBound(page)) {
                            break Label_0065;
                        }
                        while (!page.isLeaf()) {
                            page = page.getChildPage(index);
                            index = (this.reverse ? (upperBound((Page<Object, Object>)page) - 1) : 0);
                            if (this.keeper == null) {
                                this.cursorPos = new CursorPos<K, V>((Page<Object, Object>)page, index, (CursorPos<Object, Object>)this.cursorPos);
                            }
                            else {
                                final CursorPos<K, V> keeper = this.keeper;
                                this.keeper = this.keeper.parent;
                                keeper.parent = this.cursorPos;
                                keeper.page = page;
                                keeper.index = index;
                                this.cursorPos = keeper;
                            }
                        }
                        if (this.reverse) {
                            if (index < 0) {
                                break Label_0302;
                            }
                        }
                        else if (index >= page.getKeyCount()) {
                            break Label_0302;
                        }
                        final Object key = page.getKey(index);
                        if (this.to != null && Integer.signum(page.map.getKeyType().compare((K)key, (K)this.to)) == n) {
                            return false;
                        }
                        final Object o = key;
                        this.last = (K)o;
                        this.current = (K)o;
                        this.lastValue = (V)page.getValue(index);
                        this.lastPage = page;
                        break Label_0302;
                    }
                    final CursorPos<K, V> cursorPos = this.cursorPos;
                    this.cursorPos = this.cursorPos.parent;
                    if (this.cursorPos == null) {
                        return false;
                    }
                    cursorPos.parent = this.keeper;
                    this.keeper = cursorPos;
                }
                final CursorPos<K, V> cursorPos2 = this.cursorPos;
                cursorPos2.index += n;
            }
        }
        return this.current != null;
    }
    
    @Override
    public K next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.current = null;
        return this.last;
    }
    
    public K getKey() {
        return this.last;
    }
    
    public V getValue() {
        return this.lastValue;
    }
    
    Page<K, V> getPage() {
        return this.lastPage;
    }
    
    public void skip(long n) {
        if (n < 10L) {
            while (n-- > 0L && this.hasNext()) {
                this.next();
            }
        }
        else if (this.hasNext()) {
            assert this.cursorPos != null;
            CursorPos<K, V> cursorPos;
            CursorPos<K, V> parent;
            for (cursorPos = this.cursorPos; (parent = cursorPos.parent) != null; cursorPos = parent) {}
            final Page<K, V> page = cursorPos.page;
            final MVMap<K, V> map = page.map;
            this.last = map.getKey(map.getKeyIndex(this.next()) + (this.reverse ? (-n) : n));
            this.cursorPos = traverseDown(page, this.last, this.reverse);
        }
    }
    
    static <K, V> CursorPos<K, V> traverseDown(final Page<K, V> page, final K k, final boolean b) {
        final CursorPos<K, V> cursorPos = (k != null) ? CursorPos.traverseDown(page, k) : (b ? page.getAppendCursorPos(null) : page.getPrependCursorPos(null));
        final int index = cursorPos.index;
        if (index < 0) {
            int index2 = ~index;
            if (b) {
                --index2;
            }
            cursorPos.index = index2;
        }
        return cursorPos;
    }
    
    private static <K, V> int upperBound(final Page<K, V> page) {
        return page.isLeaf() ? page.getKeyCount() : page.map.getChildPageCount(page);
    }
}
