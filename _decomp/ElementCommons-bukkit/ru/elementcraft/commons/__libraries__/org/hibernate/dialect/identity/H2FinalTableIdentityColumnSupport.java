// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.identity;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.ColumnReference;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.model.ast.TableInsert;

public class H2FinalTableIdentityColumnSupport extends H2IdentityColumnSupport
{
    public static final H2FinalTableIdentityColumnSupport INSTANCE;
    
    private H2FinalTableIdentityColumnSupport() {
    }
    
    @Override
    public boolean supportsInsertSelectIdentity() {
        return true;
    }
    
    @Override
    public String appendIdentitySelectToInsert(final String identityColumnName, final String insertString) {
        return "select " + identityColumnName + " from final table ( " + insertString + " )";
    }
    
    @Deprecated
    @Override
    public void render(final TableInsert tableInsert, final Consumer<String> sqlAppender, final Consumer<ColumnReference> returnColumnHandler, final InsertValuesHandler insertValuesHandler, final SessionFactoryImplementor sessionFactory) {
        sqlAppender.accept("select ");
        final List<ColumnReference> returningColumns = tableInsert.getReturningColumns();
        for (int i = 0; i < returningColumns.size(); ++i) {
            if (i > 0) {
                sqlAppender.accept(", ");
            }
            returnColumnHandler.accept(returningColumns.get(i));
        }
        sqlAppender.accept(" from final table ( ");
        insertValuesHandler.renderInsertValues();
        sqlAppender.accept(")");
    }
    
    static {
        INSTANCE = new H2FinalTableIdentityColumnSupport();
    }
}
