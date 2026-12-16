// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler;

import org.apache.bcel.generic.PUTFIELD;
import org.apache.bcel.classfile.Attribute;
import org.apache.bcel.classfile.Field;
import org.apache.bcel.generic.InstructionList;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.ACONST_NULL;
import org.apache.bcel.generic.DCONST;
import org.apache.xalan.xsltc.compiler.util.RealType;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.ICONST;
import org.apache.xalan.xsltc.compiler.util.BooleanType;
import org.apache.xalan.xsltc.compiler.util.NodeType;
import org.apache.xalan.xsltc.compiler.util.IntType;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.xalan.xsltc.compiler.util.MethodGenerator;
import org.apache.xalan.xsltc.compiler.util.ClassGenerator;
import org.apache.xalan.xsltc.compiler.util.TypeCheckError;
import org.apache.xalan.xsltc.compiler.util.Type;

final class Variable extends VariableBase
{
    public int getIndex() {
        return (this._local != null) ? this._local.getIndex() : -1;
    }
    
    public void parseContents(final Parser parser) {
        super.parseContents(parser);
        final SyntaxTreeNode parent = this.getParent();
        if (parent instanceof Stylesheet) {
            this._isLocal = false;
            final Variable var = parser.getSymbolTable().lookupVariable(this._name);
            if (var != null) {
                final int us = this.getImportPrecedence();
                final int them = var.getImportPrecedence();
                if (us == them) {
                    final String name = this._name.toString();
                    this.reportError(this, parser, "VARIABLE_REDEF_ERR", name);
                }
                else {
                    if (them > us) {
                        this._ignore = true;
                        return;
                    }
                    var.disable();
                }
            }
            ((Stylesheet)parent).addVariable(this);
            parser.getSymbolTable().addVariable(this);
        }
        else {
            this._isLocal = true;
        }
    }
    
    public Type typeCheck(final SymbolTable stable) throws TypeCheckError {
        if (this._select != null) {
            this._type = this._select.typeCheck(stable);
        }
        else if (this.hasContents()) {
            this.typeCheckContents(stable);
            this._type = Type.ResultTree;
        }
        else {
            this._type = Type.Reference;
        }
        return Type.Void;
    }
    
    public void initialize(final ClassGenerator classGen, final MethodGenerator methodGen) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        if (this.isLocal() && !this._refs.isEmpty()) {
            if (this._local == null) {
                this._local = methodGen.addLocalVariable2(this.getEscapedName(), this._type.toJCType(), null);
            }
            if (this._type instanceof IntType || this._type instanceof NodeType || this._type instanceof BooleanType) {
                il.append(new ICONST(0));
            }
            else if (this._type instanceof RealType) {
                il.append(new DCONST(0.0));
            }
            else {
                il.append(new ACONST_NULL());
            }
            this._local.setStart(il.append(this._type.STORE(this._local.getIndex())));
        }
    }
    
    public void translate(final ClassGenerator classGen, final MethodGenerator methodGen) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        if (this._refs.isEmpty()) {
            this._ignore = true;
        }
        if (this._ignore) {
            return;
        }
        this._ignore = true;
        final String name = this.getEscapedName();
        if (this.isLocal()) {
            this.translateValue(classGen, methodGen);
            final boolean createLocal = this._local == null;
            if (createLocal) {
                this.mapRegister(methodGen);
            }
            final InstructionHandle storeInst = il.append(this._type.STORE(this._local.getIndex()));
            if (createLocal) {
                this._local.setStart(storeInst);
            }
        }
        else {
            final String signature = this._type.toSignature();
            if (classGen.containsField(name) == null) {
                classGen.addField(new Field(1, cpg.addUtf8(name), cpg.addUtf8(signature), null, cpg.getConstantPool()));
                il.append(classGen.loadTranslet());
                this.translateValue(classGen, methodGen);
                il.append(new PUTFIELD(cpg.addFieldref(classGen.getClassName(), name, signature)));
            }
        }
    }
}
