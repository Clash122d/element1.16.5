// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.spi.QueryEngine;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;

public interface ArgumentsValidator
{
    @Deprecated(since = "6.2")
    default void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final QueryEngine queryEngine) {
        this.validate(arguments, functionName, queryEngine.getTypeConfiguration());
    }
    
    default void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
    }
    
    default String getSignature() {
        return "( ... )";
    }
    
    default void validateSqlTypes(final List<? extends SqlAstNode> arguments, final String functionName) {
    }
}
