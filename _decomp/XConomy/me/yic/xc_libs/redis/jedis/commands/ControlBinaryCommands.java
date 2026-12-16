// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import java.util.List;

public interface ControlBinaryCommands extends AccessControlLogBinaryCommands, ClientBinaryCommands
{
    List<Object> roleBinary();
    
    Long objectRefcount(final byte[] p0);
    
    byte[] objectEncoding(final byte[] p0);
    
    Long objectIdletime(final byte[] p0);
    
    List<byte[]> objectHelpBinary();
    
    Long objectFreq(final byte[] p0);
    
    byte[] memoryDoctorBinary();
    
    Long memoryUsage(final byte[] p0);
    
    Long memoryUsage(final byte[] p0, final int p1);
}
