// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.SqlAstWalker;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.SqlAstNode;

public interface TableReference extends SqlAstNode, ColumnReferenceQualifier
{
    String getIdentificationVariable();
    
    String getTableId();
    
    boolean isOptional();
    
    void accept(final SqlAstWalker p0);
    
    default void applyAffectedTableNames(final Consumer<String> nameCollector) {
        this.visitAffectedTableNames(name -> {
            nameCollector.accept(name);
            return null;
        });
    }
    
    default List<String> getAffectedTableNames() {
        final List<String> affectedTableNames = new ArrayList<String>();
        this.visitAffectedTableNames(name -> {
            affectedTableNames.add(name);
            return null;
        });
        return affectedTableNames;
    }
    
    default boolean containsAffectedTableName(final String requestedName) {
        if (!StringHelper.isEmpty(requestedName)) {
            final Boolean true = Boolean.TRUE;
            Objects.requireNonNull(requestedName);
            if (!true.equals(this.visitAffectedTableNames(requestedName::equals))) {
                return false;
            }
        }
        return true;
    }
    
    Boolean visitAffectedTableNames(final Function<String, Boolean> p0);
    
    TableReference resolveTableReference(final NavigablePath p0, final String p1);
    
    TableReference getTableReference(final NavigablePath p0, final String p1, final boolean p2);
    
    default boolean isEmbeddableFunctionTableReference() {
        return false;
    }
    
    default EmbeddableFunctionTableReference asEmbeddableFunctionTableReference() {
        return null;
    }
}
