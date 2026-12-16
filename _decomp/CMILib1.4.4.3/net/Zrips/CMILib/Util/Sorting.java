// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Util;

import java.util.Iterator;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.Collections;
import java.util.Comparator;
import java.util.Collection;
import java.util.LinkedList;
import java.util.HashMap;
import java.util.Map;

public class Sorting
{
    public HashMap<String, Double> sortByValue(final Map<String, Double> unsortMap) {
        final List<Map.Entry<String, Double>> list = new LinkedList<Map.Entry<String, Double>>(unsortMap.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<String, Double>>() {
            @Override
            public int compare(final Map.Entry<String, Double> o1, final Map.Entry<String, Double> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        final HashMap<String, Double> sortedMap = new LinkedHashMap<String, Double>();
        for (final Map.Entry<String, Double> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }
    
    public HashMap<String, Long> sortByValueLong(final Map<String, Long> unsortMap) {
        final List<Map.Entry<String, Long>> list = new LinkedList<Map.Entry<String, Long>>(unsortMap.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<String, Long>>() {
            @Override
            public int compare(final Map.Entry<String, Long> o1, final Map.Entry<String, Long> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });
        final HashMap<String, Long> sortedMap = new LinkedHashMap<String, Long>();
        for (final Map.Entry<String, Long> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }
    
    public HashMap<Object, Integer> sortByValueObject(final Map<Object, Integer> unsortMap) {
        final List<Map.Entry<Object, Integer>> list = new LinkedList<Map.Entry<Object, Integer>>(unsortMap.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<Object, Integer>>() {
            @Override
            public int compare(final Map.Entry<Object, Integer> o1, final Map.Entry<Object, Integer> o2) {
                return o1.getValue().compareTo(o2.getValue());
            }
        });
        final HashMap<Object, Integer> sortedMap = new LinkedHashMap<Object, Integer>();
        for (final Map.Entry<Object, Integer> entry : list) {
            sortedMap.put(entry.getKey(), entry.getValue());
        }
        return sortedMap;
    }
}
