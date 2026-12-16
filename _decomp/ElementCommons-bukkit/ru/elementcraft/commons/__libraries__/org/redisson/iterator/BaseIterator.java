// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.iterator;

import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.redisson.ScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisNodeNotFoundException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Iterator;

public abstract class BaseIterator<V, E> implements Iterator<V>
{
    private Iterator<E> lastIter;
    protected String nextIterPos;
    protected RedisClient client;
    private boolean finished;
    private boolean currentElementRemoved;
    protected E value;
    
    public BaseIterator() {
        this.nextIterPos = "0";
    }
    
    protected void reset() {
    }
    
    @Override
    public boolean hasNext() {
        if (this.lastIter == null || !this.lastIter.hasNext()) {
            if (this.finished) {
                this.currentElementRemoved = false;
                this.client = null;
                this.nextIterPos = "0";
                if (!this.tryAgain()) {
                    return false;
                }
                this.finished = false;
            }
            do {
                ScanResult<E> res;
                try {
                    res = this.iterator(this.client, this.nextIterPos);
                }
                catch (final RedisNodeNotFoundException e) {
                    if (this.client != null) {
                        this.client = null;
                        this.nextIterPos = "0";
                    }
                    this.reset();
                    res = this.iterator(this.client, this.nextIterPos);
                }
                this.client = res.getRedisClient();
                this.lastIter = res.getValues().iterator();
                this.nextIterPos = res.getPos();
                if ("0".equals(res.getPos())) {
                    this.finished = true;
                    if (res.getValues().isEmpty()) {
                        this.currentElementRemoved = false;
                        this.client = null;
                        this.nextIterPos = "0";
                        if (!this.tryAgain()) {
                            return false;
                        }
                    }
                }
            } while (!this.lastIter.hasNext());
        }
        return this.lastIter.hasNext();
    }
    
    protected boolean tryAgain() {
        return false;
    }
    
    protected abstract ScanResult<E> iterator(final RedisClient p0, final String p1);
    
    @Override
    public V next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException("No such element");
        }
        this.value = this.lastIter.next();
        this.currentElementRemoved = false;
        return this.getValue(this.value);
    }
    
    protected abstract V getValue(final E p0);
    
    @Override
    public void remove() {
        if (this.currentElementRemoved) {
            throw new IllegalStateException("Element been already deleted");
        }
        if (this.lastIter == null || this.value == null) {
            throw new IllegalStateException();
        }
        this.lastIter.remove();
        this.remove(this.value);
        this.currentElementRemoved = true;
    }
    
    protected abstract void remove(final E p0);
}
