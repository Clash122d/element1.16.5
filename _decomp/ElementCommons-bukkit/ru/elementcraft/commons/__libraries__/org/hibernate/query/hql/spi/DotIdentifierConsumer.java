// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

public interface DotIdentifierConsumer
{
    void consumeIdentifier(final String p0, final boolean p1, final boolean p2);
    
    void consumeTreat(final String p0, final boolean p1);
    
    SemanticPathPart getConsumedPart();
}
