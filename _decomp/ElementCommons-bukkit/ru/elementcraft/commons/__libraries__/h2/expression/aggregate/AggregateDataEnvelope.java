// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.aggregate;

import ru.elementcraft.commons.__libraries__.h2.value.ValueGeometry;
import ru.elementcraft.commons.__libraries__.h2.util.geometry.GeometryUtils;
import ru.elementcraft.commons.__libraries__.h2.value.ExtTypeInfoGeometry;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.table.TableFilter;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.MVSpatialIndex;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;

final class AggregateDataEnvelope extends AggregateData
{
    private double[] envelope;
    
    static Index getGeometryColumnIndex(final Expression expression) {
        if (expression instanceof ExpressionColumn) {
            final ExpressionColumn expressionColumn = (ExpressionColumn)expression;
            final Column column = expressionColumn.getColumn();
            if (column.getType().getValueType() == 37) {
                final TableFilter tableFilter = expressionColumn.getTableFilter();
                if (tableFilter != null) {
                    final ArrayList<Index> indexes = tableFilter.getTable().getIndexes();
                    if (indexes != null) {
                        for (int i = 1; i < indexes.size(); ++i) {
                            final Index index = indexes.get(i);
                            if (index instanceof MVSpatialIndex && index.isFirstColumn(column)) {
                                return index;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
    
    @Override
    void add(final SessionLocal sessionLocal, final Value value) {
        if (value == ValueNull.INSTANCE) {
            return;
        }
        this.envelope = GeometryUtils.union(this.envelope, value.convertToGeometry(null).getEnvelopeNoCopy());
    }
    
    @Override
    Value getValue(final SessionLocal sessionLocal) {
        return ValueGeometry.fromEnvelope(this.envelope);
    }
}
