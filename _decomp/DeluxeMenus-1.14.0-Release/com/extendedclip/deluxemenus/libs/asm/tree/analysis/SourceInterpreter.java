// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.asm.tree.analysis;

import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import com.extendedclip.deluxemenus.libs.asm.tree.MethodInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.InvokeDynamicInsnNode;
import java.util.List;
import com.extendedclip.deluxemenus.libs.asm.tree.FieldInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.LdcInsnNode;
import com.extendedclip.deluxemenus.libs.asm.tree.AbstractInsnNode;
import com.extendedclip.deluxemenus.libs.asm.Type;
import com.extendedclip.deluxemenus.libs.asm.Opcodes;

public class SourceInterpreter extends Interpreter<SourceValue> implements Opcodes
{
    public SourceInterpreter() {
        super(458752);
        if (this.getClass() != SourceInterpreter.class) {
            throw new IllegalStateException();
        }
    }
    
    protected SourceInterpreter(final int api) {
        super(api);
    }
    
    @Override
    public SourceValue newValue(final Type type) {
        if (type == Type.VOID_TYPE) {
            return null;
        }
        return new SourceValue((type == null) ? 1 : type.getSize());
    }
    
    @Override
    public SourceValue newOperation(final AbstractInsnNode insn) {
        int size = 0;
        switch (insn.getOpcode()) {
            case 9:
            case 10:
            case 14:
            case 15: {
                size = 2;
                break;
            }
            case 18: {
                final Object value = ((LdcInsnNode)insn).cst;
                size = ((value instanceof Long || value instanceof Double) ? 2 : 1);
                break;
            }
            case 178: {
                size = Type.getType(((FieldInsnNode)insn).desc).getSize();
                break;
            }
            default: {
                size = 1;
                break;
            }
        }
        return new SourceValue(size, insn);
    }
    
    @Override
    public SourceValue copyOperation(final AbstractInsnNode insn, final SourceValue value) {
        return new SourceValue(value.getSize(), insn);
    }
    
    @Override
    public SourceValue unaryOperation(final AbstractInsnNode insn, final SourceValue value) {
        int size = 0;
        switch (insn.getOpcode()) {
            case 117:
            case 119:
            case 133:
            case 135:
            case 138:
            case 140:
            case 141:
            case 143: {
                size = 2;
                break;
            }
            case 180: {
                size = Type.getType(((FieldInsnNode)insn).desc).getSize();
                break;
            }
            default: {
                size = 1;
                break;
            }
        }
        return new SourceValue(size, insn);
    }
    
    @Override
    public SourceValue binaryOperation(final AbstractInsnNode insn, final SourceValue value1, final SourceValue value2) {
        int size = 0;
        switch (insn.getOpcode()) {
            case 47:
            case 49:
            case 97:
            case 99:
            case 101:
            case 103:
            case 105:
            case 107:
            case 109:
            case 111:
            case 113:
            case 115:
            case 121:
            case 123:
            case 125:
            case 127:
            case 129:
            case 131: {
                size = 2;
                break;
            }
            default: {
                size = 1;
                break;
            }
        }
        return new SourceValue(size, insn);
    }
    
    @Override
    public SourceValue ternaryOperation(final AbstractInsnNode insn, final SourceValue value1, final SourceValue value2, final SourceValue value3) {
        return new SourceValue(1, insn);
    }
    
    @Override
    public SourceValue naryOperation(final AbstractInsnNode insn, final List<? extends SourceValue> values) {
        final int opcode = insn.getOpcode();
        int size;
        if (opcode == 197) {
            size = 1;
        }
        else if (opcode == 186) {
            size = Type.getReturnType(((InvokeDynamicInsnNode)insn).desc).getSize();
        }
        else {
            size = Type.getReturnType(((MethodInsnNode)insn).desc).getSize();
        }
        return new SourceValue(size, insn);
    }
    
    @Override
    public void returnOperation(final AbstractInsnNode insn, final SourceValue value, final SourceValue expected) {
    }
    
    @Override
    public SourceValue merge(final SourceValue value1, final SourceValue value2) {
        if (value1.insns instanceof SmallSet && value2.insns instanceof SmallSet) {
            final Set<AbstractInsnNode> setUnion = ((SmallSet)value1.insns).union((SmallSet)value2.insns);
            if (setUnion == value1.insns && value1.size == value2.size) {
                return value1;
            }
            return new SourceValue(Math.min(value1.size, value2.size), setUnion);
        }
        else {
            if (value1.size != value2.size || !containsAll(value1.insns, value2.insns)) {
                final HashSet<AbstractInsnNode> setUnion2 = new HashSet<AbstractInsnNode>();
                setUnion2.addAll((Collection<?>)value1.insns);
                setUnion2.addAll((Collection<?>)value2.insns);
                return new SourceValue(Math.min(value1.size, value2.size), setUnion2);
            }
            return value1;
        }
    }
    
    private static <E> boolean containsAll(final Set<E> self, final Set<E> other) {
        return self.size() >= other.size() && self.containsAll(other);
    }
}
