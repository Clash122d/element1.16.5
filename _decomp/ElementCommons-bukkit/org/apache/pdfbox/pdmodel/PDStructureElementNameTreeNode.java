// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.documentinterchange.logicalstructure.PDStructureElement;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;

public class PDStructureElementNameTreeNode extends PDNameTreeNode<PDStructureElement>
{
    public PDStructureElementNameTreeNode() {
    }
    
    public PDStructureElementNameTreeNode(final COSDictionary dic) {
        super(dic);
    }
    
    @Override
    protected PDStructureElement convertCOSToPD(final COSBase base) throws IOException {
        return new PDStructureElement((COSDictionary)base);
    }
    
    @Override
    protected PDNameTreeNode<PDStructureElement> createChildNode(final COSDictionary dic) {
        return new PDStructureElementNameTreeNode(dic);
    }
}
