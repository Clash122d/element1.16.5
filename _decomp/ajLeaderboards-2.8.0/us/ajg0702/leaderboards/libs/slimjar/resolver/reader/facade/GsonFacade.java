// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade;

import java.lang.reflect.Type;
import java.io.InputStreamReader;

public interface GsonFacade
{
     <T> T fromJson(final InputStreamReader p0, final Class<T> p1) throws ReflectiveOperationException;
    
     <T> T fromJson(final InputStreamReader p0, final Type p1) throws ReflectiveOperationException;
}
