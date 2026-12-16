// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.util;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ImmutableSet;

public final class SourceProvider
{
    private static final CallerFinder FINDER;
    public static final Object UNKNOWN_SOURCE;
    private final SourceProvider parent;
    private final ImmutableSet<String> classNamesToSkip;
    public static final SourceProvider DEFAULT_INSTANCE;
    
    private SourceProvider(final Iterable<String> classesToSkip) {
        this(null, classesToSkip);
    }
    
    private SourceProvider(final SourceProvider parent, final Iterable<String> classesToSkip) {
        this.parent = parent;
        final ImmutableSet.Builder<String> classNamesToSkipBuilder = ImmutableSet.builder();
        for (final String classToSkip : classesToSkip) {
            if (parent == null || !parent.shouldBeSkipped(classToSkip)) {
                classNamesToSkipBuilder.add(classToSkip);
            }
        }
        this.classNamesToSkip = classNamesToSkipBuilder.build();
    }
    
    public SourceProvider plusSkippedClasses(final Class<?>... moreClassesToSkip) {
        return new SourceProvider(this, asStrings(moreClassesToSkip));
    }
    
    private boolean shouldBeSkipped(final String className) {
        return (this.parent != null && this.parent.shouldBeSkipped(className)) || this.classNamesToSkip.contains(className);
    }
    
    private static List<String> asStrings(final Class<?>... classes) {
        final List<String> strings = (List<String>)Lists.newArrayList();
        for (final Class<?> c : classes) {
            strings.add(c.getName());
        }
        return strings;
    }
    
    public StackTraceElement getCaller() {
        return SourceProvider.FINDER.findCaller(this::shouldBeSkipped);
    }
    
    public Object getFromClassNames(final List<String> moduleClassNames) {
        Preconditions.checkNotNull(moduleClassNames, (Object)"The list of module class names cannot be null.");
        for (final String moduleClassName : moduleClassNames) {
            if (!this.shouldBeSkipped(moduleClassName)) {
                return new StackTraceElement(moduleClassName, "configure", null, -1);
            }
        }
        return SourceProvider.UNKNOWN_SOURCE;
    }
    
    private static CallerFinder loadCallerFinder() {
        return new NewThrowableFinder();
    }
    
    static {
        FINDER = loadCallerFinder();
        UNKNOWN_SOURCE = "[unknown source]";
        DEFAULT_INSTANCE = new SourceProvider(ImmutableSet.of(SourceProvider.class.getName(), NewThrowableFinder.class.getName()));
    }
}
