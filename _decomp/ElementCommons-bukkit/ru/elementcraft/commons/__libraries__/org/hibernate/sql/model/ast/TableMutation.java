// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ValuesAnalysis;
import java.util.function.Consumer;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;

public interface TableMutation<O extends MutationOperation> extends Statement
{
    MutatingTableReference getMutatingTable();
    
    default String getTableName() {
        return this.getMutatingTable().getTableName();
    }
    
    String getMutationComment();
    
    boolean isCallable();
    
    Expectation getExpectation();
    
    List<ColumnValueParameter> getParameters();
    
    void forEachParameter(final Consumer<ColumnValueParameter> p0);
    
    O createMutationOperation(final ValuesAnalysis p0, final SessionFactoryImplementor p1);
    
    O createMutationOperation(final String p0, final List<JdbcParameterBinder> p1);
}
