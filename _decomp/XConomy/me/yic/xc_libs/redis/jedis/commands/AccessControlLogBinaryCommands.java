// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.resps.AccessControlUser;
import java.util.List;

public interface AccessControlLogBinaryCommands
{
    byte[] aclWhoAmIBinary();
    
    byte[] aclGenPassBinary();
    
    byte[] aclGenPassBinary(final int p0);
    
    List<byte[]> aclListBinary();
    
    List<byte[]> aclUsersBinary();
    
    AccessControlUser aclGetUser(final byte[] p0);
    
    String aclSetUser(final byte[] p0);
    
    String aclSetUser(final byte[] p0, final byte[]... p1);
    
    long aclDelUser(final byte[] p0);
    
    long aclDelUser(final byte[] p0, final byte[]... p1);
    
    List<byte[]> aclCatBinary();
    
    List<byte[]> aclCat(final byte[] p0);
    
    List<byte[]> aclLogBinary();
    
    List<byte[]> aclLogBinary(final int p0);
    
    String aclLogReset();
    
    String aclLoad();
    
    String aclSave();
    
    byte[] aclDryRunBinary(final byte[] p0, final byte[] p1, final byte[]... p2);
    
    byte[] aclDryRunBinary(final byte[] p0, final CommandArguments p1);
}
