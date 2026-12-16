// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.compiler;

import java.util.Iterator;
import org.apache.bcel.generic.InstructionList;
import java.util.Enumeration;
import java.util.List;
import org.apache.bcel.generic.BranchHandle;
import org.apache.bcel.generic.GOTO;
import org.apache.xalan.xsltc.compiler.util.TypeCheckError;
import org.apache.bcel.generic.BranchInstruction;
import org.apache.bcel.generic.InstructionHandle;
import org.apache.bcel.generic.IFEQ;
import org.apache.xalan.xsltc.compiler.util.Type;
import org.apache.xalan.xsltc.compiler.util.ErrorMsg;
import java.util.ArrayList;
import org.apache.xalan.xsltc.compiler.util.MethodGenerator;
import org.apache.xalan.xsltc.compiler.util.ClassGenerator;
import org.apache.xalan.xsltc.compiler.util.Util;

final class Choose extends Instruction
{
    public void display(final int indent) {
        this.indent(indent);
        Util.println("Choose");
        this.indent(indent + 4);
        this.displayContents(indent + 4);
    }
    
    public void translate(final ClassGenerator classGen, final MethodGenerator methodGen) {
        final List whenElements = new ArrayList();
        Otherwise otherwise = null;
        final Enumeration elements = this.elements();
        ErrorMsg error = null;
        final int line = this.getLineNumber();
        while (elements.hasMoreElements()) {
            final Object element = elements.nextElement();
            if (element instanceof When) {
                whenElements.add(element);
            }
            else if (element instanceof Otherwise) {
                if (otherwise == null) {
                    otherwise = (Otherwise)element;
                }
                else {
                    error = new ErrorMsg("MULTIPLE_OTHERWISE_ERR", this);
                    this.getParser().reportError(3, error);
                }
            }
            else if (element instanceof Text) {
                ((Text)element).ignore();
            }
            else {
                error = new ErrorMsg("WHEN_ELEMENT_ERR", this);
                this.getParser().reportError(3, error);
            }
        }
        if (whenElements.size() == 0) {
            error = new ErrorMsg("MISSING_WHEN_ERR", this);
            this.getParser().reportError(3, error);
            return;
        }
        final InstructionList il = methodGen.getInstructionList();
        BranchHandle nextElement = null;
        final List exitHandles = new ArrayList();
        InstructionHandle exit = null;
        final Iterator whens = whenElements.iterator();
        while (whens.hasNext()) {
            final When when = whens.next();
            final Expression test = when.getTest();
            InstructionHandle truec = il.getEnd();
            if (nextElement != null) {
                nextElement.setTarget(il.append(Choose.NOP));
            }
            test.translateDesynthesized(classGen, methodGen);
            if (test instanceof FunctionCall) {
                final FunctionCall call = (FunctionCall)test;
                try {
                    final Type type = call.typeCheck(this.getParser().getSymbolTable());
                    if (type != Type.Boolean) {
                        test._falseList.add(il.append(new IFEQ(null)));
                    }
                }
                catch (final TypeCheckError typeCheckError) {}
            }
            truec = il.getEnd();
            if (!when.ignore()) {
                when.translateContents(classGen, methodGen);
            }
            exitHandles.add(il.append(new GOTO(null)));
            if (whens.hasNext() || otherwise != null) {
                nextElement = il.append(new GOTO(null));
                test.backPatchFalseList(nextElement);
            }
            else {
                test.backPatchFalseList(exit = il.append(Choose.NOP));
            }
            test.backPatchTrueList(truec.getNext());
        }
        if (otherwise != null) {
            nextElement.setTarget(il.append(Choose.NOP));
            otherwise.translateContents(classGen, methodGen);
            exit = il.append(Choose.NOP);
        }
        final Iterator exitGotos = exitHandles.iterator();
        while (exitGotos.hasNext()) {
            final BranchHandle gotoExit = exitGotos.next();
            gotoExit.setTarget(exit);
        }
    }
}
