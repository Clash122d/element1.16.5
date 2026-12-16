// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.io.IOException;

public class ProtostuffException extends IOException
{
    private static final long serialVersionUID = 3969366848110070516L;
    
    public ProtostuffException() {
    }
    
    public ProtostuffException(final String message) {
        super(message);
    }
    
    public ProtostuffException(final String message, final Throwable cause) {
        super(message, cause);
    }
    
    public ProtostuffException(final Throwable cause) {
        super(cause);
    }
}
