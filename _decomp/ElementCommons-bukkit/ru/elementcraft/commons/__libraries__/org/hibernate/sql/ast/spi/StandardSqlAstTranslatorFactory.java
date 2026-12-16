// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.JdbcMutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryInsert;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryDelete;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQueryMutation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;

public class StandardSqlAstTranslatorFactory implements SqlAstTranslatorFactory
{
    @Override
    public SqlAstTranslator<JdbcOperationQuerySelect> buildSelectTranslator(final SessionFactoryImplementor sessionFactory, final SelectStatement statement) {
        return this.buildTranslator(sessionFactory, statement);
    }
    
    @Override
    public SqlAstTranslator<? extends JdbcOperationQueryMutation> buildMutationTranslator(final SessionFactoryImplementor sessionFactory, final MutationStatement statement) {
        return this.buildTranslator(sessionFactory, statement);
    }
    
    @Override
    public SqlAstTranslator<JdbcOperationQueryDelete> buildDeleteTranslator(final SessionFactoryImplementor sessionFactory, final DeleteStatement statement) {
        return this.buildTranslator(sessionFactory, statement);
    }
    
    @Override
    public SqlAstTranslator<JdbcOperationQueryInsert> buildInsertTranslator(final SessionFactoryImplementor sessionFactory, final InsertStatement statement) {
        return this.buildTranslator(sessionFactory, statement);
    }
    
    @Override
    public SqlAstTranslator<JdbcOperationQueryUpdate> buildUpdateTranslator(final SessionFactoryImplementor sessionFactory, final UpdateStatement statement) {
        return this.buildTranslator(sessionFactory, statement);
    }
    
    @Override
    public <O extends JdbcMutationOperation> SqlAstTranslator<O> buildModelMutationTranslator(final TableMutation<O> mutation, final SessionFactoryImplementor sessionFactory) {
        return this.buildTranslator(sessionFactory, mutation);
    }
    
    protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
        return new StandardSqlAstTranslator<T>(sessionFactory, statement);
    }
}
