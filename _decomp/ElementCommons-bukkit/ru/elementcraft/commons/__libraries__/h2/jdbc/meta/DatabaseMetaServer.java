// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc.meta;

import ru.elementcraft.commons.__libraries__.h2.result.SimpleResult;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class DatabaseMetaServer
{
    public static ResultInterface process(final SessionLocal sessionLocal, final int i, final Value[] array) {
        final DatabaseMeta databaseMeta = sessionLocal.getDatabaseMeta();
        switch (i) {
            case 0: {
                return result(databaseMeta.defaultNullOrdering().ordinal());
            }
            case 1: {
                return result(sessionLocal, databaseMeta.getDatabaseProductVersion());
            }
            case 2: {
                return result(sessionLocal, databaseMeta.getSQLKeywords());
            }
            case 3: {
                return result(sessionLocal, databaseMeta.getNumericFunctions());
            }
            case 4: {
                return result(sessionLocal, databaseMeta.getStringFunctions());
            }
            case 5: {
                return result(sessionLocal, databaseMeta.getSystemFunctions());
            }
            case 6: {
                return result(sessionLocal, databaseMeta.getTimeDateFunctions());
            }
            case 7: {
                return result(sessionLocal, databaseMeta.getSearchStringEscape());
            }
            case 8: {
                return databaseMeta.getProcedures(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 9: {
                return databaseMeta.getProcedureColumns(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            case 10: {
                return databaseMeta.getTables(array[0].getString(), array[1].getString(), array[2].getString(), toStringArray(array[3]));
            }
            case 11: {
                return databaseMeta.getSchemas();
            }
            case 12: {
                return databaseMeta.getCatalogs();
            }
            case 13: {
                return databaseMeta.getTableTypes();
            }
            case 14: {
                return databaseMeta.getColumns(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            case 15: {
                return databaseMeta.getColumnPrivileges(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            case 16: {
                return databaseMeta.getTablePrivileges(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 17: {
                return databaseMeta.getBestRowIdentifier(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getInt(), array[4].getBoolean());
            }
            case 18: {
                return databaseMeta.getVersionColumns(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 19: {
                return databaseMeta.getPrimaryKeys(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 20: {
                return databaseMeta.getImportedKeys(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 21: {
                return databaseMeta.getExportedKeys(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 22: {
                return databaseMeta.getCrossReference(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString(), array[4].getString(), array[5].getString());
            }
            case 23: {
                return databaseMeta.getTypeInfo();
            }
            case 24: {
                return databaseMeta.getIndexInfo(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getBoolean(), array[4].getBoolean());
            }
            case 25: {
                return databaseMeta.getUDTs(array[0].getString(), array[1].getString(), array[2].getString(), toIntArray(array[3]));
            }
            case 26: {
                return databaseMeta.getSuperTypes(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 27: {
                return databaseMeta.getSuperTables(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 28: {
                return databaseMeta.getAttributes(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            case 29: {
                return result(databaseMeta.getDatabaseMajorVersion());
            }
            case 30: {
                return result(databaseMeta.getDatabaseMinorVersion());
            }
            case 31: {
                return databaseMeta.getSchemas(array[0].getString(), array[1].getString());
            }
            case 32: {
                return databaseMeta.getFunctions(array[0].getString(), array[1].getString(), array[2].getString());
            }
            case 33: {
                return databaseMeta.getFunctionColumns(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            case 34: {
                return databaseMeta.getPseudoColumns(array[0].getString(), array[1].getString(), array[2].getString(), array[3].getString());
            }
            default: {
                throw DbException.getUnsupportedException("META " + i);
            }
        }
    }
    
    private static String[] toStringArray(final Value value) {
        if (value == ValueNull.INSTANCE) {
            return null;
        }
        final Value[] list = ((ValueArray)value).getList();
        final int length = list.length;
        final String[] array = new String[length];
        for (int i = 0; i < length; ++i) {
            array[i] = list[i].getString();
        }
        return array;
    }
    
    private static int[] toIntArray(final Value value) {
        if (value == ValueNull.INSTANCE) {
            return null;
        }
        final Value[] list = ((ValueArray)value).getList();
        final int length = list.length;
        final int[] array = new int[length];
        for (int i = 0; i < length; ++i) {
            array[i] = list[i].getInt();
        }
        return array;
    }
    
    private static ResultInterface result(final int n) {
        return result(ValueInteger.get(n));
    }
    
    private static ResultInterface result(final SessionLocal sessionLocal, final String s) {
        return result(ValueVarchar.get(s, sessionLocal));
    }
    
    private static ResultInterface result(final Value value) {
        final SimpleResult simpleResult = new SimpleResult();
        simpleResult.addColumn("RESULT", value.getType());
        simpleResult.addRow(value);
        return simpleResult;
    }
    
    private DatabaseMetaServer() {
    }
}
