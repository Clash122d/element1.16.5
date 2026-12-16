// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.NullPrecedence;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SortDirection;

public class SearchClauseSpecification
{
    private final CteColumn cteColumn;
    private final SortDirection sortOrder;
    private final NullPrecedence nullPrecedence;
    
    public SearchClauseSpecification(final CteColumn cteColumn, final SortDirection sortOrder, final NullPrecedence nullPrecedence) {
        this.cteColumn = cteColumn;
        this.sortOrder = sortOrder;
        this.nullPrecedence = nullPrecedence;
    }
    
    public CteColumn getCteColumn() {
        return this.cteColumn;
    }
    
    public SortDirection getSortOrder() {
        return this.sortOrder;
    }
    
    public NullPrecedence getNullPrecedence() {
        return this.nullPrecedence;
    }
}
