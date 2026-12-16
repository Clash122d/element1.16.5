// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast;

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
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperationQuerySelect;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;

public interface SqlAstTranslatorFactory
{
    SqlAstTranslator<JdbcOperationQuerySelect> buildSelectTranslator(final SessionFactoryImplementor p0, final SelectStatement p1);
    
    SqlAstTranslator<? extends JdbcOperationQueryMutation> buildMutationTranslator(final SessionFactoryImplementor p0, final MutationStatement p1);
    
    @Deprecated(forRemoval = true)
    default SqlAstTranslator<JdbcOperationQueryDelete> buildDeleteTranslator(final SessionFactoryImplementor sessionFactory, final DeleteStatement statement) {
        return (SqlAstTranslator<JdbcOperationQueryDelete>)this.buildMutationTranslator(sessionFactory, statement);
    }
    
    @Deprecated(forRemoval = true)
    default SqlAstTranslator<JdbcOperationQueryInsert> buildInsertTranslator(final SessionFactoryImplementor sessionFactory, final InsertStatement statement) {
        return (SqlAstTranslator<JdbcOperationQueryInsert>)this.buildMutationTranslator(sessionFactory, statement);
    }
    
    @Deprecated(forRemoval = true)
    default SqlAstTranslator<JdbcOperationQueryUpdate> buildUpdateTranslator(final SessionFactoryImplementor sessionFactory, final UpdateStatement statement) {
        return (SqlAstTranslator<JdbcOperationQueryUpdate>)this.buildMutationTranslator(sessionFactory, statement);
    }
    
     <O extends JdbcMutationOperation> SqlAstTranslator<O> buildModelMutationTranslator(final TableMutation<O> p0, final SessionFactoryImplementor p1);
}
