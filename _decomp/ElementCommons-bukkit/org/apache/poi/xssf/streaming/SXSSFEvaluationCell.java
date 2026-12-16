// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.formula.EvaluationSheet;
import org.apache.poi.ss.formula.EvaluationCell;

final class SXSSFEvaluationCell implements EvaluationCell
{
    private final EvaluationSheet _evalSheet;
    private final SXSSFCell _cell;
    
    public SXSSFEvaluationCell(final SXSSFCell cell, final SXSSFEvaluationSheet evaluationSheet) {
        this._cell = cell;
        this._evalSheet = evaluationSheet;
    }
    
    public SXSSFEvaluationCell(final SXSSFCell cell) {
        this(cell, new SXSSFEvaluationSheet(cell.getSheet()));
    }
    
    @Override
    public Object getIdentityKey() {
        return this._cell;
    }
    
    public SXSSFCell getSXSSFCell() {
        return this._cell;
    }
    
    @Override
    public boolean getBooleanCellValue() {
        return this._cell.getBooleanCellValue();
    }
    
    @Override
    public CellType getCellType() {
        return this._cell.getCellType();
    }
    
    @Override
    public int getColumnIndex() {
        return this._cell.getColumnIndex();
    }
    
    @Override
    public int getErrorCellValue() {
        return this._cell.getErrorCellValue();
    }
    
    @Override
    public double getNumericCellValue() {
        return this._cell.getNumericCellValue();
    }
    
    @Override
    public int getRowIndex() {
        return this._cell.getRowIndex();
    }
    
    @Override
    public EvaluationSheet getSheet() {
        return this._evalSheet;
    }
    
    @Override
    public String getStringCellValue() {
        return this._cell.getRichStringCellValue().getString();
    }
    
    @Override
    public CellRangeAddress getArrayFormulaRange() {
        return this._cell.getArrayFormulaRange();
    }
    
    @Override
    public boolean isPartOfArrayFormulaGroup() {
        return this._cell.isPartOfArrayFormulaGroup();
    }
    
    @Override
    public CellType getCachedFormulaResultType() {
        return this._cell.getCachedFormulaResultType();
    }
}
