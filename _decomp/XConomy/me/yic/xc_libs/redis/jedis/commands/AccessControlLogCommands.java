// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.commands;

import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.resps.AccessControlLogEntry;
import me.yic.xc_libs.redis.jedis.resps.AccessControlUser;
import java.util.List;

public interface AccessControlLogCommands
{
    String aclWhoAmI();
    
    String aclGenPass();
    
    String aclGenPass(final int p0);
    
    List<String> aclList();
    
    List<String> aclUsers();
    
    AccessControlUser aclGetUser(final String p0);
    
    String aclSetUser(final String p0);
    
    String aclSetUser(final String p0, final String... p1);
    
    long aclDelUser(final String p0);
    
    long aclDelUser(final String p0, final String... p1);
    
    List<String> aclCat();
    
    List<String> aclCat(final String p0);
    
    List<AccessControlLogEntry> aclLog();
    
    List<AccessControlLogEntry> aclLog(final int p0);
    
    String aclLogReset();
    
    String aclLoad();
    
    String aclSave();
    
    String aclDryRun(final String p0, final String p1, final String... p2);
    
    String aclDryRun(final String p0, final CommandArguments p1);
}
