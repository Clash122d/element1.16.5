// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteCriteriaAttribute;

public class SqmCteTableColumn implements JpaCteCriteriaAttribute
{
    private final SqmCteTable<?> cteTable;
    private final String columnName;
    private final SqmExpressible<?> typeExpressible;
    
    public SqmCteTableColumn(final SqmCteTable<?> cteTable, final String columnName, final SqmExpressible<?> typeExpressible) {
        this.cteTable = cteTable;
        this.columnName = columnName;
        this.typeExpressible = typeExpressible;
    }
    
    public SqmCteTable<?> getCteTable() {
        return this.cteTable;
    }
    
    public String getColumnName() {
        return this.columnName;
    }
    
    public SqmExpressible<?> getType() {
        return this.typeExpressible;
    }
    
    @Override
    public JpaCteCriteriaType<?> getDeclaringType() {
        return this.cteTable;
    }
    
    @Override
    public String getName() {
        return this.columnName;
    }
    
    @Override
    public Class<?> getJavaType() {
        return (this.typeExpressible == null) ? null : this.typeExpressible.getBindableJavaType();
    }
}
