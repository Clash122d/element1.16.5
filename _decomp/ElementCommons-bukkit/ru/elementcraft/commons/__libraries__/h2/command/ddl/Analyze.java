// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.ddl;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.result.Row;
import ru.elementcraft.commons.__libraries__.h2.index.Cursor;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.result.SearchRow;
import ru.elementcraft.commons.__libraries__.h2.table.TableType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.table.Table;

public class Analyze extends DefineCommand
{
    private int sampleRows;
    private Table table;
    
    public Analyze(final SessionLocal sessionLocal) {
        super(sessionLocal);
        this.sampleRows = sessionLocal.getDatabase().getSettings().analyzeSample;
    }
    
    public void setTable(final Table table) {
        this.table = table;
    }
    
    @Override
    public long update() {
        this.session.getUser().checkAdmin();
        final Database database = this.session.getDatabase();
        if (this.table != null) {
            analyzeTable(this.session, this.table, this.sampleRows, true);
        }
        else {
            final Iterator<Schema> iterator = database.getAllSchemasNoMeta().iterator();
            while (iterator.hasNext()) {
                final Iterator<Table> iterator2 = iterator.next().getAllTablesAndViews(null).iterator();
                while (iterator2.hasNext()) {
                    analyzeTable(this.session, iterator2.next(), this.sampleRows, true);
                }
            }
        }
        return 0L;
    }
    
    public static void analyzeTable(final SessionLocal sessionLocal, final Table table, final int n, final boolean b) {
        if (table.getTableType() != TableType.TABLE || table.isHidden() || sessionLocal == null || (!b && (sessionLocal.getDatabase().isSysTableLocked() || table.hasSelectTrigger())) || (table.isTemporary() && !table.isGlobalTemporary() && sessionLocal.findLocalTempTable(table.getName()) == null) || (table.isLockedExclusively() && !table.isLockedExclusivelyBy(sessionLocal)) || !sessionLocal.getUser().hasTableRight(table, 1) || sessionLocal.getCancel() != 0L) {
            return;
        }
        table.lock(sessionLocal, 0);
        final Column[] columns = table.getColumns();
        final int length = columns.length;
        if (length == 0) {
            return;
        }
        final Cursor find = table.getScanIndex(sessionLocal).find(sessionLocal, null, null);
        if (find.next()) {
            final SelectivityData[] array = new SelectivityData[length];
            for (int i = 0; i < length; ++i) {
                if (!DataType.isLargeObject(columns[i].getType().getValueType())) {
                    array[i] = new SelectivityData();
                }
            }
            long n2 = 0L;
            do {
                final Row value = find.get();
                for (int j = 0; j < length; ++j) {
                    final SelectivityData selectivityData = array[j];
                    if (selectivityData != null) {
                        selectivityData.add(value.getValue(j));
                    }
                }
                ++n2;
            } while ((n <= 0 || n2 < n) && find.next());
            for (int k = 0; k < length; ++k) {
                final SelectivityData selectivityData2 = array[k];
                if (selectivityData2 != null) {
                    columns[k].setSelectivity(selectivityData2.getSelectivity(n2));
                }
            }
        }
        else {
            for (int l = 0; l < length; ++l) {
                columns[l].setSelectivity(0);
            }
        }
        sessionLocal.getDatabase().updateMeta(sessionLocal, table);
    }
    
    public void setTop(final int sampleRows) {
        this.sampleRows = sampleRows;
    }
    
    @Override
    public int getType() {
        return 21;
    }
    
    private static final class SelectivityData
    {
        private long distinctCount;
        private int size;
        private int[] elements;
        private boolean zeroElement;
        private int maxSize;
        
        SelectivityData() {
            this.elements = new int[8];
            this.maxSize = 7;
        }
        
        void add(final Value value) {
            final int currentSize = this.currentSize();
            if (currentSize >= 10000) {
                this.size = 0;
                Arrays.fill(this.elements, 0);
                this.zeroElement = false;
                this.distinctCount += currentSize;
            }
            final int hashCode = value.hashCode();
            if (hashCode == 0) {
                this.zeroElement = true;
            }
            else {
                if (this.size >= this.maxSize) {
                    this.rehash();
                }
                this.add(hashCode);
            }
        }
        
        int getSelectivity(final long n) {
            int n2;
            if (n == 0L) {
                n2 = 0;
            }
            else {
                n2 = (int)(100L * (this.distinctCount + this.currentSize()) / n);
                if (n2 <= 0) {
                    n2 = 1;
                }
            }
            return n2;
        }
        
        private int currentSize() {
            int size = this.size;
            if (this.zeroElement) {
                ++size;
            }
            return size;
        }
        
        private void add(final int n) {
            final int length = this.elements.length;
            final int n2 = length - 1;
            int n3 = n & n2;
            int i = 1;
            do {
                final int n4 = this.elements[n3];
                if (n4 == 0) {
                    ++this.size;
                    this.elements[n3] = n;
                    return;
                }
                if (n4 == n) {
                    return;
                }
                n3 = (n3 + i++ & n2);
            } while (i <= length);
        }
        
        private void rehash() {
            this.size = 0;
            final int[] elements = this.elements;
            final int n = elements.length << 1;
            this.elements = new int[n];
            this.maxSize = (int)(n * 90L / 100L);
            for (final int n2 : elements) {
                if (n2 != 0) {
                    this.add(n2);
                }
            }
        }
    }
}
