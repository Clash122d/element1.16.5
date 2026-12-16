// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler.util;

import org.apache.bcel.generic.InstructionConstants;
import org.apache.bcel.generic.INVOKEVIRTUAL;
import org.apache.bcel.generic.CHECKCAST;
import org.apache.bcel.generic.INVOKESPECIAL;
import org.apache.bcel.generic.NEW;
import org.apache.bcel.generic.LocalVariableGen;
import org.apache.bcel.generic.IFNE;
import org.apache.bcel.generic.DLOAD;
import org.apache.bcel.generic.IFEQ;
import org.apache.bcel.generic.DSTORE;
import org.apache.bcel.generic.BranchHandle;
import org.apache.xalan.xsltc.compiler.FlowList;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.GOTO;
import org.apache.bcel.generic.InstructionList;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.INVOKESTATIC;

public final class RealType extends NumberType
{
    protected RealType() {
    }
    
    public String toString() {
        return "real";
    }
    
    public boolean identicalTo(final Type other) {
        return this == other;
    }
    
    public String toSignature() {
        return "D";
    }
    
    public org.apache.bcel.generic.Type toJCType() {
        return org.apache.bcel.generic.Type.DOUBLE;
    }
    
    public int distanceTo(final Type type) {
        if (type == this) {
            return 0;
        }
        if (type == Type.Int) {
            return 1;
        }
        return Integer.MAX_VALUE;
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final Type type) {
        if (type == Type.String) {
            this.translateTo(classGen, methodGen, (StringType)type);
        }
        else if (type == Type.Boolean) {
            this.translateTo(classGen, methodGen, (BooleanType)type);
        }
        else if (type == Type.Reference) {
            this.translateTo(classGen, methodGen, (ReferenceType)type);
        }
        else if (type == Type.Int) {
            this.translateTo(classGen, methodGen, (IntType)type);
        }
        else {
            final ErrorMsg err = new ErrorMsg("DATA_CONVERSION_ERR", this.toString(), type.toString());
            classGen.getParser().reportError(2, err);
        }
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final StringType type) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(new INVOKESTATIC(cpg.addMethodref("org.apache.xalan.xsltc.runtime.BasisLibrary", "realToString", "(D)Ljava/lang/String;")));
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final BooleanType type) {
        final InstructionList il = methodGen.getInstructionList();
        final FlowList falsel = this.translateToDesynthesized(classGen, methodGen, type);
        il.append(RealType.ICONST_1);
        final BranchHandle truec = il.append(new GOTO(null));
        falsel.backPatch(il.append(RealType.ICONST_0));
        truec.setTarget(il.append(RealType.NOP));
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final IntType type) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(new INVOKESTATIC(cpg.addMethodref("org.apache.xalan.xsltc.runtime.BasisLibrary", "realToInt", "(D)I")));
    }
    
    public FlowList translateToDesynthesized(final ClassGenerator classGen, final MethodGenerator methodGen, final BooleanType type) {
        final FlowList flowlist = new FlowList();
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(RealType.DUP2);
        final LocalVariableGen local = methodGen.addLocalVariable("real_to_boolean_tmp", org.apache.bcel.generic.Type.DOUBLE, null, null);
        local.setStart(il.append(new DSTORE(local.getIndex())));
        il.append(RealType.DCONST_0);
        il.append(RealType.DCMPG);
        flowlist.add(il.append(new IFEQ(null)));
        il.append(new DLOAD(local.getIndex()));
        local.setEnd(il.append(new DLOAD(local.getIndex())));
        il.append(RealType.DCMPG);
        flowlist.add(il.append(new IFNE(null)));
        return flowlist;
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final ReferenceType type) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(new NEW(cpg.addClass("java.lang.Double")));
        il.append(RealType.DUP_X2);
        il.append(RealType.DUP_X2);
        il.append(RealType.POP);
        il.append(new INVOKESPECIAL(cpg.addMethodref("java.lang.Double", "<init>", "(D)V")));
    }
    
    public void translateTo(final ClassGenerator classGen, final MethodGenerator methodGen, final Class clazz) {
        final InstructionList il = methodGen.getInstructionList();
        if (clazz == Character.TYPE) {
            il.append(RealType.D2I);
            il.append(RealType.I2C);
        }
        else if (clazz == Byte.TYPE) {
            il.append(RealType.D2I);
            il.append(RealType.I2B);
        }
        else if (clazz == Short.TYPE) {
            il.append(RealType.D2I);
            il.append(RealType.I2S);
        }
        else if (clazz == Integer.TYPE) {
            il.append(RealType.D2I);
        }
        else if (clazz == Long.TYPE) {
            il.append(RealType.D2L);
        }
        else if (clazz == Float.TYPE) {
            il.append(RealType.D2F);
        }
        else if (clazz == Double.TYPE) {
            il.append(RealType.NOP);
        }
        else if (clazz.isAssignableFrom(Double.class)) {
            this.translateTo(classGen, methodGen, Type.Reference);
        }
        else {
            final ErrorMsg err = new ErrorMsg("DATA_CONVERSION_ERR", this.toString(), clazz.getName());
            classGen.getParser().reportError(2, err);
        }
    }
    
    public void translateFrom(final ClassGenerator classGen, final MethodGenerator methodGen, final Class clazz) {
        final InstructionList il = methodGen.getInstructionList();
        if (clazz == Character.TYPE || clazz == Byte.TYPE || clazz == Short.TYPE || clazz == Integer.TYPE) {
            il.append(RealType.I2D);
        }
        else if (clazz == Long.TYPE) {
            il.append(RealType.L2D);
        }
        else if (clazz == Float.TYPE) {
            il.append(RealType.F2D);
        }
        else if (clazz == Double.TYPE) {
            il.append(RealType.NOP);
        }
        else {
            final ErrorMsg err = new ErrorMsg("DATA_CONVERSION_ERR", this.toString(), clazz.getName());
            classGen.getParser().reportError(2, err);
        }
    }
    
    public void translateBox(final ClassGenerator classGen, final MethodGenerator methodGen) {
        this.translateTo(classGen, methodGen, Type.Reference);
    }
    
    public void translateUnBox(final ClassGenerator classGen, final MethodGenerator methodGen) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        il.append(new CHECKCAST(cpg.addClass("java.lang.Double")));
        il.append(new INVOKEVIRTUAL(cpg.addMethodref("java.lang.Double", "doubleValue", "()D")));
    }
    
    public Instruction ADD() {
        return InstructionConstants.DADD;
    }
    
    public Instruction SUB() {
        return InstructionConstants.DSUB;
    }
    
    public Instruction MUL() {
        return InstructionConstants.DMUL;
    }
    
    public Instruction DIV() {
        return InstructionConstants.DDIV;
    }
    
    public Instruction REM() {
        return InstructionConstants.DREM;
    }
    
    public Instruction NEG() {
        return InstructionConstants.DNEG;
    }
    
    public Instruction LOAD(final int slot) {
        return new DLOAD(slot);
    }
    
    public Instruction STORE(final int slot) {
        return new DSTORE(slot);
    }
    
    public Instruction POP() {
        return RealType.POP2;
    }
    
    public Instruction CMP(final boolean less) {
        return less ? InstructionConstants.DCMPG : InstructionConstants.DCMPL;
    }
    
    public Instruction DUP() {
        return RealType.DUP2;
    }
}
