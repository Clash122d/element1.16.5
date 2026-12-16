// 
// Decompiled by Procyon v0.6.0
// 

package org.objectweb.asm.tree.analysis;

import java.util.ListIterator;
import java.util.Iterator;
import java.util.Map;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.IincInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import java.util.HashMap;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import java.util.ArrayList;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TryCatchBlockNode;
import java.util.List;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.Opcodes;

public class Analyzer<V extends Value> implements Opcodes
{
    private final Interpreter<V> interpreter;
    private InsnList insnList;
    private int insnListSize;
    private List<TryCatchBlockNode>[] handlers;
    private Frame<V>[] frames;
    private Subroutine[] subroutines;
    private boolean[] inInstructionsToProcess;
    private int[] instructionsToProcess;
    private int numInstructionsToProcess;
    
    public Analyzer(final Interpreter<V> interpreter) {
        this.interpreter = interpreter;
    }
    
    public Frame<V>[] analyze(final String owner, final MethodNode method) throws AnalyzerException {
        if ((method.access & 0x500) != 0x0) {
            return this.frames = new Frame[0];
        }
        this.insnList = method.instructions;
        this.insnListSize = this.insnList.size();
        this.handlers = new List[this.insnListSize];
        this.frames = new Frame[this.insnListSize];
        this.subroutines = new Subroutine[this.insnListSize];
        this.inInstructionsToProcess = new boolean[this.insnListSize];
        this.instructionsToProcess = new int[this.insnListSize];
        this.numInstructionsToProcess = 0;
        for (int i = 0; i < method.tryCatchBlocks.size(); ++i) {
            final TryCatchBlockNode tryCatchBlock = method.tryCatchBlocks.get(i);
            final int startIndex = this.insnList.indexOf(tryCatchBlock.start);
            for (int endIndex = this.insnList.indexOf(tryCatchBlock.end), j = startIndex; j < endIndex; ++j) {
                List<TryCatchBlockNode> insnHandlers = this.handlers[j];
                if (insnHandlers == null) {
                    insnHandlers = new ArrayList<TryCatchBlockNode>();
                    this.handlers[j] = insnHandlers;
                }
                insnHandlers.add(tryCatchBlock);
            }
        }
        final Subroutine main = new Subroutine(null, method.maxLocals, null);
        final List<AbstractInsnNode> jsrInsns = new ArrayList<AbstractInsnNode>();
        this.findSubroutine(0, main, jsrInsns);
        final Map<LabelNode, Subroutine> jsrSubroutines = new HashMap<LabelNode, Subroutine>();
        while (!jsrInsns.isEmpty()) {
            final JumpInsnNode jsrInsn = jsrInsns.remove(0);
            Subroutine subroutine = jsrSubroutines.get(jsrInsn.label);
            if (subroutine == null) {
                subroutine = new Subroutine(jsrInsn.label, method.maxLocals, jsrInsn);
                jsrSubroutines.put(jsrInsn.label, subroutine);
                this.findSubroutine(this.insnList.indexOf(jsrInsn.label), subroutine, jsrInsns);
            }
            else {
                subroutine.callers.add(jsrInsn);
            }
        }
        for (int k = 0; k < this.insnListSize; ++k) {
            if (this.subroutines[k] != null && this.subroutines[k].start == null) {
                this.subroutines[k] = null;
            }
        }
        final Frame<V> currentFrame = this.computeInitialFrame(owner, method);
        this.merge(0, currentFrame, null);
        this.init(owner, method);
        while (this.numInstructionsToProcess > 0) {
            final int[] instructionsToProcess = this.instructionsToProcess;
            final int numInstructionsToProcess = this.numInstructionsToProcess - 1;
            this.numInstructionsToProcess = numInstructionsToProcess;
            final int insnIndex = instructionsToProcess[numInstructionsToProcess];
            final Frame<V> oldFrame = this.frames[insnIndex];
            Subroutine subroutine2 = this.subroutines[insnIndex];
            this.inInstructionsToProcess[insnIndex] = false;
            AbstractInsnNode insnNode = null;
            try {
                insnNode = method.instructions.get(insnIndex);
                final int insnOpcode = insnNode.getOpcode();
                final int insnType = insnNode.getType();
                if (insnType == 8 || insnType == 15 || insnType == 14) {
                    this.merge(insnIndex + 1, oldFrame, subroutine2);
                    this.newControlFlowEdge(insnIndex, insnIndex + 1);
                }
                else {
                    currentFrame.init((Frame<? extends V>)oldFrame).execute(insnNode, this.interpreter);
                    subroutine2 = ((subroutine2 == null) ? null : new Subroutine(subroutine2));
                    if (insnNode instanceof JumpInsnNode) {
                        final JumpInsnNode jumpInsn = (JumpInsnNode)insnNode;
                        if (insnOpcode != 167 && insnOpcode != 168) {
                            currentFrame.initJumpTarget(insnOpcode, null);
                            this.merge(insnIndex + 1, currentFrame, subroutine2);
                            this.newControlFlowEdge(insnIndex, insnIndex + 1);
                        }
                        final int jumpInsnIndex = this.insnList.indexOf(jumpInsn.label);
                        currentFrame.initJumpTarget(insnOpcode, jumpInsn.label);
                        if (insnOpcode == 168) {
                            this.merge(jumpInsnIndex, currentFrame, new Subroutine(jumpInsn.label, method.maxLocals, jumpInsn));
                        }
                        else {
                            this.merge(jumpInsnIndex, currentFrame, subroutine2);
                        }
                        this.newControlFlowEdge(insnIndex, jumpInsnIndex);
                    }
                    else if (insnNode instanceof LookupSwitchInsnNode) {
                        final LookupSwitchInsnNode lookupSwitchInsn = (LookupSwitchInsnNode)insnNode;
                        int targetInsnIndex = this.insnList.indexOf(lookupSwitchInsn.dflt);
                        currentFrame.initJumpTarget(insnOpcode, lookupSwitchInsn.dflt);
                        this.merge(targetInsnIndex, currentFrame, subroutine2);
                        this.newControlFlowEdge(insnIndex, targetInsnIndex);
                        for (int l = 0; l < lookupSwitchInsn.labels.size(); ++l) {
                            final LabelNode label = lookupSwitchInsn.labels.get(l);
                            targetInsnIndex = this.insnList.indexOf(label);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            this.merge(targetInsnIndex, currentFrame, subroutine2);
                            this.newControlFlowEdge(insnIndex, targetInsnIndex);
                        }
                    }
                    else if (insnNode instanceof TableSwitchInsnNode) {
                        final TableSwitchInsnNode tableSwitchInsn = (TableSwitchInsnNode)insnNode;
                        int targetInsnIndex = this.insnList.indexOf(tableSwitchInsn.dflt);
                        currentFrame.initJumpTarget(insnOpcode, tableSwitchInsn.dflt);
                        this.merge(targetInsnIndex, currentFrame, subroutine2);
                        this.newControlFlowEdge(insnIndex, targetInsnIndex);
                        for (int l = 0; l < tableSwitchInsn.labels.size(); ++l) {
                            final LabelNode label = tableSwitchInsn.labels.get(l);
                            currentFrame.initJumpTarget(insnOpcode, label);
                            targetInsnIndex = this.insnList.indexOf(label);
                            this.merge(targetInsnIndex, currentFrame, subroutine2);
                            this.newControlFlowEdge(insnIndex, targetInsnIndex);
                        }
                    }
                    else if (insnOpcode == 169) {
                        if (subroutine2 == null) {
                            throw new AnalyzerException(insnNode, "RET instruction outside of a subroutine");
                        }
                        for (int m = 0; m < subroutine2.callers.size(); ++m) {
                            final JumpInsnNode caller = subroutine2.callers.get(m);
                            final int jsrInsnIndex = this.insnList.indexOf(caller);
                            if (this.frames[jsrInsnIndex] != null) {
                                this.merge(jsrInsnIndex + 1, this.frames[jsrInsnIndex], currentFrame, this.subroutines[jsrInsnIndex], subroutine2.localsUsed);
                                this.newControlFlowEdge(insnIndex, jsrInsnIndex + 1);
                            }
                        }
                    }
                    else if (insnOpcode != 191 && (insnOpcode < 172 || insnOpcode > 177)) {
                        if (subroutine2 != null) {
                            if (insnNode instanceof VarInsnNode) {
                                final int var = ((VarInsnNode)insnNode).var;
                                subroutine2.localsUsed[var] = true;
                                if (insnOpcode == 22 || insnOpcode == 24 || insnOpcode == 55 || insnOpcode == 57) {
                                    subroutine2.localsUsed[var + 1] = true;
                                }
                            }
                            else if (insnNode instanceof IincInsnNode) {
                                final int var = ((IincInsnNode)insnNode).var;
                                subroutine2.localsUsed[var] = true;
                            }
                        }
                        this.merge(insnIndex + 1, currentFrame, subroutine2);
                        this.newControlFlowEdge(insnIndex, insnIndex + 1);
                    }
                }
                final List<TryCatchBlockNode> insnHandlers2 = this.handlers[insnIndex];
                if (insnHandlers2 == null) {
                    continue;
                }
                for (final TryCatchBlockNode tryCatchBlock2 : insnHandlers2) {
                    Type catchType;
                    if (tryCatchBlock2.type == null) {
                        catchType = Type.getObjectType("java/lang/Throwable");
                    }
                    else {
                        catchType = Type.getObjectType(tryCatchBlock2.type);
                    }
                    if (this.newControlFlowExceptionEdge(insnIndex, tryCatchBlock2)) {
                        final Frame<V> handler = this.newFrame((Frame<? extends V>)oldFrame);
                        handler.clearStack();
                        handler.push(this.interpreter.newExceptionValue(tryCatchBlock2, handler, catchType));
                        this.merge(this.insnList.indexOf(tryCatchBlock2.handler), handler, subroutine2);
                    }
                }
            }
            catch (final AnalyzerException e) {
                throw new AnalyzerException(e.node, "Error at instruction " + insnIndex + ": " + e.getMessage(), e);
            }
            catch (final RuntimeException e2) {
                throw new AnalyzerException(insnNode, "Error at instruction " + insnIndex + ": " + e2.getMessage(), e2);
            }
        }
        return this.frames;
    }
    
    public Frame<V>[] analyzeAndComputeMaxs(final String owner, final MethodNode method) throws AnalyzerException {
        method.maxLocals = computeMaxLocals(method);
        method.maxStack = -1;
        this.analyze(owner, method);
        method.maxStack = computeMaxStack(this.frames);
        return this.frames;
    }
    
    private static int computeMaxLocals(final MethodNode method) {
        int maxLocals = Type.getArgumentsAndReturnSizes(method.desc) >> 2;
        for (final AbstractInsnNode insnNode : method.instructions) {
            if (insnNode instanceof VarInsnNode) {
                final int local = ((VarInsnNode)insnNode).var;
                final int size = (insnNode.getOpcode() == 22 || insnNode.getOpcode() == 24 || insnNode.getOpcode() == 55 || insnNode.getOpcode() == 57) ? 2 : 1;
                maxLocals = Math.max(maxLocals, local + size);
            }
            else {
                if (!(insnNode instanceof IincInsnNode)) {
                    continue;
                }
                final int local = ((IincInsnNode)insnNode).var;
                maxLocals = Math.max(maxLocals, local + 1);
            }
        }
        return maxLocals;
    }
    
    private static int computeMaxStack(final Frame<?>[] frames) {
        int maxStack = 0;
        for (final Frame<?> frame : frames) {
            if (frame != null) {
                int stackSize = 0;
                for (int i = 0; i < frame.getStackSize(); ++i) {
                    stackSize += ((Value)frame.getStack(i)).getSize();
                }
                maxStack = Math.max(maxStack, stackSize);
            }
        }
        return maxStack;
    }
    
    private void findSubroutine(final int insnIndex, final Subroutine subroutine, final List<AbstractInsnNode> jsrInsns) throws AnalyzerException {
        final ArrayList<Integer> instructionIndicesToProcess = new ArrayList<Integer>();
        instructionIndicesToProcess.add(insnIndex);
        while (!instructionIndicesToProcess.isEmpty()) {
            final int currentInsnIndex = instructionIndicesToProcess.remove(instructionIndicesToProcess.size() - 1);
            if (currentInsnIndex < 0 || currentInsnIndex >= this.insnListSize) {
                throw new AnalyzerException(null, "Execution can fall off the end of the code");
            }
            if (this.subroutines[currentInsnIndex] != null) {
                continue;
            }
            this.subroutines[currentInsnIndex] = new Subroutine(subroutine);
            final AbstractInsnNode currentInsn = this.insnList.get(currentInsnIndex);
            if (currentInsn instanceof JumpInsnNode) {
                if (currentInsn.getOpcode() == 168) {
                    jsrInsns.add(currentInsn);
                }
                else {
                    final JumpInsnNode jumpInsn = (JumpInsnNode)currentInsn;
                    instructionIndicesToProcess.add(this.insnList.indexOf(jumpInsn.label));
                }
            }
            else if (currentInsn instanceof TableSwitchInsnNode) {
                final TableSwitchInsnNode tableSwitchInsn = (TableSwitchInsnNode)currentInsn;
                this.findSubroutine(this.insnList.indexOf(tableSwitchInsn.dflt), subroutine, jsrInsns);
                for (int i = tableSwitchInsn.labels.size() - 1; i >= 0; --i) {
                    final LabelNode labelNode = tableSwitchInsn.labels.get(i);
                    instructionIndicesToProcess.add(this.insnList.indexOf(labelNode));
                }
            }
            else if (currentInsn instanceof LookupSwitchInsnNode) {
                final LookupSwitchInsnNode lookupSwitchInsn = (LookupSwitchInsnNode)currentInsn;
                this.findSubroutine(this.insnList.indexOf(lookupSwitchInsn.dflt), subroutine, jsrInsns);
                for (int i = lookupSwitchInsn.labels.size() - 1; i >= 0; --i) {
                    final LabelNode labelNode = lookupSwitchInsn.labels.get(i);
                    instructionIndicesToProcess.add(this.insnList.indexOf(labelNode));
                }
            }
            final List<TryCatchBlockNode> insnHandlers = this.handlers[currentInsnIndex];
            if (insnHandlers != null) {
                for (final TryCatchBlockNode tryCatchBlock : insnHandlers) {
                    instructionIndicesToProcess.add(this.insnList.indexOf(tryCatchBlock.handler));
                }
            }
            switch (currentInsn.getOpcode()) {
                case 167:
                case 169:
                case 170:
                case 171:
                case 172:
                case 173:
                case 174:
                case 175:
                case 176:
                case 177:
                case 191: {
                    continue;
                }
                default: {
                    instructionIndicesToProcess.add(currentInsnIndex + 1);
                    continue;
                }
            }
        }
    }
    
    private Frame<V> computeInitialFrame(final String owner, final MethodNode method) {
        final Frame<V> frame = this.newFrame(method.maxLocals, method.maxStack);
        int currentLocal = 0;
        final boolean isInstanceMethod = (method.access & 0x8) == 0x0;
        if (isInstanceMethod) {
            final Type ownerType = Type.getObjectType(owner);
            frame.setLocal(currentLocal, this.interpreter.newParameterValue(isInstanceMethod, currentLocal, ownerType));
            ++currentLocal;
        }
        final Type[] argumentTypes2;
        final Type[] argumentTypes = argumentTypes2 = Type.getArgumentTypes(method.desc);
        for (final Type argumentType : argumentTypes2) {
            frame.setLocal(currentLocal, this.interpreter.newParameterValue(isInstanceMethod, currentLocal, argumentType));
            ++currentLocal;
            if (argumentType.getSize() == 2) {
                frame.setLocal(currentLocal, this.interpreter.newEmptyValue(currentLocal));
                ++currentLocal;
            }
        }
        while (currentLocal < method.maxLocals) {
            frame.setLocal(currentLocal, this.interpreter.newEmptyValue(currentLocal));
            ++currentLocal;
        }
        frame.setReturn(this.interpreter.newReturnTypeValue(Type.getReturnType(method.desc)));
        return frame;
    }
    
    public Frame<V>[] getFrames() {
        return this.frames;
    }
    
    public List<TryCatchBlockNode> getHandlers(final int insnIndex) {
        return this.handlers[insnIndex];
    }
    
    protected void init(final String owner, final MethodNode method) throws AnalyzerException {
    }
    
    protected Frame<V> newFrame(final int numLocals, final int numStack) {
        return new Frame<V>(numLocals, numStack);
    }
    
    protected Frame<V> newFrame(final Frame<? extends V> frame) {
        return new Frame<V>(frame);
    }
    
    protected void newControlFlowEdge(final int insnIndex, final int successorIndex) {
    }
    
    protected boolean newControlFlowExceptionEdge(final int insnIndex, final int successorIndex) {
        return true;
    }
    
    protected boolean newControlFlowExceptionEdge(final int insnIndex, final TryCatchBlockNode tryCatchBlock) {
        return this.newControlFlowExceptionEdge(insnIndex, this.insnList.indexOf(tryCatchBlock.handler));
    }
    
    private void merge(final int insnIndex, final Frame<V> frame, final Subroutine subroutine) throws AnalyzerException {
        final Frame<V> oldFrame = this.frames[insnIndex];
        boolean changed;
        if (oldFrame == null) {
            this.frames[insnIndex] = this.newFrame((Frame<? extends V>)frame);
            changed = true;
        }
        else {
            changed = oldFrame.merge((Frame<? extends V>)frame, this.interpreter);
        }
        final Subroutine oldSubroutine = this.subroutines[insnIndex];
        if (oldSubroutine == null) {
            if (subroutine != null) {
                this.subroutines[insnIndex] = new Subroutine(subroutine);
                changed = true;
            }
        }
        else if (subroutine != null) {
            changed |= oldSubroutine.merge(subroutine);
        }
        if (changed && !this.inInstructionsToProcess[insnIndex]) {
            this.inInstructionsToProcess[insnIndex] = true;
            this.instructionsToProcess[this.numInstructionsToProcess++] = insnIndex;
        }
    }
    
    private void merge(final int insnIndex, final Frame<V> frameBeforeJsr, final Frame<V> frameAfterRet, final Subroutine subroutineBeforeJsr, final boolean[] localsUsed) throws AnalyzerException {
        frameAfterRet.merge((Frame<? extends V>)frameBeforeJsr, localsUsed);
        final Frame<V> oldFrame = this.frames[insnIndex];
        boolean changed;
        if (oldFrame == null) {
            this.frames[insnIndex] = this.newFrame((Frame<? extends V>)frameAfterRet);
            changed = true;
        }
        else {
            changed = oldFrame.merge((Frame<? extends V>)frameAfterRet, this.interpreter);
        }
        final Subroutine oldSubroutine = this.subroutines[insnIndex];
        if (oldSubroutine != null && subroutineBeforeJsr != null) {
            changed |= oldSubroutine.merge(subroutineBeforeJsr);
        }
        if (changed && !this.inInstructionsToProcess[insnIndex]) {
            this.inInstructionsToProcess[insnIndex] = true;
            this.instructionsToProcess[this.numInstructionsToProcess++] = insnIndex;
        }
    }
}
