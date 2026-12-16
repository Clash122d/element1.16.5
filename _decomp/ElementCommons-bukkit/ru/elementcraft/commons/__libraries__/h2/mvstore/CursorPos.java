// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore;

public final class CursorPos<K, V>
{
    public Page<K, V> page;
    public int index;
    public CursorPos<K, V> parent;
    
    public CursorPos(final Page<K, V> page, final int index, final CursorPos<K, V> parent) {
        this.page = page;
        this.index = index;
        this.parent = parent;
    }
    
    static <K, V> CursorPos<K, V> traverseDown(Page<K, V> childPage, final K k) {
        CursorPos<Object, Object> cursorPos = null;
        while (!childPage.isLeaf()) {
            int n = childPage.binarySearch(k) + 1;
            if (n < 0) {
                n = -n;
            }
            cursorPos = new CursorPos<Object, Object>(childPage, n, cursorPos);
            childPage = childPage.getChildPage(n);
        }
        return new CursorPos<K, V>(childPage, childPage.binarySearch(k), cursorPos);
    }
    
    int processRemovalInfo(final long n) {
        int n2 = 0;
        for (CursorPos parent = this; parent != null; parent = parent.parent) {
            n2 += parent.page.removePage(n);
        }
        return n2;
    }
    
    @Override
    public String toString() {
        return "CursorPos{page=" + this.page + ", index=" + this.index + ", parent=" + this.parent + '}';
    }
}
