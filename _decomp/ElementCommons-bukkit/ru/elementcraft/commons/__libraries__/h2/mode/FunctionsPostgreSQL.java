// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.User;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.engine.RightOwner;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import java.util.StringJoiner;
import ru.elementcraft.commons.__libraries__.h2.engine.Constants;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.server.pg.PgServer;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.function.CurrentGeneralValueSpecification;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.HashMap;

public final class FunctionsPostgreSQL extends ModeFunction
{
    private static final int CURRENT_DATABASE = 3001;
    private static final int CURRTID2 = 3002;
    private static final int FORMAT_TYPE = 3003;
    private static final int HAS_DATABASE_PRIVILEGE = 3004;
    private static final int HAS_SCHEMA_PRIVILEGE = 3005;
    private static final int HAS_TABLE_PRIVILEGE = 3006;
    private static final int LASTVAL = 3007;
    private static final int VERSION = 3008;
    private static final int OBJ_DESCRIPTION = 3009;
    private static final int PG_ENCODING_TO_CHAR = 3010;
    private static final int PG_GET_EXPR = 3011;
    private static final int PG_GET_INDEXDEF = 3012;
    private static final int PG_GET_USERBYID = 3013;
    private static final int PG_POSTMASTER_START_TIME = 3014;
    private static final int PG_RELATION_SIZE = 3015;
    private static final int PG_TABLE_IS_VISIBLE = 3016;
    private static final int SET_CONFIG = 3017;
    private static final int ARRAY_TO_STRING = 3018;
    private static final int PG_STAT_GET_NUMSCANS = 3019;
    private static final int TO_DATE = 3020;
    private static final int TO_TIMESTAMP = 3021;
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    
    public static FunctionsPostgreSQL getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsPostgreSQL.FUNCTIONS.get(key);
        if (functionInfo != null) {
            return new FunctionsPostgreSQL(functionInfo);
        }
        return null;
    }
    
    private FunctionsPostgreSQL(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    protected void checkParameterCount(final int n) {
        int i = 0;
        int j = 0;
        switch (this.info.type) {
            case 3004:
            case 3005:
            case 3006: {
                i = 2;
                j = 3;
                break;
            }
            case 3009:
            case 3015: {
                i = 1;
                j = 2;
                break;
            }
            case 3012: {
                if (n != 1 && n != 3) {
                    throw DbException.get(7001, this.info.name, "1, 3");
                }
                return;
            }
            case 3011:
            case 3018: {
                i = 2;
                j = 3;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
        if (n < i || n > j) {
            throw DbException.get(7001, this.info.name, i + ".." + j);
        }
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        switch (this.info.type) {
            case 3001: {
                return new CurrentGeneralValueSpecification(0).optimize(sessionLocal);
            }
            default: {
                final boolean optimizeArguments = this.optimizeArguments(sessionLocal);
                this.type = TypeInfo.getTypeInfo(this.info.returnDataType);
                if (optimizeArguments) {
                    return ValueExpression.get(this.getValue(sessionLocal));
                }
                return this;
            }
        }
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value[] argumentsValues = this.getArgumentsValues(sessionLocal, this.args);
        if (argumentsValues == null) {
            return ValueNull.INSTANCE;
        }
        final Value nullOrValue = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 0);
        final Value nullOrValue2 = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 1);
        final Value nullOrValue3 = ModeFunction.getNullOrValue(sessionLocal, this.args, argumentsValues, 2);
        Value value = null;
        switch (this.info.type) {
            case 3002: {
                value = ValueInteger.get(1);
                break;
            }
            case 3003: {
                value = ((nullOrValue != ValueNull.INSTANCE) ? ValueVarchar.get(PgServer.formatType(nullOrValue.getInt())) : ValueNull.INSTANCE);
                break;
            }
            case 3004:
            case 3005:
            case 3006:
            case 3016: {
                value = ValueBoolean.TRUE;
                break;
            }
            case 3007: {
                final Value lastIdentity = sessionLocal.getLastIdentity();
                if (lastIdentity == ValueNull.INSTANCE) {
                    throw DbException.get(90148, "lastval()");
                }
                value = lastIdentity.convertToBigint(null);
                break;
            }
            case 3008: {
                value = ValueVarchar.get("PostgreSQL 8.2.23 server protocol using H2 " + Constants.FULL_VERSION);
                break;
            }
            case 3009: {
                value = ValueNull.INSTANCE;
                break;
            }
            case 3010: {
                value = ValueVarchar.get(encodingToChar(nullOrValue.getInt()));
                break;
            }
            case 3011: {
                value = ValueNull.INSTANCE;
                break;
            }
            case 3012: {
                value = getIndexdef(sessionLocal, nullOrValue.getInt(), nullOrValue2, nullOrValue3);
                break;
            }
            case 3013: {
                value = ValueVarchar.get(getUserbyid(sessionLocal, nullOrValue.getInt()));
                break;
            }
            case 3014: {
                value = sessionLocal.getDatabase().getSystemSession().getSessionStart();
                break;
            }
            case 3015: {
                value = relationSize(sessionLocal, nullOrValue);
                break;
            }
            case 3017: {
                value = nullOrValue2.convertTo(2);
                break;
            }
            case 3018: {
                if (nullOrValue == ValueNull.INSTANCE || nullOrValue2 == ValueNull.INSTANCE) {
                    value = ValueNull.INSTANCE;
                    break;
                }
                final StringJoiner stringJoiner = new StringJoiner(nullOrValue2.getString());
                if (nullOrValue.getValueType() != 40) {
                    throw DbException.getInvalidValueException("ARRAY_TO_STRING array", nullOrValue);
                }
                CharSequence string = null;
                if (nullOrValue3 != null) {
                    string = nullOrValue3.getString();
                }
                for (final Value value2 : ((ValueArray)nullOrValue).getList()) {
                    if (value2 != ValueNull.INSTANCE) {
                        stringJoiner.add(value2.getString());
                    }
                    else if (string != null) {
                        stringJoiner.add(string);
                    }
                }
                value = ValueVarchar.get(stringJoiner.toString());
                break;
            }
            case 3019: {
                value = ValueInteger.get(0);
                break;
            }
            case 3020: {
                value = ToDateParser.toDate(sessionLocal, nullOrValue.getString(), nullOrValue2.getString()).convertToDate(sessionLocal);
                break;
            }
            case 3021: {
                value = ToDateParser.toTimestampTz(sessionLocal, nullOrValue.getString(), nullOrValue2.getString());
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.info.type);
            }
        }
        return value;
    }
    
    private static String encodingToChar(final int n) {
        switch (n) {
            case 0: {
                return "SQL_ASCII";
            }
            case 6: {
                return "UTF8";
            }
            case 8: {
                return "LATIN1";
            }
            default: {
                return (n < 40) ? "UTF8" : "";
            }
        }
    }
    
    private static Value getIndexdef(final SessionLocal sessionLocal, final int n, final Value value, final Value value2) {
        final Iterator<Schema> iterator = sessionLocal.getDatabase().getAllSchemasNoMeta().iterator();
        while (iterator.hasNext()) {
            for (final Index index : iterator.next().getAllIndexes()) {
                if (index.getId() == n) {
                    if (index.getTable().isHidden()) {
                        break;
                    }
                    final int int1;
                    if (value == null || (int1 = value.getInt()) == 0) {
                        return ValueVarchar.get(index.getCreateSQL());
                    }
                    final Column[] columns;
                    if (int1 >= 1 && int1 <= (columns = index.getColumns()).length) {
                        return ValueVarchar.get(columns[int1 - 1].getName());
                    }
                    break;
                }
            }
        }
        return ValueNull.INSTANCE;
    }
    
    private static String getUserbyid(final SessionLocal sessionLocal, final int i) {
        final User user = sessionLocal.getUser();
        String s = null;
        Label_0111: {
            if (user.getId() != i) {
                if (user.isAdmin()) {
                    for (final RightOwner rightOwner : sessionLocal.getDatabase().getAllUsersAndRoles()) {
                        if (rightOwner.getId() == i) {
                            s = rightOwner.getName();
                            break Label_0111;
                        }
                    }
                }
                return "unknown (OID=" + i + ')';
            }
            s = user.getName();
        }
        if (sessionLocal.getDatabase().getSettings().databaseToLower) {
            s = StringUtils.toLowerEnglish(s);
        }
        return s;
    }
    
    private static Value relationSize(final SessionLocal sessionLocal, final Value value) {
        if (value.getValueType() == 11) {
            final int int1 = value.getInt();
            final Iterator<Schema> iterator = sessionLocal.getDatabase().getAllSchemasNoMeta().iterator();
            while (iterator.hasNext()) {
                final Iterator<Table> iterator2 = iterator.next().getAllTablesAndViews(sessionLocal).iterator();
                while (iterator2.hasNext() && int1 != iterator2.next().getId()) {}
            }
            return ValueNull.INSTANCE;
        }
        return ValueBigint.get(new Parser(sessionLocal).parseTableName(value.getString()).getDiskSpaceUsed());
    }
    
    static {
        (FUNCTIONS = new HashMap<String, FunctionInfo>(32)).put("CURRENT_DATABASE", new FunctionInfo("CURRENT_DATABASE", 3001, 0, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("CURRTID2", new FunctionInfo("CURRTID2", 3002, 2, 11, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("FORMAT_TYPE", new FunctionInfo("FORMAT_TYPE", 3003, 2, 2, false, true));
        FunctionsPostgreSQL.FUNCTIONS.put("HAS_DATABASE_PRIVILEGE", new FunctionInfo("HAS_DATABASE_PRIVILEGE", 3004, -1, 8, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("HAS_SCHEMA_PRIVILEGE", new FunctionInfo("HAS_SCHEMA_PRIVILEGE", 3005, -1, 8, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("HAS_TABLE_PRIVILEGE", new FunctionInfo("HAS_TABLE_PRIVILEGE", 3006, -1, 8, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("LASTVAL", new FunctionInfo("LASTVAL", 3007, 0, 12, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("VERSION", new FunctionInfo("VERSION", 3008, 0, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("OBJ_DESCRIPTION", new FunctionInfo("OBJ_DESCRIPTION", 3009, -1, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_ENCODING_TO_CHAR", new FunctionInfo("PG_ENCODING_TO_CHAR", 3010, 1, 2, true, true));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_GET_EXPR", new FunctionInfo("PG_GET_EXPR", 3011, -1, 2, true, true));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_GET_INDEXDEF", new FunctionInfo("PG_GET_INDEXDEF", 3012, -1, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_GET_USERBYID", new FunctionInfo("PG_GET_USERBYID", 3013, 1, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_POSTMASTER_START_TIME", new FunctionInfo("PG_POSTMASTER_START_TIME", 3014, 0, 21, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_RELATION_SIZE", new FunctionInfo("PG_RELATION_SIZE", 3015, -1, 12, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_TABLE_IS_VISIBLE", new FunctionInfo("PG_TABLE_IS_VISIBLE", 3016, 1, 8, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("SET_CONFIG", new FunctionInfo("SET_CONFIG", 3017, 3, 2, true, false));
        FunctionsPostgreSQL.FUNCTIONS.put("ARRAY_TO_STRING", new FunctionInfo("ARRAY_TO_STRING", 3018, -1, 2, false, true));
        FunctionsPostgreSQL.FUNCTIONS.put("PG_STAT_GET_NUMSCANS", new FunctionInfo("PG_STAT_GET_NUMSCANS", 3019, 1, 11, true, true));
        FunctionsPostgreSQL.FUNCTIONS.put("TO_DATE", new FunctionInfo("TO_DATE", 3020, 2, 17, true, true));
        FunctionsPostgreSQL.FUNCTIONS.put("TO_TIMESTAMP", new FunctionInfo("TO_TIMESTAMP", 3021, 2, 21, true, true));
    }
}
