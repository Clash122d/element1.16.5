// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.enums;

public enum VersionEnums
{
    VERSION_18(0), 
    VERSION_19(1), 
    VERSION_110(2), 
    VERSION_111(3), 
    VERSION_112(4), 
    VERSION_113(5), 
    VERSION_114(6), 
    VERSION_115(7), 
    VERSION_116(8), 
    VERSION_117(9), 
    OTHER_VERSION(-1);
    
    private int version;
    
    private VersionEnums(final int versionInt) {
        this.version = versionInt;
    }
    
    public int getVersionInt() {
        return this.version;
    }
}
