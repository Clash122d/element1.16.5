// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree;

import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteObject;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteStatement;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte.CteContainer;

public abstract class AbstractStatement implements Statement, CteContainer
{
    private final Map<String, CteStatement> cteStatements;
    private final Map<String, CteObject> cteObjects;
    
    public AbstractStatement(final CteContainer cteContainer) {
        if (cteContainer == null) {
            this.cteStatements = new LinkedHashMap<String, CteStatement>();
            this.cteObjects = new LinkedHashMap<String, CteObject>();
        }
        else {
            this.cteStatements = cteContainer.getCteStatements();
            this.cteObjects = cteContainer.getCteObjects();
        }
    }
    
    @Override
    public Map<String, CteStatement> getCteStatements() {
        return this.cteStatements;
    }
    
    @Override
    public CteStatement getCteStatement(final String cteLabel) {
        return this.cteStatements.get(cteLabel);
    }
    
    @Override
    public void addCteStatement(final CteStatement cteStatement) {
        if (this.cteStatements.putIfAbsent(cteStatement.getCteTable().getTableExpression(), cteStatement) != null) {
            throw new IllegalArgumentException("A CTE with the label " + cteStatement.getCteTable().getTableExpression() + " already exists");
        }
    }
    
    @Override
    public Map<String, CteObject> getCteObjects() {
        return this.cteObjects;
    }
    
    @Override
    public CteObject getCteObject(final String cteObjectName) {
        return this.cteObjects.get(cteObjectName);
    }
    
    @Override
    public void addCteObject(final CteObject cteObject) {
        if (this.cteObjects.putIfAbsent(cteObject.getName(), cteObject) != null) {
            throw new IllegalArgumentException("A CTE object with the name " + cteObject.getName() + " already exists");
        }
    }
}
