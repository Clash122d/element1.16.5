// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers.types.families;

import blib.com.mojang.datafixers.RewriteResult;

public interface Algebra
{
    RewriteResult<?, ?> apply(final int p0);
    
    String toString(final int p0);
}
