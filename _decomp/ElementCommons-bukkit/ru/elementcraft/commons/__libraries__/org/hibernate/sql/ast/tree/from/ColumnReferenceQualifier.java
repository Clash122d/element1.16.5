// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.from;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface ColumnReferenceQualifier
{
    default TableReference resolveTableReference(final String tableExpression) {
        return this.resolveTableReference(null, tableExpression);
    }
    
    default TableReference resolveTableReference(final NavigablePath navigablePath, final String tableExpression) {
        assert tableExpression != null;
        final TableReference tableReference = this.getTableReference(navigablePath, tableExpression, true);
        if (tableReference == null) {
            throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
        }
        return tableReference;
    }
    
    default TableReference resolveTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression) {
        assert modelPart != null;
        final TableReference tableReference = this.getTableReference(navigablePath, modelPart, tableExpression, true);
        if (tableReference == null) {
            throw new UnknownTableReferenceException(tableExpression, String.format(Locale.ROOT, "Unable to determine TableReference (`%s`) for `%s`", tableExpression, navigablePath));
        }
        return tableReference;
    }
    
    default TableReference getTableReference(final NavigablePath navigablePath, final String tableExpression) {
        return this.getTableReference(navigablePath, tableExpression, false);
    }
    
    default TableReference getTableReference(final String tableExpression) {
        return this.getTableReference(null, tableExpression, false);
    }
    
    TableReference getTableReference(final NavigablePath p0, final String p1, final boolean p2);
    
    default TableReference getTableReference(final NavigablePath navigablePath, final ValuedModelPart modelPart, final String tableExpression, final boolean resolve) {
        return this.getTableReference(navigablePath, tableExpression, resolve);
    }
    
    default static {
        if (ColumnReferenceQualifier$1.$assertionsDisabled) {}
    }
}
