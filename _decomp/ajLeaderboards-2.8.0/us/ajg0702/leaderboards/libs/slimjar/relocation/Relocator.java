// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation;

import java.lang.reflect.InvocationTargetException;
import java.io.IOException;
import java.io.File;

public interface Relocator
{
    void relocate(final File p0, final File p1) throws IOException, IllegalAccessException, InvocationTargetException, InstantiationException, ReflectiveOperationException;
}
