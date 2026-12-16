// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.common;

import org.apache.pdfbox.cos.COSBase;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBoolean;
import org.apache.pdfbox.cos.COSFloat;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.Set;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.Map;

public class COSDictionaryMap<K, V> implements Map<K, V>
{
    private final COSDictionary map;
    private final Map<K, V> actuals;
    
    public COSDictionaryMap(final Map<K, V> actualsMap, final COSDictionary dicMap) {
        this.actuals = actualsMap;
        this.map = dicMap;
    }
    
    @Override
    public int size() {
        return this.map.size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.actuals.containsKey(key);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.actuals.containsValue(value);
    }
    
    @Override
    public V get(final Object key) {
        return this.actuals.get(key);
    }
    
    @Override
    public V put(final K key, final V value) {
        final COSObjectable object = (COSObjectable)value;
        this.map.setItem(COSName.getPDFName((String)key), object.getCOSObject());
        return this.actuals.put(key, value);
    }
    
    @Override
    public V remove(final Object key) {
        this.map.removeItem(COSName.getPDFName((String)key));
        return this.actuals.remove(key);
    }
    
    @Override
    public void putAll(final Map<? extends K, ? extends V> t) {
        throw new UnsupportedOperationException("Not yet implemented");
    }
    
    @Override
    public void clear() {
        this.map.clear();
        this.actuals.clear();
    }
    
    @Override
    public Set<K> keySet() {
        return this.actuals.keySet();
    }
    
    @Override
    public Collection<V> values() {
        return this.actuals.values();
    }
    
    @Override
    public Set<Entry<K, V>> entrySet() {
        return Collections.unmodifiableSet((Set<? extends Entry<K, V>>)this.actuals.entrySet());
    }
    
    @Override
    public boolean equals(final Object o) {
        boolean retval = false;
        if (o instanceof COSDictionaryMap) {
            final COSDictionaryMap<K, V> other = (COSDictionaryMap<K, V>)o;
            retval = other.map.equals(this.map);
        }
        return retval;
    }
    
    @Override
    public String toString() {
        return this.actuals.toString();
    }
    
    @Override
    public int hashCode() {
        return this.map.hashCode();
    }
    
    public static COSDictionary convert(final Map<String, ?> someMap) {
        final COSDictionary dic = new COSDictionary();
        for (final Entry<String, ?> entry : someMap.entrySet()) {
            final String name = entry.getKey();
            final COSObjectable object = (COSObjectable)entry.getValue();
            dic.setItem(COSName.getPDFName(name), object.getCOSObject());
        }
        return dic;
    }
    
    public static COSDictionaryMap<String, Object> convertBasicTypesToMap(final COSDictionary map) throws IOException {
        COSDictionaryMap<String, Object> retval = null;
        if (map != null) {
            final Map<String, Object> actualMap = new HashMap<String, Object>();
            for (final COSName key : map.keySet()) {
                final COSBase cosObj = map.getDictionaryObject(key);
                Object actualObject = null;
                if (cosObj instanceof COSString) {
                    actualObject = ((COSString)cosObj).getString();
                }
                else if (cosObj instanceof COSInteger) {
                    actualObject = ((COSInteger)cosObj).intValue();
                }
                else if (cosObj instanceof COSName) {
                    actualObject = ((COSName)cosObj).getName();
                }
                else if (cosObj instanceof COSFloat) {
                    actualObject = ((COSFloat)cosObj).floatValue();
                }
                else {
                    if (!(cosObj instanceof COSBoolean)) {
                        throw new IOException("Error:unknown type of object to convert:" + cosObj);
                    }
                    actualObject = (((COSBoolean)cosObj).getValue() ? Boolean.TRUE : Boolean.FALSE);
                }
                actualMap.put(key.getName(), actualObject);
            }
            retval = new COSDictionaryMap<String, Object>(actualMap, map);
        }
        return retval;
    }
}
