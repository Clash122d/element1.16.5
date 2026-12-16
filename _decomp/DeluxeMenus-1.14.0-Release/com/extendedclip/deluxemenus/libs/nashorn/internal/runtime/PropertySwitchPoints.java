// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime;

import java.util.WeakHashMap;
import java.util.Collections;
import java.util.Set;
import java.util.Iterator;
import java.util.HashMap;
import java.util.concurrent.atomic.LongAdder;
import java.lang.invoke.SwitchPoint;
import java.util.Map;

public class PropertySwitchPoints
{
    private final Map<Object, WeakSwitchPointSet> switchPointMap;
    private static final SwitchPoint[] EMPTY_SWITCHPOINT_ARRAY;
    private static LongAdder switchPointsAdded;
    private static LongAdder switchPointsInvalidated;
    
    private PropertySwitchPoints(final PropertySwitchPoints switchPoints) {
        this.switchPointMap = new HashMap<Object, WeakSwitchPointSet>();
        if (switchPoints != null) {
            synchronized (switchPoints) {
                for (final Map.Entry<Object, WeakSwitchPointSet> entry : switchPoints.switchPointMap.entrySet()) {
                    this.switchPointMap.put(entry.getKey(), new WeakSwitchPointSet(entry.getValue()));
                }
            }
        }
    }
    
    public static long getSwitchPointsAdded() {
        return PropertySwitchPoints.switchPointsAdded.longValue();
    }
    
    public static long getSwitchPointsInvalidated() {
        return PropertySwitchPoints.switchPointsInvalidated.longValue();
    }
    
    public static int getSwitchPointCount(final ScriptObject obj) {
        return obj.getMap().getSwitchPointCount();
    }
    
    int getSwitchPointCount() {
        return this.switchPointMap.size();
    }
    
    static PropertySwitchPoints addSwitchPoint(final PropertySwitchPoints oldSwitchPoints, final String key, final SwitchPoint switchPoint) {
        if (oldSwitchPoints == null || !oldSwitchPoints.contains(key, switchPoint)) {
            final PropertySwitchPoints newSwitchPoints = new PropertySwitchPoints(oldSwitchPoints);
            newSwitchPoints.add(key, switchPoint);
            return newSwitchPoints;
        }
        return oldSwitchPoints;
    }
    
    private synchronized boolean contains(final String key, final SwitchPoint switchPoint) {
        final WeakSwitchPointSet set = this.switchPointMap.get(key);
        return set != null && set.contains(switchPoint);
    }
    
    private synchronized void add(final String key, final SwitchPoint switchPoint) {
        if (Context.DEBUG) {
            PropertySwitchPoints.switchPointsAdded.increment();
        }
        WeakSwitchPointSet set = this.switchPointMap.get(key);
        if (set == null) {
            set = new WeakSwitchPointSet();
            this.switchPointMap.put(key, set);
        }
        set.add(switchPoint);
    }
    
    Set<SwitchPoint> getSwitchPoints(final Object key) {
        final WeakSwitchPointSet switchPointSet = this.switchPointMap.get(key);
        if (switchPointSet != null) {
            return switchPointSet.elements();
        }
        return Collections.emptySet();
    }
    
    synchronized void invalidateProperty(final Property prop) {
        final WeakSwitchPointSet set = this.switchPointMap.get(prop.getKey());
        if (set != null) {
            if (Context.DEBUG) {
                PropertySwitchPoints.switchPointsInvalidated.add(set.size());
            }
            final SwitchPoint[] switchPoints = set.elements().toArray(PropertySwitchPoints.EMPTY_SWITCHPOINT_ARRAY);
            SwitchPoint.invalidateAll(switchPoints);
            this.switchPointMap.remove(prop.getKey());
        }
    }
    
    synchronized void invalidateInheritedProperties(final PropertyMap map) {
        for (final Map.Entry<Object, WeakSwitchPointSet> entry : this.switchPointMap.entrySet()) {
            if (map.findProperty(entry.getKey()) != null) {
                continue;
            }
            if (Context.DEBUG) {
                PropertySwitchPoints.switchPointsInvalidated.add(entry.getValue().size());
            }
            final SwitchPoint[] switchPoints = entry.getValue().elements().toArray(PropertySwitchPoints.EMPTY_SWITCHPOINT_ARRAY);
            SwitchPoint.invalidateAll(switchPoints);
        }
        this.switchPointMap.clear();
    }
    
    static {
        EMPTY_SWITCHPOINT_ARRAY = new SwitchPoint[0];
        if (Context.DEBUG) {
            PropertySwitchPoints.switchPointsAdded = new LongAdder();
            PropertySwitchPoints.switchPointsInvalidated = new LongAdder();
        }
    }
    
    private static class WeakSwitchPointSet
    {
        private final WeakHashMap<SwitchPoint, Void> map;
        
        WeakSwitchPointSet() {
            this.map = new WeakHashMap<SwitchPoint, Void>();
        }
        
        WeakSwitchPointSet(final WeakSwitchPointSet set) {
            this.map = new WeakHashMap<SwitchPoint, Void>(set.map);
        }
        
        void add(final SwitchPoint switchPoint) {
            this.map.put(switchPoint, null);
        }
        
        boolean contains(final SwitchPoint switchPoint) {
            return this.map.containsKey(switchPoint);
        }
        
        Set<SwitchPoint> elements() {
            return this.map.keySet();
        }
        
        int size() {
            return this.map.size();
        }
    }
}
