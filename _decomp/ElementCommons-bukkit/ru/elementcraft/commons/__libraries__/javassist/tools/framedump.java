// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javassist.tools;

import ru.elementcraft.commons.__libraries__.javassist.CtClass;
import ru.elementcraft.commons.__libraries__.javassist.bytecode.analysis.FramePrinter;
import ru.elementcraft.commons.__libraries__.javassist.ClassPool;

public class framedump
{
    private framedump() {
    }
    
    public static void main(final String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Usage: java javassist.tools.framedump <fully-qualified class name>");
            return;
        }
        final ClassPool pool = ClassPool.getDefault();
        final CtClass clazz = pool.get(args[0]);
        System.out.println("Frame Dump of " + clazz.getName() + ":");
        FramePrinter.print(clazz, System.out);
    }
}
