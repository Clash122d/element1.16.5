// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.OutputStream;
import org.apache.http.HttpEntity;
import org.apache.http.entity.HttpEntityWrapper;

public class sr extends HttpEntityWrapper
{
    private final st Ve;
    
    public sr(final HttpEntity httpEntity, final st ve) {
        super(httpEntity);
        this.Ve = ve;
    }
    
    public void a(final OutputStream outputStream) {
        this.wrappedEntity.writeTo((outputStream instanceof ss) ? outputStream : new ss(outputStream, this.Ve));
    }
}
