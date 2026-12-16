// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.engine.Setting;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import ru.elementcraft.commons.__libraries__.h2.expression.TimeZoneOperation;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.util.TimeZoneProvider;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.table.Table;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.mode.DefaultNullOrdering;
import ru.elementcraft.commons.__libraries__.h2.util.DateTimeUtils;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.security.auth.Authenticator;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticatorFactory;
import ru.elementcraft.commons.__libraries__.h2.engine.Mode;
import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class Set extends Prepared
{
    private final int type;
    private Expression expression;
    private String stringValue;
    private String[] stringValueList;
    
    public Set(final SessionLocal sessionLocal, final int type) {
        super(sessionLocal);
        this.type = type;
    }
    
    public void setString(final String stringValue) {
        this.stringValue = stringValue;
    }
    
    @Override
    public boolean isTransactional() {
        switch (this.type) {
            case 4:
            case 8:
            case 9:
            case 12:
            case 13:
            case 18:
            case 22:
            case 24:
            case 29:
            case 30:
            case 33:
            case 36:
            case 40:
            case 41:
            case 42:
            case 43:
            case 45: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public long update() {
        final Database database = this.session.getDatabase();
        final String typeName = SetTypes.getTypeName(this.type);
        Label_2671: {
            switch (this.type) {
                case 21: {
                    this.session.getUser().checkAdmin();
                    final int intValue = this.getIntValue();
                    if (intValue < 0 || intValue > 2) {
                        throw DbException.getInvalidValueException("ALLOW_LITERALS", intValue);
                    }
                    synchronized (database) {
                        database.setAllowLiterals(intValue);
                        this.addOrUpdateSetting(typeName, null, intValue);
                    }
                    break;
                }
                case 7: {
                    this.session.getUser().checkAdmin();
                    final int intValue2 = this.getIntValue();
                    if (intValue2 < 0) {
                        throw DbException.getInvalidValueException("CACHE_SIZE", intValue2);
                    }
                    synchronized (database) {
                        database.setCacheSize(intValue2);
                        this.addOrUpdateSetting(typeName, null, intValue2);
                    }
                    break;
                }
                case 12: {
                    if ("TRUE".equals(this.stringValue)) {
                        break;
                    }
                    final String quoteStringSQL = StringUtils.quoteStringSQL(this.stringValue);
                    if (!quoteStringSQL.equals(database.getCluster())) {
                        if (!quoteStringSQL.equals("''")) {
                            this.session.getUser().checkAdmin();
                        }
                        database.setCluster(quoteStringSQL);
                        final SessionLocal systemSession = database.getSystemSession();
                        synchronized (systemSession) {
                            synchronized (database) {
                                this.addOrUpdateSetting(systemSession, typeName, quoteStringSQL, 0);
                                systemSession.commit(true);
                            }
                        }
                        break;
                    }
                    break;
                }
                case 11: {
                    this.session.getUser().checkAdmin();
                    final StringBuilder sb = new StringBuilder(this.stringValue);
                    CompareMode compareMode;
                    if (this.stringValue.equals("OFF")) {
                        compareMode = CompareMode.getInstance(null, 0);
                    }
                    else {
                        final int intValue3 = this.getIntValue();
                        sb.append(" STRENGTH ");
                        if (intValue3 == 3) {
                            sb.append("IDENTICAL");
                        }
                        else if (intValue3 == 0) {
                            sb.append("PRIMARY");
                        }
                        else if (intValue3 == 1) {
                            sb.append("SECONDARY");
                        }
                        else if (intValue3 == 2) {
                            sb.append("TERTIARY");
                        }
                        compareMode = CompareMode.getInstance(this.stringValue, intValue3);
                    }
                    synchronized (database) {
                        if (!database.getCompareMode().equals(compareMode)) {
                            final Table firstUserTable = database.getFirstUserTable();
                            if (firstUserTable != null) {
                                throw DbException.get(90089, firstUserTable.getTraceSQL());
                            }
                            this.addOrUpdateSetting(typeName, sb.toString(), 0);
                            database.setCompareMode(compareMode);
                        }
                    }
                    break;
                }
                case 28: {
                    this.session.getUser().checkAdmin();
                    if (database.isStarting()) {
                        final int intValue4 = this.getIntValue();
                        synchronized (database) {
                            this.addOrUpdateSetting(typeName, null, intValue4);
                        }
                        break;
                    }
                    break;
                }
                case 14: {
                    this.session.getUser().checkAdmin();
                    database.setEventListenerClass(this.stringValue);
                    break;
                }
                case 17: {
                    this.session.getUser().checkAdmin();
                    final int intValue5 = this.getIntValue();
                    if (intValue5 != -1) {
                        if (intValue5 < 0) {
                            throw DbException.getInvalidValueException("DB_CLOSE_DELAY", intValue5);
                        }
                    }
                    synchronized (database) {
                        database.setCloseDelay(intValue5);
                        this.addOrUpdateSetting(typeName, null, intValue5);
                    }
                    break;
                }
                case 5: {
                    this.session.getUser().checkAdmin();
                    final int intValue6 = this.getIntValue();
                    if (intValue6 < 0) {
                        throw DbException.getInvalidValueException("DEFAULT_LOCK_TIMEOUT", intValue6);
                    }
                    synchronized (database) {
                        this.addOrUpdateSetting(typeName, null, intValue6);
                    }
                    break;
                }
                case 6: {
                    this.session.getUser().checkAdmin();
                    final int intValue7 = this.getIntValue();
                    synchronized (database) {
                        database.setDefaultTableType(intValue7);
                        this.addOrUpdateSetting(typeName, null, intValue7);
                    }
                    break;
                }
                case 27: {
                    this.session.getUser().checkAdmin();
                    final int intValue8 = this.getIntValue();
                    switch (intValue8) {
                        case 0: {
                            if (!database.unsetExclusiveSession(this.session)) {
                                throw DbException.get(90135);
                            }
                            break Label_2671;
                        }
                        case 1: {
                            if (!database.setExclusiveSession(this.session, false)) {
                                throw DbException.get(90135);
                            }
                            break Label_2671;
                        }
                        case 2: {
                            if (!database.setExclusiveSession(this.session, true)) {
                                throw DbException.get(90135);
                            }
                            break Label_2671;
                        }
                        default: {
                            throw DbException.getInvalidValueException("EXCLUSIVE", intValue8);
                        }
                    }
                    break;
                }
                case 32: {
                    this.session.getUser().checkAdmin();
                    synchronized (database) {
                        final Table firstUserTable2 = database.getFirstUserTable();
                        if (firstUserTable2 != null) {
                            throw DbException.get(90141, firstUserTable2.getTraceSQL());
                        }
                        database.setJavaObjectSerializerName(this.stringValue);
                        this.addOrUpdateSetting(typeName, this.stringValue, 0);
                    }
                    break;
                }
                case 0: {
                    this.session.getUser().checkAdmin();
                    final int intValue9 = this.getIntValue();
                    synchronized (database) {
                        database.setIgnoreCase(intValue9 == 1);
                        this.addOrUpdateSetting(typeName, null, intValue9);
                    }
                    break;
                }
                case 16: {
                    this.session.getUser().checkAdmin();
                    final int intValue10 = this.getIntValue();
                    synchronized (database) {
                        database.setLockMode(intValue10);
                        this.addOrUpdateSetting(typeName, null, intValue10);
                    }
                    break;
                }
                case 4: {
                    final int intValue11 = this.getIntValue();
                    if (intValue11 < 0) {
                        throw DbException.getInvalidValueException("LOCK_TIMEOUT", intValue11);
                    }
                    this.session.setLockTimeout(intValue11);
                    break;
                }
                case 20: {
                    this.session.getUser().checkAdmin();
                    final int intValue12 = this.getIntValue();
                    if (intValue12 < 0) {
                        throw DbException.getInvalidValueException("MAX_LENGTH_INPLACE_LOB", intValue12);
                    }
                    synchronized (database) {
                        database.setMaxLengthInplaceLob(intValue12);
                        this.addOrUpdateSetting(typeName, null, intValue12);
                    }
                    break;
                }
                case 1: {
                    this.session.getUser().checkAdmin();
                    final int intValue13 = this.getIntValue();
                    if (intValue13 < 0) {
                        throw DbException.getInvalidValueException("MAX_LOG_SIZE", intValue13);
                    }
                    break;
                }
                case 15: {
                    this.session.getUser().checkAdmin();
                    final int intValue14 = this.getIntValue();
                    if (intValue14 < 0) {
                        throw DbException.getInvalidValueException("MAX_MEMORY_ROWS", intValue14);
                    }
                    synchronized (database) {
                        database.setMaxMemoryRows(intValue14);
                        this.addOrUpdateSetting(typeName, null, intValue14);
                    }
                    break;
                }
                case 19: {
                    this.session.getUser().checkAdmin();
                    final int intValue15 = this.getIntValue();
                    if (intValue15 < 0) {
                        throw DbException.getInvalidValueException("MAX_MEMORY_UNDO", intValue15);
                    }
                    synchronized (database) {
                        this.addOrUpdateSetting(typeName, null, intValue15);
                    }
                    break;
                }
                case 26: {
                    this.session.getUser().checkAdmin();
                    final int intValue16 = this.getIntValue();
                    if (intValue16 < 0) {
                        throw DbException.getInvalidValueException("MAX_OPERATION_MEMORY", intValue16);
                    }
                    database.setMaxOperationMemory(intValue16);
                    break;
                }
                case 2: {
                    final Mode instance = Mode.getInstance(this.stringValue);
                    if (instance == null) {
                        throw DbException.get(90088, this.stringValue);
                    }
                    if (database.getMode() != instance) {
                        this.session.getUser().checkAdmin();
                        database.setMode(instance);
                        break;
                    }
                    break;
                }
                case 23: {
                    this.session.getUser().checkAdmin();
                    database.setOptimizeReuseResults(this.getIntValue() != 0);
                    break;
                }
                case 30: {
                    final int intValue17 = this.getIntValue();
                    if (intValue17 < 0) {
                        throw DbException.getInvalidValueException("QUERY_TIMEOUT", intValue17);
                    }
                    this.session.setQueryTimeout(intValue17);
                    break;
                }
                case 31: {
                    DbException.getUnsupportedException("MV_STORE + SET REDO_LOG_BINARY");
                    break;
                }
                case 25: {
                    this.session.getUser().checkAdmin();
                    final int intValue18 = this.getIntValue();
                    if (intValue18 < 0 || intValue18 > 1) {
                        throw DbException.getInvalidValueException("REFERENTIAL_INTEGRITY", intValue18);
                    }
                    database.setReferentialIntegrity(intValue18 == 1);
                    break;
                }
                case 34: {
                    this.session.getUser().checkAdmin();
                    final int intValue19 = this.getIntValue();
                    if (intValue19 < 0 || intValue19 > 1) {
                        throw DbException.getInvalidValueException("QUERY_STATISTICS", intValue19);
                    }
                    database.setQueryStatistics(intValue19 == 1);
                    break;
                }
                case 35: {
                    this.session.getUser().checkAdmin();
                    final int intValue20 = this.getIntValue();
                    if (intValue20 < 1) {
                        throw DbException.getInvalidValueException("QUERY_STATISTICS_MAX_ENTRIES", intValue20);
                    }
                    database.setQueryStatisticsMaxEntries(intValue20);
                    break;
                }
                case 22: {
                    this.session.setCurrentSchema(database.getSchema(this.expression.optimize(this.session).getValue(this.session).getString()));
                    break;
                }
                case 24: {
                    this.session.setSchemaSearchPath(this.stringValueList);
                    break;
                }
                case 40: {
                    final String shortName = database.getShortName();
                    final String string = this.expression.optimize(this.session).getValue(this.session).getString();
                    if (string == null || (!database.equalsIdentifiers(shortName, string) && !database.equalsIdentifiers(shortName, string.trim()))) {
                        throw DbException.get(90013, this.stringValue);
                    }
                    break;
                }
                case 9: {
                    this.session.getUser().checkAdmin();
                    if (this.getPersistedObjectId() == 0) {
                        database.getTraceSystem().setLevelFile(this.getIntValue());
                        break;
                    }
                    break;
                }
                case 8: {
                    this.session.getUser().checkAdmin();
                    if (this.getPersistedObjectId() == 0) {
                        database.getTraceSystem().setLevelSystemOut(this.getIntValue());
                        break;
                    }
                    break;
                }
                case 10: {
                    this.session.getUser().checkAdmin();
                    final int intValue21 = this.getIntValue();
                    if (intValue21 < 0) {
                        throw DbException.getInvalidValueException("TRACE_MAX_FILE_SIZE", intValue21);
                    }
                    final int maxFileSize = intValue21 * 1048576;
                    synchronized (database) {
                        database.getTraceSystem().setMaxFileSize(maxFileSize);
                        this.addOrUpdateSetting(typeName, null, intValue21);
                    }
                    break;
                }
                case 18: {
                    final int intValue22 = this.getIntValue();
                    if (intValue22 < 0) {
                        throw DbException.getInvalidValueException("THROTTLE", intValue22);
                    }
                    this.session.setThrottle(intValue22);
                    break;
                }
                case 29: {
                    this.session.setVariable(this.stringValue, this.expression.optimize(this.session).getValue(this.session));
                    break;
                }
                case 13: {
                    this.session.getUser().checkAdmin();
                    final int intValue23 = this.getIntValue();
                    if (intValue23 < 0) {
                        throw DbException.getInvalidValueException("WRITE_DELAY", intValue23);
                    }
                    synchronized (database) {
                        database.setWriteDelay(intValue23);
                        this.addOrUpdateSetting(typeName, null, intValue23);
                    }
                    break;
                }
                case 33: {
                    this.session.getUser().checkAdmin();
                    final int intValue24 = this.getIntValue();
                    if (intValue24 < 0) {
                        throw DbException.getInvalidValueException("RETENTION_TIME", intValue24);
                    }
                    synchronized (database) {
                        database.setRetentionTime(intValue24);
                        this.addOrUpdateSetting(typeName, null, intValue24);
                    }
                    break;
                }
                case 36: {
                    final int intValue25 = this.getIntValue();
                    if (intValue25 != 0 && intValue25 != 1) {
                        throw DbException.getInvalidValueException("LAZY_QUERY_EXECUTION", intValue25);
                    }
                    this.session.setLazyQueryExecution(intValue25 == 1);
                    break;
                }
                case 37: {
                    this.session.getUser().checkAdmin();
                    final int intValue26 = this.getIntValue();
                    if (intValue26 != 0 && intValue26 != 1) {
                        throw DbException.getInvalidValueException("BUILTIN_ALIAS_OVERRIDE", intValue26);
                    }
                    database.setAllowBuiltinAliasOverride(intValue26 == 1);
                    break;
                }
                case 38: {
                    this.session.getUser().checkAdmin();
                    final boolean booleanValue = this.expression.optimize(this.session).getBooleanValue(this.session);
                    try {
                        synchronized (database) {
                            if (booleanValue) {
                                database.setAuthenticator(AuthenticatorFactory.createAuthenticator());
                            }
                            else {
                                database.setAuthenticator(null);
                            }
                            this.addOrUpdateSetting(typeName, booleanValue ? "TRUE" : "FALSE", 0);
                        }
                    }
                    catch (final Exception ex) {
                        if (!database.isStarting()) {
                            throw DbException.convert(ex);
                        }
                        database.getTrace(2).error(ex, "{0}: failed to set authenticator during database start ", this.expression.toString());
                    }
                    break;
                }
                case 39: {
                    this.session.getUser().checkAdmin();
                    final int intValue27 = this.getIntValue();
                    synchronized (database) {
                        database.setIgnoreCatalogs(intValue27 == 1);
                        this.addOrUpdateSetting(typeName, null, intValue27);
                    }
                    break;
                }
                case 41: {
                    this.session.setNonKeywords(Parser.parseNonKeywords(this.stringValueList));
                    break;
                }
                case 42: {
                    this.session.setTimeZone((this.expression == null) ? DateTimeUtils.getTimeZone() : parseTimeZone(this.expression.getValue(this.session)));
                    break;
                }
                case 43: {
                    this.session.setVariableBinary(this.expression.getBooleanValue(this.session));
                    break;
                }
                case 44: {
                    DefaultNullOrdering value;
                    try {
                        value = DefaultNullOrdering.valueOf(StringUtils.toUpperEnglish(this.stringValue));
                    }
                    catch (final RuntimeException ex2) {
                        throw DbException.getInvalidValueException("DEFAULT_NULL_ORDERING", this.stringValue);
                    }
                    if (database.getDefaultNullOrdering() != value) {
                        this.session.getUser().checkAdmin();
                        database.setDefaultNullOrdering(value);
                        break;
                    }
                    break;
                }
                case 45: {
                    this.session.setTruncateLargeLength(this.expression.getBooleanValue(this.session));
                    break;
                }
                default: {
                    throw DbException.getInternalError("type=" + this.type);
                }
            }
        }
        database.getNextModificationDataId();
        database.getNextModificationMetaId();
        return 0L;
    }
    
    private static TimeZoneProvider parseTimeZone(final Value value) {
        if (DataType.isCharacterStringType(value.getValueType())) {
            TimeZoneProvider ofId;
            try {
                ofId = TimeZoneProvider.ofId(value.getString());
            }
            catch (final IllegalArgumentException ex) {
                throw DbException.getInvalidValueException("TIME ZONE", value.getTraceSQL());
            }
            return ofId;
        }
        if (value == ValueNull.INSTANCE) {
            throw DbException.getInvalidValueException("TIME ZONE", value);
        }
        return TimeZoneProvider.ofOffset(TimeZoneOperation.parseInterval(value));
    }
    
    private int getIntValue() {
        this.expression = this.expression.optimize(this.session);
        return this.expression.getValue(this.session).getInt();
    }
    
    public void setInt(final int n) {
        this.expression = ValueExpression.get(ValueInteger.get(n));
    }
    
    public void setExpression(final Expression expression) {
        this.expression = expression;
    }
    
    private void addOrUpdateSetting(final String s, final String s2, final int n) {
        this.addOrUpdateSetting(this.session, s, s2, n);
    }
    
    private void addOrUpdateSetting(final SessionLocal sessionLocal, final String s, final String s2, final int intValue) {
        final Database database = sessionLocal.getDatabase();
        assert Thread.holdsLock(database);
        if (database.isReadOnly()) {
            return;
        }
        Setting setting = database.findSetting(s);
        boolean b = false;
        if (setting == null) {
            b = true;
            setting = new Setting(database, this.getObjectId(), s);
        }
        if (s2 != null) {
            if (!b && setting.getStringValue().equals(s2)) {
                return;
            }
            setting.setStringValue(s2);
        }
        else {
            if (!b && setting.getIntValue() == intValue) {
                return;
            }
            setting.setIntValue(intValue);
        }
        if (b) {
            database.addDatabaseObject(sessionLocal, setting);
        }
        else {
            database.updateMeta(sessionLocal, setting);
        }
    }
    
    @Override
    public boolean needRecompile() {
        return false;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return null;
    }
    
    public void setStringArray(final String[] stringValueList) {
        this.stringValueList = stringValueList;
    }
    
    @Override
    public int getType() {
        return 67;
    }
}
