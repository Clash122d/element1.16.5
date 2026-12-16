// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

import java.io.OutputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.io.InputStream;
import java.io.IOException;
import java.io.EOFException;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;

public class WebSocketFrame
{
    public static final Charset TEXT_CHARSET;
    private OpCode opCode;
    private boolean fin;
    private byte[] maskingKey;
    private byte[] payload;
    private transient int _payloadLength;
    private transient String _payloadString;
    
    public static String binary2Text(final byte[] payload) throws CharacterCodingException {
        return new String(payload, WebSocketFrame.TEXT_CHARSET);
    }
    
    public static String binary2Text(final byte[] payload, final int offset, final int length) throws CharacterCodingException {
        return new String(payload, offset, length, WebSocketFrame.TEXT_CHARSET);
    }
    
    private static int checkedRead(final int read) throws IOException {
        if (read < 0) {
            throw new EOFException();
        }
        return read;
    }
    
    public static WebSocketFrame read(final InputStream in) throws IOException {
        final byte head = (byte)checkedRead(in.read());
        final boolean fin = (head & 0x80) != 0x0;
        final OpCode opCode = OpCode.find((byte)(head & 0xF));
        if ((head & 0x70) != 0x0) {
            throw new WebSocketException(CloseCode.ProtocolError, "The reserved bits (" + Integer.toBinaryString(head & 0x70) + ") must be 0.");
        }
        if (opCode == null) {
            throw new WebSocketException(CloseCode.ProtocolError, "Received frame with reserved/unknown opcode " + (head & 0xF) + ".");
        }
        if (opCode.isControlFrame() && !fin) {
            throw new WebSocketException(CloseCode.ProtocolError, "Fragmented control frame.");
        }
        final WebSocketFrame frame = new WebSocketFrame(opCode, fin);
        frame.readPayloadInfo(in);
        frame.readPayload(in);
        if (frame.getOpCode() == OpCode.Close) {
            return new CloseFrame(frame);
        }
        return frame;
    }
    
    public static byte[] text2Binary(final String payload) throws CharacterCodingException {
        return payload.getBytes(WebSocketFrame.TEXT_CHARSET);
    }
    
    private WebSocketFrame(final OpCode opCode, final boolean fin) {
        this.setOpCode(opCode);
        this.setFin(fin);
    }
    
    public WebSocketFrame(final OpCode opCode, final boolean fin, final byte[] payload) {
        this(opCode, fin, payload, null);
    }
    
    public WebSocketFrame(final OpCode opCode, final boolean fin, final byte[] payload, final byte[] maskingKey) {
        this(opCode, fin);
        this.setMaskingKey(maskingKey);
        this.setBinaryPayload(payload);
    }
    
    public WebSocketFrame(final OpCode opCode, final boolean fin, final String payload) throws CharacterCodingException {
        this(opCode, fin, payload, null);
    }
    
    public WebSocketFrame(final OpCode opCode, final boolean fin, final String payload, final byte[] maskingKey) throws CharacterCodingException {
        this(opCode, fin);
        this.setMaskingKey(maskingKey);
        this.setTextPayload(payload);
    }
    
    public WebSocketFrame(final OpCode opCode, final List<WebSocketFrame> fragments) throws WebSocketException {
        this.setOpCode(opCode);
        this.setFin(true);
        long _payloadLength = 0L;
        for (final WebSocketFrame inter : fragments) {
            _payloadLength += inter.getBinaryPayload().length;
        }
        if (_payloadLength < 0L || _payloadLength > 2147483647L) {
            throw new WebSocketException(CloseCode.MessageTooBig, "Max frame length has been exceeded.");
        }
        this._payloadLength = (int)_payloadLength;
        final byte[] payload = new byte[this._payloadLength];
        int offset = 0;
        for (final WebSocketFrame inter2 : fragments) {
            System.arraycopy(inter2.getBinaryPayload(), 0, payload, offset, inter2.getBinaryPayload().length);
            offset += inter2.getBinaryPayload().length;
        }
        this.setBinaryPayload(payload);
    }
    
    public WebSocketFrame(final WebSocketFrame clone) {
        this.setOpCode(clone.getOpCode());
        this.setFin(clone.isFin());
        this.setBinaryPayload(clone.getBinaryPayload());
        this.setMaskingKey(clone.getMaskingKey());
    }
    
    public byte[] getBinaryPayload() {
        return this.payload;
    }
    
    public byte[] getMaskingKey() {
        return this.maskingKey;
    }
    
    public OpCode getOpCode() {
        return this.opCode;
    }
    
    public String getTextPayload() {
        if (this._payloadString == null) {
            try {
                this._payloadString = binary2Text(this.getBinaryPayload());
            }
            catch (final CharacterCodingException e) {
                throw new RuntimeException("Undetected CharacterCodingException", e);
            }
        }
        return this._payloadString;
    }
    
    public boolean isFin() {
        return this.fin;
    }
    
    public boolean isMasked() {
        return this.maskingKey != null && this.maskingKey.length == 4;
    }
    
    private String payloadToString() {
        if (this.payload == null) {
            return "null";
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('[').append(this.payload.length).append("b] ");
        if (this.getOpCode() == OpCode.Text) {
            final String text = this.getTextPayload();
            if (text.length() > 100) {
                sb.append(text.substring(0, 100)).append("...");
            }
            else {
                sb.append(text);
            }
        }
        else {
            sb.append("0x");
            for (int i = 0; i < Math.min(this.payload.length, 50); ++i) {
                sb.append(Integer.toHexString(this.payload[i] & 0xFF));
            }
            if (this.payload.length > 50) {
                sb.append("...");
            }
        }
        return sb.toString();
    }
    
    private void readPayload(final InputStream in) throws IOException {
        this.payload = new byte[this._payloadLength];
        for (int read = 0; read < this._payloadLength; read += checkedRead(in.read(this.payload, read, this._payloadLength - read))) {}
        if (this.isMasked()) {
            for (int i = 0; i < this.payload.length; ++i) {
                final byte[] payload = this.payload;
                final int n = i;
                payload[n] ^= this.maskingKey[i % 4];
            }
        }
        if (this.getOpCode() == OpCode.Text) {
            this._payloadString = binary2Text(this.getBinaryPayload());
        }
    }
    
    private void readPayloadInfo(final InputStream in) throws IOException {
        final byte b = (byte)checkedRead(in.read());
        final boolean masked = (b & 0x80) != 0x0;
        this._payloadLength = (byte)(0x7F & b);
        if (this._payloadLength == 126) {
            this._payloadLength = ((checkedRead(in.read()) << 8 | checkedRead(in.read())) & 0xFFFF);
            if (this._payloadLength < 126) {
                throw new WebSocketException(CloseCode.ProtocolError, "Invalid data frame 2byte length. (not using minimal length encoding)");
            }
        }
        else if (this._payloadLength == 127) {
            final long _payloadLength = (long)checkedRead(in.read()) << 56 | (long)checkedRead(in.read()) << 48 | (long)checkedRead(in.read()) << 40 | (long)checkedRead(in.read()) << 32 | (long)(checkedRead(in.read()) << 24) | (long)(checkedRead(in.read()) << 16) | (long)(checkedRead(in.read()) << 8) | (long)checkedRead(in.read());
            if (_payloadLength < 65536L) {
                throw new WebSocketException(CloseCode.ProtocolError, "Invalid data frame 4byte length. (not using minimal length encoding)");
            }
            if (_payloadLength < 0L || _payloadLength > 2147483647L) {
                throw new WebSocketException(CloseCode.MessageTooBig, "Max frame length has been exceeded.");
            }
            this._payloadLength = (int)_payloadLength;
        }
        if (this.opCode.isControlFrame()) {
            if (this._payloadLength > 125) {
                throw new WebSocketException(CloseCode.ProtocolError, "Control frame with payload length > 125 bytes.");
            }
            if (this.opCode == OpCode.Close && this._payloadLength == 1) {
                throw new WebSocketException(CloseCode.ProtocolError, "Received close frame with payload len 1.");
            }
        }
        if (masked) {
            this.maskingKey = new byte[4];
            for (int read = 0; read < this.maskingKey.length; read += checkedRead(in.read(this.maskingKey, read, this.maskingKey.length - read))) {}
        }
    }
    
    public void setBinaryPayload(final byte[] payload) {
        this.payload = payload;
        this._payloadLength = payload.length;
        this._payloadString = null;
    }
    
    public void setFin(final boolean fin) {
        this.fin = fin;
    }
    
    public void setMaskingKey(final byte[] maskingKey) {
        if (maskingKey != null && maskingKey.length != 4) {
            throw new IllegalArgumentException("MaskingKey " + Arrays.toString(maskingKey) + " hasn't length 4");
        }
        this.maskingKey = maskingKey;
    }
    
    public void setOpCode(final OpCode opcode) {
        this.opCode = opcode;
    }
    
    public void setTextPayload(final String payload) throws CharacterCodingException {
        this.payload = text2Binary(payload);
        this._payloadLength = payload.length();
        this._payloadString = payload;
    }
    
    public void setUnmasked() {
        this.setMaskingKey(null);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("WS[");
        sb.append(this.getOpCode());
        sb.append(", ").append(this.isFin() ? "fin" : "inter");
        sb.append(", ").append(this.isMasked() ? "masked" : "unmasked");
        sb.append(", ").append(this.payloadToString());
        sb.append(']');
        return sb.toString();
    }
    
    public void write(final OutputStream out) throws IOException {
        byte header = 0;
        if (this.fin) {
            header |= (byte)128;
        }
        header |= (byte)(this.opCode.getValue() & 0xF);
        out.write(header);
        this._payloadLength = this.getBinaryPayload().length;
        if (this._payloadLength <= 125) {
            out.write(this.isMasked() ? (0x80 | (byte)this._payloadLength) : ((byte)this._payloadLength));
        }
        else if (this._payloadLength <= 65535) {
            out.write(this.isMasked() ? 254 : 126);
            out.write(this._payloadLength >>> 8);
            out.write(this._payloadLength);
        }
        else {
            out.write(this.isMasked() ? 255 : 127);
            out.write(this._payloadLength >>> 56 & 0x0);
            out.write(this._payloadLength >>> 48 & 0x0);
            out.write(this._payloadLength >>> 40 & 0x0);
            out.write(this._payloadLength >>> 32 & 0x0);
            out.write(this._payloadLength >>> 24);
            out.write(this._payloadLength >>> 16);
            out.write(this._payloadLength >>> 8);
            out.write(this._payloadLength);
        }
        if (this.isMasked()) {
            out.write(this.maskingKey);
            for (int i = 0; i < this._payloadLength; ++i) {
                out.write(this.getBinaryPayload()[i] ^ this.maskingKey[i % 4]);
            }
        }
        else {
            out.write(this.getBinaryPayload());
        }
        out.flush();
    }
    
    static {
        TEXT_CHARSET = Charset.forName("UTF-8");
    }
}
