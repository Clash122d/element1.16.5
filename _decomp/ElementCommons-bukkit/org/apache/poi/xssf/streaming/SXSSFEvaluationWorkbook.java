// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.streaming;

import org.apache.poi.ss.formula.FormulaParsingWorkbook;
import org.apache.poi.ss.formula.FormulaParser;
import org.apache.poi.ss.formula.FormulaType;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.EvaluationCell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.formula.EvaluationSheet;
import org.apache.poi.util.Internal;
import org.apache.poi.xssf.usermodel.BaseXSSFEvaluationWorkbook;

@Internal
public final class SXSSFEvaluationWorkbook extends BaseXSSFEvaluationWorkbook
{
    private final SXSSFWorkbook _sxssfBook;
    
    public static SXSSFEvaluationWorkbook create(final SXSSFWorkbook book) {
        if (book == null) {
            return null;
        }
        return new SXSSFEvaluationWorkbook(book);
    }
    
    private SXSSFEvaluationWorkbook(final SXSSFWorkbook book) {
        super(book.getXSSFWorkbook());
        this._sxssfBook = book;
    }
    
    @Override
    public int getSheetIndex(final EvaluationSheet evalSheet) {
        final SXSSFSheet sheet = ((SXSSFEvaluationSheet)evalSheet).getSXSSFSheet();
        return this._sxssfBook.getSheetIndex(sheet);
    }
    
    @Override
    public EvaluationSheet getSheet(final int sheetIndex) {
        return new SXSSFEvaluationSheet(this._sxssfBook.getSheetAt(sheetIndex));
    }
    
    @Override
    public Ptg[] getFormulaTokens(final EvaluationCell evalCell) {
        final SXSSFCell cell = ((SXSSFEvaluationCell)evalCell).getSXSSFCell();
        return FormulaParser.parse(cell.getCellFormula(), this, FormulaType.CELL, this._sxssfBook.getSheetIndex(cell.getSheet()));
    }
}
