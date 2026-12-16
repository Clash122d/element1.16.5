// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.lang.management.MonitorInfo;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.lang.management.ThreadInfo;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.lang.management.ManagementFactory;
import java.util.Set;
import java.util.Map;
import java.lang.management.ThreadMXBean;

public class AbbaLockingDetector implements Runnable
{
    private final int tickIntervalMs = 2;
    private volatile boolean stop;
    private final ThreadMXBean threadMXBean;
    private Thread thread;
    private final Map<String, Map<String, String>> lockOrdering;
    private final Set<String> knownDeadlocks;
    
    public AbbaLockingDetector() {
        this.threadMXBean = ManagementFactory.getThreadMXBean();
        this.lockOrdering = new WeakHashMap<String, Map<String, String>>();
        this.knownDeadlocks = new HashSet<String>();
    }
    
    public AbbaLockingDetector startCollecting() {
        (this.thread = new Thread(this, "AbbaLockingDetector")).setDaemon(true);
        this.thread.start();
        return this;
    }
    
    public synchronized void reset() {
        this.lockOrdering.clear();
        this.knownDeadlocks.clear();
    }
    
    public AbbaLockingDetector stopCollecting() {
        this.stop = true;
        if (this.thread != null) {
            try {
                this.thread.join();
            }
            catch (final InterruptedException ex) {}
            this.thread = null;
        }
        return this;
    }
    
    @Override
    public void run() {
        while (!this.stop) {
            try {
                this.tick();
                continue;
            }
            catch (final Throwable t) {}
            break;
        }
    }
    
    private void tick() {
        try {
            Thread.sleep(2L);
        }
        catch (final InterruptedException ex) {}
        this.processThreadList(this.threadMXBean.dumpAllThreads(true, false));
    }
    
    private void processThreadList(final ThreadInfo[] array) {
        final ArrayList list = new ArrayList();
        for (final ThreadInfo threadInfo : array) {
            list.clear();
            generateOrdering(list, threadInfo);
            if (list.size() > 1) {
                this.markHigher(list, threadInfo);
            }
        }
    }
    
    private static void generateOrdering(final List<String> list, final ThreadInfo threadInfo) {
        final MonitorInfo[] lockedMonitors = threadInfo.getLockedMonitors();
        Arrays.sort(lockedMonitors, (monitorInfo, monitorInfo2) -> monitorInfo2.getLockedStackDepth() - monitorInfo.getLockedStackDepth());
        final MonitorInfo[] array = lockedMonitors;
        for (int length = array.length, i = 0; i < length; ++i) {
            final String objectName = getObjectName(array[i]);
            if (!objectName.equals("sun.misc.Launcher$AppClassLoader")) {
                if (!list.contains(objectName)) {
                    list.add(objectName);
                }
            }
        }
    }
    
    private synchronized void markHigher(final List<String> list, final ThreadInfo threadInfo) {
        final String s = list.get(list.size() - 1);
        Map map = this.lockOrdering.get(s);
        if (map == null) {
            map = new WeakHashMap();
            this.lockOrdering.put(s, map);
        }
        Object stackTraceForThread = null;
        for (int i = 0; i < list.size() - 1; ++i) {
            final String s2 = list.get(i);
            final Map map2 = this.lockOrdering.get(s2);
            boolean b = false;
            if (map2 != null) {
                final String str = (String)map2.get(s);
                if (str != null) {
                    b = true;
                    final String string = s + " " + s2;
                    if (!this.knownDeadlocks.contains(string)) {
                        System.out.println(s + " synchronized after \n " + s2 + ", but in the past before\nAFTER\n" + getStackTraceForThread(threadInfo) + "BEFORE\n" + str);
                        this.knownDeadlocks.add(string);
                    }
                }
            }
            if (!b && !map.containsKey(s2)) {
                if (stackTraceForThread == null) {
                    stackTraceForThread = getStackTraceForThread(threadInfo);
                }
                map.put(s2, stackTraceForThread);
            }
        }
    }
    
    private static String getStackTraceForThread(final ThreadInfo threadInfo) {
        final StringBuilder append = new StringBuilder().append('\"').append(threadInfo.getThreadName()).append("\" Id=").append(threadInfo.getThreadId()).append(' ').append(threadInfo.getThreadState());
        if (threadInfo.getLockName() != null) {
            append.append(" on ").append(threadInfo.getLockName());
        }
        if (threadInfo.getLockOwnerName() != null) {
            append.append(" owned by \"").append(threadInfo.getLockOwnerName()).append("\" Id=").append(threadInfo.getLockOwnerId());
        }
        if (threadInfo.isSuspended()) {
            append.append(" (suspended)");
        }
        if (threadInfo.isInNative()) {
            append.append(" (in native)");
        }
        append.append('\n');
        final StackTraceElement[] stackTrace = threadInfo.getStackTrace();
        final MonitorInfo[] lockedMonitors = threadInfo.getLockedMonitors();
        int n = 0;
        for (int i = 0; i < stackTrace.length; ++i) {
            final StackTraceElement stackTraceElement = stackTrace[i];
            if (n != 0) {
                dumpStackTraceElement(threadInfo, append, i, stackTraceElement);
            }
            for (final MonitorInfo obj : lockedMonitors) {
                if (obj.getLockedStackDepth() == i) {
                    if (n == 0) {
                        dumpStackTraceElement(threadInfo, append, i, stackTraceElement);
                        n = 1;
                    }
                    append.append("\t-  locked ").append(obj);
                    append.append('\n');
                }
            }
        }
        return append.toString();
    }
    
    private static void dumpStackTraceElement(final ThreadInfo threadInfo, final StringBuilder sb, final int n, final StackTraceElement obj) {
        sb.append('\t').append("at ").append(obj).append('\n');
        if (n == 0 && threadInfo.getLockInfo() != null) {
            switch (threadInfo.getThreadState()) {
                case BLOCKED: {
                    sb.append("\t-  blocked on ").append(threadInfo.getLockInfo()).append('\n');
                    break;
                }
                case WAITING: {
                    sb.append("\t-  waiting on ").append(threadInfo.getLockInfo()).append('\n');
                    break;
                }
                case TIMED_WAITING: {
                    sb.append("\t-  waiting on ").append(threadInfo.getLockInfo()).append('\n');
                    break;
                }
            }
        }
    }
    
    private static String getObjectName(final MonitorInfo monitorInfo) {
        return monitorInfo.getClassName() + "@" + Integer.toHexString(monitorInfo.getIdentityHashCode());
    }
}
