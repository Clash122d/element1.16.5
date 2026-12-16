// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.FromClauseAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPartContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.MappingMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityDiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.SqmToSqlAstConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DiscriminatorSqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAstCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from.TableGroup;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.DiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;

public class DiscriminatorPathInterpretation<T> extends AbstractSqmPathInterpretation<T>
{
    private final Expression expression;
    
    public DiscriminatorPathInterpretation(final NavigablePath navigablePath, final DiscriminatorMapping mapping, final TableGroup tableGroup, final SqlAstCreationState sqlAstCreationState) {
        super(navigablePath, mapping, tableGroup);
        final JdbcMapping jdbcMappingToUse = mapping.getJdbcMapping();
        this.expression = this.getDiscriminatorMapping().resolveSqlExpression(navigablePath, jdbcMappingToUse, tableGroup, sqlAstCreationState);
    }
    
    public DiscriminatorPathInterpretation(final NavigablePath navigablePath, final EntityMappingType mapping, final TableGroup tableGroup, final SqlAstCreationState sqlAstCreationState) {
        super(navigablePath, mapping.getDiscriminatorMapping(), tableGroup);
        final JdbcMapping jdbcMappingToUse = mapping.getDiscriminatorMapping().getJdbcMapping();
        this.expression = this.getDiscriminatorMapping().resolveSqlExpression(navigablePath, jdbcMappingToUse, tableGroup, sqlAstCreationState);
    }
    
    public static SqmPathInterpretation<?> from(final DiscriminatorSqmPath<?> path, final SqmToSqlAstConverter converter) {
        final NavigablePath navigablePath = path.getNavigablePath();
        final TableGroup tableGroup = converter.getFromClauseAccess().getTableGroup(navigablePath.getParent());
        final ModelPartContainer modelPart = tableGroup.getModelPart();
        if (!(path instanceof EntityDiscriminatorSqmPath)) {
            final EmbeddedDiscriminatorSqmPath sqmNode;
            final EmbeddedDiscriminatorSqmPath<?> embeddableDiscriminator = sqmNode = (EmbeddedDiscriminatorSqmPath)path;
            final MappingMetamodelImplementor mappingMetamodel = converter.getCreationContext().getMappingMetamodel();
            final FromClauseAccess fromClauseAccess = converter.getFromClauseAccess();
            Objects.requireNonNull(fromClauseAccess);
            final DiscriminatorMapping discriminator = (DiscriminatorMapping)SqmMappingModelHelper.resolveMappingModelExpressible(sqmNode, mappingMetamodel, fromClauseAccess::findTableGroup);
            return new DiscriminatorPathInterpretation<Object>(navigablePath, discriminator, tableGroup, converter);
        }
        assert ((EntityDiscriminatorSqmPath)path).getEntityDescriptor().hasSubclasses();
        EntityMappingType entityMapping;
        if (modelPart instanceof EntityValuedModelPart) {
            entityMapping = ((EntityValuedModelPart)modelPart).getEntityMappingType();
        }
        else {
            entityMapping = (EntityMappingType)((PluralAttributeMapping)modelPart).getElementDescriptor().getPartMappingType();
        }
        return new DiscriminatorPathInterpretation<Object>(navigablePath, entityMapping, tableGroup, converter);
    }
    
    public EntityDiscriminatorMapping getDiscriminatorMapping() {
        return (EntityDiscriminatorMapping)super.getExpressionType();
    }
    
    @Override
    public EntityDiscriminatorMapping getExpressionType() {
        return this.getDiscriminatorMapping();
    }
    
    @Override
    public DomainResult<T> createDomainResult(final String resultVariable, final DomainResultCreationState creationState) {
        return this.getDiscriminatorMapping().createDomainResult(this.getNavigablePath(), this.getTableGroup(), resultVariable, creationState);
    }
    
    @Override
    public void accept(final SqlAstWalker sqlTreeWalker) {
        this.expression.accept(sqlTreeWalker);
    }
}
