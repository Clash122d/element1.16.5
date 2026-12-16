// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.table;

import ru.elementcraft.commons.__libraries__.h2.index.VirtualConstructedTableIndex;
import ru.elementcraft.commons.__libraries__.h2.index.Index;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.schema.Schema;

public abstract class VirtualConstructedTable extends VirtualTable
{
    protected VirtualConstructedTable(final Schema schema, final int n, final String s) {
        super(schema, n, s);
    }
    
    public abstract ResultInterface getResult(final SessionLocal p0);
    
    @Override
    public Index getScanIndex(final SessionLocal sessionLocal) {
        return new VirtualConstructedTableIndex(this, IndexColumn.wrap(this.columns));
    }
    
    @Override
    public long getMaxDataModificationId() {
        return Long.MAX_VALUE;
    }
}
