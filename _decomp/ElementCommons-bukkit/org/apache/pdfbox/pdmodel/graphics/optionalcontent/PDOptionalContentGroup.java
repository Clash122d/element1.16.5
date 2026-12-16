// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics.optionalcontent;

import org.apache.pdfbox.rendering.RenderDestination;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.documentinterchange.markedcontent.PDPropertyList;

public class PDOptionalContentGroup extends PDPropertyList
{
    public PDOptionalContentGroup(final String name) {
        this.dict.setItem(COSName.TYPE, COSName.OCG);
        this.setName(name);
    }
    
    public PDOptionalContentGroup(final COSDictionary dict) {
        super(dict);
        if (!dict.getItem(COSName.TYPE).equals(COSName.OCG)) {
            throw new IllegalArgumentException("Provided dictionary is not of type '" + COSName.OCG + "'");
        }
    }
    
    public String getName() {
        return this.dict.getString(COSName.NAME);
    }
    
    public void setName(final String name) {
        this.dict.setString(COSName.NAME, name);
    }
    
    public RenderState getRenderState(final RenderDestination destination) {
        COSName state = null;
        final COSDictionary usage = (COSDictionary)this.dict.getDictionaryObject("Usage");
        if (usage != null) {
            if (RenderDestination.PRINT.equals(destination)) {
                final COSDictionary print = (COSDictionary)usage.getDictionaryObject("Print");
                state = ((print == null) ? null : ((COSName)print.getDictionaryObject("PrintState")));
            }
            else if (RenderDestination.VIEW.equals(destination)) {
                final COSDictionary view = (COSDictionary)usage.getDictionaryObject("View");
                state = ((view == null) ? null : ((COSName)view.getDictionaryObject("ViewState")));
            }
            if (state == null) {
                final COSDictionary export = (COSDictionary)usage.getDictionaryObject("Export");
                state = ((export == null) ? null : ((COSName)export.getDictionaryObject("ExportState")));
            }
        }
        return (state == null) ? null : RenderState.valueOf(state);
    }
    
    @Override
    public String toString() {
        return super.toString() + " (" + this.getName() + ")";
    }
    
    public enum RenderState
    {
        ON(COSName.ON), 
        OFF(COSName.OFF);
        
        private final COSName name;
        
        private RenderState(final COSName value) {
            this.name = value;
        }
        
        public static RenderState valueOf(final COSName state) {
            if (state == null) {
                return null;
            }
            return valueOf(state.getName().toUpperCase());
        }
        
        public COSName getName() {
            return this.name;
        }
    }
}
