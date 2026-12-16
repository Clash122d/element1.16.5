// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

import java.io.IOException;

public class WebSocketException extends IOException
{
    private static final long serialVersionUID = 1L;
    private final CloseCode code;
    private final String reason;
    
    public WebSocketException(final CloseCode code, final String reason) {
        this(code, reason, null);
    }
    
    public WebSocketException(final CloseCode code, final String reason, final Exception cause) {
        super(code + ": " + reason, cause);
        this.code = code;
        this.reason = reason;
    }
    
    public WebSocketException(final Exception cause) {
        this(CloseCode.InternalServerError, cause.toString(), cause);
    }
    
    public CloseCode getCode() {
        return this.code;
    }
    
    public String getReason() {
        return this.reason;
    }
}
