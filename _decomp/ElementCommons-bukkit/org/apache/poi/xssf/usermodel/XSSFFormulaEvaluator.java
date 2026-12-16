// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.formula.BaseFormulaEvaluator;
import org.apache.poi.ss.formula.EvaluationCell;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.formula.EvaluationWorkbook;
import org.apache.poi.ss.formula.WorkbookEvaluator;
import org.apache.poi.ss.formula.udf.UDFFinder;
import org.apache.poi.ss.formula.IStabilityClassifier;

public final class XSSFFormulaEvaluator extends BaseXSSFFormulaEvaluator
{
    private final XSSFWorkbook _book;
    
    public XSSFFormulaEvaluator(final XSSFWorkbook workbook) {
        this(workbook, null, null);
    }
    
    private XSSFFormulaEvaluator(final XSSFWorkbook workbook, final IStabilityClassifier stabilityClassifier, final UDFFinder udfFinder) {
        this(workbook, new WorkbookEvaluator(XSSFEvaluationWorkbook.create(workbook), stabilityClassifier, udfFinder));
    }
    
    protected XSSFFormulaEvaluator(final XSSFWorkbook workbook, final WorkbookEvaluator bookEvaluator) {
        super(bookEvaluator);
        this._book = workbook;
    }
    
    public static XSSFFormulaEvaluator create(final XSSFWorkbook workbook, final IStabilityClassifier stabilityClassifier, final UDFFinder udfFinder) {
        return new XSSFFormulaEvaluator(workbook, stabilityClassifier, udfFinder);
    }
    
    @Override
    public void notifySetFormula(final Cell cell) {
        this._bookEvaluator.notifyUpdateCell(new XSSFEvaluationCell((XSSFCell)cell));
    }
    
    @Override
    public void notifyDeleteCell(final Cell cell) {
        this._bookEvaluator.notifyDeleteCell(new XSSFEvaluationCell((XSSFCell)cell));
    }
    
    @Override
    public void notifyUpdateCell(final Cell cell) {
        this._bookEvaluator.notifyUpdateCell(new XSSFEvaluationCell((XSSFCell)cell));
    }
    
    public static void evaluateAllFormulaCells(final XSSFWorkbook wb) {
        BaseFormulaEvaluator.evaluateAllFormulaCells(wb);
    }
    
    @Override
    public XSSFCell evaluateInCell(final Cell cell) {
        return (XSSFCell)super.evaluateInCell(cell);
    }
    
    @Override
    public void evaluateAll() {
        BaseFormulaEvaluator.evaluateAllFormulaCells(this._book, this);
    }
    
    @Override
    protected EvaluationCell toEvaluationCell(final Cell cell) {
        if (!(cell instanceof XSSFCell)) {
            throw new IllegalArgumentException("Unexpected type of cell: " + cell.getClass() + ". Only XSSFCells can be evaluated.");
        }
        return new XSSFEvaluationCell((XSSFCell)cell);
    }
}
