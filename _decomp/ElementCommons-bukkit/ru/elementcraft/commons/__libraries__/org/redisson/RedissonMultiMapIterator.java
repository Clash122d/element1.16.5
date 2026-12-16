// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.AbstractMap;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.decoder.MapScanResult;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.RedisClient;
import java.util.Map;
import java.util.Iterator;

abstract class RedissonMultiMapIterator<K, V, M> implements Iterator<M>
{
    private Iterator<Map.Entry<Object, Object>> keysIter;
    protected String keysIterPos;
    private K currentKey;
    private Iterator<V> valuesIter;
    protected long valuesIterPos;
    protected RedisClient client;
    private boolean finished;
    private boolean keysFinished;
    private boolean removeExecuted;
    protected V entry;
    final RedissonMultimap<K, V> map;
    final CommandAsyncExecutor commandExecutor;
    final Codec codec;
    
    RedissonMultiMapIterator(final RedissonMultimap<K, V> map, final CommandAsyncExecutor commandExecutor, final Codec codec) {
        this.keysIterPos = "0";
        this.valuesIterPos = 0L;
        this.map = map;
        this.commandExecutor = commandExecutor;
        this.codec = codec;
    }
    
    @Override
    public boolean hasNext() {
        if (this.valuesIter != null && this.valuesIter.hasNext()) {
            return true;
        }
        if (this.finished) {
            return false;
        }
        do {
            if (!this.keysFinished && (this.keysIter == null || !this.keysIter.hasNext())) {
                final MapScanResult<Object, Object> res = this.map.scanIterator(this.client, this.keysIterPos);
                this.client = res.getRedisClient();
                this.keysIter = res.getMap().entrySet().iterator();
                this.keysIterPos = res.getPos();
                if ("0".equals(res.getPos())) {
                    this.keysFinished = true;
                }
            }
            while (this.keysIter.hasNext()) {
                final Map.Entry<Object, Object> e = this.keysIter.next();
                this.currentKey = (K)e.getKey();
                final String name = e.getValue().toString();
                this.valuesIter = this.getIterator(name);
                if (this.valuesIter.hasNext()) {
                    return true;
                }
            }
        } while (!"0".equals(this.keysIterPos));
        this.finished = true;
        return false;
    }
    
    protected abstract Iterator<V> getIterator(final String p0);
    
    @Override
    public M next() {
        if (!this.hasNext()) {
            throw new NoSuchElementException("No such element at index");
        }
        this.entry = this.valuesIter.next();
        this.removeExecuted = false;
        return this.getValue(this.entry);
    }
    
    M getValue(final V entry) {
        return (M)new AbstractMap.SimpleEntry<K, V>(this.currentKey, entry) {
            @Override
            public V setValue(final V value) {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    @Override
    public void remove() {
        if (this.removeExecuted) {
            throw new IllegalStateException("Element been already deleted");
        }
        if (this.valuesIter == null || this.entry == null) {
            throw new IllegalStateException();
        }
        this.map.remove(this.currentKey, this.entry);
        this.removeExecuted = true;
    }
}
