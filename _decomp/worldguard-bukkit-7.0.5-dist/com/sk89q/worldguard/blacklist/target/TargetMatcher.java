// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.blacklist.target;

public interface TargetMatcher
{
    String getMatchedTypeId();
    
    boolean test(final Target p0);
}
