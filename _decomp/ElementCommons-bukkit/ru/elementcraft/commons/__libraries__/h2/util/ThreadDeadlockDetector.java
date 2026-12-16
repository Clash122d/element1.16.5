// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.util.Iterator;
import java.lang.management.LockInfo;
import java.lang.management.MonitorInfo;
import java.lang.management.ThreadInfo;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVTable;
import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.PrintStream;
import java.util.TimerTask;
import java.util.Timer;
import java.lang.management.ManagementFactory;
import java.lang.management.ThreadMXBean;

public class ThreadDeadlockDetector
{
    private static final String INDENT = "    ";
    private static ThreadDeadlockDetector detector;
    private final ThreadMXBean threadBean;
    
    private ThreadDeadlockDetector() {
        this.threadBean = ManagementFactory.getThreadMXBean();
        new Timer("ThreadDeadlockDetector", true).schedule(new TimerTask() {
            @Override
            public void run() {
                ThreadDeadlockDetector.this.checkForDeadlocks();
            }
        }, 10L, 10000L);
    }
    
    public static synchronized void init() {
        if (ThreadDeadlockDetector.detector == null) {
            ThreadDeadlockDetector.detector = new ThreadDeadlockDetector();
        }
    }
    
    void checkForDeadlocks() {
        final long[] deadlockedThreads = this.threadBean.findDeadlockedThreads();
        if (deadlockedThreads == null) {
            return;
        }
        dumpThreadsAndLocks("ThreadDeadlockDetector - deadlock found :", this.threadBean, deadlockedThreads, System.out);
    }
    
    public static void dumpAllThreadsAndLocks(final String s) {
        dumpAllThreadsAndLocks(s, System.out);
    }
    
    public static void dumpAllThreadsAndLocks(final String s, final PrintStream printStream) {
        final ThreadMXBean threadMXBean = ManagementFactory.getThreadMXBean();
        dumpThreadsAndLocks(s, threadMXBean, threadMXBean.getAllThreadIds(), printStream);
    }
    
    private static void dumpThreadsAndLocks(final String x, final ThreadMXBean threadMXBean, final long[] array, final PrintStream printStream) {
        final StringWriter out = new StringWriter();
        final PrintWriter printWriter = new PrintWriter(out);
        printWriter.println(x);
        HashMap<Long, String> snapshotOfAllThreads;
        HashMap<Long, ArrayList<String>> snapshotOfAllThreads2;
        HashMap<Long, ArrayList<String>> snapshotOfAllThreads3;
        if (SysProperties.THREAD_DEADLOCK_DETECTOR) {
            snapshotOfAllThreads = MVTable.WAITING_FOR_LOCK.getSnapshotOfAllThreads();
            snapshotOfAllThreads2 = MVTable.EXCLUSIVE_LOCKS.getSnapshotOfAllThreads();
            snapshotOfAllThreads3 = MVTable.SHARED_LOCKS.getSnapshotOfAllThreads();
        }
        else {
            snapshotOfAllThreads = new HashMap<Long, String>();
            snapshotOfAllThreads2 = new HashMap<Long, ArrayList<String>>();
            snapshotOfAllThreads3 = new HashMap<Long, ArrayList<String>>();
        }
        for (final ThreadInfo threadInfo2 : threadMXBean.getThreadInfo(array, true, true)) {
            printThreadInfo(printWriter, threadInfo2);
            printLockInfo(printWriter, threadInfo2.getLockedSynchronizers(), snapshotOfAllThreads.get(threadInfo2.getThreadId()), snapshotOfAllThreads2.get(threadInfo2.getThreadId()), snapshotOfAllThreads3.get(threadInfo2.getThreadId()));
        }
        printWriter.flush();
        printStream.println(out.getBuffer());
        printStream.flush();
    }
    
    private static void printThreadInfo(final PrintWriter printWriter, final ThreadInfo threadInfo) {
        printThread(printWriter, threadInfo);
        final StackTraceElement[] stackTrace = threadInfo.getStackTrace();
        final MonitorInfo[] lockedMonitors = threadInfo.getLockedMonitors();
        for (int i = 0; i < stackTrace.length; ++i) {
            printWriter.println("    at " + stackTrace[i].toString());
            for (final MonitorInfo obj : lockedMonitors) {
                if (obj.getLockedStackDepth() == i) {
                    printWriter.println("      - locked " + obj);
                }
            }
        }
        printWriter.println();
    }
    
    private static void printThread(final PrintWriter printWriter, final ThreadInfo threadInfo) {
        printWriter.print("\"" + threadInfo.getThreadName() + "\" Id=" + threadInfo.getThreadId() + " in " + threadInfo.getThreadState());
        if (threadInfo.getLockName() != null) {
            printWriter.append(" on lock=").append(threadInfo.getLockName());
        }
        if (threadInfo.isSuspended()) {
            printWriter.append(" (suspended)");
        }
        if (threadInfo.isInNative()) {
            printWriter.append(" (running in native)");
        }
        printWriter.println();
        if (threadInfo.getLockOwnerName() != null) {
            printWriter.println("     owned by " + threadInfo.getLockOwnerName() + " Id=" + threadInfo.getLockOwnerId());
        }
    }
    
    private static void printLockInfo(final PrintWriter printWriter, final LockInfo[] array, final String str, final ArrayList<String> list, final ArrayList<String> list2) {
        printWriter.println("    Locked synchronizers: count = " + array.length);
        for (int length = array.length, i = 0; i < length; ++i) {
            printWriter.println("      - " + array[i]);
        }
        if (str != null) {
            printWriter.println("    Waiting for table: " + str);
        }
        if (list != null) {
            printWriter.println("    Exclusive table locks: count = " + list.size());
            final Iterator<String> iterator = list.iterator();
            while (iterator.hasNext()) {
                printWriter.println("      - " + iterator.next());
            }
        }
        if (list2 != null) {
            printWriter.println("    Shared table locks: count = " + list2.size());
            final Iterator<String> iterator2 = list2.iterator();
            while (iterator2.hasNext()) {
                printWriter.println("      - " + iterator2.next());
            }
        }
        printWriter.println();
    }
}
