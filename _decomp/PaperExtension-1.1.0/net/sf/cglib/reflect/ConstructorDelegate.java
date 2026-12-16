// 
// Decompiled by Procyon v0.6.0
// 

package net.sf.cglib.reflect;

import net.sf.cglib.core.TypeUtils;
import net.sf.cglib.core.CodeEmitter;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Member;
import net.sf.cglib.core.EmitUtils;
import net.sf.cglib.core.ClassEmitter;
import org.objectweb.asm.ClassVisitor;
import net.sf.cglib.core.ReflectUtils;
import java.security.ProtectionDomain;
import org.objectweb.asm.Type;
import net.sf.cglib.core.AbstractClassGenerator;
import net.sf.cglib.core.KeyFactory;

public abstract class ConstructorDelegate
{
    private static final ConstructorKey KEY_FACTORY;
    
    protected ConstructorDelegate() {
    }
    
    public static ConstructorDelegate create(final Class targetClass, final Class iface) {
        final Generator gen = new Generator();
        gen.setTargetClass(targetClass);
        gen.setInterface(iface);
        return gen.create();
    }
    
    static {
        KEY_FACTORY = (ConstructorKey)KeyFactory.create(ConstructorKey.class, KeyFactory.CLASS_BY_NAME);
    }
    
    public static class Generator extends AbstractClassGenerator
    {
        private static final Source SOURCE;
        private static final Type CONSTRUCTOR_DELEGATE;
        private Class iface;
        private Class targetClass;
        
        public Generator() {
            super(Generator.SOURCE);
        }
        
        public void setInterface(final Class iface) {
            this.iface = iface;
        }
        
        public void setTargetClass(final Class targetClass) {
            this.targetClass = targetClass;
        }
        
        public ConstructorDelegate create() {
            this.setNamePrefix(this.targetClass.getName());
            final Object key = ConstructorDelegate.KEY_FACTORY.newInstance(this.iface.getName(), this.targetClass.getName());
            return (ConstructorDelegate)super.create(key);
        }
        
        @Override
        protected ClassLoader getDefaultClassLoader() {
            return this.targetClass.getClassLoader();
        }
        
        @Override
        protected ProtectionDomain getProtectionDomain() {
            return ReflectUtils.getProtectionDomain(this.targetClass);
        }
        
        public void generateClass(final ClassVisitor v) {
            this.setNamePrefix(this.targetClass.getName());
            final Method newInstance = ReflectUtils.findNewInstance(this.iface);
            if (!newInstance.getReturnType().isAssignableFrom(this.targetClass)) {
                throw new IllegalArgumentException("incompatible return type");
            }
            Constructor constructor;
            try {
                constructor = this.targetClass.getDeclaredConstructor((Class[])newInstance.getParameterTypes());
            }
            catch (final NoSuchMethodException e) {
                throw new IllegalArgumentException("interface does not match any known constructor");
            }
            final ClassEmitter ce = new ClassEmitter(v);
            ce.begin_class(52, 1, this.getClassName(), Generator.CONSTRUCTOR_DELEGATE, new Type[] { Type.getType(this.iface) }, "<generated>");
            final Type declaring = Type.getType((Class)constructor.getDeclaringClass());
            EmitUtils.null_constructor(ce);
            final CodeEmitter e2 = ce.begin_method(1, ReflectUtils.getSignature(newInstance), ReflectUtils.getExceptionTypes(newInstance));
            e2.new_instance(declaring);
            e2.dup();
            e2.load_args();
            e2.invoke_constructor(declaring, ReflectUtils.getSignature(constructor));
            e2.return_value();
            e2.end_method();
            ce.end_class();
        }
        
        @Override
        protected Object firstInstance(final Class type) {
            return ReflectUtils.newInstance(type);
        }
        
        @Override
        protected Object nextInstance(final Object instance) {
            return instance;
        }
        
        static {
            SOURCE = new Source(ConstructorDelegate.class.getName());
            CONSTRUCTOR_DELEGATE = TypeUtils.parseType("net.sf.cglib.reflect.ConstructorDelegate");
        }
    }
    
    interface ConstructorKey
    {
        Object newInstance(final String p0, final String p1);
    }
}
