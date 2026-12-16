// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client.methods;

import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ConnectionReleaseTrigger;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.conn.ClientConnectionRequest;

@Deprecated
public interface AbortableHttpRequest
{
    void setConnectionRequest(final ClientConnectionRequest p0) throws IOException;
    
    void setReleaseTrigger(final ConnectionReleaseTrigger p0) throws IOException;
    
    void abort();
}
