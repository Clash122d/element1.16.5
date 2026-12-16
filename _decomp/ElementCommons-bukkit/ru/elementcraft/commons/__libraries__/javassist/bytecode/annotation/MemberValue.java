// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javassist.bytecode.annotation;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.Descriptor;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.javassist.ClassPool;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.ConstPool;

public abstract class MemberValue
{
    ConstPool cp;
    char tag;
    
    MemberValue(final char tag, final ConstPool cp) {
        this.cp = cp;
        this.tag = tag;
    }
    
    abstract Object getValue(final ClassLoader p0, final ClassPool p1, final Method p2) throws ClassNotFoundException;
    
    abstract Class<?> getType(final ClassLoader p0) throws ClassNotFoundException;
    
    static Class<?> loadClass(final ClassLoader cl, final String classname) throws ClassNotFoundException, NoSuchClassError {
        try {
            return Class.forName(convertFromArray(classname), true, cl);
        }
        catch (final LinkageError e) {
            throw new NoSuchClassError(classname, e);
        }
    }
    
    private static String convertFromArray(final String classname) {
        int index = classname.indexOf("[]");
        if (index != -1) {
            final String rawType = classname.substring(0, index);
            final StringBuffer sb = new StringBuffer(Descriptor.of(rawType));
            while (index != -1) {
                sb.insert(0, "[");
                index = classname.indexOf("[]", index + 1);
            }
            return sb.toString().replace('/', '.');
        }
        return classname;
    }
    
    public abstract void accept(final MemberValueVisitor p0);
    
    public abstract void write(final AnnotationsWriter p0) throws IOException;
}
