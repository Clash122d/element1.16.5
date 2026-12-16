// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.j256.ormlite.stmt;

import java.util.List;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.dao.Dao;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.table.TableInfo;
import ru.elementcraft.commons.__libraries__.com.j256.ormlite.db.DatabaseType;

public class DeleteBuilder<T, ID> extends StatementBuilder<T, ID>
{
    private Long limit;
    
    public DeleteBuilder(final DatabaseType databaseType, final TableInfo<T, ID> tableInfo, final Dao<T, ID> dao) {
        super(databaseType, tableInfo, dao, StatementType.DELETE);
    }
    
    public PreparedDelete<T> prepare() throws SQLException {
        return super.prepareStatement(this.limit, false);
    }
    
    public int delete() throws SQLException {
        return this.dao.delete(this.prepare());
    }
    
    public DeleteBuilder<T, ID> limit(final Long maxRows) {
        this.limit = maxRows;
        return this;
    }
    
    @Override
    public void reset() {
        super.reset();
        this.limit = null;
    }
    
    @Override
    protected void appendStatementStart(final StringBuilder sb, final List<ArgumentHolder> argList) {
        sb.append("DELETE FROM ");
        if (this.tableInfo.getSchemaName() != null && this.tableInfo.getSchemaName().length() > 0) {
            this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getSchemaName());
            sb.append('.');
        }
        if (this.databaseType.isLimitAfterDeleteSupported()) {
            this.appendLimit(sb);
        }
        this.databaseType.appendEscapedEntityName(sb, this.tableInfo.getTableName());
        sb.append(' ');
    }
    
    @Override
    protected void appendStatementEnd(final StringBuilder sb, final List<ArgumentHolder> argList) {
        if (this.databaseType.isLimitDeleteAtEndSupported()) {
            this.appendLimit(sb);
        }
    }
    
    private void appendLimit(final StringBuilder sb) {
        if (this.limit != null) {
            this.databaseType.appendUpdateLimitValue(sb, this.limit);
        }
    }
}
