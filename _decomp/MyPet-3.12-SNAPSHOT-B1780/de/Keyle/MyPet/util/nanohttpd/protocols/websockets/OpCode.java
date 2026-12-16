// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.websockets;

public enum OpCode
{
    Continuation(0), 
    Text(1), 
    Binary(2), 
    Close(8), 
    Ping(9), 
    Pong(10);
    
    private final byte code;
    
    public static OpCode find(final byte value) {
        for (final OpCode opcode : values()) {
            if (opcode.getValue() == value) {
                return opcode;
            }
        }
        return null;
    }
    
    private OpCode(final int code) {
        this.code = (byte)code;
    }
    
    public byte getValue() {
        return this.code;
    }
    
    public boolean isControlFrame() {
        return this == OpCode.Close || this == OpCode.Ping || this == OpCode.Pong;
    }
}
