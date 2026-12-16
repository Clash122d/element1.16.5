// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula;

import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellType;

public interface EvaluationCell
{
    Object getIdentityKey();
    
    EvaluationSheet getSheet();
    
    int getRowIndex();
    
    int getColumnIndex();
    
    CellType getCellType();
    
    double getNumericCellValue();
    
    String getStringCellValue();
    
    boolean getBooleanCellValue();
    
    int getErrorCellValue();
    
    CellRangeAddress getArrayFormulaRange();
    
    boolean isPartOfArrayFormulaGroup();
    
    CellType getCachedFormulaResultType();
}
