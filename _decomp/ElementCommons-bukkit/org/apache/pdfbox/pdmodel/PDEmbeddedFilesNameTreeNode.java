// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel;

import org.apache.pdfbox.pdmodel.common.COSObjectable;
import java.io.IOException;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.pdmodel.common.filespecification.PDComplexFileSpecification;
import org.apache.pdfbox.pdmodel.common.PDNameTreeNode;

public class PDEmbeddedFilesNameTreeNode extends PDNameTreeNode<PDComplexFileSpecification>
{
    public PDEmbeddedFilesNameTreeNode() {
    }
    
    public PDEmbeddedFilesNameTreeNode(final COSDictionary dic) {
        super(dic);
    }
    
    @Override
    protected PDComplexFileSpecification convertCOSToPD(final COSBase base) throws IOException {
        return new PDComplexFileSpecification((COSDictionary)base);
    }
    
    @Override
    protected PDNameTreeNode<PDComplexFileSpecification> createChildNode(final COSDictionary dic) {
        return new PDEmbeddedFilesNameTreeNode(dic);
    }
}
