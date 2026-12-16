// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.k0buscore.updater;

public enum VersionType
{
    PREALPHA("pre-alpha", 0, false), 
    ALPHA("alpha", 1, false), 
    BETA("beta", 2, false), 
    RC("rc", 3, false), 
    STABLE("stable", 4, true), 
    RELEASE("release", 5, true), 
    SNAPSHOT("snapshot", 6, false);
    
    String name;
    int level;
    boolean stable;
    
    private VersionType(final String name, final int level, final boolean stable) {
        this.name = name;
        this.level = level;
        this.stable = stable;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public boolean isStable() {
        return this.stable;
    }
}
