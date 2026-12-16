// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula;

import org.apache.poi.ss.formula.eval.ValueEval;

final class PlainValueCellCacheEntry extends CellCacheEntry
{
    public PlainValueCellCacheEntry(final ValueEval value) {
        this.updateValue(value);
    }
}
