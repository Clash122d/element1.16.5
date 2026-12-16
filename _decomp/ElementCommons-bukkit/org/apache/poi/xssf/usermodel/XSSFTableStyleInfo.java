// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xssf.usermodel;

import org.apache.poi.ss.usermodel.TableStyle;
import org.apache.poi.xssf.model.StylesTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableStyleInfo;
import org.apache.poi.ss.usermodel.TableStyleInfo;

public class XSSFTableStyleInfo implements TableStyleInfo
{
    private final CTTableStyleInfo styleInfo;
    private final StylesTable stylesTable;
    private TableStyle style;
    private boolean columnStripes;
    private boolean rowStripes;
    private boolean firstColumn;
    private boolean lastColumn;
    
    public XSSFTableStyleInfo(final StylesTable stylesTable, final CTTableStyleInfo tableStyleInfo) {
        this.columnStripes = tableStyleInfo.getShowColumnStripes();
        this.rowStripes = tableStyleInfo.getShowRowStripes();
        this.firstColumn = tableStyleInfo.getShowFirstColumn();
        this.lastColumn = tableStyleInfo.getShowLastColumn();
        this.style = stylesTable.getTableStyle(tableStyleInfo.getName());
        this.stylesTable = stylesTable;
        this.styleInfo = tableStyleInfo;
    }
    
    @Override
    public boolean isShowColumnStripes() {
        return this.columnStripes;
    }
    
    public void setShowColumnStripes(final boolean show) {
        this.columnStripes = show;
        this.styleInfo.setShowColumnStripes(show);
    }
    
    @Override
    public boolean isShowRowStripes() {
        return this.rowStripes;
    }
    
    public void setShowRowStripes(final boolean show) {
        this.rowStripes = show;
        this.styleInfo.setShowRowStripes(show);
    }
    
    @Override
    public boolean isShowFirstColumn() {
        return this.firstColumn;
    }
    
    public void setFirstColumn(final boolean showFirstColumn) {
        this.firstColumn = showFirstColumn;
        this.styleInfo.setShowFirstColumn(showFirstColumn);
    }
    
    @Override
    public boolean isShowLastColumn() {
        return this.lastColumn;
    }
    
    public void setLastColumn(final boolean showLastColumn) {
        this.lastColumn = showLastColumn;
        this.styleInfo.setShowLastColumn(showLastColumn);
    }
    
    @Override
    public String getName() {
        return this.style.getName();
    }
    
    public void setName(final String name) {
        this.styleInfo.setName(name);
        this.style = this.stylesTable.getTableStyle(name);
    }
    
    @Override
    public TableStyle getStyle() {
        return this.style;
    }
}
