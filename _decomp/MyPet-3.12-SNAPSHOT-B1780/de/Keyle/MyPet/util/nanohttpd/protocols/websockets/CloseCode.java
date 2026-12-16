// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

public enum CloseCode
{
    NormalClosure(1000), 
    GoingAway(1001), 
    ProtocolError(1002), 
    UnsupportedData(1003), 
    NoStatusRcvd(1005), 
    AbnormalClosure(1006), 
    InvalidFramePayloadData(1007), 
    PolicyViolation(1008), 
    MessageTooBig(1009), 
    MandatoryExt(1010), 
    InternalServerError(1011), 
    TLSHandshake(1015);
    
    private final int code;
    
    public static CloseCode find(final int value) {
        for (final CloseCode code : values()) {
            if (code.getValue() == value) {
                return code;
            }
        }
        return null;
    }
    
    private CloseCode(final int code) {
        this.code = code;
    }
    
    public int getValue() {
        return this.code;
    }
}
