// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class NullnessRestriction implements Restriction
{
    private final String columnName;
    private final boolean affirmative;
    
    public NullnessRestriction(final String columnName) {
        this(columnName, true);
    }
    
    public NullnessRestriction(final String columnName, final boolean affirmative) {
        this.columnName = columnName;
        this.affirmative = affirmative;
    }
    
    @Override
    public void render(final StringBuilder sqlBuffer, final RestrictionRenderingContext context) {
        sqlBuffer.append(this.columnName);
        if (this.affirmative) {
            sqlBuffer.append(" is null");
        }
        else {
            sqlBuffer.append(" is not null");
        }
    }
}
