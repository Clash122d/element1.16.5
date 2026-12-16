// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class CompleteRestriction implements Restriction
{
    private final String predicate;
    
    public CompleteRestriction(final String predicate) {
        this.predicate = predicate;
    }
    
    @Override
    public void render(final StringBuilder sqlBuffer, final RestrictionRenderingContext context) {
        sqlBuffer.append(this.predicate);
    }
}
