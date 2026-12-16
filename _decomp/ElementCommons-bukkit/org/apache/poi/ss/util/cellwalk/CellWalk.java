// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.util.cellwalk;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.util.ArithmeticUtils;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.Sheet;

public class CellWalk
{
    private final Sheet sheet;
    private final CellRangeAddress range;
    private boolean traverseEmptyCells;
    
    public CellWalk(final Sheet sheet, final CellRangeAddress range) {
        this.sheet = sheet;
        this.range = range;
        this.traverseEmptyCells = false;
    }
    
    public boolean isTraverseEmptyCells() {
        return this.traverseEmptyCells;
    }
    
    public void setTraverseEmptyCells(final boolean traverseEmptyCells) {
        this.traverseEmptyCells = traverseEmptyCells;
    }
    
    public void traverse(final CellHandler handler) {
        final int firstRow = this.range.getFirstRow();
        final int lastRow = this.range.getLastRow();
        final int firstColumn = this.range.getFirstColumn();
        final int lastColumn = this.range.getLastColumn();
        final int width = lastColumn - firstColumn + 1;
        final SimpleCellWalkContext ctx = new SimpleCellWalkContext();
        ctx.rowNumber = firstRow;
        while (ctx.rowNumber <= lastRow) {
            final Row currentRow = this.sheet.getRow(ctx.rowNumber);
            if (currentRow != null) {
                ctx.colNumber = firstColumn;
                while (ctx.colNumber <= lastColumn) {
                    final Cell currentCell = currentRow.getCell(ctx.colNumber);
                    if (currentCell != null) {
                        if (!this.isEmpty(currentCell) || this.traverseEmptyCells) {
                            final long rowSize = ArithmeticUtils.mulAndCheck(ArithmeticUtils.subAndCheck(ctx.rowNumber, firstRow), (long)width);
                            ctx.ordinalNumber = ArithmeticUtils.addAndCheck(rowSize, ctx.colNumber - firstColumn + 1);
                            handler.onCell(currentCell, ctx);
                        }
                    }
                    ++ctx.colNumber;
                }
            }
            ++ctx.rowNumber;
        }
    }
    
    private boolean isEmpty(final Cell cell) {
        return cell.getCellType() == CellType.BLANK;
    }
    
    private static class SimpleCellWalkContext implements CellWalkContext
    {
        private long ordinalNumber;
        private int rowNumber;
        private int colNumber;
        
        @Override
        public long getOrdinalNumber() {
            return this.ordinalNumber;
        }
        
        @Override
        public int getRowNumber() {
            return this.rowNumber;
        }
        
        @Override
        public int getColumnNumber() {
            return this.colNumber;
        }
    }
}
