// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.optimizer;

import org.mozilla.javascript.Kit;
import org.mozilla.javascript.ast.ScriptNode;
import org.mozilla.javascript.Node;
import org.mozilla.javascript.ObjArray;
import java.util.Map;
import org.mozilla.javascript.NodeTransformer;

class OptTransformer extends NodeTransformer
{
    private Map<String, OptFunctionNode> possibleDirectCalls;
    private ObjArray directCallTargets;
    
    OptTransformer(final Map<String, OptFunctionNode> possibleDirectCalls, final ObjArray directCallTargets) {
        this.possibleDirectCalls = possibleDirectCalls;
        this.directCallTargets = directCallTargets;
    }
    
    @Override
    protected void visitNew(final Node node, final ScriptNode tree) {
        this.detectDirectCall(node, tree);
        super.visitNew(node, tree);
    }
    
    @Override
    protected void visitCall(final Node node, final ScriptNode tree) {
        this.detectDirectCall(node, tree);
        super.visitCall(node, tree);
    }
    
    private void detectDirectCall(final Node node, final ScriptNode tree) {
        if (tree.getType() == 110) {
            final Node left = node.getFirstChild();
            int argCount = 0;
            for (Node arg = left.getNext(); arg != null; arg = arg.getNext(), ++argCount) {}
            if (argCount == 0) {
                OptFunctionNode.get(tree).itsContainsCalls0 = true;
            }
            if (this.possibleDirectCalls != null) {
                String targetName = null;
                if (left.getType() == 39) {
                    targetName = left.getString();
                }
                else if (left.getType() == 33) {
                    targetName = left.getFirstChild().getNext().getString();
                }
                else if (left.getType() == 34) {
                    throw Kit.codeBug();
                }
                if (targetName != null) {
                    final OptFunctionNode ofn = this.possibleDirectCalls.get(targetName);
                    if (ofn != null && argCount == ofn.fnode.getParamCount() && !ofn.fnode.requiresActivation() && argCount <= 32) {
                        node.putProp(9, ofn);
                        if (!ofn.isTargetOfDirectCall()) {
                            final int index = this.directCallTargets.size();
                            this.directCallTargets.add(ofn);
                            ofn.setDirectTargetIndex(index);
                        }
                    }
                }
            }
        }
    }
}
