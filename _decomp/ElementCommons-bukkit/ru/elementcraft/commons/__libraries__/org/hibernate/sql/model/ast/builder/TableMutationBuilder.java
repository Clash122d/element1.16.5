// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.builder;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.MutatingTableReference;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;

public interface TableMutationBuilder<M extends TableMutation<?>>
{
    public static final String NULL = "null";
    
    MutatingTableReference getMutatingTable();
    
    M buildMutation();
}
