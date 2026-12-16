// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.expression.function.BitFunction;
import ru.elementcraft.commons.__libraries__.h2.value.ValueBoolean;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

final class AggregateDataDefault extends AggregateData
{
    private final AggregateType aggregateType;
    private final TypeInfo dataType;
    private Value value;
    
    AggregateDataDefault(final AggregateType aggregateType, final TypeInfo dataType) {
        this.aggregateType = aggregateType;
        this.dataType = dataType;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, Value convertTo) {
        if (convertTo == ValueNull.INSTANCE) {
            return;
        }
        switch (this.aggregateType) {
            case SUM: {
                if (this.value == null) {
                    this.value = convertTo.convertTo(this.dataType.getValueType());
                    break;
                }
                convertTo = convertTo.convertTo(this.value.getValueType());
                this.value = this.value.add(convertTo);
                break;
            }
            case MIN: {
                if (this.value == null || sessionLocal.compare(convertTo, this.value) < 0) {
                    this.value = convertTo;
                    break;
                }
                break;
            }
            case MAX: {
                if (this.value == null || sessionLocal.compare(convertTo, this.value) > 0) {
                    this.value = convertTo;
                    break;
                }
                break;
            }
            case EVERY: {
                final ValueBoolean convertToBoolean = convertTo.convertToBoolean();
                if (this.value == null) {
                    this.value = convertToBoolean;
                    break;
                }
                this.value = ValueBoolean.get(this.value.getBoolean() && convertToBoolean.getBoolean());
                break;
            }
            case ANY: {
                final ValueBoolean convertToBoolean2 = convertTo.convertToBoolean();
                if (this.value == null) {
                    this.value = convertToBoolean2;
                    break;
                }
                this.value = ValueBoolean.get(this.value.getBoolean() || convertToBoolean2.getBoolean());
                break;
            }
            case BIT_AND_AGG:
            case BIT_NAND_AGG: {
                if (this.value == null) {
                    this.value = convertTo;
                    break;
                }
                this.value = BitFunction.getBitwise(0, this.dataType, this.value, convertTo);
                break;
            }
            case BIT_OR_AGG:
            case BIT_NOR_AGG: {
                if (this.value == null) {
                    this.value = convertTo;
                    break;
                }
                this.value = BitFunction.getBitwise(1, this.dataType, this.value, convertTo);
                break;
            }
            case BIT_XOR_AGG:
            case BIT_XNOR_AGG: {
                if (this.value == null) {
                    this.value = convertTo;
                    break;
                }
                this.value = BitFunction.getBitwise(2, this.dataType, this.value, convertTo);
                break;
            }
            default: {
                throw DbException.getInternalError("type=" + this.aggregateType);
            }
        }
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        Value value = this.value;
        if (value == null) {
            return ValueNull.INSTANCE;
        }
        switch (this.aggregateType) {
            case BIT_NAND_AGG:
            case BIT_NOR_AGG:
            case BIT_XNOR_AGG: {
                value = BitFunction.getBitwise(3, this.dataType, value, null);
                break;
            }
        }
        return value.convertTo(this.dataType);
    }
}
