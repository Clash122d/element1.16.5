// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria;

public interface Order
{
    Order reverse();
    
    boolean isAscending();
    
    Expression<?> getExpression();
}
