// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.schema.SchemaObject;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueUuid;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import ru.elementcraft.commons.__libraries__.h2.command.Parser;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.schema.Domain;
import ru.elementcraft.commons.__libraries__.h2.schema.Sequence;
import ru.elementcraft.commons.__libraries__.h2.command.ddl.SequenceOptions;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.Typed;
import ru.elementcraft.commons.__libraries__.h2.util.HasSQL;

public final class Column implements HasSQL, Typed, ColumnTemplate
{
    public static final String ROWID = "_ROWID_";
    public static final int NOT_NULLABLE = 0;
    public static final int NULLABLE = 1;
    public static final int NULLABLE_UNKNOWN = 2;
    private TypeInfo type;
    private Table table;
    private String name;
    private int columnId;
    private boolean nullable;
    private Expression defaultExpression;
    private Expression onUpdateExpression;
    private SequenceOptions identityOptions;
    private boolean defaultOnNull;
    private Sequence sequence;
    private boolean isGeneratedAlways;
    private GeneratedColumnResolver generatedTableFilter;
    private int selectivity;
    private String comment;
    private boolean primaryKey;
    private boolean visible;
    private boolean rowId;
    private Domain domain;
    
    public static StringBuilder writeColumns(final StringBuilder sb, final Column[] array, final int n) {
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(", ");
            }
            array[i].getSQL(sb, n);
        }
        return sb;
    }
    
    public static StringBuilder writeColumns(final StringBuilder sb, final Column[] array, final String str, final String str2, final int n) {
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(str);
            }
            array[i].getSQL(sb, n).append(str2);
        }
        return sb;
    }
    
    public Column(final String name, final TypeInfo type) {
        this.nullable = true;
        this.visible = true;
        this.name = name;
        this.type = type;
    }
    
    public Column(final String name, final TypeInfo type, final Table table, final int columnId) {
        this.nullable = true;
        this.visible = true;
        this.name = name;
        this.type = type;
        this.table = table;
        this.columnId = columnId;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Column)) {
            return false;
        }
        final Column column = (Column)o;
        return this.table != null && column.table != null && this.name != null && column.name != null && this.table == column.table && this.name.equals(column.name);
    }
    
    @Override
    public int hashCode() {
        if (this.table == null || this.name == null) {
            return 0;
        }
        return this.table.getId() ^ this.name.hashCode();
    }
    
    public Column getClone() {
        final Column column = new Column(this.name, this.type);
        column.copy(this);
        return column;
    }
    
    public Value convert(final CastDataProvider castDataProvider, final Value value) {
        try {
            return value.convertTo(this.type, castDataProvider, this);
        }
        catch (final DbException dataConversionError) {
            if (dataConversionError.getErrorCode() == 22018) {
                dataConversionError = this.getDataConversionError(value, dataConversionError);
            }
            throw dataConversionError;
        }
    }
    
    public boolean isIdentity() {
        return this.sequence != null || this.identityOptions != null;
    }
    
    public boolean isGenerated() {
        return this.isGeneratedAlways && this.defaultExpression != null;
    }
    
    public boolean isGeneratedAlways() {
        return this.isGeneratedAlways;
    }
    
    public void setGeneratedExpression(final Expression defaultExpression) {
        this.isGeneratedAlways = true;
        this.defaultExpression = defaultExpression;
    }
    
    public void setTable(final Table table, final int columnId) {
        this.table = table;
        this.columnId = columnId;
    }
    
    public Table getTable() {
        return this.table;
    }
    
    @Override
    public void setDefaultExpression(final SessionLocal sessionLocal, Expression defaultExpression) {
        if (defaultExpression != null) {
            defaultExpression = defaultExpression.optimize(sessionLocal);
            if (defaultExpression.isConstant()) {
                defaultExpression = ValueExpression.get(defaultExpression.getValue(sessionLocal));
            }
        }
        this.defaultExpression = defaultExpression;
        this.isGeneratedAlways = false;
    }
    
    @Override
    public void setOnUpdateExpression(final SessionLocal sessionLocal, Expression onUpdateExpression) {
        if (onUpdateExpression != null) {
            onUpdateExpression = onUpdateExpression.optimize(sessionLocal);
            if (onUpdateExpression.isConstant()) {
                onUpdateExpression = ValueExpression.get(onUpdateExpression.getValue(sessionLocal));
            }
        }
        this.onUpdateExpression = onUpdateExpression;
    }
    
    public int getColumnId() {
        return this.columnId;
    }
    
    @Override
    public String getSQL(final int n) {
        return this.rowId ? this.name : Parser.quoteIdentifier(this.name, n);
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return this.rowId ? sb.append(this.name) : ParserUtil.quoteIdentifier(sb, this.name, n);
    }
    
    public StringBuilder getSQLWithTable(final StringBuilder sb, final int n) {
        return this.getSQL(this.table.getSQL(sb, n).append('.'), n);
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    public void setNullable(final boolean nullable) {
        this.nullable = nullable;
    }
    
    public boolean getVisible() {
        return this.visible;
    }
    
    public void setVisible(final boolean visible) {
        this.visible = visible;
    }
    
    @Override
    public Domain getDomain() {
        return this.domain;
    }
    
    @Override
    public void setDomain(final Domain domain) {
        this.domain = domain;
    }
    
    public boolean isRowId() {
        return this.rowId;
    }
    
    public void setRowId(final boolean rowId) {
        this.rowId = rowId;
    }
    
    Value validateConvertUpdateSequence(final SessionLocal sessionLocal, Value value, final Row row) {
        Label_0056: {
            if (value == null) {
                if (this.sequence != null) {
                    value = sessionLocal.getNextValueFor(this.sequence, null);
                    break Label_0056;
                }
                value = this.getDefaultOrGenerated(sessionLocal, row);
            }
            if (value == ValueNull.INSTANCE && !this.nullable) {
                throw DbException.get(23502, this.name);
            }
            try {
                value = value.convertForAssignTo(this.type, sessionLocal, this.name);
            }
            catch (final DbException dataConversionError) {
                if (dataConversionError.getErrorCode() == 22018) {
                    dataConversionError = this.getDataConversionError(value, dataConversionError);
                }
                throw dataConversionError;
            }
        }
        if (this.domain != null) {
            this.domain.checkConstraints(sessionLocal, value);
        }
        if (this.sequence != null && sessionLocal.getMode().updateSequenceOnManualIdentityInsertion) {
            this.updateSequenceIfRequired(sessionLocal, value.getLong());
        }
        return value;
    }
    
    private Value getDefaultOrGenerated(final SessionLocal sessionLocal, final Row row) {
        final Expression effectiveDefaultExpression = this.getEffectiveDefaultExpression();
        Value value;
        if (effectiveDefaultExpression == null) {
            value = ValueNull.INSTANCE;
        }
        else if (this.isGeneratedAlways) {
            synchronized (this) {
                this.generatedTableFilter.set(row);
                try {
                    value = effectiveDefaultExpression.getValue(sessionLocal);
                }
                finally {
                    this.generatedTableFilter.set(null);
                }
            }
        }
        else {
            value = effectiveDefaultExpression.getValue(sessionLocal);
        }
        return value;
    }
    
    private DbException getDataConversionError(final Value value, final DbException ex) {
        final StringBuilder append = new StringBuilder().append(value.getTraceSQL()).append(" (");
        if (this.table != null) {
            append.append(this.table.getName()).append(": ");
        }
        append.append(this.getCreateSQL()).append(')');
        return DbException.get(22018, ex, append.toString());
    }
    
    private void updateSequenceIfRequired(final SessionLocal sessionLocal, final long n) {
        if (this.sequence.getCycle() == Sequence.Cycle.EXHAUSTED) {
            return;
        }
        final long currentValue = this.sequence.getCurrentValue();
        final long increment = this.sequence.getIncrement();
        if (increment > 0L) {
            if (n < currentValue) {
                return;
            }
        }
        else if (n > currentValue) {
            return;
        }
        try {
            this.sequence.modify(n + increment, null, null, null, null, null, null);
        }
        catch (final DbException ex) {
            if (ex.getErrorCode() == 90009) {
                return;
            }
            throw ex;
        }
        this.sequence.flush(sessionLocal);
    }
    
    public void initializeSequence(final SessionLocal sessionLocal, final Schema schema, final int n, final boolean temporary) {
        if (this.identityOptions == null) {
            throw DbException.getInternalError();
        }
        String string;
        do {
            string = "SYSTEM_SEQUENCE_" + StringUtils.toUpperEnglish(ValueUuid.getNewRandom().getString().replace('-', '_'));
        } while (schema.findSequence(string) != null);
        this.identityOptions.setDataType(this.type);
        final Sequence sequence = new Sequence(sessionLocal, schema, n, string, this.identityOptions, true);
        sequence.setTemporary(temporary);
        sessionLocal.getDatabase().addSchemaObject(sessionLocal, sequence);
        this.setSequence(sequence, this.isGeneratedAlways);
    }
    
    @Override
    public void prepareExpressions(final SessionLocal sessionLocal) {
        if (this.defaultExpression != null) {
            if (this.isGeneratedAlways) {
                this.generatedTableFilter = new GeneratedColumnResolver(this.table);
                this.defaultExpression.mapColumns(this.generatedTableFilter, 0, 0);
            }
            this.defaultExpression = this.defaultExpression.optimize(sessionLocal);
        }
        if (this.onUpdateExpression != null) {
            this.onUpdateExpression = this.onUpdateExpression.optimize(sessionLocal);
        }
        if (this.domain != null) {
            this.domain.prepareExpressions(sessionLocal);
        }
    }
    
    public String getCreateSQLWithoutName() {
        return this.getCreateSQL(new StringBuilder(), false);
    }
    
    public String getCreateSQL() {
        return this.getCreateSQL(false);
    }
    
    public String getCreateSQL(final boolean b) {
        final StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            ParserUtil.quoteIdentifier(sb, this.name, 0).append(' ');
        }
        return this.getCreateSQL(sb, b);
    }
    
    private String getCreateSQL(final StringBuilder sb, final boolean b) {
        if (this.domain != null) {
            this.domain.getSQL(sb, 0);
        }
        else {
            this.type.getSQL(sb, 0);
        }
        if (!this.visible) {
            sb.append(" INVISIBLE ");
        }
        if (this.sequence != null) {
            sb.append(" GENERATED ").append(this.isGeneratedAlways ? "ALWAYS" : "BY DEFAULT").append(" AS IDENTITY");
            if (!b) {
                this.sequence.getSequenceOptionsSQL(sb.append('(')).append(')');
            }
        }
        else if (this.defaultExpression != null) {
            if (this.isGeneratedAlways) {
                this.defaultExpression.getEnclosedSQL(sb.append(" GENERATED ALWAYS AS "), 0);
            }
            else {
                this.defaultExpression.getUnenclosedSQL(sb.append(" DEFAULT "), 0);
            }
        }
        if (this.onUpdateExpression != null) {
            this.onUpdateExpression.getUnenclosedSQL(sb.append(" ON UPDATE "), 0);
        }
        if (this.defaultOnNull) {
            sb.append(" DEFAULT ON NULL");
        }
        if (b && this.sequence != null) {
            this.sequence.getSQL(sb.append(" SEQUENCE "), 0);
        }
        if (this.selectivity != 0) {
            sb.append(" SELECTIVITY ").append(this.selectivity);
        }
        if (this.comment != null) {
            StringUtils.quoteStringSQL(sb.append(" COMMENT "), this.comment);
        }
        if (!this.nullable) {
            sb.append(" NOT NULL");
        }
        return sb.toString();
    }
    
    public boolean isNullable() {
        return this.nullable;
    }
    
    @Override
    public Expression getDefaultExpression() {
        return this.defaultExpression;
    }
    
    @Override
    public Expression getEffectiveDefaultExpression() {
        if (this.sequence != null) {
            return null;
        }
        return (this.defaultExpression != null) ? this.defaultExpression : ((this.domain != null) ? this.domain.getEffectiveDefaultExpression() : null);
    }
    
    @Override
    public Expression getOnUpdateExpression() {
        return this.onUpdateExpression;
    }
    
    @Override
    public Expression getEffectiveOnUpdateExpression() {
        if (this.sequence != null || this.isGeneratedAlways) {
            return null;
        }
        return (this.onUpdateExpression != null) ? this.onUpdateExpression : ((this.domain != null) ? this.domain.getEffectiveOnUpdateExpression() : null);
    }
    
    public boolean hasIdentityOptions() {
        return this.identityOptions != null;
    }
    
    public void setIdentityOptions(final SequenceOptions identityOptions, final boolean isGeneratedAlways) {
        this.identityOptions = identityOptions;
        this.isGeneratedAlways = isGeneratedAlways;
        this.removeNonIdentityProperties();
    }
    
    private void removeNonIdentityProperties() {
        this.nullable = false;
        final Expression expression = null;
        this.defaultExpression = expression;
        this.onUpdateExpression = expression;
    }
    
    public SequenceOptions getIdentityOptions() {
        return this.identityOptions;
    }
    
    public void setDefaultOnNull(final boolean defaultOnNull) {
        this.defaultOnNull = defaultOnNull;
    }
    
    public boolean isDefaultOnNull() {
        return this.defaultOnNull;
    }
    
    public void rename(final String name) {
        this.name = name;
    }
    
    public void setSequence(final Sequence sequence, final boolean isGeneratedAlways) {
        this.sequence = sequence;
        this.isGeneratedAlways = isGeneratedAlways;
        this.identityOptions = null;
        if (sequence != null) {
            this.removeNonIdentityProperties();
            if (sequence.getDatabase().getMode().identityColumnsHaveDefaultOnNull) {
                this.defaultOnNull = true;
            }
        }
    }
    
    public Sequence getSequence() {
        return this.sequence;
    }
    
    public int getSelectivity() {
        return (this.selectivity == 0) ? 50 : this.selectivity;
    }
    
    public void setSelectivity(int selectivity) {
        selectivity = ((selectivity < 0) ? 0 : ((selectivity > 100) ? 100 : selectivity));
        this.selectivity = selectivity;
    }
    
    @Override
    public String getDefaultSQL() {
        return (this.defaultExpression == null) ? null : this.defaultExpression.getUnenclosedSQL(new StringBuilder(), 0).toString();
    }
    
    @Override
    public String getOnUpdateSQL() {
        return (this.onUpdateExpression == null) ? null : this.onUpdateExpression.getUnenclosedSQL(new StringBuilder(), 0).toString();
    }
    
    public void setComment(final String s) {
        this.comment = ((s != null && !s.isEmpty()) ? s : null);
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setPrimaryKey(final boolean primaryKey) {
        this.primaryKey = primaryKey;
    }
    
    boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (expressionVisitor.getType() == 7 && this.sequence != null) {
            expressionVisitor.getDependencies().add(this.sequence);
        }
        final Expression effectiveDefaultExpression = this.getEffectiveDefaultExpression();
        if (effectiveDefaultExpression != null && !effectiveDefaultExpression.isEverything(expressionVisitor)) {
            return false;
        }
        final Expression effectiveOnUpdateExpression = this.getEffectiveOnUpdateExpression();
        return effectiveOnUpdateExpression == null || effectiveOnUpdateExpression.isEverything(expressionVisitor);
    }
    
    public boolean isPrimaryKey() {
        return this.primaryKey;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    public boolean isWideningConversion(final Column column) {
        final TypeInfo type = column.type;
        final int valueType = this.type.getValueType();
        if (valueType != type.getValueType()) {
            return false;
        }
        final long precision = this.type.getPrecision();
        final long precision2 = type.getPrecision();
        return precision <= precision2 && (precision >= precision2 || (valueType != 1 && valueType != 5)) && this.type.getScale() == type.getScale() && Objects.equals(this.type.getExtTypeInfo(), type.getExtTypeInfo()) && (!this.nullable || column.nullable) && this.primaryKey == column.primaryKey && this.identityOptions == null && column.identityOptions == null && this.domain == column.domain && this.defaultExpression == null && column.defaultExpression == null && !this.isGeneratedAlways && !column.isGeneratedAlways && this.onUpdateExpression == null && column.onUpdateExpression == null;
    }
    
    public void copy(final Column column) {
        this.name = column.name;
        this.type = column.type;
        this.domain = column.domain;
        this.nullable = column.nullable;
        this.defaultExpression = column.defaultExpression;
        this.onUpdateExpression = column.onUpdateExpression;
        this.defaultOnNull = column.defaultOnNull;
        this.sequence = column.sequence;
        this.comment = column.comment;
        this.generatedTableFilter = column.generatedTableFilter;
        this.isGeneratedAlways = column.isGeneratedAlways;
        this.selectivity = column.selectivity;
        this.primaryKey = column.primaryKey;
        this.visible = column.visible;
    }
}
