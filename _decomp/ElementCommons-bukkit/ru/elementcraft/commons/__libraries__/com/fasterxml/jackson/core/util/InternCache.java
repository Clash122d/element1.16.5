// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.util;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.ConcurrentHashMap;

public final class InternCache extends ConcurrentHashMap<String, String>
{
    private static final long serialVersionUID = 1L;
    private static final int DEFAULT_MAX_ENTRIES = 280;
    public static final InternCache instance;
    private final ReentrantLock lock;
    
    public InternCache() {
        this(280, 0.8f, 4);
    }
    
    public InternCache(final int maxSize, final float loadFactor, final int concurrency) {
        super(maxSize, loadFactor, concurrency);
        this.lock = new ReentrantLock();
    }
    
    public String intern(final String input) {
        String result = ((ConcurrentHashMap<K, String>)this).get(input);
        if (result != null) {
            return result;
        }
        if (this.size() >= 280 && this.lock.tryLock()) {
            try {
                if (this.size() >= 280) {
                    this.clear();
                }
            }
            finally {
                this.lock.unlock();
            }
        }
        result = input.intern();
        this.put(result, result);
        return result;
    }
    
    static {
        instance = new InternCache();
    }
}
