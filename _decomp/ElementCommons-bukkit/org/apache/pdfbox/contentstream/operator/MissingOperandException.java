// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.contentstream.operator;

import org.apache.pdfbox.cos.COSBase;
import java.util.List;
import java.io.IOException;

public final class MissingOperandException extends IOException
{
    public MissingOperandException(final Operator operator, final List<COSBase> operands) {
        super("Operator " + operator.getName() + " has too few operands: " + operands);
    }
}
