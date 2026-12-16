// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mode;

import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestamp;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueTimestampTimeZone;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.HashMap;

public final class FunctionsMySQL extends ModeFunction
{
    private static final int UNIX_TIMESTAMP = 1001;
    private static final int FROM_UNIXTIME = 1002;
    private static final int DATE = 1003;
    private static final int LAST_INSERT_ID = 1004;
    private static final HashMap<String, FunctionInfo> FUNCTIONS;
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String[] FORMAT_REPLACE;
    
    public static int unixTimestamp(final SessionLocal sessionLocal, final Value value) {
        long epochSecondsFromLocal;
        if (value instanceof ValueTimestampTimeZone) {
            final ValueTimestampTimeZone valueTimestampTimeZone = (ValueTimestampTimeZone)value;
            epochSecondsFromLocal = DateTimeUtils.absoluteDayFromDateValue(valueTimestampTimeZone.getDateValue()) * 86400L + valueTimestampTimeZone.getTimeNanos() / 1000000000L - valueTimestampTimeZone.getTimeZoneOffsetSeconds();
        }
        else {
            final ValueTimestamp valueTimestamp = (ValueTimestamp)value.convertTo(TypeInfo.TYPE_TIMESTAMP, sessionLocal);
            epochSecondsFromLocal = sessionLocal.currentTimeZone().getEpochSecondsFromLocal(valueTimestamp.getDateValue(), valueTimestamp.getTimeNanos());
        }
        return (int)epochSecondsFromLocal;
    }
    
    public static String fromUnixTime(final int n) {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.ENGLISH).format(new Date(n * 1000L));
    }
    
    public static String fromUnixTime(final int n, String convertToSimpleDateFormat) {
        convertToSimpleDateFormat = convertToSimpleDateFormat(convertToSimpleDateFormat);
        return new SimpleDateFormat(convertToSimpleDateFormat, Locale.ENGLISH).format(new Date(n * 1000L));
    }
    
    private static String convertToSimpleDateFormat(String replaceAll) {
        final String[] format_REPLACE = FunctionsMySQL.FORMAT_REPLACE;
        for (int i = 0; i < format_REPLACE.length; i += 2) {
            replaceAll = StringUtils.replaceAll(replaceAll, format_REPLACE[i], format_REPLACE[i + 1]);
        }
        return replaceAll;
    }
    
    public static FunctionsMySQL getFunction(final String key) {
        final FunctionInfo functionInfo = FunctionsMySQL.FUNCTIONS.get(key);
        return (functionInfo != null) ? new FunctionsMySQL(functionInfo) : null;
    }
    
    FunctionsMySQL(final FunctionInfo functionInfo) {
        super(functionInfo);
    }
    
    protected void checkParameterCount(final int n) {
        int i = 0;
        int j = 0;
        switch (this.info.type) {
            case 1001: {
                i = 0;
                j = 1;
                break;
            }
            case 1002: {
                i = 1;
                j = 2;
                break;
            }
            case 1003: {
                i = 1;
                j = 1;
                break;
            }
            case 1004: {
                i = 0;
                j = 1;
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
        final boolean optimizeArguments = this.optimizeArguments(sessionLocal);
        this.type = TypeInfo.getTypeInfo(this.info.returnDataType);
        if (optimizeArguments) {
            return ValueExpression.get(this.getValue(sessionLocal));
        }
        return this;
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        final Value[] array = new Value[this.args.length];
        Value value = ModeFunction.getNullOrValue(sessionLocal, this.args, array, 0);
        final Value nullOrValue = ModeFunction.getNullOrValue(sessionLocal, this.args, array, 1);
        Value value2 = null;
        Label_0318: {
            switch (this.info.type) {
                case 1001: {
                    value2 = ValueInteger.get(unixTimestamp(sessionLocal, (value == null) ? sessionLocal.currentTimestamp() : value));
                    break;
                }
                case 1002: {
                    value2 = ValueVarchar.get((nullOrValue == null) ? fromUnixTime(value.getInt()) : fromUnixTime(value.getInt(), nullOrValue.getString()));
                    break;
                }
                case 1003: {
                    switch (value.getValueType()) {
                        case 0:
                        case 17: {
                            value2 = value;
                            break Label_0318;
                        }
                        default: {
                            try {
                                value = value.convertTo(TypeInfo.TYPE_TIMESTAMP, sessionLocal);
                            }
                            catch (final DbException ex) {
                                value2 = ValueNull.INSTANCE;
                                break Label_0318;
                            }
                        }
                        case 20:
                        case 21: {
                            value2 = value.convertToDate(sessionLocal);
                            break Label_0318;
                        }
                    }
                    break;
                }
                case 1004: {
                    if (this.args.length == 0) {
                        final Value lastIdentity = sessionLocal.getLastIdentity();
                        if (lastIdentity == ValueNull.INSTANCE) {
                            value2 = ValueBigint.get(0L);
                            break;
                        }
                        value2 = lastIdentity.convertToBigint(null);
                        break;
                    }
                    else {
                        value2 = value;
                        if (value2 == ValueNull.INSTANCE) {
                            sessionLocal.setLastIdentity(ValueNull.INSTANCE);
                            break;
                        }
                        sessionLocal.setLastIdentity(value2 = value2.convertToBigint(null));
                        break;
                    }
                    break;
                }
                default: {
                    throw DbException.getInternalError("type=" + this.info.type);
                }
            }
        }
        return value2;
    }
    
    static {
        (FUNCTIONS = new HashMap<String, FunctionInfo>()).put("UNIX_TIMESTAMP", new FunctionInfo("UNIX_TIMESTAMP", 1001, -1, 11, false, false));
        FunctionsMySQL.FUNCTIONS.put("FROM_UNIXTIME", new FunctionInfo("FROM_UNIXTIME", 1002, -1, 2, false, true));
        FunctionsMySQL.FUNCTIONS.put("DATE", new FunctionInfo("DATE", 1003, 1, 17, false, true));
        FunctionsMySQL.FUNCTIONS.put("LAST_INSERT_ID", new FunctionInfo("LAST_INSERT_ID", 1004, -1, 12, false, false));
        FORMAT_REPLACE = new String[] { "%a", "EEE", "%b", "MMM", "%c", "MM", "%d", "dd", "%e", "d", "%H", "HH", "%h", "hh", "%I", "hh", "%i", "mm", "%j", "DDD", "%k", "H", "%l", "h", "%M", "MMMM", "%m", "MM", "%p", "a", "%r", "hh:mm:ss a", "%S", "ss", "%s", "ss", "%T", "HH:mm:ss", "%W", "EEEE", "%w", "F", "%Y", "yyyy", "%y", "yy", "%%", "%" };
    }
}
