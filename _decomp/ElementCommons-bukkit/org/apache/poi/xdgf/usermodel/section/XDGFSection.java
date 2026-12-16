// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xdgf.usermodel.section;

import org.apache.poi.util.Internal;
import com.microsoft.schemas.office.visio.x2012.main.CellType;
import java.util.HashMap;
import org.apache.poi.xdgf.usermodel.XDGFCell;
import java.util.Map;
import org.apache.poi.xdgf.usermodel.XDGFSheet;
import com.microsoft.schemas.office.visio.x2012.main.SectionType;

public abstract class XDGFSection
{
    protected SectionType _section;
    protected XDGFSheet _containingSheet;
    protected Map<String, XDGFCell> _cells;
    
    public static XDGFSection load(final SectionType section, final XDGFSheet containingSheet) {
        return XDGFSectionTypes.load(section, containingSheet);
    }
    
    protected XDGFSection(final SectionType section, final XDGFSheet containingSheet) {
        this._cells = new HashMap<String, XDGFCell>();
        this._section = section;
        this._containingSheet = containingSheet;
        for (final CellType cell : section.getCellArray()) {
            this._cells.put(cell.getN(), new XDGFCell(cell));
        }
    }
    
    @Internal
    public SectionType getXmlObject() {
        return this._section;
    }
    
    @Override
    public String toString() {
        return "<Section type=" + this._section.getN() + " from " + this._containingSheet + ">";
    }
    
    public abstract void setupMaster(final XDGFSection p0);
}
