// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.index;

import ru.elementcraft.commons.__libraries__.h2.engine.Session;
import ru.elementcraft.commons.__libraries__.h2.value.ValueToObjectConverter2;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.h2.table.TableLink;

public class LinkedCursor implements Cursor
{
    private final TableLink tableLink;
    private final PreparedStatement prep;
    private final String sql;
    private final SessionLocal session;
    private final ResultSet rs;
    private Row current;
    
    LinkedCursor(final TableLink tableLink, final ResultSet rs, final SessionLocal session, final String sql, final PreparedStatement prep) {
        this.session = session;
        this.tableLink = tableLink;
        this.rs = rs;
        this.sql = sql;
        this.prep = prep;
    }
    
    @Override
    public Row get() {
        return this.current;
    }
    
    @Override
    public SearchRow getSearchRow() {
        return this.current;
    }
    
    @Override
    public boolean next() {
        try {
            if (!this.rs.next()) {
                this.rs.close();
                this.tableLink.reusePreparedStatement(this.prep, this.sql);
                this.current = null;
                return false;
            }
        }
        catch (final SQLException ex) {
            throw DbException.convert(ex);
        }
        this.current = this.tableLink.getTemplateRow();
        for (int i = 0; i < this.current.getColumnCount(); ++i) {
            this.current.setValue(i, ValueToObjectConverter2.readValue(this.session, this.rs, i + 1, this.tableLink.getColumn(i).getType().getValueType()));
        }
        return true;
    }
    
    @Override
    public boolean previous() {
        throw DbException.getInternalError(this.toString());
    }
}
