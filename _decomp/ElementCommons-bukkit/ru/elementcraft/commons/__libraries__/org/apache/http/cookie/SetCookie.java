// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.cookie;

import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Obsolete;

public interface SetCookie extends Cookie
{
    void setValue(final String p0);
    
    @Obsolete
    void setComment(final String p0);
    
    void setExpiryDate(final Date p0);
    
    void setDomain(final String p0);
    
    void setPath(final String p0);
    
    void setSecure(final boolean p0);
    
    @Obsolete
    void setVersion(final int p0);
}
