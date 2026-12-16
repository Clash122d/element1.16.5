// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.color.caching;

import lombok.Generated;
import java.util.concurrent.ConcurrentHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Deque;
import javax.annotation.concurrent.ThreadSafe;

@ThreadSafe
public class LruCache
{
    private final Deque<String> QUE;
    private final Map<String, LruElement> MAP;
    private final int maxSize;
    
    public LruCache(final int maxSize) {
        this.QUE = new LinkedList<String>();
        this.MAP = new ConcurrentHashMap<String, LruElement>();
        this.maxSize = maxSize;
    }
    
    public String getResult(final String input) {
        if (input != null && this.MAP.containsKey(input)) {
            final LruElement curr = this.MAP.get(input);
            synchronized (this.QUE) {
                this.QUE.remove(input);
                this.QUE.addFirst(input);
            }
            return curr.getResult();
        }
        return null;
    }
    
    public void put(final String input, final String result) {
        if (input == null || result == null) {
            return;
        }
        synchronized (this.QUE) {
            if (this.MAP.containsKey(input)) {
                this.QUE.remove(input);
            }
            else {
                final int size = this.QUE.size();
                if (size == this.maxSize && size > 0) {
                    final String temp = this.QUE.removeLast();
                    this.MAP.remove(temp);
                }
            }
            final LruElement newObj = new LruElement(input, result);
            this.QUE.addFirst(input);
            this.MAP.put(input, newObj);
        }
    }
    
    @Generated
    public Deque<String> getQUE() {
        return this.QUE;
    }
    
    @Generated
    public Map<String, LruElement> getMAP() {
        return this.MAP;
    }
    
    @Generated
    public int getMaxSize() {
        return this.maxSize;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LruCache)) {
            return false;
        }
        final LruCache other = (LruCache)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getMaxSize() != other.getMaxSize()) {
            return false;
        }
        final Object this$QUE = this.getQUE();
        final Object other$QUE = other.getQUE();
        Label_0078: {
            if (this$QUE == null) {
                if (other$QUE == null) {
                    break Label_0078;
                }
            }
            else if (this$QUE.equals(other$QUE)) {
                break Label_0078;
            }
            return false;
        }
        final Object this$MAP = this.getMAP();
        final Object other$MAP = other.getMAP();
        if (this$MAP == null) {
            if (other$MAP == null) {
                return true;
            }
        }
        else if (this$MAP.equals(other$MAP)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof LruCache;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getMaxSize();
        final Object $QUE = this.getQUE();
        result = result * 59 + (($QUE == null) ? 43 : $QUE.hashCode());
        final Object $MAP = this.getMAP();
        result = result * 59 + (($MAP == null) ? 43 : $MAP.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "LruCache(QUE=" + this.getQUE() + ", MAP=" + this.getMAP() + ", maxSize=" + this.getMaxSize() + ")";
    }
}
