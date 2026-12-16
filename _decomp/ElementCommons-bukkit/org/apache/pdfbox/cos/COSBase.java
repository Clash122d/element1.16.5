// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.cos;

import java.io.IOException;
import org.apache.pdfbox.pdmodel.common.COSObjectable;

public abstract class COSBase implements COSObjectable
{
    private boolean direct;
    
    @Override
    public COSBase getCOSObject() {
        return this;
    }
    
    public abstract Object accept(final ICOSVisitor p0) throws IOException;
    
    public boolean isDirect() {
        return this.direct;
    }
    
    public void setDirect(final boolean direct) {
        this.direct = direct;
    }
}
