// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.util;

import java.util.Date;

public interface GameVersion
{
    String getId();
    
    String getName();
    
    String getReleaseTarget();
    
    int getWorldVersion();
    
    int getProtocolVersion();
    
    Date getBuildTime();
    
    boolean isStable();
}
