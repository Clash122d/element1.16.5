// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.form;

import java.io.Serializable;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSString;
import org.apache.pdfbox.cos.COSBase;
import java.util.Comparator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public final class FieldUtils
{
    private FieldUtils() {
    }
    
    static List<KeyValue> toKeyValueList(final List<String> key, final List<String> value) {
        final List<KeyValue> list = new ArrayList<KeyValue>();
        for (int i = 0; i < key.size(); ++i) {
            list.add(new KeyValue(key.get(i), value.get(i)));
        }
        return list;
    }
    
    static void sortByValue(final List<KeyValue> pairs) {
        Collections.sort(pairs, new KeyValueValueComparator());
    }
    
    static void sortByKey(final List<KeyValue> pairs) {
        Collections.sort(pairs, new KeyValueKeyComparator());
    }
    
    static List<String> getPairableItems(final COSBase items, final int pairIdx) {
        if (pairIdx < 0 || pairIdx > 1) {
            throw new IllegalArgumentException("Only 0 and 1 are allowed as an index into two-element arrays");
        }
        if (items instanceof COSString) {
            final List<String> array = new ArrayList<String>();
            array.add(((COSString)items).getString());
            return array;
        }
        if (items instanceof COSArray) {
            final List<String> entryList = new ArrayList<String>();
            for (final COSBase entry : (COSArray)items) {
                if (entry instanceof COSString) {
                    entryList.add(((COSString)entry).getString());
                }
                else {
                    if (!(entry instanceof COSArray)) {
                        continue;
                    }
                    final COSArray cosArray = (COSArray)entry;
                    if (cosArray.size() < pairIdx + 1 || !(cosArray.get(pairIdx) instanceof COSString)) {
                        continue;
                    }
                    entryList.add(((COSString)cosArray.get(pairIdx)).getString());
                }
            }
            return entryList;
        }
        return Collections.emptyList();
    }
    
    static class KeyValue
    {
        private final String key;
        private final String value;
        
        KeyValue(final String theKey, final String theValue) {
            this.key = theKey;
            this.value = theValue;
        }
        
        public String getKey() {
            return this.key;
        }
        
        public String getValue() {
            return this.value;
        }
        
        @Override
        public String toString() {
            return "(" + this.key + ", " + this.value + ")";
        }
    }
    
    static class KeyValueKeyComparator implements Serializable, Comparator<KeyValue>
    {
        private static final long serialVersionUID = 6715364290007167694L;
        
        @Override
        public int compare(final KeyValue o1, final KeyValue o2) {
            return o1.key.compareTo(o2.key);
        }
    }
    
    static class KeyValueValueComparator implements Serializable, Comparator<KeyValue>
    {
        private static final long serialVersionUID = -3984095679894798265L;
        
        @Override
        public int compare(final KeyValue o1, final KeyValue o2) {
            return o1.value.compareTo(o2.value);
        }
    }
}
