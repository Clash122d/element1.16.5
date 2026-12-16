// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.classfile;

final class ExceptionTableEntry
{
    int itsStartLabel;
    int itsEndLabel;
    int itsHandlerLabel;
    short itsCatchType;
    
    ExceptionTableEntry(final int startLabel, final int endLabel, final int handlerLabel, final short catchType) {
        this.itsStartLabel = startLabel;
        this.itsEndLabel = endLabel;
        this.itsHandlerLabel = handlerLabel;
        this.itsCatchType = catchType;
    }
}
