// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import java.security.ProtectionDomain;
import java.security.AccessController;
import java.security.PrivilegedAction;

public class SecurityUtilities
{
    public static String getSystemProperty(final String name) {
        return AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
            @Override
            public String run() {
                return System.getProperty(name);
            }
        });
    }
    
    public static ProtectionDomain getProtectionDomain(final Class<?> clazz) {
        return AccessController.doPrivileged((PrivilegedAction<ProtectionDomain>)new PrivilegedAction<ProtectionDomain>() {
            @Override
            public ProtectionDomain run() {
                return clazz.getProtectionDomain();
            }
        });
    }
    
    public static ProtectionDomain getScriptProtectionDomain() {
        final SecurityManager securityManager = System.getSecurityManager();
        if (securityManager instanceof RhinoSecurityManager) {
            return AccessController.doPrivileged((PrivilegedAction<ProtectionDomain>)new PrivilegedAction<ProtectionDomain>() {
                @Override
                public ProtectionDomain run() {
                    final Class<?> c = ((RhinoSecurityManager)securityManager).getCurrentScriptClass();
                    return (c == null) ? null : c.getProtectionDomain();
                }
            });
        }
        return null;
    }
}
