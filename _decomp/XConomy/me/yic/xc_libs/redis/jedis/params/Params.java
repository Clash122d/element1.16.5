// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.params;

import java.util.HashMap;
import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.Protocol;
import me.yic.xc_libs.redis.jedis.args.Rawable;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import java.util.ArrayList;
import java.util.Map;

public abstract class Params
{
    private Map<String, Object> params;
    
    public <T> T getParam(final String name) {
        if (this.params == null) {
            return null;
        }
        return (T)this.params.get(name);
    }
    
    public byte[][] getByteParams() {
        if (this.params == null) {
            return new byte[0][];
        }
        final ArrayList<byte[]> byteParams = new ArrayList<byte[]>();
        for (final Map.Entry<String, Object> param : this.params.entrySet()) {
            byteParams.add(SafeEncoder.encode(param.getKey()));
            final Object value = param.getValue();
            if (value != null) {
                if (value instanceof byte[]) {
                    byteParams.add((byte[])value);
                }
                else if (value instanceof Rawable) {
                    byteParams.add(((Rawable)value).getRaw());
                }
                else if (value instanceof Boolean) {
                    byteParams.add(Protocol.toByteArray((boolean)value));
                }
                else if (value instanceof Integer) {
                    byteParams.add(Protocol.toByteArray((int)value));
                }
                else if (value instanceof Long) {
                    byteParams.add(Protocol.toByteArray((long)value));
                }
                else if (value instanceof Double) {
                    byteParams.add(Protocol.toByteArray((double)value));
                }
                else {
                    byteParams.add(SafeEncoder.encode(String.valueOf(value)));
                }
            }
        }
        return byteParams.toArray(new byte[byteParams.size()][]);
    }
    
    protected boolean contains(final String name) {
        return this.params != null && this.params.containsKey(name);
    }
    
    protected void addParam(final String name, final Object value) {
        if (this.params == null) {
            this.params = new HashMap<String, Object>();
        }
        this.params.put(name, value);
    }
    
    protected void addParam(final String name) {
        if (this.params == null) {
            this.params = new HashMap<String, Object>();
        }
        this.params.put(name, null);
    }
    
    @Override
    public String toString() {
        final ArrayList<Object> paramsFlatList = new ArrayList<Object>();
        if (this.params != null) {
            for (final Map.Entry<String, Object> param : this.params.entrySet()) {
                paramsFlatList.add(param.getKey());
                final Object value = param.getValue();
                if (value != null) {
                    paramsFlatList.add(SafeEncoder.encodeObject(value));
                }
            }
        }
        return paramsFlatList.toString();
    }
}
