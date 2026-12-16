// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.reference.GenericTypeAwareAssigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive.VoidAwareAssigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.primitive.PrimitiveTypeAwareAssigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.assign.reference.ReferenceTypeAwareAssigner;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.implementation.bytecode.StackManipulation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings(value = { "IC_SUPERCLASS_USES_SUBCLASS_DURING_INITIALIZATION" }, justification = "Safe initialization is implied.")
public interface Assigner
{
    public static final Assigner DEFAULT = new VoidAwareAssigner(new PrimitiveTypeAwareAssigner(ReferenceTypeAwareAssigner.INSTANCE));
    public static final Assigner GENERICS_AWARE = new VoidAwareAssigner(new PrimitiveTypeAwareAssigner(GenericTypeAwareAssigner.INSTANCE));
    
    StackManipulation assign(final TypeDescription.Generic p0, final TypeDescription.Generic p1, final Typing p2);
    
    public enum Typing
    {
        STATIC(false), 
        DYNAMIC(true);
        
        private final boolean dynamic;
        
        private Typing(final boolean dynamic) {
            this.dynamic = dynamic;
        }
        
        public static Typing of(final boolean dynamic) {
            return dynamic ? Typing.DYNAMIC : Typing.STATIC;
        }
        
        public boolean isDynamic() {
            return this.dynamic;
        }
    }
    
    public enum EqualTypesOnly implements Assigner
    {
        GENERIC {
            public StackManipulation assign(final TypeDescription.Generic source, final TypeDescription.Generic target, final Typing typing) {
                return source.equals(target) ? StackManipulation.Trivial.INSTANCE : StackManipulation.Illegal.INSTANCE;
            }
        }, 
        ERASURE {
            public StackManipulation assign(final TypeDescription.Generic source, final TypeDescription.Generic target, final Typing typing) {
                return source.asErasure().equals(target.asErasure()) ? StackManipulation.Trivial.INSTANCE : StackManipulation.Illegal.INSTANCE;
            }
        };
    }
    
    public enum Refusing implements Assigner
    {
        INSTANCE;
        
        public StackManipulation assign(final TypeDescription.Generic source, final TypeDescription.Generic target, final Typing typing) {
            return StackManipulation.Illegal.INSTANCE;
        }
    }
}
