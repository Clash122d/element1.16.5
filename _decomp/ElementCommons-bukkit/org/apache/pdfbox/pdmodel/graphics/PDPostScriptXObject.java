// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.graphics;

import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSStream;

public class PDPostScriptXObject extends PDXObject
{
    public PDPostScriptXObject(final COSStream stream) {
        super(stream, COSName.PS);
    }
}
