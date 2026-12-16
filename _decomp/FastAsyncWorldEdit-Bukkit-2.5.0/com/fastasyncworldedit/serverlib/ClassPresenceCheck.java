// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.serverlib;

public abstract class ClassPresenceCheck extends Check
{
    private final String[] illegalClasses;
    
    public ClassPresenceCheck(final CheckType type, final String... classes) {
        super(type);
        this.illegalClasses = classes;
    }
    
    @Override
    public boolean shouldFlag() {
        final String[] illegalClasses = this.illegalClasses;
        final int length = illegalClasses.length;
        int i = 0;
        while (i < length) {
            final String illegalClass = illegalClasses[i];
            try {
                Class.forName(illegalClass);
                return true;
            }
            catch (final ClassNotFoundException ex) {
                ++i;
                continue;
            }
            break;
        }
        return false;
    }
}
