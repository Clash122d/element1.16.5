// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.time.DurationUtils;
import java.time.Duration;
import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.Objects;
import java.util.Collection;
import java.util.function.Predicate;

public class ThreadUtils
{
    @Deprecated
    public static final AlwaysTruePredicate ALWAYS_TRUE_PREDICATE;
    private static final Predicate<?> ALWAYS_TRUE;
    
    private static <T> Predicate<T> alwaysTruePredicate() {
        return (Predicate<T>)ThreadUtils.ALWAYS_TRUE;
    }
    
    public static Thread findThreadById(final long threadId) {
        if (threadId <= 0L) {
            throw new IllegalArgumentException("The thread id must be greater than zero");
        }
        final Collection<Thread> result = findThreads(t -> t != null && t.getId() == threadId);
        return result.isEmpty() ? null : result.iterator().next();
    }
    
    public static Thread findThreadById(final long threadId, final String threadGroupName) {
        Objects.requireNonNull(threadGroupName, "threadGroupName");
        final Thread thread = findThreadById(threadId);
        if (thread != null && thread.getThreadGroup() != null && thread.getThreadGroup().getName().equals(threadGroupName)) {
            return thread;
        }
        return null;
    }
    
    public static Thread findThreadById(final long threadId, final ThreadGroup threadGroup) {
        Objects.requireNonNull(threadGroup, "threadGroup");
        final Thread thread = findThreadById(threadId);
        if (thread != null && threadGroup.equals(thread.getThreadGroup())) {
            return thread;
        }
        return null;
    }
    
    public static Collection<ThreadGroup> findThreadGroups(final Predicate<ThreadGroup> predicate) {
        return findThreadGroups(getSystemThreadGroup(), true, predicate);
    }
    
    public static Collection<ThreadGroup> findThreadGroups(final ThreadGroup threadGroup, final boolean recurse, final Predicate<ThreadGroup> predicate) {
        Objects.requireNonNull(threadGroup, "threadGroup");
        Objects.requireNonNull(predicate, "predicate");
        int count = threadGroup.activeGroupCount();
        ThreadGroup[] threadGroups;
        do {
            threadGroups = new ThreadGroup[count + count / 2 + 1];
            count = threadGroup.enumerate(threadGroups, recurse);
        } while (count >= threadGroups.length);
        return Collections.unmodifiableCollection((Collection<? extends ThreadGroup>)Stream.of(threadGroups).limit(count).filter(predicate).collect((Collector<? super ThreadGroup, ?, Collection<? extends T>>)Collectors.toList()));
    }
    
    @Deprecated
    public static Collection<ThreadGroup> findThreadGroups(final ThreadGroup threadGroup, final boolean recurse, final ThreadGroupPredicate predicate) {
        Objects.requireNonNull(predicate);
        return findThreadGroups(threadGroup, recurse, predicate::test);
    }
    
    @Deprecated
    public static Collection<ThreadGroup> findThreadGroups(final ThreadGroupPredicate predicate) {
        return findThreadGroups(getSystemThreadGroup(), true, predicate);
    }
    
    public static Collection<ThreadGroup> findThreadGroupsByName(final String threadGroupName) {
        return findThreadGroups(predicateThreadGroup(threadGroupName));
    }
    
    public static Collection<Thread> findThreads(final Predicate<Thread> predicate) {
        return findThreads(getSystemThreadGroup(), true, predicate);
    }
    
    public static Collection<Thread> findThreads(final ThreadGroup threadGroup, final boolean recurse, final Predicate<Thread> predicate) {
        Objects.requireNonNull(threadGroup, "The group must not be null");
        Objects.requireNonNull(predicate, "The predicate must not be null");
        int count = threadGroup.activeCount();
        Thread[] threads;
        do {
            threads = new Thread[count + count / 2 + 1];
            count = threadGroup.enumerate(threads, recurse);
        } while (count >= threads.length);
        return Collections.unmodifiableCollection((Collection<? extends Thread>)Stream.of(threads).limit(count).filter(predicate).collect((Collector<? super Thread, ?, Collection<? extends T>>)Collectors.toList()));
    }
    
    @Deprecated
    public static Collection<Thread> findThreads(final ThreadGroup threadGroup, final boolean recurse, final ThreadPredicate predicate) {
        Objects.requireNonNull(predicate);
        return findThreads(threadGroup, recurse, predicate::test);
    }
    
    @Deprecated
    public static Collection<Thread> findThreads(final ThreadPredicate predicate) {
        return findThreads(getSystemThreadGroup(), true, predicate);
    }
    
    public static Collection<Thread> findThreadsByName(final String threadName) {
        return findThreads(predicateThread(threadName));
    }
    
    public static Collection<Thread> findThreadsByName(final String threadName, final String threadGroupName) {
        Objects.requireNonNull(threadName, "threadName");
        Objects.requireNonNull(threadGroupName, "threadGroupName");
        return Collections.unmodifiableCollection((Collection<? extends Thread>)findThreadGroups(predicateThreadGroup(threadGroupName)).stream().flatMap(group -> findThreads(group, false, predicateThread(threadName)).stream()).collect((Collector<? super Object, ?, Collection<? extends T>>)Collectors.toList()));
    }
    
    public static Collection<Thread> findThreadsByName(final String threadName, final ThreadGroup threadGroup) {
        return findThreads(threadGroup, false, predicateThread(threadName));
    }
    
    public static Collection<ThreadGroup> getAllThreadGroups() {
        return findThreadGroups(alwaysTruePredicate());
    }
    
    public static Collection<Thread> getAllThreads() {
        return findThreads(alwaysTruePredicate());
    }
    
    public static ThreadGroup getSystemThreadGroup() {
        ThreadGroup threadGroup;
        for (threadGroup = Thread.currentThread().getThreadGroup(); threadGroup != null && threadGroup.getParent() != null; threadGroup = threadGroup.getParent()) {}
        return threadGroup;
    }
    
    public static void join(final Thread thread, final Duration duration) throws InterruptedException {
        Objects.requireNonNull(thread);
        DurationUtils.accept(thread::join, duration);
    }
    
    private static <T> Predicate<T> namePredicate(final String name, final Function<T, String> nameGetter) {
        return t -> t != null && Objects.equals(nameGetter.apply(t), Objects.requireNonNull(name));
    }
    
    private static Predicate<Thread> predicateThread(final String threadName) {
        return namePredicate(threadName, Thread::getName);
    }
    
    private static Predicate<ThreadGroup> predicateThreadGroup(final String threadGroupName) {
        return namePredicate(threadGroupName, ThreadGroup::getName);
    }
    
    public static void sleep(final Duration duration) throws InterruptedException {
        DurationUtils.accept(Thread::sleep, duration);
    }
    
    public static void sleepQuietly(final Duration duration) {
        try {
            sleep(duration);
        }
        catch (final InterruptedException ex) {}
    }
    
    @Deprecated
    public ThreadUtils() {
    }
    
    static {
        ALWAYS_TRUE_PREDICATE = new AlwaysTruePredicate();
        ALWAYS_TRUE = (t -> true);
    }
    
    @Deprecated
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
    
    @Deprecated
    public static class NamePredicate implements ThreadPredicate, ThreadGroupPredicate
    {
        private final String name;
        
        public NamePredicate(final String name) {
            Objects.requireNonNull(name, "name");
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
    
    @Deprecated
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
    
    @Deprecated
    @FunctionalInterface
    public interface ThreadGroupPredicate
    {
        boolean test(final ThreadGroup p0);
    }
    
    @Deprecated
    @FunctionalInterface
    public interface ThreadPredicate
    {
        boolean test(final Thread p0);
    }
}
