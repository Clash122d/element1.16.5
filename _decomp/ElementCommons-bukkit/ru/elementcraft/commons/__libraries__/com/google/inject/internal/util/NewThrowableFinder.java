// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.util;

import java.util.function.Predicate;

class NewThrowableFinder implements CallerFinder
{
    @Override
    public StackTraceElement findCaller(final Predicate<String> shouldBeSkipped) {
        final StackTraceElement[] stackTrace;
        final StackTraceElement[] stackTraceElements = stackTrace = new Throwable().getStackTrace();
        for (final StackTraceElement element : stackTrace) {
            final String className = element.getClassName();
            if (!shouldBeSkipped.test(className)) {
                return element;
            }
        }
        throw new AssertionError();
    }
}
