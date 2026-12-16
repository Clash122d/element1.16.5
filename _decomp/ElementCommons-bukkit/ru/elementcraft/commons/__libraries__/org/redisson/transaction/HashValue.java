// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class HashValue
{
    private final AtomicInteger counter;
    private final List<byte[]> keyIds;
    
    public HashValue() {
        this.counter = new AtomicInteger();
        this.keyIds = new ArrayList<byte[]>();
    }
    
    public AtomicInteger getCounter() {
        return this.counter;
    }
    
    public List<byte[]> getKeyIds() {
        return this.keyIds;
    }
}
