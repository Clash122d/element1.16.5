// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javassist.convert;

import ru.elementcraft.commons.__libraries__.javassist.bytecode.BadBytecode;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.CodeIterator;
import ru.elementcraft.commons.__libraries__.javassist.CannotCompileException;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.MethodInfo;
import ru.elementcraft.commons.__libraries__.javassist.CtClass;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.CodeAttribute;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ConstPool;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.Opcode;

public abstract class Transformer implements Opcode
{
    private Transformer next;
    
    public Transformer(final Transformer t) {
        this.next = t;
    }
    
    public Transformer getNext() {
        return this.next;
    }
    
    public void initialize(final ConstPool cp, final CodeAttribute attr) {
    }
    
    public void initialize(final ConstPool cp, final CtClass clazz, final MethodInfo minfo) throws CannotCompileException {
        this.initialize(cp, minfo.getCodeAttribute());
    }
    
    public void clean() {
    }
    
    public abstract int transform(final CtClass p0, final int p1, final CodeIterator p2, final ConstPool p3) throws CannotCompileException, BadBytecode;
    
    public int extraLocals() {
        return 0;
    }
    
    public int extraStack() {
        return 0;
    }
}
