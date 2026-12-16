// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler;

import org.apache.bcel.generic.LocalVariableGen;
import org.apache.bcel.generic.InstructionList;
import org.apache.bcel.generic.ConstantPoolGen;
import org.apache.bcel.generic.INVOKEINTERFACE;
import org.apache.bcel.generic.INVOKEVIRTUAL;
import org.apache.bcel.generic.INVOKESPECIAL;
import org.apache.bcel.generic.ALOAD;
import org.apache.bcel.generic.NEW;
import org.apache.bcel.generic.Instruction;
import org.apache.bcel.generic.ASTORE;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.xalan.xsltc.compiler.util.Util;
import org.apache.xalan.xsltc.compiler.util.MethodGenerator;
import org.apache.xalan.xsltc.compiler.util.ClassGenerator;
import org.apache.xalan.xsltc.compiler.util.TypeCheckError;
import org.apache.xalan.xsltc.compiler.util.NodeType;
import org.apache.xalan.xsltc.compiler.util.ReferenceType;
import org.apache.xalan.xsltc.compiler.util.NodeSetType;
import org.apache.xalan.xsltc.compiler.util.Type;

final class FilterParentPath extends Expression
{
    private Expression _filterExpr;
    private Expression _path;
    private boolean _hasDescendantAxis;
    
    public FilterParentPath(final Expression filterExpr, final Expression path) {
        this._hasDescendantAxis = false;
        (this._path = path).setParent(this);
        (this._filterExpr = filterExpr).setParent(this);
    }
    
    public void setParser(final Parser parser) {
        super.setParser(parser);
        this._filterExpr.setParser(parser);
        this._path.setParser(parser);
    }
    
    public String toString() {
        return "FilterParentPath(" + this._filterExpr + ", " + this._path + ')';
    }
    
    public void setDescendantAxis() {
        this._hasDescendantAxis = true;
    }
    
    public Type typeCheck(final SymbolTable stable) throws TypeCheckError {
        final Type ftype = this._filterExpr.typeCheck(stable);
        if (!(ftype instanceof NodeSetType)) {
            if (ftype instanceof ReferenceType) {
                this._filterExpr = new CastExpr(this._filterExpr, Type.NodeSet);
            }
            else {
                if (!(ftype instanceof NodeType)) {
                    throw new TypeCheckError(this);
                }
                this._filterExpr = new CastExpr(this._filterExpr, Type.NodeSet);
            }
        }
        final Type ptype = this._path.typeCheck(stable);
        if (!(ptype instanceof NodeSetType)) {
            this._path = new CastExpr(this._path, Type.NodeSet);
        }
        return this._type = Type.NodeSet;
    }
    
    public void translate(final ClassGenerator classGen, final MethodGenerator methodGen) {
        final ConstantPoolGen cpg = classGen.getConstantPool();
        final InstructionList il = methodGen.getInstructionList();
        final int initSI = cpg.addMethodref("org.apache.xalan.xsltc.dom.StepIterator", "<init>", "(Lorg/apache/xml/dtm/DTMAxisIterator;Lorg/apache/xml/dtm/DTMAxisIterator;)V");
        this._filterExpr.translate(classGen, methodGen);
        final LocalVariableGen filterTemp = methodGen.addLocalVariable("filter_parent_path_tmp1", Util.getJCRefType("Lorg/apache/xml/dtm/DTMAxisIterator;"), null, null);
        filterTemp.setStart(il.append(new ASTORE(filterTemp.getIndex())));
        this._path.translate(classGen, methodGen);
        final LocalVariableGen pathTemp = methodGen.addLocalVariable("filter_parent_path_tmp2", Util.getJCRefType("Lorg/apache/xml/dtm/DTMAxisIterator;"), null, null);
        pathTemp.setStart(il.append(new ASTORE(pathTemp.getIndex())));
        il.append(new NEW(cpg.addClass("org.apache.xalan.xsltc.dom.StepIterator")));
        il.append(FilterParentPath.DUP);
        filterTemp.setEnd(il.append(new ALOAD(filterTemp.getIndex())));
        pathTemp.setEnd(il.append(new ALOAD(pathTemp.getIndex())));
        il.append(new INVOKESPECIAL(initSI));
        if (this._hasDescendantAxis) {
            final int incl = cpg.addMethodref("org.apache.xml.dtm.ref.DTMAxisIteratorBase", "includeSelf", "()Lorg/apache/xml/dtm/DTMAxisIterator;");
            il.append(new INVOKEVIRTUAL(incl));
        }
        final SyntaxTreeNode parent = this.getParent();
        final boolean parentAlreadyOrdered = parent instanceof RelativeLocationPath || parent instanceof FilterParentPath || parent instanceof KeyCall || parent instanceof CurrentCall || parent instanceof DocumentCall;
        if (!parentAlreadyOrdered) {
            final int order = cpg.addInterfaceMethodref("org.apache.xalan.xsltc.DOM", "orderNodes", "(Lorg/apache/xml/dtm/DTMAxisIterator;I)Lorg/apache/xml/dtm/DTMAxisIterator;");
            il.append(methodGen.loadDOM());
            il.append(FilterParentPath.SWAP);
            il.append(methodGen.loadContextNode());
            il.append(new INVOKEINTERFACE(order, 3));
        }
    }
}
