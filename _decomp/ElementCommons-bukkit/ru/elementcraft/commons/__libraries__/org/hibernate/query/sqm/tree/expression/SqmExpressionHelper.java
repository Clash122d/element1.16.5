// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.BinaryArithmeticOperator;
import java.time.OffsetTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaTypeHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddedSqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.time.LocalTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimeJavaType;
import java.sql.Time;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcDateJavaType;
import java.sql.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import java.time.LocalDateTime;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimestampJavaType;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public class SqmExpressionHelper
{
    public static <T> SqmExpressible<T> toSqmType(final BindableType<T> parameterType, final SqmCreationState creationState) {
        return toSqmType(parameterType, creationState.getCreationContext().getNodeBuilder().getSessionFactory());
    }
    
    public static <T> SqmExpressible<T> toSqmType(final BindableType<T> anticipatedType, final NodeBuilder nodeBuilder) {
        return toSqmType(anticipatedType, nodeBuilder.getSessionFactory());
    }
    
    public static <T> SqmExpressible<T> toSqmType(final BindableType<T> anticipatedType, final SessionFactoryImplementor sessionFactory) {
        if (anticipatedType == null) {
            return null;
        }
        final SqmExpressible<T> sqmExpressible = anticipatedType.resolveExpressible(sessionFactory);
        assert sqmExpressible != null;
        return sqmExpressible;
    }
    
    public static SqmLiteral<Timestamp> timestampLiteralFrom(final String literalText, final SqmCreationState creationState) {
        final Timestamp literal = Timestamp.valueOf(LocalDateTime.from(JdbcTimestampJavaType.LITERAL_FORMATTER.parse(literalText)));
        return new SqmLiteral<Timestamp>(literal, creationState.getCreationContext().getTypeConfiguration().standardBasicTypeForJavaType(Timestamp.class), creationState.getCreationContext().getNodeBuilder());
    }
    
    public static SqmLiteral<Integer> integerLiteral(final String literalText, final SqmCreationState creationState) {
        return integerLiteral(literalText, creationState.getCreationContext().getQueryEngine());
    }
    
    public static SqmLiteral<Integer> integerLiteral(final String literalText, final QueryEngine queryEngine) {
        return integerLiteral(Integer.parseInt(literalText), queryEngine);
    }
    
    public static SqmLiteral<Integer> integerLiteral(final int value, final QueryEngine queryEngine) {
        return new SqmLiteral<Integer>(value, queryEngine.getCriteriaBuilder().getIntegerType(), queryEngine.getCriteriaBuilder());
    }
    
    public static SqmLiteral<Date> dateLiteralFrom(final String literalText, final SqmCreationState creationState) {
        final LocalDate localDate = LocalDate.from(JdbcDateJavaType.LITERAL_FORMATTER.parse(literalText));
        final Date literal = new Date(localDate.toEpochDay());
        return new SqmLiteral<Date>(literal, creationState.getCreationContext().getTypeConfiguration().standardBasicTypeForJavaType(Date.class), creationState.getCreationContext().getNodeBuilder());
    }
    
    public static SqmLiteral<Time> timeLiteralFrom(final String literalText, final SqmCreationState creationState) {
        final LocalTime localTime = LocalTime.from(JdbcTimeJavaType.LITERAL_FORMATTER.parse(literalText));
        final Time literal = Time.valueOf(localTime);
        return new SqmLiteral<Time>(literal, creationState.getCreationContext().getTypeConfiguration().standardBasicTypeForJavaType(Time.class), creationState.getCreationContext().getNodeBuilder());
    }
    
    public static boolean isCompositeTemporal(final SqmExpression<?> expression) {
        return expression instanceof SqmPath && expression.getNodeType() instanceof EmbeddedSqmPathSource && JavaTypeHelper.isTemporal(expression.getJavaTypeDescriptor());
    }
    
    public static SqmExpression<?> getActualExpression(final SqmExpression<?> expression) {
        if (!isCompositeTemporal(expression)) {
            return expression;
        }
        if (expression.getJavaTypeDescriptor().getJavaTypeClass() == OffsetTime.class) {
            return ((SqmPath)expression).get("utcTime");
        }
        return ((SqmPath)expression).get("instant");
    }
    
    public static SqmExpression<?> getOffsetAdjustedExpression(final SqmExpression<?> expression) {
        if (isCompositeTemporal(expression)) {
            final SqmPath<?> compositePath = (SqmPath)expression;
            SqmPath<Object> temporalPath;
            if (expression.getJavaTypeDescriptor().getJavaTypeClass() == OffsetTime.class) {
                temporalPath = compositePath.get("utcTime");
            }
            else {
                temporalPath = compositePath.get("instant");
            }
            final NodeBuilder nodeBuilder = temporalPath.nodeBuilder();
            return new SqmBinaryArithmetic<Object>(BinaryArithmeticOperator.ADD, temporalPath, new SqmToDuration<Object>(compositePath.get("zoneOffset"), new SqmDurationUnit<Object>(TemporalUnit.SECOND, nodeBuilder.getIntegerType(), nodeBuilder), nodeBuilder.getTypeConfiguration().getBasicTypeForJavaType(Duration.class), nodeBuilder), temporalPath.getNodeType(), nodeBuilder);
        }
        return expression;
    }
    
    public static SqmPath<?> findPath(final SqmExpression<?> expression, final SqmExpressible<?> nodeType) {
        if (nodeType != expression.getNodeType()) {
            return null;
        }
        if (expression instanceof SqmPath) {
            return (SqmPath)expression;
        }
        if (!(expression instanceof SqmBinaryArithmetic)) {
            return null;
        }
        final SqmBinaryArithmetic<?> binaryArithmetic = (SqmBinaryArithmetic)expression;
        final SqmPath<?> lhs = findPath(binaryArithmetic.getLeftHandOperand(), nodeType);
        if (lhs != null) {
            return lhs;
        }
        final SqmPath<?> rhs = findPath(binaryArithmetic.getRightHandOperand(), nodeType);
        return rhs;
    }
}
