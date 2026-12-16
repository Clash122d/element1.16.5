// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.api.DatabaseEventListener;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import java.util.Comparator;

public class MetaRecord implements Comparable<MetaRecord>
{
    static final Comparator<Prepared> CONSTRAINTS_COMPARATOR;
    private final int id;
    private final int objectType;
    private final String sql;
    
    public static void populateRowFromDBObject(final DbObject dbObject, final SearchRow searchRow) {
        searchRow.setValue(0, ValueInteger.get(dbObject.getId()));
        searchRow.setValue(1, ValueInteger.get(0));
        searchRow.setValue(2, ValueInteger.get(dbObject.getType()));
        searchRow.setValue(3, ValueVarchar.get(dbObject.getCreateSQLForMeta()));
    }
    
    public MetaRecord(final SearchRow searchRow) {
        this.id = searchRow.getValue(0).getInt();
        this.objectType = searchRow.getValue(2).getInt();
        this.sql = searchRow.getValue(3).getString();
    }
    
    void prepareAndExecute(final Database database, final SessionLocal sessionLocal, final DatabaseEventListener databaseEventListener) {
        try {
            final Prepared prepare = sessionLocal.prepare(this.sql);
            prepare.setPersistedObjectId(this.id);
            prepare.update();
        }
        catch (final DbException ex) {
            throwException(database, databaseEventListener, ex, this.sql);
        }
    }
    
    Prepared prepare(final Database database, final SessionLocal sessionLocal, final DatabaseEventListener databaseEventListener) {
        try {
            final Prepared prepare = sessionLocal.prepare(this.sql);
            prepare.setPersistedObjectId(this.id);
            return prepare;
        }
        catch (final DbException ex) {
            throwException(database, databaseEventListener, ex, this.sql);
            return null;
        }
    }
    
    static void execute(final Database database, final Prepared prepared, final DatabaseEventListener databaseEventListener, final String s) {
        try {
            prepared.update();
        }
        catch (final DbException ex) {
            throwException(database, databaseEventListener, ex, s);
        }
    }
    
    private static void throwException(final Database database, final DatabaseEventListener databaseEventListener, DbException addSQL, final String s) {
        addSQL = addSQL.addSQL(s);
        final SQLException sqlException = addSQL.getSQLException();
        database.getTrace(2).error(sqlException, s);
        if (databaseEventListener != null) {
            databaseEventListener.exceptionThrown(sqlException, s);
            return;
        }
        throw addSQL;
    }
    
    public int getId() {
        return this.id;
    }
    
    public int getObjectType() {
        return this.objectType;
    }
    
    public String getSQL() {
        return this.sql;
    }
    
    @Override
    public int compareTo(final MetaRecord metaRecord) {
        final int createOrder = this.getCreateOrder();
        final int createOrder2 = metaRecord.getCreateOrder();
        if (createOrder != createOrder2) {
            return createOrder - createOrder2;
        }
        return this.getId() - metaRecord.getId();
    }
    
    private int getCreateOrder() {
        switch (this.objectType) {
            case 6: {
                return 0;
            }
            case 2: {
                return 1;
            }
            case 10: {
                return 2;
            }
            case 9: {
                return 3;
            }
            case 12: {
                return 4;
            }
            case 3: {
                return 5;
            }
            case 11: {
                return 6;
            }
            case 0: {
                return 7;
            }
            case 1: {
                return 8;
            }
            case 5: {
                return 9;
            }
            case 4: {
                return 10;
            }
            case 15: {
                return 11;
            }
            case 7: {
                return 12;
            }
            case 8: {
                return 13;
            }
            case 14: {
                return 14;
            }
            case 13: {
                return 15;
            }
            default: {
                throw DbException.getInternalError("type=" + this.objectType);
            }
        }
    }
    
    @Override
    public String toString() {
        return "MetaRecord [id=" + this.id + ", objectType=" + this.objectType + ", sql=" + this.sql + ']';
    }
    
    static {
        CONSTRAINTS_COMPARATOR = ((prepared, prepared2) -> {
            prepared.getType();
            prepared2.getType();
            final int n;
            final boolean b = n == 6 || n == 4;
            final int n2;
            if (b == (n2 == 6 || n2 == 4)) {
                return prepared.getPersistedObjectId() - prepared2.getPersistedObjectId();
            }
            else {
                return b ? -1 : 1;
            }
        });
    }
}
