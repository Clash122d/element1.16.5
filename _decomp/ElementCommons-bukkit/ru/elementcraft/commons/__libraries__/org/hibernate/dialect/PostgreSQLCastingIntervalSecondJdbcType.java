// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcLiteralFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.SelfRenderingExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;

public class PostgreSQLCastingIntervalSecondJdbcType implements AdjustableJdbcType
{
    public static final PostgreSQLCastingIntervalSecondJdbcType INSTANCE;
    
    @Override
    public JdbcType resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<?> domainJtd) {
        final int scale = (indicators.getColumnScale() == -1) ? domainJtd.getDefaultSqlScale(indicators.getDialect(), this) : indicators.getColumnScale();
        if (scale > 6) {
            return indicators.getTypeConfiguration().getJdbcTypeRegistry().getDescriptor(2);
        }
        return this;
    }
    
    @Override
    public Expression wrapTopLevelSelectionExpression(final Expression expression) {
        return new SelfRenderingExpression() {
            @Override
            public void renderToSql(final SqlAppender sqlAppender, final SqlAstTranslator<?> walker, final SessionFactoryImplementor sessionFactory) {
                sqlAppender.append("extract(epoch from ");
                expression.accept(walker);
                sqlAppender.append(')');
            }
            
            @Override
            public JdbcMappingContainer getExpressionType() {
                return expression.getExpressionType();
            }
        };
    }
    
    @Override
    public void appendWriteExpression(final String writeExpression, final SqlAppender appender, final Dialect dialect) {
        appender.append('(');
        appender.append(writeExpression);
        appender.append("*interval'1 second)");
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2;
    }
    
    @Override
    public int getDefaultSqlTypeCode() {
        return 3100;
    }
    
    @Override
    public String toString() {
        return "IntervalSecondJdbcType";
    }
    
    @Override
    public <T> JdbcLiteralFormatter<T> getJdbcLiteralFormatter(final JavaType<T> javaType) {
        return null;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setBigDecimal(index, this.getBigDecimalValue(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setBigDecimal(name, this.getBigDecimalValue(value, options));
            }
            
            private BigDecimal getBigDecimalValue(final X value, final WrapperOptions options) {
                return this.getJavaType().unwrap(value, BigDecimal.class, options).movePointLeft(9);
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getBigDecimal(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getBigDecimal(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getBigDecimal(name), options);
            }
            
            private X getObject(final BigDecimal bigDecimal, final WrapperOptions options) throws SQLException {
                if (bigDecimal == null) {
                    return null;
                }
                return this.getJavaType().wrap(bigDecimal.movePointRight(9), options);
            }
        };
    }
    
    static {
        INSTANCE = new PostgreSQLCastingIntervalSecondJdbcType();
    }
}
