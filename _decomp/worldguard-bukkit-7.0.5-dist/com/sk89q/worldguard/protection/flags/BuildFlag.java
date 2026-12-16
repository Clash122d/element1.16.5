// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.flags;

class BuildFlag extends StateFlag
{
    public BuildFlag(final String name, final boolean def) {
        super(name, def);
    }
    
    @Override
    public boolean implicitlySetWithMembership() {
        return true;
    }
    
    @Override
    public boolean usesMembershipAsDefault() {
        return true;
    }
    
    @Override
    public boolean preventsAllowOnGlobal() {
        return true;
    }
    
    @Override
    public boolean requiresSubject() {
        return true;
    }
}
