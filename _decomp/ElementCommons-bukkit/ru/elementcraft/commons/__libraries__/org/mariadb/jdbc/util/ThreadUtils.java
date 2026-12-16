// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.util;

import java.security.PrivilegedExceptionAction;
import java.util.concurrent.Callable;
import javax.security.auth.Subject;

public class ThreadUtils
{
    public static long getId(final Thread thread) {
        return thread.getId();
    }
    
    public static void callAs(final Subject subject, final Callable<PrivilegedExceptionAction<Void>> action) throws Exception {
        Subject.doAs(subject, (PrivilegedExceptionAction<Object>)action.call());
    }
}
