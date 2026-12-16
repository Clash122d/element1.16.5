// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

import org.apache.commons.lang3.time.DurationUtils;
import java.time.Duration;
import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;

public class ThreadUtils
{
    public static final AlwaysTruePredicate ALWAYS_TRUE_PREDICATE;
    
    public static Thread findThreadById(final long n) {
        final Collection<Thread> threads = findThreads(new ThreadIdPredicate(n));
        return threads.isEmpty() ? null : threads.iterator().next();
    }
    
    public static Thread findThreadById(final long n, final String anObject) {
        Validate.notNull(anObject, "threadGroupName", new Object[0]);
        final Thread threadById = findThreadById(n);
        if (threadById != null && threadById.getThreadGroup() != null && threadById.getThreadGroup().getName().equals(anObject)) {
            return threadById;
        }
        return null;
    }
    
    public static Thread findThreadById(final long n, final ThreadGroup threadGroup) {
        Validate.notNull(threadGroup, "threadGroup", new Object[0]);
        final Thread threadById = findThreadById(n);
        if (threadById != null && threadGroup.equals(threadById.getThreadGroup())) {
            return threadById;
        }
        return null;
    }
    
    public static Collection<ThreadGroup> findThreadGroups(final ThreadGroup threadGroup, final boolean recurse, final ThreadGroupPredicate threadGroupPredicate) {
        Validate.notNull(threadGroup, "group", new Object[0]);
        Validate.notNull(threadGroupPredicate, "predicate", new Object[0]);
        int i = threadGroup.activeGroupCount();
        ThreadGroup[] list;
        do {
            list = new ThreadGroup[i + i / 2 + 1];
            i = threadGroup.enumerate(list, recurse);
        } while (i >= list.length);
        final ArrayList c = new ArrayList(i);
        for (int j = 0; j < i; ++j) {
            if (threadGroupPredicate.test(list[j])) {
                c.add((Object)list[j]);
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends ThreadGroup>)c);
    }
    
    public static Collection<ThreadGroup> findThreadGroups(final ThreadGroupPredicate threadGroupPredicate) {
        return findThreadGroups(getSystemThreadGroup(), true, threadGroupPredicate);
    }
    
    public static Collection<ThreadGroup> findThreadGroupsByName(final String s) {
        return findThreadGroups(new NamePredicate(s));
    }
    
    public static Collection<Thread> findThreads(final ThreadGroup threadGroup, final boolean recurse, final ThreadPredicate threadPredicate) {
        Validate.notNull(threadGroup, "The group must not be null", new Object[0]);
        Validate.notNull(threadPredicate, "The predicate must not be null", new Object[0]);
        int i = threadGroup.activeCount();
        Thread[] list;
        do {
            list = new Thread[i + i / 2 + 1];
            i = threadGroup.enumerate(list, recurse);
        } while (i >= list.length);
        final ArrayList c = new ArrayList(i);
        for (int j = 0; j < i; ++j) {
            if (threadPredicate.test(list[j])) {
                c.add((Object)list[j]);
            }
        }
        return Collections.unmodifiableCollection((Collection<? extends Thread>)c);
    }
    
    public static Collection<Thread> findThreads(final ThreadPredicate threadPredicate) {
        return findThreads(getSystemThreadGroup(), true, threadPredicate);
    }
    
    public static Collection<Thread> findThreadsByName(final String s) {
        return findThreads(new NamePredicate(s));
    }
    
    public static Collection<Thread> findThreadsByName(final String s, final String s2) {
        Validate.notNull(s, "threadName", new Object[0]);
        Validate.notNull(s2, "threadGroupName", new Object[0]);
        final Collection<ThreadGroup> threadGroups = findThreadGroups(new NamePredicate(s2));
        if (threadGroups.isEmpty()) {
            return (Collection<Thread>)Collections.emptyList();
        }
        final ArrayList c = new ArrayList();
        final NamePredicate namePredicate = new NamePredicate(s);
        final Iterator<ThreadGroup> iterator = threadGroups.iterator();
        while (iterator.hasNext()) {
            c.addAll(findThreads(iterator.next(), false, namePredicate));
        }
        return (Collection<Thread>)Collections.unmodifiableCollection((Collection<?>)c);
    }
    
    public static Collection<Thread> findThreadsByName(final String s, final ThreadGroup threadGroup) {
        return findThreads(threadGroup, false, new NamePredicate(s));
    }
    
    public static Collection<ThreadGroup> getAllThreadGroups() {
        return findThreadGroups(ThreadUtils.ALWAYS_TRUE_PREDICATE);
    }
    
    public static Collection<Thread> getAllThreads() {
        return findThreads(ThreadUtils.ALWAYS_TRUE_PREDICATE);
    }
    
    public static ThreadGroup getSystemThreadGroup() {
        ThreadGroup threadGroup;
        for (threadGroup = Thread.currentThread().getThreadGroup(); threadGroup.getParent() != null; threadGroup = threadGroup.getParent()) {}
        return threadGroup;
    }
    
    public static void join(final Thread thread, final Duration duration) {
        DurationUtils.accept(thread::join, duration);
    }
    
    public static void sleep(final Duration duration) {
        DurationUtils.accept(Thread::sleep, duration);
    }
    
    static {
        ALWAYS_TRUE_PREDICATE = new AlwaysTruePredicate();
    }
    
    private static final class AlwaysTruePredicate implements ThreadPredicate, ThreadGroupPredicate
    {
        @Override
        public boolean test(final Thread thread) {
            return true;
        }
        
        @Override
        public boolean test(final ThreadGroup threadGroup) {
            return true;
        }
    }
    
    public static class NamePredicate implements ThreadPredicate, ThreadGroupPredicate
    {
        private final String name;
        
        public NamePredicate(final String name) {
            Validate.notNull(name, "name", new Object[0]);
            this.name = name;
        }
        
        @Override
        public boolean test(final Thread thread) {
            return thread != null && thread.getName().equals(this.name);
        }
        
        @Override
        public boolean test(final ThreadGroup threadGroup) {
            return threadGroup != null && threadGroup.getName().equals(this.name);
        }
    }
    
    public static class ThreadIdPredicate implements ThreadPredicate
    {
        private final long threadId;
        
        public ThreadIdPredicate(final long threadId) {
            if (threadId <= 0L) {
                throw new IllegalArgumentException("The thread id must be greater than zero");
            }
            this.threadId = threadId;
        }
        
        @Override
        public boolean test(final Thread thread) {
            return thread != null && thread.getId() == this.threadId;
        }
    }
    
    @FunctionalInterface
    public interface ThreadPredicate
    {
        boolean test(final Thread p0);
    }
    
    @FunctionalInterface
    public interface ThreadGroupPredicate
    {
        boolean test(final ThreadGroup p0);
    }
}
