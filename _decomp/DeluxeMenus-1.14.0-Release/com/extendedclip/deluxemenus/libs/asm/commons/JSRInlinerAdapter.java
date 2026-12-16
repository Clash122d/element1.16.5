// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.commons;

import java.util.Set;
import java.util.AbstractMap;
import com.extendedclip.deluxemenus.libs.asm.tree.InsnNode;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.tree.LocalVariableNode;
import java.util.ArrayList;
import com.extendedclip.deluxemenus.libs.asm.tree.InsnList;
import java.util.LinkedList;
import com.extendedclip.deluxemenus.libs.asm.tree.LookupSwitchInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.TableSwitchInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.TryCatchBlockNode;
import java.util.Iterator;
import com.extendedclip.deluxemenus.libs.asm.tree.AbstractInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.JumpInsnNode;
import com.extendedclip.deluxemenus.libs.asm.Label;
import java.util.HashMap;
import com.extendedclip.deluxemenus.libs.asm.MethodVisitor;
import com.extendedclip.deluxemenus.libs.asm.tree.LabelNode;
import java.util.Map;
import java.util.BitSet;
import com.extendedclip.deluxemenus.libs.asm.Opcodes;
import com.extendedclip.deluxemenus.libs.asm.tree.MethodNode;

public class JSRInlinerAdapter extends MethodNode implements Opcodes
{
    private final BitSet mainSubroutineInsns;
    private final Map<LabelNode, BitSet> subroutinesInsns;
    final BitSet sharedSubroutineInsns;
    
    public JSRInlinerAdapter(final MethodVisitor methodVisitor, final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        this(458752, methodVisitor, access, name, descriptor, signature, exceptions);
        if (this.getClass() != JSRInlinerAdapter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected JSRInlinerAdapter(final int api, final MethodVisitor methodVisitor, final int access, final String name, final String descriptor, final String signature, final String[] exceptions) {
        super(api, access, name, descriptor, signature, exceptions);
        this.mainSubroutineInsns = new BitSet();
        this.subroutinesInsns = new HashMap<LabelNode, BitSet>();
        this.sharedSubroutineInsns = new BitSet();
        this.mv = methodVisitor;
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        super.visitJumpInsn(opcode, label);
        final LabelNode labelNode = ((JumpInsnNode)this.instructions.getLast()).label;
        if (opcode == 168 && !this.subroutinesInsns.containsKey(labelNode)) {
            this.subroutinesInsns.put(labelNode, new BitSet());
        }
    }
    
    @Override
    public void visitEnd() {
        if (!this.subroutinesInsns.isEmpty()) {
            this.findSubroutinesInsns();
            this.emitCode();
        }
        if (this.mv != null) {
            this.accept(this.mv);
        }
    }
    
    private void findSubroutinesInsns() {
        final BitSet visitedInsns = new BitSet();
        this.findSubroutineInsns(0, this.mainSubroutineInsns, visitedInsns);
        for (final Map.Entry<LabelNode, BitSet> entry : this.subroutinesInsns.entrySet()) {
            final LabelNode jsrLabelNode = entry.getKey();
            final BitSet subroutineInsns = entry.getValue();
            this.findSubroutineInsns(this.instructions.indexOf(jsrLabelNode), subroutineInsns, visitedInsns);
        }
    }
    
    private void findSubroutineInsns(final int startInsnIndex, final BitSet subroutineInsns, final BitSet visitedInsns) {
        this.findReachableInsns(startInsnIndex, subroutineInsns, visitedInsns);
        while (true) {
            boolean applicableHandlerFound = false;
            for (final TryCatchBlockNode tryCatchBlockNode : this.tryCatchBlocks) {
                final int handlerIndex = this.instructions.indexOf(tryCatchBlockNode.handler);
                if (subroutineInsns.get(handlerIndex)) {
                    continue;
                }
                final int startIndex = this.instructions.indexOf(tryCatchBlockNode.start);
                final int endIndex = this.instructions.indexOf(tryCatchBlockNode.end);
                final int firstSubroutineInsnAfterTryCatchStart = subroutineInsns.nextSetBit(startIndex);
                if (firstSubroutineInsnAfterTryCatchStart < startIndex || firstSubroutineInsnAfterTryCatchStart >= endIndex) {
                    continue;
                }
                this.findReachableInsns(handlerIndex, subroutineInsns, visitedInsns);
                applicableHandlerFound = true;
            }
            if (!applicableHandlerFound) {
                break;
            }
        }
    }
    
    private void findReachableInsns(final int insnIndex, final BitSet subroutineInsns, final BitSet visitedInsns) {
        int currentInsnIndex = insnIndex;
        while (currentInsnIndex < this.instructions.size()) {
            if (subroutineInsns.get(currentInsnIndex)) {
                return;
            }
            subroutineInsns.set(currentInsnIndex);
            if (visitedInsns.get(currentInsnIndex)) {
                this.sharedSubroutineInsns.set(currentInsnIndex);
            }
            visitedInsns.set(currentInsnIndex);
            final AbstractInsnNode currentInsnNode = this.instructions.get(currentInsnIndex);
            if (currentInsnNode.getType() == 7 && currentInsnNode.getOpcode() != 168) {
                final JumpInsnNode jumpInsnNode = (JumpInsnNode)currentInsnNode;
                this.findReachableInsns(this.instructions.indexOf(jumpInsnNode.label), subroutineInsns, visitedInsns);
            }
            else if (currentInsnNode.getType() == 11) {
                final TableSwitchInsnNode tableSwitchInsnNode = (TableSwitchInsnNode)currentInsnNode;
                this.findReachableInsns(this.instructions.indexOf(tableSwitchInsnNode.dflt), subroutineInsns, visitedInsns);
                for (final LabelNode labelNode : tableSwitchInsnNode.labels) {
                    this.findReachableInsns(this.instructions.indexOf(labelNode), subroutineInsns, visitedInsns);
                }
            }
            else if (currentInsnNode.getType() == 12) {
                final LookupSwitchInsnNode lookupSwitchInsnNode = (LookupSwitchInsnNode)currentInsnNode;
                this.findReachableInsns(this.instructions.indexOf(lookupSwitchInsnNode.dflt), subroutineInsns, visitedInsns);
                for (final LabelNode labelNode : lookupSwitchInsnNode.labels) {
                    this.findReachableInsns(this.instructions.indexOf(labelNode), subroutineInsns, visitedInsns);
                }
            }
            switch (this.instructions.get(currentInsnIndex).getOpcode()) {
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
                    return;
                }
                default: {
                    ++currentInsnIndex;
                    continue;
                }
            }
        }
    }
    
    private void emitCode() {
        final LinkedList<Instantiation> worklist = new LinkedList<Instantiation>();
        worklist.add(new Instantiation(null, this.mainSubroutineInsns));
        final InsnList newInstructions = new InsnList();
        final List<TryCatchBlockNode> newTryCatchBlocks = new ArrayList<TryCatchBlockNode>();
        final List<LocalVariableNode> newLocalVariables = new ArrayList<LocalVariableNode>();
        while (!worklist.isEmpty()) {
            final Instantiation instantiation = worklist.removeFirst();
            this.emitInstantiation(instantiation, worklist, newInstructions, newTryCatchBlocks, newLocalVariables);
        }
        this.instructions = newInstructions;
        this.tryCatchBlocks = newTryCatchBlocks;
        this.localVariables = newLocalVariables;
    }
    
    private void emitInstantiation(final Instantiation instantiation, final List<Instantiation> worklist, final InsnList newInstructions, final List<TryCatchBlockNode> newTryCatchBlocks, final List<LocalVariableNode> newLocalVariables) {
        LabelNode previousLabelNode = null;
        for (int i = 0; i < this.instructions.size(); ++i) {
            final AbstractInsnNode insnNode = this.instructions.get(i);
            if (insnNode.getType() == 8) {
                final LabelNode labelNode = (LabelNode)insnNode;
                final LabelNode clonedLabelNode = instantiation.getClonedLabel(labelNode);
                if (clonedLabelNode != previousLabelNode) {
                    newInstructions.add(clonedLabelNode);
                    previousLabelNode = clonedLabelNode;
                }
            }
            else if (instantiation.findOwner(i) == instantiation) {
                if (insnNode.getOpcode() == 169) {
                    LabelNode retLabel = null;
                    for (Instantiation retLabelOwner = instantiation; retLabelOwner != null; retLabelOwner = retLabelOwner.parent) {
                        if (retLabelOwner.subroutineInsns.get(i)) {
                            retLabel = retLabelOwner.returnLabel;
                        }
                    }
                    if (retLabel == null) {
                        throw new IllegalArgumentException("Instruction #" + i + " is a RET not owned by any subroutine");
                    }
                    newInstructions.add(new JumpInsnNode(167, retLabel));
                }
                else if (insnNode.getOpcode() == 168) {
                    final LabelNode jsrLabelNode = ((JumpInsnNode)insnNode).label;
                    final BitSet subroutineInsns = this.subroutinesInsns.get(jsrLabelNode);
                    final Instantiation newInstantiation = new Instantiation(instantiation, subroutineInsns);
                    final LabelNode clonedJsrLabelNode = newInstantiation.getClonedLabelForJumpInsn(jsrLabelNode);
                    newInstructions.add(new InsnNode(1));
                    newInstructions.add(new JumpInsnNode(167, clonedJsrLabelNode));
                    newInstructions.add(newInstantiation.returnLabel);
                    worklist.add(newInstantiation);
                }
                else {
                    newInstructions.add(insnNode.clone(instantiation));
                }
            }
        }
        for (final TryCatchBlockNode tryCatchBlockNode : this.tryCatchBlocks) {
            final LabelNode start = instantiation.getClonedLabel(tryCatchBlockNode.start);
            final LabelNode end = instantiation.getClonedLabel(tryCatchBlockNode.end);
            if (start != end) {
                final LabelNode handler = instantiation.getClonedLabelForJumpInsn(tryCatchBlockNode.handler);
                if (start == null || end == null || handler == null) {
                    throw new AssertionError((Object)"Internal error!");
                }
                newTryCatchBlocks.add(new TryCatchBlockNode(start, end, handler, tryCatchBlockNode.type));
            }
        }
        for (final LocalVariableNode localVariableNode : this.localVariables) {
            final LabelNode start = instantiation.getClonedLabel(localVariableNode.start);
            final LabelNode end = instantiation.getClonedLabel(localVariableNode.end);
            if (start != end) {
                newLocalVariables.add(new LocalVariableNode(localVariableNode.name, localVariableNode.desc, localVariableNode.signature, start, end, localVariableNode.index));
            }
        }
    }
    
    private class Instantiation extends AbstractMap<LabelNode, LabelNode>
    {
        final Instantiation parent;
        final BitSet subroutineInsns;
        final Map<LabelNode, LabelNode> clonedLabels;
        final LabelNode returnLabel;
        
        Instantiation(final Instantiation parent, final BitSet subroutineInsns) {
            for (Instantiation instantiation = parent; instantiation != null; instantiation = instantiation.parent) {
                if (instantiation.subroutineInsns == subroutineInsns) {
                    throw new IllegalArgumentException("Recursive invocation of " + subroutineInsns);
                }
            }
            this.parent = parent;
            this.subroutineInsns = subroutineInsns;
            this.returnLabel = ((parent == null) ? null : new LabelNode());
            this.clonedLabels = new HashMap<LabelNode, LabelNode>();
            LabelNode clonedLabelNode = null;
            for (int insnIndex = 0; insnIndex < JSRInlinerAdapter.this.instructions.size(); ++insnIndex) {
                final AbstractInsnNode insnNode = JSRInlinerAdapter.this.instructions.get(insnIndex);
                if (insnNode.getType() == 8) {
                    final LabelNode labelNode = (LabelNode)insnNode;
                    if (clonedLabelNode == null) {
                        clonedLabelNode = new LabelNode();
                    }
                    this.clonedLabels.put(labelNode, clonedLabelNode);
                }
                else if (this.findOwner(insnIndex) == this) {
                    clonedLabelNode = null;
                }
            }
        }
        
        Instantiation findOwner(final int insnIndex) {
            if (!this.subroutineInsns.get(insnIndex)) {
                return null;
            }
            if (!JSRInlinerAdapter.this.sharedSubroutineInsns.get(insnIndex)) {
                return this;
            }
            Instantiation owner = this;
            for (Instantiation instantiation = this.parent; instantiation != null; instantiation = instantiation.parent) {
                if (instantiation.subroutineInsns.get(insnIndex)) {
                    owner = instantiation;
                }
            }
            return owner;
        }
        
        LabelNode getClonedLabelForJumpInsn(final LabelNode labelNode) {
            return this.findOwner(JSRInlinerAdapter.this.instructions.indexOf(labelNode)).clonedLabels.get(labelNode);
        }
        
        LabelNode getClonedLabel(final LabelNode labelNode) {
            return this.clonedLabels.get(labelNode);
        }
        
        @Override
        public Set<Map.Entry<LabelNode, LabelNode>> entrySet() {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public LabelNode get(final Object key) {
            return this.getClonedLabelForJumpInsn((LabelNode)key);
        }
        
        @Override
        public boolean equals(final Object other) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int hashCode() {
            throw new UnsupportedOperationException();
        }
    }
}
