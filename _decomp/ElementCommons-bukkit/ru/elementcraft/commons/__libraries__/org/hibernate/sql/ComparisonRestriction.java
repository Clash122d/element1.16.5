// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class ComparisonRestriction implements Restriction
{
    private final String lhs;
    private final Operator operator;
    private final String rhs;
    
    public ComparisonRestriction(final String lhs) {
        this(lhs, "?");
    }
    
    public ComparisonRestriction(final String lhs, final String rhs) {
        this(lhs, Operator.EQ, rhs);
    }
    
    public ComparisonRestriction(final String lhs, final Operator operator, final String rhs) {
        this.lhs = lhs;
        this.operator = operator;
        this.rhs = rhs;
    }
    
    @Override
    public void render(final StringBuilder sqlBuffer, final RestrictionRenderingContext context) {
        sqlBuffer.append(this.lhs);
        sqlBuffer.append(this.operator.getSqlText());
        if ("?".equals(this.rhs)) {
            sqlBuffer.append(context.makeParameterMarker());
        }
        else {
            sqlBuffer.append(this.rhs);
        }
    }
    
    public enum Operator
    {
        EQ("="), 
        NE("<>");
        
        private final String sqlText;
        
        private Operator(final String sqlText) {
            this.sqlText = sqlText;
        }
        
        public String getSqlText() {
            return this.sqlText;
        }
    }
}
