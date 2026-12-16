// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.function;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.select.SortSpecification;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.predicate.Predicate;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;

@Deprecated(forRemoval = true)
@FunctionalInterface
public interface FunctionRenderingSupport
{
    void render(final SqlAppender p0, final List<? extends SqlAstNode> p1, final SqlAstTranslator<?> p2);
    
    @Deprecated(forRemoval = true)
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, walker);
    }
    
    @Deprecated(forRemoval = true)
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, walker);
    }
    
    @Deprecated(forRemoval = true)
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, walker);
    }
    
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, walker);
    }
    
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, returnType, walker);
    }
    
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final List<SortSpecification> withinGroup, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, returnType, walker);
    }
    
    default void render(final SqlAppender sqlAppender, final List<? extends SqlAstNode> sqlAstArguments, final Predicate filter, final Boolean respectNulls, final Boolean fromFirst, final ReturnableType<?> returnType, final SqlAstTranslator<?> walker) {
        this.render(sqlAppender, sqlAstArguments, returnType, walker);
    }
}
