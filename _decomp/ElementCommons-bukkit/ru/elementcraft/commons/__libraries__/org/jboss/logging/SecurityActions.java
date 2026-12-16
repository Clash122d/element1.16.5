// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.logging;

import java.security.AccessController;
import java.security.PrivilegedAction;

class SecurityActions
{
    static String getSystemProperty(final String key) {
        if (System.getSecurityManager() == null) {
            return System.getProperty(key);
        }
        return AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
            @Override
            public String run() {
                return System.getProperty(key);
            }
        });
    }
    
    static String getSystemProperty(final String key, final String dft) {
        if (System.getSecurityManager() == null) {
            return System.getProperty(key, dft);
        }
        return AccessController.doPrivileged((PrivilegedAction<String>)new PrivilegedAction<String>() {
            @Override
            public String run() {
                return System.getProperty(key, dft);
            }
        });
    }
}
