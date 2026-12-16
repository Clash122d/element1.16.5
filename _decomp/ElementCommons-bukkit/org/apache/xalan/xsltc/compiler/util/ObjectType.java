// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import org.apache.bcel.generic.ASTORE;
import org.apache.bcel.generic.ALOAD;
import org.apache.bcel.generic.BranchHandle;
import org.apache.bcel.generic.InstructionList;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.CompoundInstruction;
import org.apache.bcel.generic.PUSH;
import org.apache.bcel.generic.GOTO;
import org.apache.bcel.generic.INVOKEVIRTUAL;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.IFNULL;
import org.apache.bcel.generic.Instruction;

public final class ObjectType extends Type
{
    private String _javaClassName;
    private Class _clazz;
    
    protected ObjectType(final String javaClassName) {
        this._javaClassName = "java.lang.Object";
        this._clazz = Object.class;
        this._javaClassName = javaClassName;
        try {
            this._clazz = ObjectFactory.findProviderClass(javaClassName, ObjectFactory.findClassLoader(), true);
        }
        catch (final ClassNotFoundException e) {
            this._clazz = null;
        }
    }
    
    protected ObjectType(final Class clazz) {
        this._javaClassName = "java.lang.Object";
        this._clazz = Object.class;
        this._clazz = clazz;
        this._javaClassName = clazz.getName();
    }
    
    public int hashCode() {
        return Object.class.hashCode();
    }
    
    public boolean equals(final Object obj) {
        return obj instanceof ObjectType;
    }
    
    public String getJavaClassName() {
        return this._javaClassName;
    }
    
    public Class getJavaClass() {
        return this._clazz;
    }
    
    public String toString() {
        return this._javaClassName;
    }
    
    public boolean identicalTo(final Type other) {
        return this == other;
    }
    
    public String toSignature() {
        final StringBuffer result = new StringBuffer("L");
        result.append(this._javaClassName.replace('.', '/')).append(';');
        return result.toString();
    }
    
    public org.apache.bcel.generic.Type toJCType() {
        return Util.getJCRefType(this.toSignature());
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final Type type) {
        if (type == Type.String) {
            this.translateTo(classGen, methodGen, (StringType)type);
        }
        else {
            final ErrorMsg err = new ErrorMsg("DATA_CONVERSION_ERR", this.toString(), type.toString());
            classGen.getParser().reportError(2, err);
        }
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final StringType type) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(ObjectType.DUP);
        final BranchHandle ifNull = il.append(new IFNULL(null));
        il.append(new INVOKEVIRTUAL(cpg.addMethodref(this._javaClassName, "toString", "()Ljava/lang/String;")));
        final BranchHandle gotobh = il.append(new GOTO(null));
        ifNull.setTarget(il.append(ObjectType.POP));
        il.append(new PUSH(cpg, ""));
        gotobh.setTarget(il.append(ObjectType.NOP));
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final Class clazz) {
        if (clazz.isAssignableFrom(this._clazz)) {
            methodGen.getInstructionList().append(ObjectType.NOP);
        }
        else {
            final ErrorMsg err = new ErrorMsg("DATA_CONVERSION_ERR", this.toString(), clazz.getClass().toString());
            classGen.getParser().reportError(2, err);
        }
    }
    
    public void translateFrom(final ClassGenerator classGen, final MethodGenerator methodGen, final Class clazz) {
        methodGen.getInstructionList().append(ObjectType.NOP);
    }
    
    public Instruction LOAD(final int slot) {
        return new ALOAD(slot);
    }
    
    public Instruction STORE(final int slot) {
        return new ASTORE(slot);
    }
}
