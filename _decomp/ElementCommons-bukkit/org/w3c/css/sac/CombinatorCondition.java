// 
// Decompiled by Procyon v0.6.0
// 

package org.w3c.css.sac;

public interface CombinatorCondition extends Condition
{
    Condition getFirstCondition();
    
    Condition getSecondCondition();
}
