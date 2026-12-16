// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import org.apache.bcel.generic.ALOAD;
import org.apache.xalan.xsltc.compiler.Stylesheet;
import org.apache.bcel.generic.Instruction;

public final class NodeSortRecordGenerator extends ClassGenerator
{
    private static final int TRANSLET_INDEX = 4;
    private final Instruction _aloadTranslet;
    
    public NodeSortRecordGenerator(final String className, final String superClassName, final String fileName, final int accessFlags, final String[] interfaces, final Stylesheet stylesheet) {
        super(className, superClassName, fileName, accessFlags, interfaces, stylesheet);
        this._aloadTranslet = new ALOAD(4);
    }
    
    public Instruction loadTranslet() {
        return this._aloadTranslet;
    }
    
    public boolean isExternal() {
        return true;
    }
}
