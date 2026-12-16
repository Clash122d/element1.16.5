// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.facade;

import java.lang.reflect.InvocationTargetException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.RelocationRule;
import java.util.Collection;
import java.io.File;

public interface JarRelocatorFacadeFactory
{
    JarRelocatorFacade createFacade(final File p0, final File p1, final Collection<RelocationRule> p2) throws IllegalAccessException, InstantiationException, InvocationTargetException;
}
