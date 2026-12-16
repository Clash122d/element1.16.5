// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.insert;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.OnExecutionGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.Insert;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

@Deprecated(since = "6.5")
public class InsertSelectIdentityInsert extends IdentifierGeneratingInsert
{
    protected String identityColumnName;
    
    public InsertSelectIdentityInsert(final SessionFactoryImplementor sessionFactory) {
        super(sessionFactory);
    }
    
    @Override
    public Insert addIdentityColumn(final String columnName) {
        this.identityColumnName = columnName;
        return super.addIdentityColumn(columnName);
    }
    
    @Override
    public Insert addGeneratedColumns(final String[] columnNames, final OnExecutionGenerator generator) {
        if (columnNames.length != 1) {
            throw new MappingException("wrong number of generated columns");
        }
        this.identityColumnName = columnNames[0];
        return super.addGeneratedColumns(columnNames, generator);
    }
    
    @Override
    public String toStatementString() {
        return this.getDialect().getIdentityColumnSupport().appendIdentitySelectToInsert(this.identityColumnName, super.toStatementString());
    }
}
