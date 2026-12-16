// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.Values;
import java.util.List;

public class ValuesTableReference extends DerivedTableReference
{
    private final List<Values> valuesList;
    
    public ValuesTableReference(final List<Values> valuesList, final String identificationVariable, final List<String> columnNames, final SessionFactoryImplementor sessionFactory) {
        super(identificationVariable, columnNames, false, sessionFactory);
        this.valuesList = valuesList;
    }
    
    @Override
    public String getTableId() {
        return null;
    }
    
    public List<Values> getValuesList() {
        return this.valuesList;
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        sqlTreeWalker.visitValuesTableReference(this);
    }
    
    @Override
    public Boolean visitAffectedTableNames(final Function<String, Boolean> nameCollector) {
        return null;
    }
}
