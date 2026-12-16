// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionFactory;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.interactive.action.PDActionJavaScript;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;

public class PDJavascriptNameTreeNode extends PDNameTreeNode<PDActionJavaScript>
{
    public PDJavascriptNameTreeNode() {
    }
    
    public PDJavascriptNameTreeNode(final COSDictionary dic) {
        super(dic);
    }
    
    @Override
    protected PDActionJavaScript convertCOSToPD(final COSBase base) throws IOException {
        if (!(base instanceof COSDictionary)) {
            throw new IOException("Error creating Javascript object, expected a COSDictionary and not " + base);
        }
        return (PDActionJavaScript)PDActionFactory.createAction((COSDictionary)base);
    }
    
    @Override
    protected PDNameTreeNode<PDActionJavaScript> createChildNode(final COSDictionary dic) {
        return new PDJavascriptNameTreeNode(dic);
    }
}
