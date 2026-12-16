// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.cte;

import java.util.Map;

public interface CteContainer
{
    Map<String, CteStatement> getCteStatements();
    
    CteStatement getCteStatement(final String p0);
    
    void addCteStatement(final CteStatement p0);
    
    Map<String, CteObject> getCteObjects();
    
    CteObject getCteObject(final String p0);
    
    void addCteObject(final CteObject p0);
}
