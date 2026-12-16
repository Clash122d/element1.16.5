// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

import java.util.Map;
import java.util.List;
import org.apache.xml.security.stax.securityEvent.SecurityEventListener;

public interface SecurityContext extends SecurityEventListener
{
     <T> void put(final String p0, final T p1);
    
     <T> T get(final String p0);
    
     <T> T remove(final String p0);
    
     <T extends List> void putList(final Object p0, final T p1);
    
     <T> void putAsList(final Object p0, final T p1);
    
     <T> List<T> getAsList(final Object p0);
    
     <T, U> void putAsMap(final Object p0, final T p1, final U p2);
    
     <T, U> Map<T, U> getAsMap(final Object p0);
    
    void addSecurityEventListener(final SecurityEventListener p0);
}
