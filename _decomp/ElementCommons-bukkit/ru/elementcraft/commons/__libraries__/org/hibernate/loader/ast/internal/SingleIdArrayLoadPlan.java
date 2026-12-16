// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal.RowTransformerArrayImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParametersList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SelectStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;

public class SingleIdArrayLoadPlan extends SingleIdLoadPlan<Object[]>
{
    public SingleIdArrayLoadPlan(final EntityMappingType entityMappingType, final ModelPart restrictivePart, final SelectStatement sqlAst, final JdbcParametersList jdbcParameters, final LockOptions lockOptions, final SessionFactoryImplementor sessionFactory) {
        super(entityMappingType, restrictivePart, sqlAst, jdbcParameters, lockOptions, sessionFactory);
    }
    
    @Override
    protected RowTransformer<Object[]> getRowTransformer() {
        return RowTransformerArrayImpl.instance();
    }
}
