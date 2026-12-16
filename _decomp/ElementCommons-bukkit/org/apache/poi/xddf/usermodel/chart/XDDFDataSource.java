// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel.chart;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrVal;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrData;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumVal;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumData;

public interface XDDFDataSource<T>
{
    int getPointCount();
    
    T getPointAt(final int p0);
    
    boolean isLiteral();
    
    boolean isCellRange();
    
    boolean isReference();
    
    boolean isNumeric();
    
    int getColIndex();
    
    String getDataRangeReference();
    
    String getFormula();
    
    String getFormatCode();
    
    @Internal
    default void fillNumericalCache(final CTNumData cache) {
        final String formatCode = this.getFormatCode();
        if (formatCode == null) {
            if (cache.isSetFormatCode()) {
                cache.unsetFormatCode();
            }
        }
        else {
            cache.setFormatCode(formatCode);
        }
        cache.setPtArray(null);
        final int numOfPoints = this.getPointCount();
        int effectiveNumOfPoints = 0;
        for (int i = 0; i < numOfPoints; ++i) {
            final Object value = this.getPointAt(i);
            if (value != null) {
                final CTNumVal ctNumVal = cache.addNewPt();
                ctNumVal.setIdx(i);
                ctNumVal.setV(value.toString());
                ++effectiveNumOfPoints;
            }
        }
        if (effectiveNumOfPoints == 0) {
            cache.unsetPtCount();
        }
        else if (cache.isSetPtCount()) {
            cache.getPtCount().setVal(numOfPoints);
        }
        else {
            cache.addNewPtCount().setVal(numOfPoints);
        }
    }
    
    @Internal
    default void fillStringCache(final CTStrData cache) {
        cache.setPtArray(null);
        final int numOfPoints = this.getPointCount();
        int effectiveNumOfPoints = 0;
        for (int i = 0; i < numOfPoints; ++i) {
            final Object value = this.getPointAt(i);
            if (value != null) {
                final CTStrVal ctStrVal = cache.addNewPt();
                ctStrVal.setIdx(i);
                ctStrVal.setV(value.toString());
                ++effectiveNumOfPoints;
            }
        }
        if (effectiveNumOfPoints == 0) {
            if (cache.isSetPtCount()) {
                cache.unsetPtCount();
            }
        }
        else if (cache.isSetPtCount()) {
            cache.getPtCount().setVal(numOfPoints);
        }
        else {
            cache.addNewPtCount().setVal(numOfPoints);
        }
    }
}
