// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

import java.nio.charset.CharacterCodingException;

public class CloseFrame extends WebSocketFrame
{
    private CloseCode _closeCode;
    private String _closeReason;
    
    private static byte[] generatePayload(final CloseCode code, final String closeReason) throws CharacterCodingException {
        if (code != null) {
            final byte[] reasonBytes = WebSocketFrame.text2Binary(closeReason);
            final byte[] payload = new byte[reasonBytes.length + 2];
            payload[0] = (byte)(code.getValue() >> 8 & 0xFF);
            payload[1] = (byte)(code.getValue() & 0xFF);
            System.arraycopy(reasonBytes, 0, payload, 2, reasonBytes.length);
            return payload;
        }
        return new byte[0];
    }
    
    public CloseFrame(final CloseCode code, final String closeReason) throws CharacterCodingException {
        super(OpCode.Close, true, generatePayload(code, closeReason));
    }
    
    public CloseFrame(final WebSocketFrame wrap) throws CharacterCodingException {
        super(wrap);
        assert wrap.getOpCode() == OpCode.Close;
        if (wrap.getBinaryPayload().length >= 2) {
            this._closeCode = CloseCode.find((wrap.getBinaryPayload()[0] & 0xFF) << 8 | (wrap.getBinaryPayload()[1] & 0xFF));
            this._closeReason = WebSocketFrame.binary2Text(this.getBinaryPayload(), 2, this.getBinaryPayload().length - 2);
        }
    }
    
    public CloseCode getCloseCode() {
        return this._closeCode;
    }
    
    public String getCloseReason() {
        return this._closeReason;
    }
}
