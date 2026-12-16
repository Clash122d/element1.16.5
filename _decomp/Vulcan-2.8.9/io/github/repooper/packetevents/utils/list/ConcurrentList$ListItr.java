// 
// Decompiled by Procyon v0.6.0
// 

package io.github.repooper.packetevents.utils.list;

import me.frep.vulcan.spigot.Vulcan_a;
import java.lang.invoke.MethodHandles;
import java.util.NoSuchElementException;
import java.util.ListIterator;

public class ConcurrentList$ListItr extends ConcurrentList$Itr implements ListIterator
{
    final ConcurrentList this$0;
    private static final long b;
    
    ConcurrentList$ListItr(final ConcurrentList this$0, final int cursor) {
        super(this.this$0 = this$0);
        this.cursor = cursor;
    }
    
    @Override
    public boolean hasPrevious() {
        final long n = ConcurrentList$ListItr.b ^ 0x79F34051AAB6L;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        try {
            final int cursor;
            final int n2 = cursor = this.cursor;
            if (vulcan_j != null) {
                return cursor != 0;
            }
            if (n2 <= 0) {
                return false;
            }
        }
        catch (final NoSuchElementException ex) {
            throw b(ex);
        }
        int cursor = 1;
        return cursor != 0;
        cursor = 0;
        return cursor != 0;
    }
    
    @Override
    public int nextIndex() {
        return this.cursor;
    }
    
    @Override
    public int previousIndex() {
        return this.cursor - 1;
    }
    
    @Override
    public Object previous() {
        final long n = ConcurrentList$ListItr.b ^ 0x100EF8181B0CL;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        final int cursor = this.cursor - 1;
        final String[] array = vulcan_j;
        Label_0054: {
            Label_0036: {
                try {
                    if (array != null) {
                        break Label_0054;
                    }
                    final int n2 = cursor;
                    if (n2 < 0) {
                        break Label_0036;
                    }
                    break Label_0036;
                }
                catch (final NoSuchElementException ex) {
                    throw b(ex);
                }
                try {
                    final int n2 = cursor;
                    if (n2 < 0) {
                        throw new NoSuchElementException();
                    }
                }
                catch (final NoSuchElementException ex2) {
                    throw b(ex2);
                }
            }
            this.cursor = cursor;
        }
        final ConcurrentList l = this.l;
        final int lastRet = cursor;
        this.lastRet = lastRet;
        return l.get(lastRet);
    }
    
    @Override
    public void set(final Object o) {
        final long n = ConcurrentList$ListItr.b ^ 0x1F95389DADEDL;
        final String[] vulcan_j = ListWrapper.Vulcan_j();
        Label_0032: {
            try {
                if (vulcan_j != null) {
                    return;
                }
                final int n2 = this.lastRet;
                if (n2 < 0) {
                    break Label_0032;
                }
                break Label_0032;
            }
            catch (final NoSuchElementException ex) {
                throw b(ex);
            }
            try {
                final int n2 = this.lastRet;
                if (n2 < 0) {
                    throw new IllegalStateException();
                }
            }
            catch (final NoSuchElementException ex2) {
                throw b(ex2);
            }
        }
        this.l.set(this.lastRet, o);
        this.this$0.set(this.lastRet, o);
    }
    
    @Override
    public void add(final Object o) {
        final int cursor = this.cursor;
        this.l.add(cursor, o);
        this.this$0.add(cursor, o);
        this.cursor = cursor + 1;
        this.lastRet = -1;
    }
    
    @Override
    public void remove() {
        super.remove();
    }
    
    @Override
    public Object next() {
        return super.next();
    }
    
    @Override
    public boolean hasNext() {
        return super.hasNext();
    }
    
    static {
        b = Vulcan_a.a(-7222501562121475514L, -2493973389137201794L, MethodHandles.lookup().lookupClass()).a(220790399778504L);
    }
    
    private static NoSuchElementException b(final NoSuchElementException ex) {
        return ex;
    }
}
