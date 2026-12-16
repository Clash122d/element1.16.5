// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.StandardArgumentsValidators;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function.AbstractSqmSelfRenderingFunctionDescriptor;

public class ArrayConcatElementFunction extends AbstractSqmSelfRenderingFunctionDescriptor
{
    private final String prefix;
    private final String separator;
    private final String suffix;
    protected final boolean prepend;
    
    public ArrayConcatElementFunction(final String prefix, final String separator, final String suffix, final boolean prepend) {
        super("array_" + (prepend ? "prepend" : "append"), StandardArgumentsValidators.composite(StandardArgumentsValidators.exactly(2), prepend ? new ArrayAndElementArgumentValidator(1, new int[] { 0 }) : ArrayAndElementArgumentValidator.DEFAULT_INSTANCE), prepend ? new ArrayViaArgumentReturnTypeResolver(1) : ArrayViaArgumentReturnTypeResolver.DEFAULT_INSTANCE, prepend ? new ArrayAndElementArgumentTypeResolver(1, new int[] { 0 }) : ArrayAndElementArgumentTypeResolver.DEFAULT_INSTANCE);
        this.prefix = prefix;
        this.separator = separator;
        this.suffix = suffix;
        this.prepend = prepend;
    }
    
    @Override
    public void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        final SqlAstNode firstArgument = (SqlAstNode)sqlAstArguments.get(0);
        final SqlAstNode secondArgument = (SqlAstNode)sqlAstArguments.get(1);
        sqlAppender.append(this.prefix);
        if (this.prepend) {
            sqlAppender.append("array[");
            firstArgument.accept(walker);
            sqlAppender.append(']');
        }
        else {
            firstArgument.accept(walker);
        }
        sqlAppender.append(this.separator);
        if (this.prepend) {
            secondArgument.accept(walker);
        }
        else {
            sqlAppender.append("array[");
            secondArgument.accept(walker);
            sqlAppender.append(']');
        }
        sqlAppender.append(this.suffix);
    }
}
