// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.impl.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;

@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class LaxRedirectStrategy extends DefaultRedirectStrategy
{
    public static final LaxRedirectStrategy INSTANCE;
    
    public LaxRedirectStrategy() {
        super(new String[] { "GET", "POST", "HEAD", "DELETE" });
    }
    
    static {
        INSTANCE = new LaxRedirectStrategy();
    }
}
