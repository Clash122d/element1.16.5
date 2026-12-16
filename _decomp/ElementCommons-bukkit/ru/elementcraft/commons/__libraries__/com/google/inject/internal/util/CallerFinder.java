// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal.util;

import java.util.function.Predicate;

interface CallerFinder
{
    StackTraceElement findCaller(final Predicate<String> shouldBeSkipped);
}
