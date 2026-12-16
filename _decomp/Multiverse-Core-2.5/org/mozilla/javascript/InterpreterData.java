// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript;

import org.mozilla.javascript.debug.DebuggableScript;
import java.io.Serializable;

final class InterpreterData implements Serializable, DebuggableScript
{
    static final long serialVersionUID = 5067677351589230234L;
    static final int INITIAL_MAX_ICODE_LENGTH = 1024;
    static final int INITIAL_STRINGTABLE_SIZE = 64;
    static final int INITIAL_NUMBERTABLE_SIZE = 64;
    String itsName;
    String itsSourceFile;
    boolean itsNeedsActivation;
    int itsFunctionType;
    String[] itsStringTable;
    double[] itsDoubleTable;
    InterpreterData[] itsNestedFunctions;
    Object[] itsRegExpLiterals;
    byte[] itsICode;
    int[] itsExceptionTable;
    int itsMaxVars;
    int itsMaxLocals;
    int itsMaxStack;
    int itsMaxFrameArray;
    String[] argNames;
    boolean[] argIsConst;
    int argCount;
    int itsMaxCalleeArgs;
    String encodedSource;
    int encodedSourceStart;
    int encodedSourceEnd;
    int languageVersion;
    boolean isStrict;
    boolean topLevel;
    Object[] literalIds;
    UintMap longJumps;
    int firstLinePC;
    InterpreterData parentData;
    boolean evalScriptFlag;
    
    InterpreterData(final int languageVersion, final String sourceFile, final String encodedSource, final boolean isStrict) {
        this.firstLinePC = -1;
        this.languageVersion = languageVersion;
        this.itsSourceFile = sourceFile;
        this.encodedSource = encodedSource;
        this.isStrict = isStrict;
        this.init();
    }
    
    InterpreterData(final InterpreterData parent) {
        this.firstLinePC = -1;
        this.parentData = parent;
        this.languageVersion = parent.languageVersion;
        this.itsSourceFile = parent.itsSourceFile;
        this.encodedSource = parent.encodedSource;
        this.isStrict = parent.isStrict;
        this.init();
    }
    
    private void init() {
        this.itsICode = new byte[1024];
        this.itsStringTable = new String[64];
    }
    
    @Override
    public boolean isTopLevel() {
        return this.topLevel;
    }
    
    @Override
    public boolean isFunction() {
        return this.itsFunctionType != 0;
    }
    
    @Override
    public String getFunctionName() {
        return this.itsName;
    }
    
    @Override
    public int getParamCount() {
        return this.argCount;
    }
    
    @Override
    public int getParamAndVarCount() {
        return this.argNames.length;
    }
    
    @Override
    public String getParamOrVarName(final int index) {
        return this.argNames[index];
    }
    
    public boolean getParamOrVarConst(final int index) {
        return this.argIsConst[index];
    }
    
    @Override
    public String getSourceName() {
        return this.itsSourceFile;
    }
    
    @Override
    public boolean isGeneratedScript() {
        return ScriptRuntime.isGeneratedScript(this.itsSourceFile);
    }
    
    @Override
    public int[] getLineNumbers() {
        return Interpreter.getLineNumbers(this);
    }
    
    @Override
    public int getFunctionCount() {
        return (this.itsNestedFunctions == null) ? 0 : this.itsNestedFunctions.length;
    }
    
    @Override
    public DebuggableScript getFunction(final int index) {
        return this.itsNestedFunctions[index];
    }
    
    @Override
    public DebuggableScript getParent() {
        return this.parentData;
    }
}
