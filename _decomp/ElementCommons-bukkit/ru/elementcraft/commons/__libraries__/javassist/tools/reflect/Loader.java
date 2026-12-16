// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javassist.tools.reflect;

import ru.elementcraft.commons.__libraries__.javassist.NotFoundException;
import ru.elementcraft.commons.__libraries__.javassist.CannotCompileException;
import ru.elementcraft.commons.__libraries__.javassist.Translator;
import ru.elementcraft.commons.__libraries__.javassist.ClassPool;

public class Loader extends ru.elementcraft.commons.__libraries__.javassist.Loader
{
    protected Reflection reflection;
    
    public static void main(final String[] args) throws Throwable {
        final Loader cl = new Loader();
        cl.run(args);
    }
    
    public Loader() throws CannotCompileException, NotFoundException {
        this.delegateLoadingOf("ru.elementcraft.commons.__libraries__.javassist.tools.reflect.Loader");
        this.reflection = new Reflection();
        final ClassPool pool = ClassPool.getDefault();
        this.addTranslator(pool, this.reflection);
    }
    
    public boolean makeReflective(final String clazz, final String metaobject, final String metaclass) throws CannotCompileException, NotFoundException {
        return this.reflection.makeReflective(clazz, metaobject, metaclass);
    }
}
