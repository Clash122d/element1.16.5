// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.UnaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import java.util.Date;
import java.time.temporal.Temporal;
import java.time.temporal.TemporalAmount;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmLiteralNull;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityDiscriminatorSqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TupleType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.QueryParameterJavaObjectType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class TypecheckUtil
{
    public static boolean areTypesComparable(final SqmExpressible<?> lhsType, final SqmExpressible<?> rhsType, final SessionFactoryImplementor factory) {
        if (lhsType == null || rhsType == null || lhsType == rhsType) {
            return true;
        }
        if (lhsType instanceof QueryParameterJavaObjectType || rhsType instanceof QueryParameterJavaObjectType) {
            return true;
        }
        if (lhsType instanceof SqmCriteriaNodeBuilder.MultiValueParameterType || rhsType instanceof SqmCriteriaNodeBuilder.MultiValueParameterType) {
            return true;
        }
        final DomainType<?> lhsDomainType = lhsType.getSqmType();
        final DomainType<?> rhsDomainType = rhsType.getSqmType();
        final EmbeddableDomainType<?> lhsEmbeddable = getEmbeddableType(lhsDomainType);
        final EmbeddableDomainType<?> rhsEmbeddable = getEmbeddableType(rhsDomainType);
        if (lhsEmbeddable != null && rhsEmbeddable != null) {
            return areEmbeddableTypesComparable(lhsEmbeddable, rhsEmbeddable);
        }
        if (lhsDomainType instanceof TupleType && rhsDomainType instanceof TupleType) {
            return areTupleTypesComparable(factory, (TupleType)lhsDomainType, (TupleType)rhsDomainType);
        }
        if ((lhsEmbeddable != null && rhsDomainType instanceof TupleType) || (rhsEmbeddable != null && lhsDomainType instanceof TupleType)) {
            return true;
        }
        if (lhsDomainType instanceof EntityType && rhsDomainType instanceof EntityType) {
            return areEntityTypesComparable((EntityType)lhsDomainType, (EntityType)rhsDomainType, factory);
        }
        if (lhsDomainType instanceof EntityDiscriminatorSqmPathSource) {
            return isDiscriminatorTypeComparable((EntityDiscriminatorSqmPathSource)lhsDomainType, rhsDomainType, factory);
        }
        if (rhsDomainType instanceof EntityDiscriminatorSqmPathSource) {
            return isDiscriminatorTypeComparable((EntityDiscriminatorSqmPathSource)rhsDomainType, lhsDomainType, factory);
        }
        return (lhsDomainType instanceof JdbcMapping && rhsDomainType instanceof JdbcMapping && areJdbcMappingsComparable((JdbcMapping)lhsDomainType, (JdbcMapping)rhsDomainType, factory)) || isSameJavaType(lhsType, rhsType);
    }
    
    private static boolean areJdbcMappingsComparable(final JdbcMapping lhsJdbcMapping, final JdbcMapping rhsJdbcMapping, final SessionFactoryImplementor factory) {
        if (areJdbcTypesComparable(lhsJdbcMapping.getJdbcType(), rhsJdbcMapping.getJdbcType())) {
            return true;
        }
        if (lhsJdbcMapping.getValueConverter() != null || rhsJdbcMapping.getValueConverter() != null) {
            final JdbcMapping lhsDomainMapping = getDomainJdbcType(lhsJdbcMapping, factory);
            final JdbcMapping rhsDomainMapping = getDomainJdbcType(rhsJdbcMapping, factory);
            return lhsDomainMapping != null && rhsDomainMapping != null && areJdbcTypesComparable(lhsDomainMapping.getJdbcType(), rhsDomainMapping.getJdbcType());
        }
        return false;
    }
    
    private static boolean areJdbcTypesComparable(final JdbcType lhsJdbcType, final JdbcType rhsJdbcType) {
        return lhsJdbcType.getJdbcTypeCode() == rhsJdbcType.getJdbcTypeCode() || (lhsJdbcType.isStringLike() && rhsJdbcType.isStringLike()) || (lhsJdbcType.isTemporal() && rhsJdbcType.isTemporal()) || (lhsJdbcType.isNumber() && rhsJdbcType.isNumber());
    }
    
    private static JdbcMapping getDomainJdbcType(final JdbcMapping jdbcMapping, final SessionFactoryImplementor factory) {
        if (jdbcMapping.getValueConverter() != null) {
            final BasicType<?> basicType = factory.getTypeConfiguration().getBasicTypeForJavaType(jdbcMapping.getValueConverter().getDomainJavaType().getJavaType());
            if (basicType != null) {
                return basicType.getJdbcMapping();
            }
        }
        return jdbcMapping;
    }
    
    private static EmbeddableDomainType<?> getEmbeddableType(final SqmExpressible<?> expressible) {
        return (expressible instanceof EmbeddableDomainType) ? ((EmbeddableDomainType)expressible) : null;
    }
    
    private static boolean areEmbeddableTypesComparable(final EmbeddableDomainType<?> lhsType, final EmbeddableDomainType<?> rhsType) {
        return rhsType.getJavaType() == lhsType.getJavaType() || (lhsType.isPolymorphic() && getRootEmbeddableType(lhsType) == getRootEmbeddableType(rhsType));
    }
    
    private static ManagedDomainType<?> getRootEmbeddableType(final EmbeddableDomainType<?> embeddableType) {
        ManagedDomainType<?> rootType;
        for (rootType = embeddableType; rootType.getSuperType() != null; rootType = rootType.getSuperType()) {}
        return rootType;
    }
    
    private static boolean areTupleTypesComparable(final SessionFactoryImplementor factory, final TupleType<?> lhsTuple, final TupleType<?> rhsTuple) {
        if (rhsTuple.componentCount() != lhsTuple.componentCount()) {
            return false;
        }
        for (int i = 0; i < lhsTuple.componentCount(); ++i) {
            if (!areTypesComparable(lhsTuple.get(i), rhsTuple.get(i), factory)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean areEntityTypesComparable(final EntityType<?> lhsType, final EntityType<?> rhsType, final SessionFactoryImplementor factory) {
        final EntityPersister lhsEntity = getEntityDescriptor(factory, lhsType.getName());
        final EntityPersister rhsEntity = getEntityDescriptor(factory, rhsType.getName());
        return lhsEntity.getRootEntityName().equals(rhsEntity.getRootEntityName());
    }
    
    private static boolean isDiscriminatorTypeComparable(final EntityDiscriminatorSqmPathSource<?> lhsDiscriminator, final SqmExpressible<?> rhsType, final SessionFactoryImplementor factory) {
        final String entityName = lhsDiscriminator.getEntityDomainType().getHibernateEntityName();
        final EntityPersister lhsEntity = factory.getMappingMetamodel().getEntityDescriptor(entityName);
        if (rhsType instanceof EntityType) {
            final String rhsEntityName = ((EntityType)rhsType).getName();
            final EntityPersister rhsEntity = getEntityDescriptor(factory, rhsEntityName);
            return lhsEntity.getRootEntityName().equals(rhsEntity.getRootEntityName());
        }
        if (rhsType instanceof EntityDiscriminatorSqmPathSource) {
            final EntityDiscriminatorSqmPathSource<?> discriminator = (EntityDiscriminatorSqmPathSource)rhsType;
            final String rhsEntityName2 = discriminator.getEntityDomainType().getHibernateEntityName();
            final EntityPersister rhsEntity2 = factory.getMappingMetamodel().getEntityDescriptor(rhsEntityName2);
            return rhsEntity2.getRootEntityName().equals(lhsEntity.getRootEntityName());
        }
        final BasicType<?> discriminatorType = (BasicType<?>)lhsDiscriminator.getEntityMapping().getDiscriminatorMapping().getMappedType();
        return areTypesComparable(discriminatorType, rhsType, factory);
    }
    
    private static boolean isTypeAssignable(final SqmPathSource<?> targetType, final SqmExpressible<?> expressionType, final SessionFactoryImplementor factory) {
        if (targetType == null || expressionType == null || targetType == expressionType) {
            return true;
        }
        if (targetType instanceof EntityType && expressionType instanceof EntityType) {
            return isEntityTypeAssignable((EntityType)targetType, (EntityType)expressionType, factory);
        }
        final DomainType<?> lhsDomainType = targetType.getSqmType();
        final DomainType<?> rhsDomainType = expressionType.getSqmType();
        if (lhsDomainType instanceof JdbcMapping && rhsDomainType instanceof JdbcMapping) {
            final JdbcType lhsJdbcType = ((JdbcMapping)lhsDomainType).getJdbcType();
            final JdbcType rhsJdbcType = ((JdbcMapping)rhsDomainType).getJdbcType();
            if (lhsJdbcType.getJdbcTypeCode() == rhsJdbcType.getJdbcTypeCode() || (lhsJdbcType.isStringLike() && rhsJdbcType.isStringLike()) || (lhsJdbcType.isInteger() && rhsJdbcType.isInteger()) || (lhsJdbcType.isFloat() && rhsJdbcType.isNumber()) || (lhsJdbcType.isDecimal() && rhsJdbcType.isNumber())) {
                return true;
            }
        }
        return isSameJavaType(targetType, expressionType);
    }
    
    private static boolean isSameJavaType(final SqmExpressible<?> leftType, final SqmExpressible<?> rightType) {
        return JavaTypeHelper.isUnknown(leftType.getExpressibleJavaType()) || JavaTypeHelper.isUnknown(rightType.getExpressibleJavaType()) || leftType.getRelationalJavaType() == rightType.getRelationalJavaType() || leftType.getExpressibleJavaType() == rightType.getExpressibleJavaType() || leftType.getBindableJavaType() == rightType.getBindableJavaType();
    }
    
    private static boolean isEntityTypeAssignable(final EntityType<?> lhsType, final EntityType<?> rhsType, final SessionFactoryImplementor factory) {
        final EntityPersister lhsEntity = getEntityDescriptor(factory, lhsType.getName());
        final EntityPersister rhsEntity = getEntityDescriptor(factory, rhsType.getName());
        return lhsEntity.isSubclassEntityName(rhsEntity.getEntityName());
    }
    
    private static EntityPersister getEntityDescriptor(final SessionFactoryImplementor factory, final String name) {
        return factory.getMappingMetamodel().getEntityDescriptor(factory.getJpaMetamodel().qualifyImportableName(name));
    }
    
    public static void assertComparable(final Expression<?> x, final Expression<?> y, final SessionFactoryImplementor factory) {
        final SqmExpression<?> left = (SqmExpression)x;
        final SqmExpression<?> right = (SqmExpression)y;
        final Integer leftTupleLength = left.getTupleLength();
        final Integer rightTupleLength;
        if (leftTupleLength != null && (rightTupleLength = right.getTupleLength()) != null && leftTupleLength != (int)rightTupleLength) {
            throw new SemanticException("Cannot compare tuples of different lengths");
        }
        if (left instanceof SqmPluralValuedSimplePath || right instanceof SqmPluralValuedSimplePath) {
            throw new SemanticException("Multi valued paths are only allowed for the member of operator");
        }
        if (!(left instanceof SqmLiteralNull) && !(right instanceof SqmLiteralNull)) {
            final SqmExpressible<?> leftType = left.getExpressible();
            final SqmExpressible<?> rightType = right.getExpressible();
            if (!areTypesComparable(leftType, rightType, factory)) {
                throw new SemanticException(String.format("Cannot compare left expression of type '%s' with right expression of type '%s'", leftType.getTypeName(), rightType.getTypeName()));
            }
        }
    }
    
    public static void assertAssignable(final String hqlString, final SqmPath<?> targetPath, final SqmTypedNode<?> expression, final SessionFactoryImplementor factory) {
        if (!(expression instanceof SqmLiteralNull)) {
            final SqmPathSource<?> targetType = targetPath.getNodeType();
            final SqmExpressible<?> expressionType = expression.getNodeType();
            if (!isTypeAssignable(targetType, expressionType, factory)) {
                throw new SemanticException(String.format("Cannot assign expression of type '%s' to target path '%s' of type '%s'", expressionType.getTypeName(), targetPath.toHqlString(), targetType.getTypeName()), hqlString, null);
            }
        }
    }
    
    public static void assertOperable(final SqmExpression<?> left, final SqmExpression<?> right, final BinaryArithmeticOperator op) {
        final SqmExpressible<?> leftNodeType = left.getExpressible();
        final SqmExpressible<?> rightNodeType = right.getExpressible();
        if (leftNodeType != null && rightNodeType != null) {
            final Class<?> leftJavaType = leftNodeType.getRelationalJavaType().getJavaTypeClass();
            final Class<?> rightJavaType = rightNodeType.getRelationalJavaType().getJavaTypeClass();
            if (Number.class.isAssignableFrom(leftJavaType)) {
                switch (op) {
                    case MULTIPLY: {
                        if (!Number.class.isAssignableFrom(rightJavaType) && !TemporalAmount.class.isAssignableFrom(rightJavaType)) {
                            throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a numeric type (it is not an instance of 'java.lang.Number' or 'java.time.TemporalAmount')");
                        }
                        break;
                    }
                    default: {
                        if (!Number.class.isAssignableFrom(rightJavaType)) {
                            throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a numeric type (it is not an instance of 'java.lang.Number')");
                        }
                        break;
                    }
                }
            }
            else if (TemporalAmount.class.isAssignableFrom(leftJavaType)) {
                switch (op) {
                    case ADD:
                    case SUBTRACT: {
                        if (!TemporalAmount.class.isAssignableFrom(rightJavaType)) {
                            throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a temporal amount (it is not an instance of 'java.time.TemporalAmount')");
                        }
                        break;
                    }
                    default: {
                        throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + leftNodeType.getTypeName() + "' which is not a numeric type (it is not an instance of 'java.lang.Number')");
                    }
                }
            }
            else if (Temporal.class.isAssignableFrom(leftJavaType) || Date.class.isAssignableFrom(leftJavaType)) {
                switch (op) {
                    case ADD: {
                        if (!TemporalAmount.class.isAssignableFrom(rightJavaType)) {
                            throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a temporal amount (it is not an instance of 'java.time.TemporalAmount')");
                        }
                        break;
                    }
                    case SUBTRACT: {
                        if (!Temporal.class.isAssignableFrom(rightJavaType) && !Date.class.isAssignableFrom(rightJavaType) && !TemporalAmount.class.isAssignableFrom(rightJavaType)) {
                            throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a temporal amount (it is not an instance of 'java.time.TemporalAmount')");
                        }
                        break;
                    }
                    default: {
                        throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + leftNodeType.getTypeName() + "' which is not a numeric type (it is not an instance of 'java.lang.Number')");
                    }
                }
            }
            else {
                if (!isNumberArray(leftNodeType)) {
                    throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + leftNodeType.getTypeName() + "' which is not a numeric type (it is not an instance of 'java.lang.Number', 'java.time.Temporal', or 'java.time.TemporalAmount')");
                }
                if (!isNumberArray(rightNodeType)) {
                    throw new SemanticException("Operand of " + op.getOperatorSqlText() + " is of type '" + rightNodeType.getTypeName() + "' which is not a numeric array type (it is not an instance of 'java.lang.Number[]')");
                }
            }
        }
    }
    
    public static boolean isNumberArray(final SqmExpressible<?> expressible) {
        final DomainType<?> domainType;
        return expressible != null && (domainType = expressible.getSqmType()) != null && domainType instanceof BasicPluralType && Number.class.isAssignableFrom(((BasicPluralType)domainType).getElementType().getJavaType());
    }
    
    public static void assertString(final SqmExpression<?> expression) {
        final SqmExpressible<?> nodeType = expression.getNodeType();
        if (nodeType != null) {
            final DomainType<?> domainType = nodeType.getSqmType();
            if (!(domainType instanceof JdbcMapping) || !((JdbcMapping)domainType).getJdbcType().isStringLike()) {
                throw new SemanticException("Operand of 'like' is of type '" + nodeType.getTypeName() + "' which is not a string (its JDBC type code is not string-like)");
            }
        }
    }
    
    public static void assertDuration(final SqmExpression<?> expression) {
        final SqmExpressible<?> nodeType = expression.getNodeType();
        if (nodeType != null) {
            final DomainType<?> domainType = nodeType.getSqmType();
            if (!(domainType instanceof JdbcMapping) || !((JdbcMapping)domainType).getJdbcType().isDuration()) {
                throw new SemanticException("Operand of 'by' is of type '" + nodeType.getTypeName() + "' which is not a duration (its JDBC type code is not duration-like)");
            }
        }
    }
    
    public static void assertNumeric(final SqmExpression<?> expression, final UnaryArithmeticOperator op) {
        final SqmExpressible<?> nodeType = expression.getExpressible();
        if (nodeType != null) {
            final DomainType<?> domainType = nodeType.getSqmType();
            if (!(domainType instanceof JdbcMapping) || !((JdbcMapping)domainType).getJdbcType().isNumber()) {
                throw new SemanticException("Operand of " + op.getOperatorChar() + " is of type '" + nodeType.getTypeName() + "' which is not a numeric type (its JDBC type code is not numeric)");
            }
        }
    }
}
