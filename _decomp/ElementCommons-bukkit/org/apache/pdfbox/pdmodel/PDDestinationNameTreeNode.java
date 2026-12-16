// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDDestination;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.documentnavigation.destination.PDPageDestination;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;

public class PDDestinationNameTreeNode extends PDNameTreeNode<PDPageDestination>
{
    public PDDestinationNameTreeNode() {
    }
    
    public PDDestinationNameTreeNode(final COSDictionary dic) {
        super(dic);
    }
    
    @Override
    protected PDPageDestination convertCOSToPD(final COSBase base) throws IOException {
        COSBase destination = base;
        if (base instanceof COSDictionary) {
            destination = ((COSDictionary)base).getDictionaryObject(COSName.D);
        }
        return (PDPageDestination)PDDestination.create(destination);
    }
    
    @Override
    protected PDNameTreeNode<PDPageDestination> createChildNode(final COSDictionary dic) {
        return new PDDestinationNameTreeNode(dic);
    }
}
