// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.visitor;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.privilege.GetSystemPropertyAction;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Opcodes;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.CompoundList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import java.util.ListIterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.AccessControllerPlugin;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.HashMap;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.OpenedClassReader;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.method.MethodDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Label;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackSize;
import java.util.List;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;

public class StackAwareMethodVisitor extends MethodVisitor
{
    public static final String UNADJUSTED_PROPERTY = "ru.elementcraft.commons.__libraries__.net.bytebuddy.unadjusted";
    public static final boolean UNADJUSTED;
    private static final int[] SIZE_CHANGE;
    private List<StackSize> current;
    private final Map<Label, List<StackSize>> sizes;
    private int freeIndex;
    private static final boolean ACCESS_CONTROLLER;
    
    protected StackAwareMethodVisitor(final MethodVisitor methodVisitor, final MethodDescription instrumentedMethod) {
        super(OpenedClassReader.ASM_API, methodVisitor);
        this.current = new ArrayList<StackSize>();
        this.sizes = new HashMap<Label, List<StackSize>>();
        this.freeIndex = instrumentedMethod.getStackSize();
    }
    
    public static MethodVisitor of(final MethodVisitor methodVisitor, final MethodDescription instrumentedMethod) {
        return StackAwareMethodVisitor.UNADJUSTED ? methodVisitor : new StackAwareMethodVisitor(methodVisitor, instrumentedMethod);
    }
    
    @AccessControllerPlugin.Enhance
    private static <T> T doPrivileged(final PrivilegedAction<T> action) {
        if (StackAwareMethodVisitor.ACCESS_CONTROLLER) {
            return AccessController.doPrivileged(action);
        }
        return action.run();
    }
    
    private void adjustStack(final int delta) {
        this.adjustStack(delta, 0);
    }
    
    private void adjustStack(int delta, int offset) {
        if (delta > 2) {
            throw new IllegalStateException("Cannot push multiple values onto the operand stack: " + delta);
        }
        if (delta > 0) {
            int position;
            for (position = this.current.size(); offset > 0 && position > 0; offset -= this.current.get(--position).getSize()) {}
            if (offset < 0) {
                throw new IllegalStateException("Unexpected offset underflow: " + offset);
            }
            this.current.add(position, StackSize.of(delta));
        }
        else {
            if (offset != 0) {
                throw new IllegalStateException("Cannot specify non-zero offset " + offset + " for non-incrementing value: " + delta);
            }
            while (delta < 0) {
                if (this.current.isEmpty()) {
                    return;
                }
                delta += this.current.remove(this.current.size() - 1).getSize();
            }
            if (delta == 1) {
                this.current.add(StackSize.SINGLE);
            }
            else if (delta != 0) {
                throw new IllegalStateException("Unexpected remainder on the operand stack: " + delta);
            }
        }
    }
    
    public void drainStack() {
        this.doDrain(this.current);
    }
    
    public int drainStack(final int store, final int load, final StackSize size) {
        if (this.current.isEmpty()) {
            return 0;
        }
        final int difference = this.current.get(this.current.size() - 1).getSize() - size.getSize();
        if (this.current.size() == 1 && difference == 0) {
            return 0;
        }
        super.visitVarInsn(store, this.freeIndex);
        if (difference == 1) {
            super.visitInsn(87);
        }
        else if (difference != 0) {
            throw new IllegalStateException("Unexpected remainder on the operand stack: " + difference);
        }
        this.doDrain(this.current.subList(0, this.current.size() - 1));
        super.visitVarInsn(load, this.freeIndex);
        return this.freeIndex + size.getSize();
    }
    
    private void doDrain(final List<StackSize> stackSizes) {
        final ListIterator<StackSize> iterator = stackSizes.listIterator(stackSizes.size());
        while (iterator.hasPrevious()) {
            final StackSize current = iterator.previous();
            switch (current) {
                case SINGLE: {
                    super.visitInsn(87);
                    continue;
                }
                case DOUBLE: {
                    super.visitInsn(88);
                    continue;
                }
                default: {
                    throw new IllegalStateException("Unexpected stack size: " + current);
                }
            }
        }
    }
    
    public void register(final Label label, final List<StackSize> stackSizes) {
        this.sizes.put(label, stackSizes);
    }
    
    @Override
    public void visitInsn(final int opcode) {
        switch (opcode) {
            case 172:
            case 173:
            case 174:
            case 175:
            case 176:
            case 177:
            case 191: {
                this.current.clear();
                break;
            }
            case 90:
            case 93: {
                this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode], StackAwareMethodVisitor.SIZE_CHANGE[opcode] + 1);
                break;
            }
            case 91:
            case 94: {
                this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode], StackAwareMethodVisitor.SIZE_CHANGE[opcode] + 2);
                break;
            }
            case 136:
            case 137:
            case 142:
            case 144: {
                this.adjustStack(-2);
                this.adjustStack(1);
                break;
            }
            case 133:
            case 135:
            case 140:
            case 141: {
                this.adjustStack(-1);
                this.adjustStack(2);
                break;
            }
            case 47:
            case 49: {
                this.adjustStack(-2);
                this.adjustStack(2);
                break;
            }
            default: {
                this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode]);
                break;
            }
        }
        super.visitInsn(opcode);
    }
    
    @Override
    public void visitIntInsn(final int opcode, final int operand) {
        this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode]);
        super.visitIntInsn(opcode, operand);
    }
    
    @SuppressFBWarnings(value = { "SF_SWITCH_NO_DEFAULT" }, justification = "No action required on default option.")
    @Override
    public void visitVarInsn(final int opcode, final int variable) {
        switch (opcode) {
            case 54:
            case 56:
            case 58: {
                this.freeIndex = Math.max(this.freeIndex, variable + 1);
                break;
            }
            case 55:
            case 57: {
                this.freeIndex = Math.max(this.freeIndex, variable + 2);
                break;
            }
            case 169: {
                this.current.clear();
                break;
            }
        }
        this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode]);
        super.visitVarInsn(opcode, variable);
    }
    
    @Override
    public void visitTypeInsn(final int opcode, final String type) {
        this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode]);
        super.visitTypeInsn(opcode, type);
    }
    
    @Override
    public void visitFieldInsn(final int opcode, final String owner, final String name, final String descriptor) {
        final int baseline = Type.getType(descriptor).getSize();
        switch (opcode) {
            case 180: {
                this.adjustStack(-1);
                this.adjustStack(baseline);
                break;
            }
            case 178: {
                this.adjustStack(baseline);
                break;
            }
            case 181: {
                this.adjustStack(-baseline - 1);
                break;
            }
            case 179: {
                this.adjustStack(-baseline);
                break;
            }
            default: {
                throw new IllegalStateException("Unexpected opcode: " + opcode);
            }
        }
        super.visitFieldInsn(opcode, owner, name, descriptor);
    }
    
    @Override
    public void visitMethodInsn(final int opcode, final String owner, final String name, final String descriptor, final boolean isInterface) {
        final int baseline = Type.getArgumentsAndReturnSizes(descriptor);
        this.adjustStack(-(baseline >> 2) + ((opcode == 184) ? 1 : 0));
        this.adjustStack(baseline & 0x3);
        super.visitMethodInsn(opcode, owner, name, descriptor, isInterface);
    }
    
    @Override
    public void visitInvokeDynamicInsn(final String name, final String descriptor, final Handle bootstrap, final Object... bootstrapArguments) {
        final int baseline = Type.getArgumentsAndReturnSizes(descriptor);
        this.adjustStack(-(baseline >> 2) + 1);
        this.adjustStack(baseline & 0x3);
        super.visitInvokeDynamicInsn(name, descriptor, bootstrap, bootstrapArguments);
    }
    
    @Override
    public void visitLdcInsn(final Object value) {
        this.adjustStack((value instanceof Long || value instanceof Double) ? 2 : 1);
        super.visitLdcInsn(value);
    }
    
    @Override
    public void visitMultiANewArrayInsn(final String descriptor, final int dimension) {
        this.adjustStack(1 - dimension);
        super.visitMultiANewArrayInsn(descriptor, dimension);
    }
    
    @Override
    public void visitJumpInsn(final int opcode, final Label label) {
        this.adjustStack(StackAwareMethodVisitor.SIZE_CHANGE[opcode]);
        this.sizes.put(label, new ArrayList<StackSize>((opcode == 168) ? CompoundList.of(this.current, StackSize.SINGLE) : this.current));
        if (opcode == 167) {
            this.current.clear();
        }
        super.visitJumpInsn(opcode, label);
    }
    
    @Override
    public void visitLabel(final Label label) {
        final List<StackSize> current = this.sizes.get(label);
        if (current != null) {
            this.current = new ArrayList<StackSize>(current);
        }
        super.visitLabel(label);
    }
    
    @Override
    public void visitTableSwitchInsn(final int minimum, final int maximum, final Label defaultOption, final Label... option) {
        this.adjustStack(-1);
        final List<StackSize> current = new ArrayList<StackSize>(this.current);
        this.sizes.put(defaultOption, current);
        for (final Label label : option) {
            this.sizes.put(label, current);
        }
        super.visitTableSwitchInsn(minimum, maximum, defaultOption, option);
    }
    
    @Override
    public void visitLookupSwitchInsn(final Label defaultOption, final int[] key, final Label[] option) {
        this.adjustStack(-1);
        final List<StackSize> current = new ArrayList<StackSize>(this.current);
        this.sizes.put(defaultOption, current);
        for (final Label label : option) {
            this.sizes.put(label, current);
        }
        super.visitLookupSwitchInsn(defaultOption, key, option);
    }
    
    @Override
    public void visitTryCatchBlock(final Label start, final Label end, final Label handler, @MaybeNull final String type) {
        this.sizes.put(handler, Collections.singletonList(StackSize.SINGLE));
        super.visitTryCatchBlock(start, end, handler, type);
    }
    
    @SuppressFBWarnings(value = { "RC_REF_COMPARISON_BAD_PRACTICE" }, justification = "ASM models frames by reference identity.")
    @Override
    public void visitFrame(final int type, final int localVariableLength, @MaybeNull final Object[] localVariable, final int stackSize, @MaybeNull final Object[] stack) {
        switch (type) {
            case 1:
            case 2:
            case 3: {
                this.current.clear();
                break;
            }
            case 4: {
                this.current.clear();
                if (stack[0] == Opcodes.LONG || stack[0] == Opcodes.DOUBLE) {
                    this.current.add(StackSize.DOUBLE);
                    break;
                }
                this.current.add(StackSize.SINGLE);
                break;
            }
            case -1:
            case 0: {
                this.current.clear();
                for (int index = 0; index < stackSize; ++index) {
                    if (stack[index] == Opcodes.LONG || stack[index] == Opcodes.DOUBLE) {
                        this.current.add(StackSize.DOUBLE);
                    }
                    else {
                        this.current.add(StackSize.SINGLE);
                    }
                }
                break;
            }
            default: {
                throw new IllegalStateException("Unknown frame type: " + type);
            }
        }
        super.visitFrame(type, localVariableLength, localVariable, stackSize, stack);
    }
    
    static {
        try {
            Class.forName("java.security.AccessController", false, null);
            ACCESS_CONTROLLER = Boolean.parseBoolean(System.getProperty("ru.elementcraft.commons.__libraries__.net.bytebuddy.securitymanager", "true"));
        }
        catch (final ClassNotFoundException ex) {
            ACCESS_CONTROLLER = false;
        }
        catch (final SecurityException ex2) {
            ACCESS_CONTROLLER = true;
        }
        boolean disabled;
        try {
            disabled = Boolean.parseBoolean(doPrivileged((PrivilegedAction<String>)new GetSystemPropertyAction("ru.elementcraft.commons.__libraries__.net.bytebuddy.unadjusted")));
        }
        catch (final Exception ignored) {
            disabled = false;
        }
        UNADJUSTED = disabled;
        SIZE_CHANGE = new int[202];
        final String encoded = "EFFFFFFFFGGFFFGGFFFEEFGFGFEEEEEEEEEEEEEEEEEEEEDEDEDDDDDCDCDEEEEEEEEEEEEEEEEEEEEBABABBBBDCFFFGGGEDCDCDCDCDCDCDCDCDCDCEEEEDDDDDDDCDCDCEFEFDDEEFFDEDEEEBDDBBDDDDDDCCCCCCCCEEEDDDCDCDEEEEEEEEEEFEEEEEEDDEEDDEE";
        for (int index = 0; index < StackAwareMethodVisitor.SIZE_CHANGE.length; ++index) {
            StackAwareMethodVisitor.SIZE_CHANGE[index] = encoded.charAt(index) - 'E';
        }
    }
}
