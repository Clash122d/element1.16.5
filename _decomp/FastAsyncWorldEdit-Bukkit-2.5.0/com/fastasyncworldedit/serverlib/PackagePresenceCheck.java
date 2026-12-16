// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib;

import com.fastasyncworldedit.serverlib.util.PackageChecker;

public abstract class PackagePresenceCheck extends Check
{
    private final String[] illegalPackages;
    
    public PackagePresenceCheck(final CheckType type, final String... packages) {
        super(type);
        this.illegalPackages = packages;
    }
    
    @Override
    public boolean shouldFlag() {
        for (final String illegalPackage : this.illegalPackages) {
            if (PackageChecker.packageExists(illegalPackage)) {
                return true;
            }
        }
        return false;
    }
}
