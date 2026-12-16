// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.constant;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.ConstantDynamic;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Handle;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.Type;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability.MaybeNull;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.Implementation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.jar.asm.MethodVisitor;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.JavaConstant;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.build.HashCodeAndEqualsPlugin;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;

@HashCodeAndEqualsPlugin.Enhance
public class JavaConstantValue extends StackManipulation.AbstractBase
{
    private final JavaConstant constant;
    
    public JavaConstantValue(final JavaConstant constant) {
        this.constant = constant;
    }
    
    public StackManipulation.Size apply(final MethodVisitor methodVisitor, final Implementation.Context implementationContext) {
        methodVisitor.visitLdcInsn(this.constant.accept((JavaConstant.Visitor<Object>)Visitor.INSTANCE));
        return this.constant.getTypeDescription().getStackSize().toIncreasingSize();
    }
    
    @Override
    public boolean equals(@MaybeNull final Object o) {
        return this == o || (o != null && this.getClass() == o.getClass() && this.constant.equals(((JavaConstantValue)o).constant));
    }
    
    @Override
    public int hashCode() {
        return this.getClass().hashCode() * 31 + this.constant.hashCode();
    }
    
    public enum Visitor implements JavaConstant.Visitor<Object>
    {
        INSTANCE;
        
        public Object onValue(final JavaConstant.Simple<?> constant) {
            return constant.getValue();
        }
        
        public Type onType(final JavaConstant.Simple<TypeDescription> constant) {
            return Type.getType(constant.getValue().getDescriptor());
        }
        
        public Type onMethodType(final JavaConstant.MethodType constant) {
            final StringBuilder stringBuilder = new StringBuilder().append('(');
            for (final TypeDescription parameterType : constant.getParameterTypes()) {
                stringBuilder.append(parameterType.getDescriptor());
            }
            return Type.getMethodType(stringBuilder.append(')').append(constant.getReturnType().getDescriptor()).toString());
        }
        
        public Handle onMethodHandle(final JavaConstant.MethodHandle constant) {
            return new Handle(constant.getHandleType().getIdentifier(), constant.getOwnerType().getInternalName(), constant.getName(), constant.getDescriptor(), constant.getOwnerType().isInterface());
        }
        
        public ConstantDynamic onDynamic(final JavaConstant.Dynamic constant) {
            final Object[] argument = new Object[constant.getArguments().size()];
            for (int index = 0; index < argument.length; ++index) {
                argument[index] = constant.getArguments().get(index).accept((JavaConstant.Visitor<Object>)this);
            }
            return new ConstantDynamic(constant.getName(), constant.getTypeDescription().getDescriptor(), this.onMethodHandle(constant.getBootstrap()), argument);
        }
    }
}
