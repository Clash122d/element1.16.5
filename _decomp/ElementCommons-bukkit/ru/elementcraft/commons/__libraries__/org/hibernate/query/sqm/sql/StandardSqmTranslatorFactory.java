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
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal.StandardSqmTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select.SqmSelectStatement;

public class StandardSqmTranslatorFactory implements SqmTranslatorFactory
{
    @Override
    public SqmTranslator<SelectStatement> createSelectTranslator(final SqmSelectStatement<?> sqmSelectStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext, final boolean deduplicateSelectionItems) {
        return new StandardSqmTranslator<SelectStatement>(sqmSelectStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, deduplicateSelectionItems);
    }
    
    @Override
    public SqmTranslator<? extends MutationStatement> createMutationTranslator(final SqmDmlStatement<?> sqmDeleteStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return new StandardSqmTranslator<MutationStatement>(sqmDeleteStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, false);
    }
    
    @Override
    public SqmTranslator<DeleteStatement> createSimpleDeleteTranslator(final SqmDeleteStatement<?> sqmDeleteStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return new StandardSqmTranslator<DeleteStatement>(sqmDeleteStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, false);
    }
    
    @Override
    public SqmTranslator<InsertStatement> createInsertTranslator(final SqmInsertStatement<?> sqmInsertStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return new StandardSqmTranslator<InsertStatement>(sqmInsertStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, false);
    }
    
    @Override
    public SqmTranslator<UpdateStatement> createSimpleUpdateTranslator(final SqmUpdateStatement<?> sqmUpdateStatement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers loadQueryInfluencers, final SqlAstCreationContext creationContext) {
        return new StandardSqmTranslator<UpdateStatement>(sqmUpdateStatement, queryOptions, domainParameterXref, domainParameterBindings, loadQueryInfluencers, creationContext, false);
    }
}
