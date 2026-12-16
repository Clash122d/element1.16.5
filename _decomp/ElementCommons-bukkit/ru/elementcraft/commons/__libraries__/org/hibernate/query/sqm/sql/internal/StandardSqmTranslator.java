// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.LoadQueryInfluencers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryParameterBindings;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.DomainParameterXref;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.BaseSqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;

public class StandardSqmTranslator<T extends Statement> extends BaseSqmToSqlAstConverter<T>
{
    public StandardSqmTranslator(final SqmStatement<?> statement, final QueryOptions queryOptions, final DomainParameterXref domainParameterXref, final QueryParameterBindings domainParameterBindings, final LoadQueryInfluencers fetchInfluencers, final SqlAstCreationContext creationContext, final boolean deduplicateSelectionItems) {
        super(creationContext, statement, queryOptions, fetchInfluencers, domainParameterXref, domainParameterBindings, deduplicateSelectionItems);
    }
}
