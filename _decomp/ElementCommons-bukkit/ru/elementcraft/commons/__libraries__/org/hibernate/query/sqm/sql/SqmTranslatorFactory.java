// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.update.UpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.update.SqmUpdateStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.insert.InsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.insert.SqmInsertStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.delete.DeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.delete.SqmDeleteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.MutationStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmDmlStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;

public interface SqmTranslatorFactory
{
    SqmTranslator<SelectStatement> createSelectTranslator(final SqmSelectStatement<?> p0, final QueryOptions p1, final DomainParameterXref p2, final QueryParameterBindings p3, final LoadQueryInfluencers p4, final SqlAstCreationContext p5, final boolean p6);
    
    SqmTranslator<? extends MutationStatement> createMutationTranslator(final SqmDmlStatement<?> p0, final QueryOptions p1, final DomainParameterXref p2, final QueryParameterBindings p3, final LoadQueryInfluencers p4, final SqlAstCreationContext p5);
    
    @Deprecated(forRemoval = true)
    default SqmTranslator<DeleteStatement> createSimpleDeleteTranslator(final SqmDeleteStatement<?> sqmDeleteStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return (SqmTranslator<DeleteStatement>)this.createMutationTranslator(sqmDeleteStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext);
    }
    
    @Deprecated(forRemoval = true)
    default SqmTranslator<InsertStatement> createInsertTranslator(final SqmInsertStatement<?> sqmInsertStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return (SqmTranslator<InsertStatement>)this.createMutationTranslator(sqmInsertStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext);
    }
    
    @Deprecated(forRemoval = true)
    default SqmTranslator<UpdateStatement> createSimpleUpdateTranslator(final SqmUpdateStatement<?> sqmUpdateStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return (SqmTranslator<UpdateStatement>)this.createMutationTranslator(sqmUpdateStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext);
    }
}
