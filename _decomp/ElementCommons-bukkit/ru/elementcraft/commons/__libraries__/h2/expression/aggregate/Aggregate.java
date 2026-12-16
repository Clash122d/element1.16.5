// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.CompareMode;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionVisitor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.expression.function.JsonConstructorFunction;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.Window;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.expression.function.BitFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoRow;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.analysis.DataAnalysisOperation;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import java.util.TreeMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.ValueDouble;
import ru.elementcraft.commons.__libraries__.h2.value.ValueInteger;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.h2.util.json.JsonConstructorUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ValueJson;
import java.io.ByteArrayOutputStream;
import ru.elementcraft.commons.__libraries__.h2.engine.CastDataProvider;
import ru.elementcraft.commons.__libraries__.h2.value.ValueArray;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVSpatialIndex;
import java.math.BigDecimal;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBigint;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.ValueRow;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.command.query.Select;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.command.query.QueryOrderBy;
import java.util.ArrayList;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionWithFlags;

public class Aggregate extends AbstractAggregate implements ExpressionWithFlags
{
    private static final int ADDITIONAL_SUM_PRECISION = 10;
    private static final int ADDITIONAL_AVG_SCALE = 10;
    private static final HashMap<String, AggregateType> AGGREGATES;
    private final AggregateType aggregateType;
    private ArrayList<QueryOrderBy> orderByList;
    private SortOrder orderBySort;
    private Object extraArguments;
    private int flags;
    
    public Aggregate(final AggregateType aggregateType, final Expression[] array, final Select select, final boolean b) {
        super(select, array, b);
        if (b && aggregateType == AggregateType.COUNT_ALL) {
            throw DbException.getInternalError();
        }
        this.aggregateType = aggregateType;
    }
    
    private static void addAggregate(final String key, final AggregateType value) {
        Aggregate.AGGREGATES.put(key, value);
    }
    
    public static AggregateType getAggregateType(final String key) {
        return Aggregate.AGGREGATES.get(key);
    }
    
    public void setOrderByList(final ArrayList<QueryOrderBy> orderByList) {
        this.orderByList = orderByList;
    }
    
    public AggregateType getAggregateType() {
        return this.aggregateType;
    }
    
    public void setExtraArguments(final Object extraArguments) {
        this.extraArguments = extraArguments;
    }
    
    public Object getExtraArguments() {
        return this.extraArguments;
    }
    
    @Override
    public void setFlags(final int flags) {
        this.flags = flags;
    }
    
    @Override
    public int getFlags() {
        return this.flags;
    }
    
    private void sortWithOrderBy(final Value[] a) {
        Arrays.sort(a, (this.orderBySort != null) ? ((value, value2) -> sortOrder.compare(((ValueRow)value).getList(), ((ValueRow)value2).getList())) : this.select.getSession().getDatabase().getCompareMode());
    }
    
    @Override
    protected void updateAggregate(final SessionLocal sessionLocal, final Object o) {
        this.updateData(sessionLocal, (AggregateData)o, (this.args.length == 0) ? null : this.args[0].getValue(sessionLocal), null);
    }
    
    private void updateData(final SessionLocal sessionLocal, final AggregateData aggregateData, Value sharedArgument, final Value[] array) {
        switch (this.aggregateType) {
            case COVAR_POP:
            case COVAR_SAMP:
            case CORR:
            case REGR_SLOPE:
            case REGR_INTERCEPT:
            case REGR_R2:
            case REGR_SXY: {
                final Value secondValue;
                if (sharedArgument == ValueNull.INSTANCE || (secondValue = this.getSecondValue(sessionLocal, array)) == ValueNull.INSTANCE) {
                    return;
                }
                ((AggregateDataBinarySet)aggregateData).add(sessionLocal, sharedArgument, secondValue);
                return;
            }
            case REGR_COUNT:
            case REGR_AVGY:
            case REGR_SYY: {
                if (sharedArgument == ValueNull.INSTANCE || this.getSecondValue(sessionLocal, array) == ValueNull.INSTANCE) {
                    return;
                }
                break;
            }
            case REGR_AVGX:
            case REGR_SXX: {
                if (sharedArgument == ValueNull.INSTANCE || (sharedArgument = this.getSecondValue(sessionLocal, array)) == ValueNull.INSTANCE) {
                    return;
                }
                break;
            }
            case LISTAGG: {
                if (sharedArgument == ValueNull.INSTANCE) {
                    return;
                }
                sharedArgument = this.updateCollecting(sessionLocal, sharedArgument.convertTo(TypeInfo.TYPE_VARCHAR), array);
                break;
            }
            case ARRAY_AGG: {
                sharedArgument = this.updateCollecting(sessionLocal, sharedArgument, array);
                break;
            }
            case RANK:
            case DENSE_RANK:
            case PERCENT_RANK:
            case CUME_DIST: {
                final int length = this.args.length;
                final Value[] array2 = new Value[length];
                for (int i = 0; i < length; ++i) {
                    array2[i] = ((array != null) ? array[i] : this.args[i].getValue(sessionLocal));
                }
                ((AggregateDataCollecting)aggregateData).setSharedArgument(ValueRow.get(array2));
                final Value[] array3 = new Value[length];
                for (int j = 0; j < length; ++j) {
                    array3[j] = ((array != null) ? array[length + j] : this.orderByList.get(j).expression.getValue(sessionLocal));
                }
                sharedArgument = ValueRow.get(array3);
                break;
            }
            case PERCENTILE_CONT:
            case PERCENTILE_DISC: {
                ((AggregateDataCollecting)aggregateData).setSharedArgument(sharedArgument);
                sharedArgument = ((array != null) ? array[1] : this.orderByList.get(0).expression.getValue(sessionLocal));
                break;
            }
            case MODE: {
                sharedArgument = ((array != null) ? array[0] : this.orderByList.get(0).expression.getValue(sessionLocal));
                break;
            }
            case JSON_ARRAYAGG: {
                sharedArgument = this.updateCollecting(sessionLocal, sharedArgument, array);
                break;
            }
            case JSON_OBJECTAGG: {
                final Value value = sharedArgument;
                final Value secondValue2 = this.getSecondValue(sessionLocal, array);
                if (value == ValueNull.INSTANCE) {
                    throw DbException.getInvalidValueException("JSON_OBJECTAGG key", "NULL");
                }
                sharedArgument = ValueRow.get(new Value[] { value, secondValue2 });
                break;
            }
        }
        aggregateData.add(sessionLocal, sharedArgument);
    }
    
    private Value getSecondValue(final SessionLocal sessionLocal, final Value[] array) {
        return (array != null) ? array[1] : this.args[1].getValue(sessionLocal);
    }
    
    @Override
    protected void updateGroupAggregates(final SessionLocal sessionLocal, final int n) {
        super.updateGroupAggregates(sessionLocal, n);
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            args[i].updateAggregate(sessionLocal, n);
        }
        if (this.orderByList != null) {
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                iterator.next().expression.updateAggregate(sessionLocal, n);
            }
        }
    }
    
    private Value updateCollecting(final SessionLocal sessionLocal, Value value, final Value[] array) {
        if (this.orderByList != null) {
            final int size = this.orderByList.size();
            final Value[] array2 = new Value[1 + size];
            array2[0] = value;
            if (array == null) {
                for (int i = 0; i < size; ++i) {
                    array2[i + 1] = this.orderByList.get(i).expression.getValue(sessionLocal);
                }
            }
            else {
                System.arraycopy(array, 1, array2, 1, size);
            }
            value = ValueRow.get(array2);
        }
        return value;
    }
    
    @Override
    protected int getNumExpressions() {
        int length = this.args.length;
        if (this.orderByList != null) {
            length += this.orderByList.size();
        }
        if (this.filterCondition != null) {
            ++length;
        }
        return length;
    }
    
    @Override
    protected void rememberExpressions(final SessionLocal sessionLocal, final Value[] array) {
        int n = 0;
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            array[n++] = args[i].getValue(sessionLocal);
        }
        if (this.orderByList != null) {
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                array[n++] = iterator.next().expression.getValue(sessionLocal);
            }
        }
        if (this.filterCondition != null) {
            array[n] = ValueBoolean.get(this.filterCondition.getBooleanValue(sessionLocal));
        }
    }
    
    @Override
    protected void updateFromExpressions(final SessionLocal sessionLocal, final Object o, final Value[] array) {
        if (this.filterCondition == null || array[this.getNumExpressions() - 1].isTrue()) {
            this.updateData(sessionLocal, (AggregateData)o, (this.args.length == 0) ? null : array[0], array);
        }
    }
    
    @Override
    protected Object createAggregateData() {
        switch (this.aggregateType) {
            case REGR_COUNT:
            case COUNT_ALL: {
                return new AggregateDataCount(true);
            }
            case COUNT: {
                if (!this.distinct) {
                    return new AggregateDataCount(false);
                }
                break;
            }
            case RANK:
            case DENSE_RANK:
            case PERCENT_RANK:
            case CUME_DIST:
            case PERCENTILE_CONT:
            case PERCENTILE_DISC:
            case MEDIAN: {
                break;
            }
            case SUM:
            case BIT_XOR_AGG:
            case BIT_XNOR_AGG: {
                if (this.distinct) {
                    break;
                }
                return new AggregateDataDefault(this.aggregateType, this.type);
            }
            case MIN:
            case MAX:
            case BIT_AND_AGG:
            case BIT_OR_AGG:
            case BIT_NAND_AGG:
            case BIT_NOR_AGG:
            case ANY:
            case EVERY: {
                return new AggregateDataDefault(this.aggregateType, this.type);
            }
            case AVG: {
                if (this.distinct) {
                    break;
                }
                return new AggregateDataAvg(this.type);
            }
            case REGR_AVGY:
            case REGR_AVGX: {
                return new AggregateDataAvg(this.type);
            }
            case STDDEV_POP:
            case STDDEV_SAMP:
            case VAR_POP:
            case VAR_SAMP: {
                if (this.distinct) {
                    break;
                }
                return new AggregateDataStdVar(this.aggregateType);
            }
            case REGR_SYY:
            case REGR_SXX: {
                return new AggregateDataStdVar(this.aggregateType);
            }
            case HISTOGRAM: {
                return new AggregateDataDistinctWithCounts(false, 10000);
            }
            case COVAR_POP:
            case COVAR_SAMP:
            case REGR_SXY: {
                return new AggregateDataCovar(this.aggregateType);
            }
            case CORR:
            case REGR_SLOPE:
            case REGR_INTERCEPT:
            case REGR_R2: {
                return new AggregateDataCorr(this.aggregateType);
            }
            case LISTAGG:
            case ARRAY_AGG: {
                return new AggregateDataCollecting(this.distinct, this.orderByList != null, AggregateDataCollecting.NullCollectionMode.USED_OR_IMPOSSIBLE);
            }
            case MODE: {
                return new AggregateDataDistinctWithCounts(true, Integer.MAX_VALUE);
            }
            case ENVELOPE: {
                return new AggregateDataEnvelope();
            }
            case JSON_ARRAYAGG: {
                return new AggregateDataCollecting(this.distinct, this.orderByList != null, ((this.flags & 0x1) != 0x0) ? AggregateDataCollecting.NullCollectionMode.EXCLUDED : AggregateDataCollecting.NullCollectionMode.USED_OR_IMPOSSIBLE);
            }
            case JSON_OBJECTAGG: {
                return new AggregateDataCollecting(this.distinct, false, AggregateDataCollecting.NullCollectionMode.USED_OR_IMPOSSIBLE);
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
        return new AggregateDataCollecting(this.distinct, false, AggregateDataCollecting.NullCollectionMode.IGNORED);
    }
    
    @Override
    public Value getValue(final SessionLocal sessionLocal) {
        return this.select.isQuickAggregateQuery() ? this.getValueQuick(sessionLocal) : super.getValue(sessionLocal);
    }
    
    private Value getValueQuick(final SessionLocal sessionLocal) {
        switch (this.aggregateType) {
            case COUNT_ALL:
            case COUNT: {
                return ValueBigint.get(this.select.getTopTableFilter().getTable().getRowCount(sessionLocal));
            }
            case MIN:
            case MAX: {
                boolean b = this.aggregateType == AggregateType.MIN;
                final Index minMaxColumnIndex = this.getMinMaxColumnIndex();
                if ((minMaxColumnIndex.getIndexColumns()[0].sortType & 0x1) != 0x0) {
                    b = !b;
                }
                final SearchRow searchRow = minMaxColumnIndex.findFirstOrLast(sessionLocal, b).getSearchRow();
                Value value;
                if (searchRow == null) {
                    value = ValueNull.INSTANCE;
                }
                else {
                    value = searchRow.getValue(minMaxColumnIndex.getColumns()[0].getColumnId());
                }
                return value;
            }
            case PERCENTILE_CONT:
            case PERCENTILE_DISC: {
                final Value value2 = this.args[0].getValue(sessionLocal);
                if (value2 == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                final BigDecimal bigDecimal = value2.getBigDecimal();
                if (bigDecimal.signum() >= 0 && bigDecimal.compareTo(BigDecimal.ONE) <= 0) {
                    return Percentile.getFromIndex(sessionLocal, this.orderByList.get(0).expression, this.type.getValueType(), this.orderByList, bigDecimal, this.aggregateType == AggregateType.PERCENTILE_CONT);
                }
                throw DbException.getInvalidValueException((this.aggregateType == AggregateType.PERCENTILE_CONT) ? "PERCENTILE_CONT argument" : "PERCENTILE_DISC argument", bigDecimal);
            }
            case MEDIAN: {
                return Percentile.getFromIndex(sessionLocal, this.args[0], this.type.getValueType(), this.orderByList, Percentile.HALF, true);
            }
            case ENVELOPE: {
                return ((MVSpatialIndex)AggregateDataEnvelope.getGeometryColumnIndex(this.args[0])).getBounds(sessionLocal);
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
    }
    
    public Value getAggregatedValue(final SessionLocal sessionLocal, final Object o) {
        AggregateData aggregateData = (AggregateData)o;
        if (aggregateData == null) {
            aggregateData = (AggregateData)this.createAggregateData();
        }
        switch (this.aggregateType) {
            case COUNT: {
                if (this.distinct) {
                    return ValueBigint.get(((AggregateDataCollecting)aggregateData).getCount());
                }
                break;
            }
            case SUM:
            case BIT_XOR_AGG:
            case BIT_XNOR_AGG: {
                if (!this.distinct) {
                    break;
                }
                final AggregateDataCollecting aggregateDataCollecting = (AggregateDataCollecting)aggregateData;
                if (aggregateDataCollecting.getCount() == 0) {
                    return ValueNull.INSTANCE;
                }
                return collect(sessionLocal, aggregateDataCollecting, new AggregateDataDefault(this.aggregateType, this.type));
            }
            case AVG: {
                if (!this.distinct) {
                    break;
                }
                final AggregateDataCollecting aggregateDataCollecting2 = (AggregateDataCollecting)aggregateData;
                if (aggregateDataCollecting2.getCount() == 0) {
                    return ValueNull.INSTANCE;
                }
                return collect(sessionLocal, aggregateDataCollecting2, new AggregateDataAvg(this.type));
            }
            case STDDEV_POP:
            case STDDEV_SAMP:
            case VAR_POP:
            case VAR_SAMP: {
                if (!this.distinct) {
                    break;
                }
                final AggregateDataCollecting aggregateDataCollecting3 = (AggregateDataCollecting)aggregateData;
                if (aggregateDataCollecting3.getCount() == 0) {
                    return ValueNull.INSTANCE;
                }
                return collect(sessionLocal, aggregateDataCollecting3, new AggregateDataStdVar(this.aggregateType));
            }
            case HISTOGRAM: {
                return this.getHistogram(sessionLocal, aggregateData);
            }
            case LISTAGG: {
                return this.getListagg(sessionLocal, aggregateData);
            }
            case ARRAY_AGG: {
                final Value[] array = ((AggregateDataCollecting)aggregateData).getArray();
                if (array == null) {
                    return ValueNull.INSTANCE;
                }
                if (this.orderByList != null || this.distinct) {
                    this.sortWithOrderBy(array);
                }
                if (this.orderByList != null) {
                    for (int i = 0; i < array.length; ++i) {
                        array[i] = ((ValueRow)array[i]).getList()[0];
                    }
                }
                return ValueArray.get((TypeInfo)this.type.getExtTypeInfo(), array, sessionLocal);
            }
            case RANK:
            case DENSE_RANK:
            case PERCENT_RANK:
            case CUME_DIST: {
                return this.getHypotheticalSet(sessionLocal, aggregateData);
            }
            case PERCENTILE_CONT:
            case PERCENTILE_DISC: {
                final AggregateDataCollecting aggregateDataCollecting4 = (AggregateDataCollecting)aggregateData;
                final Value[] array2 = aggregateDataCollecting4.getArray();
                if (array2 == null) {
                    return ValueNull.INSTANCE;
                }
                final Value sharedArgument = aggregateDataCollecting4.getSharedArgument();
                if (sharedArgument == ValueNull.INSTANCE) {
                    return ValueNull.INSTANCE;
                }
                final BigDecimal bigDecimal = sharedArgument.getBigDecimal();
                if (bigDecimal.signum() >= 0 && bigDecimal.compareTo(BigDecimal.ONE) <= 0) {
                    return Percentile.getValue(sessionLocal, array2, this.type.getValueType(), this.orderByList, bigDecimal, this.aggregateType == AggregateType.PERCENTILE_CONT);
                }
                throw DbException.getInvalidValueException((this.aggregateType == AggregateType.PERCENTILE_CONT) ? "PERCENTILE_CONT argument" : "PERCENTILE_DISC argument", bigDecimal);
            }
            case MEDIAN: {
                final Value[] array3 = ((AggregateDataCollecting)aggregateData).getArray();
                if (array3 == null) {
                    return ValueNull.INSTANCE;
                }
                return Percentile.getValue(sessionLocal, array3, this.type.getValueType(), this.orderByList, Percentile.HALF, true);
            }
            case MODE: {
                return this.getMode(sessionLocal, aggregateData);
            }
            case JSON_ARRAYAGG: {
                final Value[] array4 = ((AggregateDataCollecting)aggregateData).getArray();
                if (array4 == null) {
                    return ValueNull.INSTANCE;
                }
                if (this.orderByList != null) {
                    this.sortWithOrderBy(array4);
                }
                final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(91);
                for (Value value : array4) {
                    if (this.orderByList != null) {
                        value = ((ValueRow)value).getList()[0];
                    }
                    JsonConstructorUtils.jsonArrayAppend(byteArrayOutputStream, (value != ValueNull.INSTANCE) ? value : ValueJson.NULL, this.flags);
                }
                byteArrayOutputStream.write(93);
                return ValueJson.getInternal(byteArrayOutputStream.toByteArray());
            }
            case JSON_OBJECTAGG: {
                final Value[] array6 = ((AggregateDataCollecting)aggregateData).getArray();
                if (array6 == null) {
                    return ValueNull.INSTANCE;
                }
                final ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(123);
                final Value[] array7 = array6;
                for (int length2 = array7.length, k = 0; k < length2; ++k) {
                    final Value[] list = ((ValueRow)array7[k]).getList();
                    final String string = list[0].getString();
                    if (string == null) {
                        throw DbException.getInvalidValueException("JSON_OBJECTAGG key", "NULL");
                    }
                    Value null = list[1];
                    if (null == ValueNull.INSTANCE) {
                        if ((this.flags & 0x1) != 0x0) {
                            continue;
                        }
                        null = ValueJson.NULL;
                    }
                    JsonConstructorUtils.jsonObjectAppend(byteArrayOutputStream2, string, null);
                }
                return JsonConstructorUtils.jsonObjectFinish(byteArrayOutputStream2, this.flags);
            }
        }
        return aggregateData.getValue(sessionLocal);
    }
    
    private static Value collect(final SessionLocal sessionLocal, final AggregateDataCollecting aggregateDataCollecting, final AggregateData aggregateData) {
        final Iterator<Value> iterator = aggregateDataCollecting.iterator();
        while (iterator.hasNext()) {
            aggregateData.add(sessionLocal, iterator.next());
        }
        return aggregateData.getValue(sessionLocal);
    }
    
    private Value getHypotheticalSet(final SessionLocal sessionLocal, final AggregateData aggregateData) {
        final AggregateDataCollecting aggregateDataCollecting = (AggregateDataCollecting)aggregateData;
        final Value sharedArgument = aggregateDataCollecting.getSharedArgument();
        if (sharedArgument != null) {
            aggregateDataCollecting.add(sessionLocal, sharedArgument);
            final Value[] array = aggregateDataCollecting.getArray();
            final Comparator<Value> rowValueComparator = this.orderBySort.getRowValueComparator();
            Arrays.sort(array, rowValueComparator);
            return (this.aggregateType == AggregateType.CUME_DIST) ? getCumeDist(array, sharedArgument, rowValueComparator) : this.getRank(array, sharedArgument, rowValueComparator);
        }
        switch (this.aggregateType) {
            case RANK:
            case DENSE_RANK: {
                return ValueInteger.get(1);
            }
            case PERCENT_RANK: {
                return ValueDouble.ZERO;
            }
            case CUME_DIST: {
                return ValueDouble.ONE;
            }
            default: {
                throw DbException.getUnsupportedException("aggregateType=" + this.aggregateType);
            }
        }
    }
    
    private Value getRank(final Value[] array, final Value value, final Comparator<Value> comparator) {
        final int length = array.length;
        int n = 0;
        for (int i = 0; i < length; ++i) {
            final Value value2 = array[i];
            if (i == 0) {
                n = 1;
            }
            else if (comparator.compare(array[i - 1], value2) != 0) {
                if (this.aggregateType == AggregateType.DENSE_RANK) {
                    ++n;
                }
                else {
                    n = i + 1;
                }
            }
            Value value3;
            if (this.aggregateType == AggregateType.PERCENT_RANK) {
                final int n2 = n - 1;
                value3 = ((n2 == 0) ? ValueDouble.ZERO : ValueDouble.get(n2 / (double)(length - 1)));
            }
            else {
                value3 = ValueBigint.get(n);
            }
            if (comparator.compare(value2, value) == 0) {
                return value3;
            }
        }
        throw DbException.getInternalError();
    }
    
    private static Value getCumeDist(final Value[] array, final Value value, final Comparator<Value> comparator) {
        int n;
        for (int length = array.length, i = 0; i < length; i = n) {
            Value value2;
            for (value2 = array[i], n = i + 1; n < length && comparator.compare(value2, array[n]) == 0; ++n) {}
            final ValueDouble value3 = ValueDouble.get(n / (double)length);
            for (int j = i; j < n; ++j) {
                if (comparator.compare(array[j], value) == 0) {
                    return value3;
                }
            }
        }
        throw DbException.getInternalError();
    }
    
    private Value getListagg(final SessionLocal sessionLocal, final AggregateData aggregateData) {
        final Value[] array = ((AggregateDataCollecting)aggregateData).getArray();
        if (array == null) {
            return ValueNull.INSTANCE;
        }
        if (array.length == 1) {
            Value value = array[0];
            if (this.orderByList != null) {
                value = ((ValueRow)value).getList()[0];
            }
            return value.convertTo(2, sessionLocal);
        }
        if (this.orderByList != null || this.distinct) {
            this.sortWithOrderBy(array);
        }
        final ListaggArguments listaggArguments = (ListaggArguments)this.extraArguments;
        final String effectiveSeparator = listaggArguments.getEffectiveSeparator();
        return ValueVarchar.get((listaggArguments.getOnOverflowTruncate() ? this.getListaggTruncate(array, effectiveSeparator, listaggArguments.getEffectiveFilter(), listaggArguments.isWithoutCount()) : this.getListaggError(array, effectiveSeparator)).toString(), sessionLocal);
    }
    
    private StringBuilder getListaggError(final Value[] array, final String str) {
        final StringBuilder sb = new StringBuilder(this.getListaggItem(array[0]));
        for (int i = 1; i < array.length; ++i) {
            sb.append(str).append(this.getListaggItem(array[i]));
            if (sb.length() > 1000000000) {
                throw DbException.getValueTooLongException("CHARACTER VARYING", sb.substring(), -1L);
            }
        }
        return sb;
    }
    
    private StringBuilder getListaggTruncate(final Value[] array, final String str, final String s, final boolean b) {
        final int length = array.length;
        final String[] array2 = new String[length];
        final String listaggItem = this.getListaggItem(array[0]);
        array2[0] = listaggItem;
        final StringBuilder sb = new StringBuilder((int)Math.min(2147483647L, listaggItem.length() * (long)length));
        sb.append(listaggItem);
    Label_0240:
        for (int i = 1; i < length; ++i) {
            sb.append(str).append(array2[i] = this.getListaggItem(array[i]));
            int length2 = sb.length();
            if (length2 > 1000000000) {
                while (i > 0) {
                    final int length3 = length2 - array2[i].length();
                    sb.setLength();
                    sb.append(s);
                    if (!b) {
                        sb.append('(').append(length - i).append(')');
                    }
                    if (sb.length() <= 1000000000) {
                        break Label_0240;
                    }
                    length2 = length3 - str.length();
                    --i;
                }
                sb.setLength();
                sb.append(s).append('(').append(length).append(')');
                break;
            }
        }
        return sb;
    }
    
    private String getListaggItem(Value value) {
        if (this.orderByList != null) {
            value = ((ValueRow)value).getList()[0];
        }
        return value.getString();
    }
    
    private Value getHistogram(final SessionLocal sessionLocal3, final AggregateData aggregateData) {
        final TreeMap<Value, LongDataCounter> values = ((AggregateDataDistinctWithCounts)aggregateData).getValues();
        final TypeInfo typeInfo = (TypeInfo)this.type.getExtTypeInfo();
        if (values == null) {
            return ValueArray.get(typeInfo, Value.EMPTY_VALUES, sessionLocal3);
        }
        final ValueRow[] a = new ValueRow[values.size()];
        int n = 0;
        for (final Map.Entry entry : values.entrySet()) {
            a[n] = ValueRow.get(typeInfo, new Value[] { (Value)entry.getKey(), ValueBigint.get(((LongDataCounter)entry.getValue()).count) });
            ++n;
        }
        Arrays.sort(a, (valueRow, valueRow2) -> {
            sessionLocal3.getDatabase().getCompareMode();
            return valueRow.getList()[0].compareTo(valueRow2.getList()[0], sessionLocal2, compareMode);
        });
        return ValueArray.get(typeInfo, a, sessionLocal3);
    }
    
    private Value getMode(final SessionLocal sessionLocal, final AggregateData aggregateData) {
        Value instance = ValueNull.INSTANCE;
        final TreeMap<Value, LongDataCounter> values = ((AggregateDataDistinctWithCounts)aggregateData).getValues();
        if (values == null) {
            return instance;
        }
        long n = 0L;
        if (this.orderByList != null) {
            final boolean b = (this.orderByList.get(0).sortType & 0x1) != 0x0;
            for (final Map.Entry entry : values.entrySet()) {
                final long count = ((LongDataCounter)entry.getValue()).count;
                if (count > n) {
                    instance = (Value)entry.getKey();
                    n = count;
                }
                else {
                    if (count != n) {
                        continue;
                    }
                    final Value value = (Value)entry.getKey();
                    final int compareTypeSafe = sessionLocal.compareTypeSafe(instance, value);
                    if (b) {
                        if (compareTypeSafe >= 0) {
                            continue;
                        }
                    }
                    else if (compareTypeSafe <= 0) {
                        continue;
                    }
                    instance = value;
                }
            }
        }
        else {
            for (final Map.Entry entry2 : values.entrySet()) {
                final long count2 = ((LongDataCounter)entry2.getValue()).count;
                if (count2 > n) {
                    instance = (Value)entry2.getKey();
                    n = count2;
                }
            }
        }
        return instance;
    }
    
    @Override
    public void mapColumnsAnalysis(final ColumnResolver columnResolver, final int n, final int n2) {
        if (this.orderByList != null) {
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                iterator.next().expression.mapColumns(columnResolver, n, n2);
            }
        }
        super.mapColumnsAnalysis(columnResolver, n, n2);
    }
    
    @Override
    public Expression optimize(final SessionLocal sessionLocal) {
        super.optimize(sessionLocal);
        if (this.args.length == 1) {
            this.type = this.args[0].getType();
        }
        if (this.orderByList != null) {
            int n = 0;
            switch (this.aggregateType) {
                case LISTAGG:
                case ARRAY_AGG:
                case JSON_ARRAYAGG: {
                    n = 1;
                    break;
                }
                default: {
                    n = 0;
                    break;
                }
            }
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                final QueryOrderBy queryOrderBy = iterator.next();
                final Expression optimize = queryOrderBy.expression.optimize(sessionLocal);
                if (n != 0 && optimize.isConstant()) {
                    iterator.remove();
                }
                else {
                    queryOrderBy.expression = optimize;
                }
            }
            if (this.orderByList.isEmpty()) {
                this.orderByList = null;
            }
            else {
                this.orderBySort = DataAnalysisOperation.createOrder(sessionLocal, this.orderByList, n);
            }
        }
        Aggregate aggregate;
        switch (this.aggregateType) {
            case LISTAGG: {
                this.type = TypeInfo.TYPE_VARCHAR;
                break;
            }
            case COUNT:
                Label_0483: {
                    if (!this.args[0].isConstant()) {
                        break Label_0483;
                    }
                    if (this.args[0].getValue(sessionLocal) == ValueNull.INSTANCE) {
                        return ValueExpression.get(ValueBigint.get(0L));
                    }
                    if (!this.distinct) {
                        aggregate = new Aggregate(AggregateType.COUNT_ALL, new Expression[0], this.select, false);
                        aggregate.setFilterCondition(this.filterCondition);
                        aggregate.setOverCondition(this.over);
                        return aggregate.optimize(sessionLocal);
                    }
                    break Label_0483;
                }
            case REGR_COUNT:
            case COUNT_ALL: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            case HISTOGRAM: {
                final LinkedHashMap<String, TypeInfo> linkedHashMap = new LinkedHashMap<String, TypeInfo>(4);
                linkedHashMap.put("VALUE", this.type);
                linkedHashMap.put("COUNT", TypeInfo.TYPE_BIGINT);
                this.type = TypeInfo.getTypeInfo(40, -1L, 0, TypeInfo.getTypeInfo(41, -1L, -1, new ExtTypeInfoRow(linkedHashMap)));
                break;
            }
            case SUM: {
                final TypeInfo sumType = getSumType(this.type);
                this.type = sumType;
                if (sumType == null) {
                    throw DbException.get(90015, this.getTraceSQL());
                }
                break;
            }
            case AVG: {
                final TypeInfo avgType = getAvgType(this.type);
                this.type = avgType;
                if (avgType == null) {
                    throw DbException.get(90015, this.getTraceSQL());
                }
                break;
            }
            case MIN:
            case MAX: {
                break;
            }
            case COVAR_POP:
            case COVAR_SAMP:
            case CORR:
            case REGR_SLOPE:
            case REGR_INTERCEPT:
            case REGR_R2:
            case REGR_SXY:
            case REGR_SYY:
            case REGR_SXX:
            case STDDEV_POP:
            case STDDEV_SAMP:
            case VAR_POP:
            case VAR_SAMP: {
                this.type = TypeInfo.TYPE_DOUBLE;
                break;
            }
            case REGR_AVGX: {
                final TypeInfo avgType2 = getAvgType(this.args[1].getType());
                this.type = avgType2;
                if (avgType2 == null) {
                    throw DbException.get(90015, this.getTraceSQL());
                }
                break;
            }
            case REGR_AVGY: {
                final TypeInfo avgType3 = getAvgType(this.args[0].getType());
                this.type = avgType3;
                if (avgType3 == null) {
                    throw DbException.get(90015, this.getTraceSQL());
                }
                break;
            }
            case RANK:
            case DENSE_RANK: {
                this.type = TypeInfo.TYPE_BIGINT;
                break;
            }
            case PERCENT_RANK:
            case CUME_DIST: {
                this.type = TypeInfo.TYPE_DOUBLE;
                break;
            }
            case PERCENTILE_CONT: {
                this.type = this.orderByList.get(0).expression.getType();
            }
            case MEDIAN: {
                switch (this.type.getValueType()) {
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16: {
                        this.type = TypeInfo.TYPE_NUMERIC_FLOATING_POINT;
                        break;
                    }
                }
                break;
            }
            case PERCENTILE_DISC:
            case MODE: {
                this.type = this.orderByList.get(0).expression.getType();
                break;
            }
            case ANY:
            case EVERY: {
                this.type = TypeInfo.TYPE_BOOLEAN;
                break;
            }
            case BIT_XOR_AGG:
            case BIT_XNOR_AGG:
            case BIT_AND_AGG:
            case BIT_OR_AGG:
            case BIT_NAND_AGG:
            case BIT_NOR_AGG: {
                BitFunction.checkArgType(this.args[0]);
                break;
            }
            case ARRAY_AGG: {
                this.type = TypeInfo.getTypeInfo(40, -1L, 0, this.args[0].getType());
                break;
            }
            case ENVELOPE: {
                this.type = TypeInfo.TYPE_GEOMETRY;
                break;
            }
            case JSON_ARRAYAGG:
            case JSON_OBJECTAGG: {
                this.type = TypeInfo.TYPE_JSON;
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
        return this;
    }
    
    private static TypeInfo getSumType(final TypeInfo typeInfo) {
        final int valueType = typeInfo.getValueType();
        switch (valueType) {
            case 8:
            case 9:
            case 10:
            case 11: {
                return TypeInfo.TYPE_BIGINT;
            }
            case 12: {
                return TypeInfo.getTypeInfo(13, 29L, -1, null);
            }
            case 13: {
                return TypeInfo.getTypeInfo(13, typeInfo.getPrecision() + 10L, typeInfo.getDeclaredScale(), null);
            }
            case 14: {
                return TypeInfo.TYPE_DOUBLE;
            }
            case 15: {
                return TypeInfo.getTypeInfo(16, 27L, -1, null);
            }
            case 16: {
                return TypeInfo.getTypeInfo(16, typeInfo.getPrecision() + 10L, -1, null);
            }
            default: {
                if (DataType.isIntervalType(valueType)) {
                    return TypeInfo.getTypeInfo(valueType, 18L, typeInfo.getDeclaredScale(), null);
                }
                return null;
            }
        }
    }
    
    private static TypeInfo getAvgType(final TypeInfo typeInfo) {
        switch (typeInfo.getValueType()) {
            case 9:
            case 10:
            case 11:
            case 14: {
                return TypeInfo.TYPE_DOUBLE;
            }
            case 12: {
                return TypeInfo.getTypeInfo(13, 29L, 10, null);
            }
            case 13: {
                final int min = Math.min(100000 - typeInfo.getScale(), Math.min(100000 - (int)typeInfo.getPrecision(), 10));
                return TypeInfo.getTypeInfo(13, typeInfo.getPrecision() + min, typeInfo.getScale() + min, null);
            }
            case 15: {
                return TypeInfo.getTypeInfo(16, 27L, -1, null);
            }
            case 16: {
                return TypeInfo.getTypeInfo(16, typeInfo.getPrecision() + 10L, -1, null);
            }
            case 22:
            case 28: {
                return TypeInfo.getTypeInfo(28, typeInfo.getDeclaredPrecision(), 0, null);
            }
            case 23: {
                return TypeInfo.getTypeInfo(23, typeInfo.getDeclaredPrecision(), 0, null);
            }
            case 24:
            case 29:
            case 30:
            case 31: {
                return TypeInfo.getTypeInfo(31, typeInfo.getDeclaredPrecision(), 9, null);
            }
            case 25:
            case 32:
            case 33: {
                return TypeInfo.getTypeInfo(33, typeInfo.getDeclaredPrecision(), 9, null);
            }
            case 26:
            case 34: {
                return TypeInfo.getTypeInfo(34, typeInfo.getDeclaredPrecision(), 9, null);
            }
            case 27: {
                return TypeInfo.getTypeInfo(27, typeInfo.getDeclaredPrecision(), 9, null);
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public void setEvaluatable(final TableFilter tableFilter, final boolean b) {
        if (this.orderByList != null) {
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                iterator.next().expression.setEvaluatable(tableFilter, b);
            }
        }
        super.setEvaluatable(tableFilter, b);
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        switch (this.aggregateType) {
            case COUNT_ALL: {
                return this.appendTailConditions(sb.append("COUNT(*)"), n, false);
            }
            case LISTAGG: {
                return this.getSQLListagg(sb, n);
            }
            case ARRAY_AGG: {
                return this.getSQLArrayAggregate(sb, n);
            }
            case JSON_OBJECTAGG: {
                return this.getSQLJsonObjectAggregate(sb, n);
            }
            case JSON_ARRAYAGG: {
                return this.getSQLJsonArrayAggregate(sb, n);
            }
            default: {
                sb.append(this.aggregateType.name());
                if (this.distinct) {
                    sb.append("(DISTINCT ");
                }
                else {
                    sb.append('(');
                }
                Expression.writeExpressions(sb, this.args, n).append(')');
                if (this.orderByList != null) {
                    sb.append(" WITHIN GROUP (");
                    Window.appendOrderBy(sb, this.orderByList, n, false);
                    sb.append(')');
                }
                return this.appendTailConditions(sb, n, false);
            }
        }
    }
    
    private StringBuilder getSQLArrayAggregate(final StringBuilder sb, final int n) {
        sb.append("ARRAY_AGG(");
        if (this.distinct) {
            sb.append("DISTINCT ");
        }
        this.args[0].getUnenclosedSQL(sb, n);
        Window.appendOrderBy(sb, this.orderByList, n, false);
        sb.append(')');
        return this.appendTailConditions(sb, n, false);
    }
    
    private StringBuilder getSQLListagg(final StringBuilder sb, final int n) {
        sb.append("LISTAGG(");
        if (this.distinct) {
            sb.append("DISTINCT ");
        }
        this.args[0].getUnenclosedSQL(sb, n);
        final ListaggArguments listaggArguments = (ListaggArguments)this.extraArguments;
        final String separator = listaggArguments.getSeparator();
        if (separator != null) {
            StringUtils.quoteStringSQL(sb.append(", "), separator);
        }
        if (listaggArguments.getOnOverflowTruncate()) {
            sb.append(" ON OVERFLOW TRUNCATE ");
            final String filter = listaggArguments.getFilter();
            if (filter != null) {
                StringUtils.quoteStringSQL(sb, filter).append(' ');
            }
            sb.append(listaggArguments.isWithoutCount() ? "WITHOUT" : "WITH").append(" COUNT");
        }
        sb.append(')');
        sb.append(" WITHIN GROUP (");
        Window.appendOrderBy(sb, this.orderByList, n, true);
        sb.append(')');
        return this.appendTailConditions(sb, n, false);
    }
    
    private StringBuilder getSQLJsonObjectAggregate(final StringBuilder sb, final int n) {
        sb.append("JSON_OBJECTAGG(");
        this.args[0].getUnenclosedSQL(sb, n).append(": ");
        this.args[1].getUnenclosedSQL(sb, n);
        JsonConstructorFunction.getJsonFunctionFlagsSQL(sb, this.flags, false).append(')');
        return this.appendTailConditions(sb, n, false);
    }
    
    private StringBuilder getSQLJsonArrayAggregate(final StringBuilder sb, final int n) {
        sb.append("JSON_ARRAYAGG(");
        if (this.distinct) {
            sb.append("DISTINCT ");
        }
        this.args[0].getUnenclosedSQL(sb, n);
        JsonConstructorFunction.getJsonFunctionFlagsSQL(sb, this.flags, true);
        Window.appendOrderBy(sb, this.orderByList, n, false);
        sb.append(')');
        return this.appendTailConditions(sb, n, false);
    }
    
    private Index getMinMaxColumnIndex() {
        final Expression expression = this.args[0];
        if (expression instanceof ExpressionColumn) {
            final ExpressionColumn expressionColumn = (ExpressionColumn)expression;
            final Column column = expressionColumn.getColumn();
            final TableFilter tableFilter = expressionColumn.getTableFilter();
            if (tableFilter != null) {
                return tableFilter.getTable().getIndexForColumn(column, true, false);
            }
        }
        return null;
    }
    
    @Override
    public boolean isEverything(final ExpressionVisitor expressionVisitor) {
        if (!super.isEverything(expressionVisitor)) {
            return false;
        }
        if (this.filterCondition != null && !this.filterCondition.isEverything(expressionVisitor)) {
            return false;
        }
        if (expressionVisitor.getType() != 1) {
            final Expression[] args = this.args;
            for (int length = args.length, i = 0; i < length; ++i) {
                if (!args[i].isEverything(expressionVisitor)) {
                    return false;
                }
            }
            if (this.orderByList != null) {
                final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
                while (iterator.hasNext()) {
                    if (!iterator.next().expression.isEverything(expressionVisitor)) {
                        return false;
                    }
                }
            }
            return true;
        }
        switch (this.aggregateType) {
            case COUNT: {
                if (this.distinct || this.args[0].getNullable() != 0) {
                    return false;
                }
                return expressionVisitor.getTable().canGetRowCount(this.select.getSession());
            }
            case COUNT_ALL: {
                return expressionVisitor.getTable().canGetRowCount(this.select.getSession());
            }
            case MIN:
            case MAX: {
                return this.getMinMaxColumnIndex() != null;
            }
            case PERCENTILE_CONT:
            case PERCENTILE_DISC: {
                return this.args[0].isConstant() && Percentile.getColumnIndex(this.select.getSession().getDatabase(), this.orderByList.get(0).expression) != null;
            }
            case MEDIAN: {
                return !this.distinct && Percentile.getColumnIndex(this.select.getSession().getDatabase(), this.args[0]) != null;
            }
            case ENVELOPE: {
                return AggregateDataEnvelope.getGeometryColumnIndex(this.args[0]) != null;
            }
            default: {
                return false;
            }
        }
    }
    
    @Override
    public int getCost() {
        int n = 1;
        final Expression[] args = this.args;
        for (int length = args.length, i = 0; i < length; ++i) {
            n += args[i].getCost();
        }
        if (this.orderByList != null) {
            final Iterator<QueryOrderBy> iterator = this.orderByList.iterator();
            while (iterator.hasNext()) {
                n += iterator.next().expression.getCost();
            }
        }
        if (this.filterCondition != null) {
            n += this.filterCondition.getCost();
        }
        return n;
    }
    
    public Select getSelect() {
        return this.select;
    }
    
    public boolean isDistinct() {
        return this.distinct;
    }
    
    static {
        AGGREGATES = new HashMap<String, AggregateType>(128);
        addAggregate("COUNT", AggregateType.COUNT);
        addAggregate("SUM", AggregateType.SUM);
        addAggregate("MIN", AggregateType.MIN);
        addAggregate("MAX", AggregateType.MAX);
        addAggregate("AVG", AggregateType.AVG);
        addAggregate("LISTAGG", AggregateType.LISTAGG);
        addAggregate("GROUP_CONCAT", AggregateType.LISTAGG);
        addAggregate("STRING_AGG", AggregateType.LISTAGG);
        addAggregate("STDDEV_SAMP", AggregateType.STDDEV_SAMP);
        addAggregate("STDDEV", AggregateType.STDDEV_SAMP);
        addAggregate("STDDEV_POP", AggregateType.STDDEV_POP);
        addAggregate("STDDEVP", AggregateType.STDDEV_POP);
        addAggregate("VAR_POP", AggregateType.VAR_POP);
        addAggregate("VARP", AggregateType.VAR_POP);
        addAggregate("VAR_SAMP", AggregateType.VAR_SAMP);
        addAggregate("VAR", AggregateType.VAR_SAMP);
        addAggregate("VARIANCE", AggregateType.VAR_SAMP);
        addAggregate("ANY", AggregateType.ANY);
        addAggregate("SOME", AggregateType.ANY);
        addAggregate("BOOL_OR", AggregateType.ANY);
        addAggregate("EVERY", AggregateType.EVERY);
        addAggregate("BOOL_AND", AggregateType.EVERY);
        addAggregate("HISTOGRAM", AggregateType.HISTOGRAM);
        addAggregate("BIT_AND_AGG", AggregateType.BIT_AND_AGG);
        addAggregate("BIT_AND", AggregateType.BIT_AND_AGG);
        addAggregate("BIT_OR_AGG", AggregateType.BIT_OR_AGG);
        addAggregate("BIT_OR", AggregateType.BIT_OR_AGG);
        addAggregate("BIT_XOR_AGG", AggregateType.BIT_XOR_AGG);
        addAggregate("BIT_NAND_AGG", AggregateType.BIT_NAND_AGG);
        addAggregate("BIT_NOR_AGG", AggregateType.BIT_NOR_AGG);
        addAggregate("BIT_XNOR_AGG", AggregateType.BIT_XNOR_AGG);
        addAggregate("COVAR_POP", AggregateType.COVAR_POP);
        addAggregate("COVAR_SAMP", AggregateType.COVAR_SAMP);
        addAggregate("CORR", AggregateType.CORR);
        addAggregate("REGR_SLOPE", AggregateType.REGR_SLOPE);
        addAggregate("REGR_INTERCEPT", AggregateType.REGR_INTERCEPT);
        addAggregate("REGR_COUNT", AggregateType.REGR_COUNT);
        addAggregate("REGR_R2", AggregateType.REGR_R2);
        addAggregate("REGR_AVGX", AggregateType.REGR_AVGX);
        addAggregate("REGR_AVGY", AggregateType.REGR_AVGY);
        addAggregate("REGR_SXX", AggregateType.REGR_SXX);
        addAggregate("REGR_SYY", AggregateType.REGR_SYY);
        addAggregate("REGR_SXY", AggregateType.REGR_SXY);
        addAggregate("RANK", AggregateType.RANK);
        addAggregate("DENSE_RANK", AggregateType.DENSE_RANK);
        addAggregate("PERCENT_RANK", AggregateType.PERCENT_RANK);
        addAggregate("CUME_DIST", AggregateType.CUME_DIST);
        addAggregate("PERCENTILE_CONT", AggregateType.PERCENTILE_CONT);
        addAggregate("PERCENTILE_DISC", AggregateType.PERCENTILE_DISC);
        addAggregate("MEDIAN", AggregateType.MEDIAN);
        addAggregate("ARRAY_AGG", AggregateType.ARRAY_AGG);
        addAggregate("MODE", AggregateType.MODE);
        addAggregate("STATS_MODE", AggregateType.MODE);
        addAggregate("ENVELOPE", AggregateType.ENVELOPE);
        addAggregate("JSON_OBJECTAGG", AggregateType.JSON_OBJECTAGG);
        addAggregate("JSON_ARRAYAGG", AggregateType.JSON_ARRAYAGG);
    }
}
