// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.BinaryArithmeticExpression;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.Statement;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StandardSqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslatorFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationTarget;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.jdbc.OptionalTableUpdateOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.MutationOperation;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.internal.OptionalTableUpdate;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation.EntityMutationTarget;
import java.sql.SQLException;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.TemporalUnit;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.CastType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.CommonFunctionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.FunctionContributions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class PostgresPlusDialect extends PostgreSQLDialect
{
    public PostgresPlusDialect() {
    }
    
    public PostgresPlusDialect(final DialectResolutionInfo info) {
        super(info);
    }
    
    public PostgresPlusDialect(final DatabaseVersion version) {
        super(version);
    }
    
    @Override
    public void initializeFunctionRegistry(final FunctionContributions functionContributions) {
        super.initializeFunctionRegistry(functionContributions);
        final CommonFunctionFactory functionFactory = new CommonFunctionFactory(functionContributions);
        functionFactory.soundex();
        functionFactory.rownumRowid();
        functionFactory.sysdate();
        functionFactory.systimestamp();
        if (this.getVersion().isSameOrAfter(14)) {
            functionFactory.bitand();
            functionFactory.bitor();
            functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitxor", "(bitor(?1,?2)-bitand(?1,?2))").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        }
        else {
            functionContributions.getFunctionRegistry().patternDescriptorBuilder("bitxor", "((?1|?2)-(?1&?2))").setExactArgumentCount(2).setArgumentTypeResolver(StandardFunctionArgumentTypeResolvers.ARGUMENT_OR_IMPLIED_RESULT_TYPE).register();
        }
    }
    
    @Override
    public String castPattern(final CastType from, final CastType to) {
        if (to == CastType.STRING) {
            switch (from) {
                case DATE: {
                    return "to_char(?1,'YYYY-MM-DD')";
                }
                case TIME: {
                    return "to_char(?1,'HH24:MI:SS')";
                }
                case TIMESTAMP: {
                    return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9')";
                }
                case OFFSET_TIMESTAMP: {
                    return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9TZH:TZM')";
                }
                case ZONE_TIMESTAMP: {
                    return "to_char(?1,'YYYY-MM-DD HH24:MI:SS.FF9 TZR')";
                }
            }
        }
        return super.castPattern(from, to);
    }
    
    @Override
    public String currentTimestamp() {
        return "current_timestamp";
    }
    
    @Override
    public String timestampdiffPattern(final TemporalUnit unit, final TemporalType fromTemporalType, final TemporalType toTemporalType) {
        if (toTemporalType == TemporalType.DATE && fromTemporalType == TemporalType.DATE) {
            return super.timestampdiffPattern(unit, TemporalType.TIMESTAMP, TemporalType.TIMESTAMP);
        }
        return super.timestampdiffPattern(unit, fromTemporalType, toTemporalType);
    }
    
    @Override
    public boolean isEmptyStringTreatedAsNull() {
        return true;
    }
    
    @Override
    public int registerResultSetOutParameter(final CallableStatement statement, int col) throws SQLException {
        statement.registerOutParameter(col, 2006);
        return ++col;
    }
    
    @Override
    public String getSelectGUIDString() {
        return "select uuid_generate_v1";
    }
    
    @Override
    public MutationOperation createOptionalTableUpdateOperation(final EntityMutationTarget mutationTarget, final OptionalTableUpdate optionalTableUpdate, final SessionFactoryImplementor factory) {
        return new OptionalTableUpdateOperation(mutationTarget, optionalTableUpdate, factory);
    }
    
    @Override
    public SqlAstTranslatorFactory getSqlAstTranslatorFactory() {
        return new StandardSqlAstTranslatorFactory() {
            @Override
            protected <T extends JdbcOperation> SqlAstTranslator<T> buildTranslator(final SessionFactoryImplementor sessionFactory, final Statement statement) {
                return new PostgreSQLSqlAstTranslator<T>(sessionFactory, statement) {
                    @Override
                    public void visitBinaryArithmeticExpression(final BinaryArithmeticExpression arithmeticExpression) {
                        if (this.isIntegerDivisionEmulationRequired(arithmeticExpression)) {
                            this.appendSql("floor");
                        }
                        super.visitBinaryArithmeticExpression(arithmeticExpression);
                    }
                };
            }
        };
    }
}
