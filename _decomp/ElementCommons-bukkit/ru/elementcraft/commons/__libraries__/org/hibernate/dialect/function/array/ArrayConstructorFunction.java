// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BottomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.Expression;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.TypecheckUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardFunctionArgumentTypeResolvers;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArrayConstructorFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final boolean withKeyword;
    
    public ArrayConstructorFunction(final boolean list, final boolean withKeyword) {
        super("array" + (list ? "_list" : ""), ArrayConstructorArgumentsValidator.INSTANCE, list ? ArrayViaElementArgumentReturnTypeResolver.VARARGS_LIST_INSTANCE : ArrayViaElementArgumentReturnTypeResolver.VARARGS_INSTANCE, StandardFunctionArgumentTypeResolvers.NULL);
        this.withKeyword = withKeyword;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> arguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        if (this.withKeyword) {
            sqlAppender.append("array");
        }
        final int size = arguments.size();
        if (size == 0) {
            sqlAppender.append('[');
        }
        else {
            char separator = '[';
            for (int i = 0; i < size; ++i) {
                final SqlAstNode argument = (SqlAstNode)arguments.get(i);
                sqlAppender.append(separator);
                argument.accept(walker);
                separator = ',';
            }
        }
        sqlAppender.append(']');
    }
    
    private static class ArrayConstructorArgumentsValidator implements ArgumentsValidator
    {
        public static final ArgumentsValidator INSTANCE;
        
        @Override
        public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
            final SessionFactoryImplementor sessionFactory = typeConfiguration.getSessionFactory();
            final int size = arguments.size();
            SqmExpressible<?> firstType = null;
            for (int i = 0; i < size; ++i) {
                final SqmExpressible<?> argument = ((SqmTypedNode)arguments.get(i)).getExpressible();
                if (firstType == null) {
                    firstType = argument;
                }
                else if (!TypecheckUtil.areTypesComparable(firstType, argument, sessionFactory)) {
                    throw new FunctionArgumentException(String.format("All array arguments must have a compatible type compatible to the first argument type [%s], but argument %d has type '%s'", firstType.getTypeName(), i + 1, argument.getTypeName()));
                }
            }
        }
        
        @Override
        public void validateSqlTypes(final List<? extends SqlAstNode> arguments, final String functionName) {
            final int size = arguments.size();
            JdbcMappingContainer firstType = null;
            for (int i = 0; i < size; ++i) {
                final JdbcMappingContainer argumentType = ((Expression)arguments.get(i)).getExpressionType();
                if (argumentType != null && !(argumentType instanceof BottomType)) {
                    if (firstType == null) {
                        firstType = argumentType;
                    }
                    else if (firstType.getSingleJdbcMapping() != argumentType.getSingleJdbcMapping()) {
                        throw new FunctionArgumentException(String.format("All array arguments must have a type compatible to the first argument type [%s], but argument %d has type '%s'", firstType.getSingleJdbcMapping(), i + 1, argumentType.getSingleJdbcMapping()));
                    }
                }
            }
        }
        
        static {
            INSTANCE = new ArrayConstructorArgumentsValidator();
        }
    }
}
