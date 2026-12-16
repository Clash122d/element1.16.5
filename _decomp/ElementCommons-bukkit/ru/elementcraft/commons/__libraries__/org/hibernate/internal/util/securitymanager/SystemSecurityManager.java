// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager;

public final class SystemSecurityManager
{
    public static final String FULLY_DISABLE_PROP_NAME = "ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.FULLY_DISABLE";
    private static final boolean disabledForced;
    private static final boolean SM_IS_ENABLED;
    
    public static boolean isSecurityManagerEnabled() {
        return SystemSecurityManager.SM_IS_ENABLED;
    }
    
    static {
        disabledForced = Boolean.getBoolean("ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.securitymanager.FULLY_DISABLE");
        SM_IS_ENABLED = (!SystemSecurityManager.disabledForced && System.getSecurityManager() != null);
    }
}
