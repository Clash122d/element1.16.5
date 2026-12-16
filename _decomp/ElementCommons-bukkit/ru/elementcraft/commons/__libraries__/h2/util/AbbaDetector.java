// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.HashSet;
import java.util.function.Supplier;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.Set;
import java.util.Map;
import java.util.Deque;

public class AbbaDetector
{
    private static final boolean TRACE = false;
    private static final ThreadLocal<Deque<Object>> STACK;
    private static final Map<Object, Map<Object, Exception>> LOCK_ORDERING;
    private static final Set<String> KNOWN_DEADLOCKS;
    
    public static Object begin(Object clazz) {
        if (clazz == null) {
            clazz = new SecurityManager() {
                Class<?> clazz = this.getClassContext()[2];
            }.clazz;
        }
        final Deque deque = AbbaDetector.STACK.get();
        if (!deque.isEmpty()) {
            if (deque.contains(clazz)) {
                return clazz;
            }
            while (!deque.isEmpty()) {
                if (Thread.holdsLock(deque.peek())) {
                    break;
                }
                deque.pop();
            }
        }
        if (!deque.isEmpty()) {
            markHigher(clazz, deque);
        }
        deque.push(clazz);
        return clazz;
    }
    
    private static Object getTest(final Object o) {
        return o;
    }
    
    private static String getObjectName(final Object o) {
        return o.getClass().getSimpleName() + "@" + System.identityHashCode(o);
    }
    
    private static synchronized void markHigher(final Object o, final Deque<Object> deque) {
        final Object test = getTest(o);
        Map map = AbbaDetector.LOCK_ORDERING.get(test);
        if (map == null) {
            map = new WeakHashMap();
            AbbaDetector.LOCK_ORDERING.put(test, map);
        }
        Object o2 = null;
        final Iterator<Object> iterator = deque.iterator();
        while (iterator.hasNext()) {
            final Object test2 = getTest(iterator.next());
            if (test2 == test) {
                continue;
            }
            final Map map2 = AbbaDetector.LOCK_ORDERING.get(test2);
            if (map2 != null) {
                final Exception cause = (Exception)map2.get(test);
                if (cause != null) {
                    final String string = test.getClass() + " " + test2.getClass();
                    if (!AbbaDetector.KNOWN_DEADLOCKS.contains(string)) {
                        final RuntimeException ex = new RuntimeException(getObjectName(test) + " synchronized after \n " + getObjectName(test2) + ", but in the past before");
                        ex.initCause(cause);
                        ex.printStackTrace(System.out);
                        AbbaDetector.KNOWN_DEADLOCKS.add(string);
                    }
                }
            }
            if (map.containsKey(test2)) {
                continue;
            }
            if (o2 == null) {
                o2 = new Exception("Before");
            }
            map.put(test2, o2);
        }
    }
    
    static {
        STACK = ThreadLocal.withInitial((Supplier<? extends Deque<Object>>)ArrayDeque::new);
        LOCK_ORDERING = new WeakHashMap<Object, Map<Object, Exception>>();
        KNOWN_DEADLOCKS = new HashSet<String>();
    }
}
