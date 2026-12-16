// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public enum SetOperator
{
    UNION("union"), 
    UNION_ALL("union all"), 
    INTERSECT("intersect"), 
    INTERSECT_ALL("intersect all"), 
    EXCEPT("except"), 
    EXCEPT_ALL("except all");
    
    private final String sqlString;
    
    private SetOperator(final String sqlString) {
        this.sqlString = sqlString;
    }
    
    public String sqlString() {
        return this.sqlString;
    }
}
