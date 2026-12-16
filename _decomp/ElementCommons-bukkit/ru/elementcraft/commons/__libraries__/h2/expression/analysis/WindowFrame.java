// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression.analysis;

import java.util.NoSuchElementException;
import java.util.Comparator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.h2.table.ColumnResolver;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.expression.ValueExpression;
import ru.elementcraft.commons.__libraries__.h2.expression.BinaryOperation;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import java.util.Collections;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.result.SortOrder;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;

public final class WindowFrame
{
    private final WindowFrameUnits units;
    private final WindowFrameBound starting;
    private final WindowFrameBound following;
    private final WindowFrameExclusion exclusion;
    
    public static Iterator<Value[]> iterator(final Window window, final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n, final boolean b) {
        final WindowFrame windowFrame = window.getWindowFrame();
        if (windowFrame != null) {
            return windowFrame.iterator(sessionLocal, list, sortOrder, n, b);
        }
        final int n2 = list.size() - 1;
        return plainIterator(list, 0, (window.getOrderBy() == null) ? n2 : toGroupEnd(list, sortOrder, n, n2), b);
    }
    
    public static int getEndIndex(final Window window, final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n) {
        final WindowFrame windowFrame = window.getWindowFrame();
        if (windowFrame != null) {
            return windowFrame.getEndIndex(sessionLocal, list, sortOrder, n);
        }
        final int n2 = list.size() - 1;
        return (window.getOrderBy() == null) ? n2 : toGroupEnd(list, sortOrder, n, n2);
    }
    
    private static Iterator<Value[]> plainIterator(final ArrayList<Value[]> list, final int n, final int n2, final boolean b) {
        if (n2 < n) {
            return Collections.emptyIterator();
        }
        return b ? new PlainReverseItr(list, n, n2) : new PlainItr(list, n, n2);
    }
    
    private static Iterator<Value[]> biIterator(final ArrayList<Value[]> list, final int n, final int n2, final int n3, final int n4, final boolean b) {
        return b ? new BiReverseItr(list, n, n2, n3, n4) : new BiItr(list, n, n2, n3, n4);
    }
    
    private static Iterator<Value[]> triIterator(final ArrayList<Value[]> list, final int n, final int n2, final int n3, final int n4, final int n5, final int n6, final boolean b) {
        return b ? new TriReverseItr(list, n, n2, n3, n4, n5, n6) : new TriItr(list, n, n2, n3, n4, n5, n6);
    }
    
    private static int toGroupStart(final ArrayList<Value[]> list, final SortOrder sortOrder, int index, final int n) {
        for (Value[] array = list.get(index); index > n && sortOrder.compare(array, (Value[])list.get(index - 1)) == 0; --index) {}
        return index;
    }
    
    private static int toGroupEnd(final ArrayList<Value[]> list, final SortOrder sortOrder, int index, final int n) {
        for (Value[] array = list.get(index); index < n && sortOrder.compare(array, (Value[])list.get(index + 1)) == 0; ++index) {}
        return index;
    }
    
    private static int getIntOffset(final WindowFrameBound windowFrameBound, final Value[] array, final SessionLocal sessionLocal) {
        final Value value = windowFrameBound.isVariable() ? array[windowFrameBound.getExpressionIndex()] : windowFrameBound.getValue().getValue(sessionLocal);
        final int int1;
        if (value == ValueNull.INSTANCE || (int1 = value.getInt()) < 0) {
            throw DbException.get(22013, value.getTraceSQL());
        }
        return int1;
    }
    
    private static Value[] getCompareRow(final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n, final WindowFrameBound windowFrameBound, final boolean b) {
        final int n2 = sortOrder.getQueryColumnIndexes()[0];
        final Value[] array = list.get(n);
        final Value value = array[n2];
        final int valueType = value.getValueType();
        final Value valueOffset = getValueOffset(windowFrameBound, list.get(n), sessionLocal);
        Value value2 = null;
        Label_0332: {
            switch (valueType) {
                case 0: {
                    value2 = ValueNull.INSTANCE;
                    break Label_0332;
                }
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34: {
                    final BinaryOperation.OpType opType = (b ^ (sortOrder.getSortTypes()[0] & 0x1) != 0x0) ? BinaryOperation.OpType.PLUS : BinaryOperation.OpType.MINUS;
                    try {
                        value2 = new BinaryOperation(opType, ValueExpression.get(value), ValueExpression.get(valueOffset)).optimize(sessionLocal).getValue(sessionLocal).convertTo(valueType);
                        break Label_0332;
                    }
                    catch (final DbException ex) {
                        switch (ex.getErrorCode()) {
                            case 22003:
                            case 22004: {
                                return null;
                            }
                            default: {
                                throw ex;
                            }
                        }
                    }
                    break;
                }
            }
            throw DbException.getInvalidValueException("unsupported type of sort key for RANGE units", value.getTraceSQL());
        }
        final Value[] array2 = array.clone();
        array2[n2] = value2;
        return array2;
    }
    
    private static Value getValueOffset(final WindowFrameBound windowFrameBound, final Value[] array, final SessionLocal sessionLocal) {
        final Value value = windowFrameBound.isVariable() ? array[windowFrameBound.getExpressionIndex()] : windowFrameBound.getValue().getValue(sessionLocal);
        if (value == ValueNull.INSTANCE || value.getSignum() < 0) {
            throw DbException.get(22013, value.getTraceSQL());
        }
        return value;
    }
    
    public WindowFrame(final WindowFrameUnits units, final WindowFrameBound starting, WindowFrameBound following, final WindowFrameExclusion exclusion) {
        this.units = units;
        this.starting = starting;
        if (following != null && following.getType() == WindowFrameBoundType.CURRENT_ROW) {
            following = null;
        }
        this.following = following;
        this.exclusion = exclusion;
    }
    
    public WindowFrameUnits getUnits() {
        return this.units;
    }
    
    public WindowFrameBound getStarting() {
        return this.starting;
    }
    
    public WindowFrameBound getFollowing() {
        return this.following;
    }
    
    public WindowFrameExclusion getExclusion() {
        return this.exclusion;
    }
    
    public boolean isValid() {
        final WindowFrameBoundType type = this.starting.getType();
        final WindowFrameBoundType o = (this.following != null) ? this.following.getType() : WindowFrameBoundType.CURRENT_ROW;
        return type != WindowFrameBoundType.UNBOUNDED_FOLLOWING && o != WindowFrameBoundType.UNBOUNDED_PRECEDING && type.compareTo(o) <= 0;
    }
    
    public boolean isVariableBounds() {
        return this.starting.isVariable() || (this.following != null && this.following.isVariable());
    }
    
    void mapColumns(final ColumnResolver columnResolver, final int n, final int n2) {
        this.starting.mapColumns(columnResolver, n, n2);
        if (this.following != null) {
            this.following.mapColumns(columnResolver, n, n2);
        }
    }
    
    void optimize(final SessionLocal sessionLocal) {
        this.starting.optimize(sessionLocal);
        if (this.following != null) {
            this.following.optimize(sessionLocal);
        }
    }
    
    void updateAggregate(final SessionLocal sessionLocal, final int n) {
        this.starting.updateAggregate(sessionLocal, n);
        if (this.following != null) {
            this.following.updateAggregate(sessionLocal, n);
        }
    }
    
    public Iterator<Value[]> iterator(final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n, final boolean b) {
        int index = this.getIndex(sessionLocal, list, sortOrder, n, this.starting, false);
        int n2 = (this.following != null) ? this.getIndex(sessionLocal, list, sortOrder, n, this.following, true) : ((this.units == WindowFrameUnits.ROWS) ? n : toGroupEnd(list, sortOrder, n, list.size() - 1));
        if (n2 < index) {
            return Collections.emptyIterator();
        }
        final int size = list.size();
        if (index >= size || n2 < 0) {
            return Collections.emptyIterator();
        }
        if (index < 0) {
            index = 0;
        }
        if (n2 >= size) {
            n2 = size - 1;
        }
        return (this.exclusion != WindowFrameExclusion.EXCLUDE_NO_OTHERS) ? this.complexIterator(list, sortOrder, n, index, n2, b) : plainIterator(list, index, n2, b);
    }
    
    public int getStartIndex(final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n) {
        if (this.exclusion != WindowFrameExclusion.EXCLUDE_NO_OTHERS) {
            throw new UnsupportedOperationException();
        }
        int index = this.getIndex(sessionLocal, list, sortOrder, n, this.starting, false);
        if (index < 0) {
            index = 0;
        }
        return index;
    }
    
    private int getEndIndex(final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n) {
        if (this.exclusion != WindowFrameExclusion.EXCLUDE_NO_OTHERS) {
            throw new UnsupportedOperationException();
        }
        int n2 = (this.following != null) ? this.getIndex(sessionLocal, list, sortOrder, n, this.following, true) : ((this.units == WindowFrameUnits.ROWS) ? n : toGroupEnd(list, sortOrder, n, list.size() - 1));
        final int size = list.size();
        if (n2 >= size) {
            n2 = size - 1;
        }
        return n2;
    }
    
    private int getIndex(final SessionLocal sessionLocal, final ArrayList<Value[]> list, final SortOrder sortOrder, final int n, final WindowFrameBound windowFrameBound, final boolean b) {
        final int size = list.size();
        final int n2 = size - 1;
        int n3 = 0;
        Label_0941: {
            switch (windowFrameBound.getType()) {
                case UNBOUNDED_PRECEDING: {
                    n3 = -1;
                    break;
                }
                case PRECEDING: {
                    switch (this.units) {
                        case ROWS: {
                            final int intOffset = getIntOffset(windowFrameBound, list.get(n), sessionLocal);
                            n3 = ((intOffset > n) ? -1 : (n - intOffset));
                            break Label_0941;
                        }
                        case GROUPS: {
                            int intOffset2 = getIntOffset(windowFrameBound, list.get(n), sessionLocal);
                            if (!b) {
                                for (n3 = toGroupStart(list, sortOrder, n, 0); intOffset2 > 0 && n3 > 0; --intOffset2, n3 = toGroupStart(list, sortOrder, n3 - 1, 0)) {}
                                if (intOffset2 > 0) {
                                    n3 = -1;
                                    break Label_0941;
                                }
                                break Label_0941;
                            }
                            else {
                                if (intOffset2 == 0) {
                                    n3 = toGroupEnd(list, sortOrder, n, n2);
                                    break Label_0941;
                                }
                                for (n3 = n; intOffset2 > 0 && n3 >= 0; --intOffset2, n3 = toGroupStart(list, sortOrder, n3, 0) - 1) {}
                                break Label_0941;
                            }
                            break;
                        }
                        case RANGE: {
                            final Value[] compareRow = getCompareRow(sessionLocal, list, sortOrder, n, windowFrameBound, false);
                            if (compareRow == null) {
                                n3 = -1;
                                break Label_0941;
                            }
                            n3 = Collections.binarySearch(list, compareRow, sortOrder);
                            if (n3 >= 0) {
                                if (!b) {
                                    while (n3 > 0 && sortOrder.compare(compareRow, (Value[])list.get(n3 - 1)) == 0) {
                                        --n3;
                                    }
                                    break Label_0941;
                                }
                                while (n3 < n2 && sortOrder.compare(compareRow, (Value[])list.get(n3 + 1)) == 0) {
                                    ++n3;
                                }
                                break Label_0941;
                            }
                            else {
                                n3 ^= -1;
                                if (b) {
                                    --n3;
                                    break Label_0941;
                                }
                                if (n3 == 0) {
                                    n3 = -1;
                                    break Label_0941;
                                }
                                break Label_0941;
                            }
                            break;
                        }
                        default: {
                            throw DbException.getUnsupportedException("units=" + this.units);
                        }
                    }
                    break;
                }
                case CURRENT_ROW: {
                    switch (this.units) {
                        case ROWS: {
                            n3 = n;
                            break Label_0941;
                        }
                        case GROUPS:
                        case RANGE: {
                            n3 = (b ? toGroupEnd(list, sortOrder, n, n2) : toGroupStart(list, sortOrder, n, 0));
                            break Label_0941;
                        }
                        default: {
                            throw DbException.getUnsupportedException("units=" + this.units);
                        }
                    }
                    break;
                }
                case FOLLOWING: {
                    switch (this.units) {
                        case ROWS: {
                            final int intOffset3 = getIntOffset(windowFrameBound, list.get(n), sessionLocal);
                            n3 = ((intOffset3 > n2 - n) ? size : (n + intOffset3));
                            break Label_0941;
                        }
                        case GROUPS: {
                            int intOffset4 = getIntOffset(windowFrameBound, list.get(n), sessionLocal);
                            if (b) {
                                for (n3 = toGroupEnd(list, sortOrder, n, n2); intOffset4 > 0 && n3 < n2; --intOffset4, n3 = toGroupEnd(list, sortOrder, n3 + 1, n2)) {}
                                if (intOffset4 > 0) {
                                    n3 = size;
                                    break Label_0941;
                                }
                                break Label_0941;
                            }
                            else {
                                if (intOffset4 == 0) {
                                    n3 = toGroupStart(list, sortOrder, n, 0);
                                    break Label_0941;
                                }
                                for (n3 = n; intOffset4 > 0 && n3 <= n2; --intOffset4, n3 = toGroupEnd(list, sortOrder, n3, n2) + 1) {}
                                break Label_0941;
                            }
                            break;
                        }
                        case RANGE: {
                            final Value[] compareRow2 = getCompareRow(sessionLocal, list, sortOrder, n, windowFrameBound, true);
                            if (compareRow2 == null) {
                                n3 = size;
                                break Label_0941;
                            }
                            n3 = Collections.binarySearch(list, compareRow2, sortOrder);
                            if (n3 >= 0) {
                                if (b) {
                                    while (n3 < n2 && sortOrder.compare(compareRow2, (Value[])list.get(n3 + 1)) == 0) {
                                        ++n3;
                                    }
                                    break Label_0941;
                                }
                                while (n3 > 0 && sortOrder.compare(compareRow2, (Value[])list.get(n3 - 1)) == 0) {
                                    --n3;
                                }
                                break Label_0941;
                            }
                            else {
                                n3 ^= -1;
                                if (b && n3 != size) {
                                    --n3;
                                    break Label_0941;
                                }
                                break Label_0941;
                            }
                            break;
                        }
                        default: {
                            throw DbException.getUnsupportedException("units=" + this.units);
                        }
                    }
                    break;
                }
                case UNBOUNDED_FOLLOWING: {
                    n3 = size;
                    break;
                }
                default: {
                    throw DbException.getUnsupportedException("window frame bound type=" + windowFrameBound.getType());
                }
            }
        }
        return n3;
    }
    
    private Iterator<Value[]> complexIterator(final ArrayList<Value[]> list, final SortOrder sortOrder, final int index, int n, int n2, final boolean b) {
        if (this.exclusion == WindowFrameExclusion.EXCLUDE_CURRENT_ROW) {
            if (index >= n) {
                if (index <= n2) {
                    if (index == n) {
                        ++n;
                    }
                    else {
                        if (index != n2) {
                            return biIterator(list, n, index - 1, index + 1, n2, b);
                        }
                        --n2;
                    }
                }
            }
        }
        else {
            int groupStart = toGroupStart(list, sortOrder, index, n);
            int groupEnd = toGroupEnd(list, sortOrder, index, n2);
            int n3 = (this.exclusion == WindowFrameExclusion.EXCLUDE_TIES) ? 1 : 0;
            if (n3 != 0) {
                if (index == groupStart) {
                    ++groupStart;
                    n3 = 0;
                }
                else if (index == groupEnd) {
                    --groupEnd;
                    n3 = 0;
                }
            }
            if (groupStart <= groupEnd && groupEnd >= n) {
                if (groupStart <= n2) {
                    if (n3 != 0) {
                        if (n == groupStart) {
                            if (n2 == groupEnd) {
                                return Collections.singleton(list.get(index)).iterator();
                            }
                            return biIterator(list, index, index, groupEnd + 1, n2, b);
                        }
                        else {
                            if (n2 == groupEnd) {
                                return biIterator(list, n, groupStart - 1, index, index, b);
                            }
                            return triIterator(list, n, groupStart - 1, index, index, groupEnd + 1, n2, b);
                        }
                    }
                    else if (n >= groupStart) {
                        n = groupEnd + 1;
                    }
                    else {
                        if (n2 > groupEnd) {
                            return biIterator(list, n, groupStart - 1, groupEnd + 1, n2, b);
                        }
                        n2 = groupStart - 1;
                    }
                }
            }
        }
        return plainIterator(list, n, n2, b);
    }
    
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append(this.units.getSQL());
        if (this.following == null) {
            sb.append(' ');
            this.starting.getSQL(sb, false, n);
        }
        else {
            sb.append(" BETWEEN ");
            this.starting.getSQL(sb, false, n).append(" AND ");
            this.following.getSQL(sb, true, n);
        }
        if (this.exclusion != WindowFrameExclusion.EXCLUDE_NO_OTHERS) {
            sb.append(' ').append(this.exclusion.getSQL());
        }
        return sb;
    }
    
    private abstract static class Itr implements Iterator<Value[]>
    {
        final ArrayList<Value[]> orderedRows;
        int cursor;
        
        Itr(final ArrayList<Value[]> orderedRows) {
            this.orderedRows = orderedRows;
        }
    }
    
    private static class PlainItr extends Itr
    {
        final int endIndex;
        
        PlainItr(final ArrayList<Value[]> list, final int cursor, final int endIndex) {
            super(list);
            this.endIndex = endIndex;
            this.cursor = cursor;
        }
        
        @Override
        public boolean hasNext() {
            return this.cursor <= this.endIndex;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor > this.endIndex) {
                throw new NoSuchElementException();
            }
            return this.orderedRows.get(this.cursor++);
        }
    }
    
    private static class PlainReverseItr extends Itr
    {
        final int startIndex;
        
        PlainReverseItr(final ArrayList<Value[]> list, final int startIndex, final int cursor) {
            super(list);
            this.startIndex = startIndex;
            this.cursor = cursor;
        }
        
        @Override
        public boolean hasNext() {
            return this.cursor >= this.startIndex;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor < this.startIndex) {
                throw new NoSuchElementException();
            }
            return this.orderedRows.get(this.cursor--);
        }
    }
    
    private static class BiItr extends PlainItr
    {
        final int end1;
        final int start1;
        
        BiItr(final ArrayList<Value[]> list, final int n, final int end1, final int start1, final int n2) {
            super(list, n, n2);
            this.end1 = end1;
            this.start1 = start1;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor > this.endIndex) {
                throw new NoSuchElementException();
            }
            final Value[] array = this.orderedRows.get(this.cursor);
            this.cursor = ((this.cursor != this.end1) ? (this.cursor + 1) : this.start1);
            return array;
        }
    }
    
    private static class BiReverseItr extends PlainReverseItr
    {
        final int end1;
        final int start1;
        
        BiReverseItr(final ArrayList<Value[]> list, final int n, final int end1, final int start1, final int n2) {
            super(list, n, n2);
            this.end1 = end1;
            this.start1 = start1;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor < this.startIndex) {
                throw new NoSuchElementException();
            }
            final Value[] array = this.orderedRows.get(this.cursor);
            this.cursor = ((this.cursor != this.start1) ? (this.cursor - 1) : this.end1);
            return array;
        }
    }
    
    private static final class TriItr extends BiItr
    {
        private final int end2;
        private final int start2;
        
        TriItr(final ArrayList<Value[]> list, final int n, final int n2, final int n3, final int end2, final int start2, final int n4) {
            super(list, n, n2, n3, n4);
            this.end2 = end2;
            this.start2 = start2;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor > this.endIndex) {
                throw new NoSuchElementException();
            }
            final Value[] array = this.orderedRows.get(this.cursor);
            this.cursor = ((this.cursor != this.end1) ? ((this.cursor != this.end2) ? (this.cursor + 1) : this.start2) : this.start1);
            return array;
        }
    }
    
    private static final class TriReverseItr extends BiReverseItr
    {
        private final int end2;
        private final int start2;
        
        TriReverseItr(final ArrayList<Value[]> list, final int n, final int n2, final int n3, final int end2, final int start2, final int n4) {
            super(list, n, n2, n3, n4);
            this.end2 = end2;
            this.start2 = start2;
        }
        
        @Override
        public Value[] next() {
            if (this.cursor < this.startIndex) {
                throw new NoSuchElementException();
            }
            final Value[] array = this.orderedRows.get(this.cursor);
            this.cursor = ((this.cursor != this.start1) ? ((this.cursor != this.start2) ? (this.cursor - 1) : this.end2) : this.end1);
            return array;
        }
    }
}
