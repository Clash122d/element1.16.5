// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.list;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import me.frep.vulcan.spigot.check.AbstractCheck;
import java.util.NoSuchElementException;
import java.util.Iterator;

class ConcurrentList$Itr implements Iterator
{
    final ConcurrentList l;
    protected int cursor;
    protected int lastRet;
    final ConcurrentList this$0;
    private static final long a;
    
    public ConcurrentList$Itr(final ConcurrentList this$0) {
        this.this$0 = this$0;
        this.cursor = 0;
        this.lastRet = -1;
        this.l = (ConcurrentList)this$0.clone();
    }
    
    @Override
    public boolean hasNext() {
        final long n = ConcurrentList$Itr.a ^ 0x4A7C31ED9D40L;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        int cursor = 0;
        Label_0037: {
            int n2;
            try {
                n2 = (cursor = this.cursor);
                if (vulcan_j != null) {
                    return cursor != 0;
                }
                final ConcurrentList$Itr concurrentList$Itr = this;
                final ConcurrentList list = concurrentList$Itr.l;
                final int n3 = list.size();
                if (n2 < n3) {
                    break Label_0037;
                }
                return false;
            }
            catch (final NoSuchElementException ex) {
                throw a(ex);
            }
            try {
                final ConcurrentList$Itr concurrentList$Itr = this;
                final ConcurrentList list = concurrentList$Itr.l;
                final int n3 = list.size();
                if (n2 >= n3) {
                    return false;
                }
                cursor = (true ? 1 : 0);
            }
            catch (final NoSuchElementException ex2) {
                throw a(ex2);
            }
        }
        return cursor != 0;
        cursor = (false ? 1 : 0);
        return cursor != 0;
    }
    
    @Override
    public Object next() {
        final long n = ConcurrentList$Itr.a ^ 0x6793B0597A38L;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        final int cursor = this.cursor;
        final String[] array = vulcan_j;
        Label_0061: {
            Label_0041: {
                try {
                    if (array != null) {
                        break Label_0061;
                    }
                    final int n2 = cursor;
                    final ConcurrentList$Itr concurrentList$Itr = this;
                    final ConcurrentList list = concurrentList$Itr.l;
                    final int n3 = list.size();
                    if (n2 >= n3) {
                        break Label_0041;
                    }
                    break Label_0041;
                }
                catch (final NoSuchElementException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = cursor;
                    final ConcurrentList$Itr concurrentList$Itr = this;
                    final ConcurrentList list = concurrentList$Itr.l;
                    final int n3 = list.size();
                    if (n2 >= n3) {
                        throw new NoSuchElementException();
                    }
                }
                catch (final NoSuchElementException ex2) {
                    throw a(ex2);
                }
            }
            this.cursor = cursor + 1;
        }
        final ConcurrentList l = this.l;
        final int lastRet = cursor;
        this.lastRet = lastRet;
        return l.get(lastRet);
    }
    
    @Override
    public void remove() {
        final long n = ConcurrentList$Itr.a ^ 0x523A87CD5626L;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        Label_0075: {
            Label_0030: {
                try {
                    final ConcurrentList$Itr concurrentList$Itr = this;
                    if (vulcan_j != null) {
                        break Label_0075;
                    }
                    final int n2 = this.lastRet;
                    if (n2 < 0) {
                        break Label_0030;
                    }
                    break Label_0030;
                }
                catch (final NoSuchElementException ex) {
                    throw a(ex);
                }
                try {
                    final int n2 = this.lastRet;
                    if (n2 < 0) {
                        throw new IllegalStateException();
                    }
                }
                catch (final NoSuchElementException ex2) {
                    throw a(ex2);
                }
            }
            this.l.remove(this.lastRet);
            this.this$0.remove(this.lastRet);
            this.cursor = this.lastRet;
            final ConcurrentList$Itr concurrentList$Itr = this;
            try {
                concurrentList$Itr.lastRet = -1;
                if (AbstractCheck.Vulcan_U() == 0) {
                    ListWrapper.Vulcan_b(new String[4]);
                }
            }
            catch (final NoSuchElementException ex3) {
                throw a(ex3);
            }
        }
    }
    
    static {
        a = Vulcan_a.a(-7847381236444205839L, -5415602382756558316L, MethodHandles.lookup().lookupClass()).a(204780789975259L);
    }
    
    private static NoSuchElementException a(final NoSuchElementException ex) {
        return ex;
    }
}
