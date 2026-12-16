// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator.markedcontent;

import java.io.IOException;
import java.util.Iterator;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import org.apache.pdfbox.contentstream.operator.Operator;
import org.apache.pdfbox.contentstream.operator.OperatorProcessor;

public class BeginMarkedContentSequenceWithProperties extends OperatorProcessor
{
    @Override
    public void process(final Operator operator, final List<COSBase> arguments) throws IOException {
        COSName tag = null;
        COSDictionary properties = null;
        for (final COSBase argument : arguments) {
            if (argument instanceof COSName) {
                tag = (COSName)argument;
            }
            else {
                if (!(argument instanceof COSDictionary)) {
                    continue;
                }
                properties = (COSDictionary)argument;
            }
        }
        this.context.beginMarkedContentSequence(tag, properties);
    }
    
    @Override
    public String getName() {
        return "BDC";
    }
}
