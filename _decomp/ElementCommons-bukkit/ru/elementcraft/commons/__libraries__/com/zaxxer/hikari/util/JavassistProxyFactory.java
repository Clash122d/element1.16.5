// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.javassist.ClassMap;
import ru.elementcraft.commons.__libraries__.javassist.CtNewMethod;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.javassist.Modifier;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.javassist.CannotCompileException;
import ru.elementcraft.commons.__libraries__.javassist.NotFoundException;
import ru.elementcraft.commons.__libraries__.javassist.CtMethod;
import ru.elementcraft.commons.__libraries__.javassist.CtClass;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyCallableStatement;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyPreparedStatement;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyDatabaseMetaData;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyResultSet;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyStatement;
import java.sql.Statement;
import ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyConnection;
import java.sql.Connection;
import java.io.File;
import ru.elementcraft.commons.__libraries__.javassist.ClassPath;
import ru.elementcraft.commons.__libraries__.javassist.LoaderClassPath;
import ru.elementcraft.commons.__libraries__.javassist.ClassPool;

public final class JavassistProxyFactory
{
    private static ClassPool classPool;
    private static String genDirectory;
    
    public static void main(final String... args) throws Exception {
        (JavassistProxyFactory.classPool = new ClassPool()).importPackage("java.sql");
        JavassistProxyFactory.classPool.appendClassPath(new LoaderClassPath(JavassistProxyFactory.class.getClassLoader()));
        if (args.length > 0) {
            String parentDir = args[0];
            if (!parentDir.endsWith(File.separator)) {
                parentDir += File.separator;
            }
            JavassistProxyFactory.genDirectory = parentDir + JavassistProxyFactory.genDirectory;
        }
        System.out.println("Generating following classes to " + JavassistProxyFactory.genDirectory);
        String methodBody = "{ try { return delegate.method($$); } catch (SQLException e) { throw checkException(e); } }";
        generateProxyClass(Connection.class, ProxyConnection.class.getName(), methodBody);
        generateProxyClass(Statement.class, ProxyStatement.class.getName(), methodBody);
        generateProxyClass(ResultSet.class, ProxyResultSet.class.getName(), methodBody);
        generateProxyClass(DatabaseMetaData.class, ProxyDatabaseMetaData.class.getName(), methodBody);
        methodBody = "{ try { return ((cast) delegate).method($$); } catch (SQLException e) { throw checkException(e); } }";
        generateProxyClass(PreparedStatement.class, ProxyPreparedStatement.class.getName(), methodBody);
        generateProxyClass(CallableStatement.class, ProxyCallableStatement.class.getName(), methodBody);
        modifyProxyFactory();
    }
    
    private static void modifyProxyFactory() throws NotFoundException, CannotCompileException, IOException {
        System.out.println("Generating method bodies for com.zaxxer.hikari.proxy.ProxyFactory");
        final String packageName = ProxyConnection.class.getPackage().getName();
        final CtClass proxyCt = JavassistProxyFactory.classPool.getCtClass("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.pool.ProxyFactory");
        final CtMethod[] methods = proxyCt.getMethods();
        for (int length = methods.length, i = 0; i < length; ++i) {
            final CtMethod method = methods[i];
            final String name = method.getName();
            switch (name) {
                case "getProxyConnection": {
                    method.setBody("{return new " + packageName + ".HikariProxyConnection($$);}");
                    break;
                }
                case "getProxyStatement": {
                    method.setBody("{return new " + packageName + ".HikariProxyStatement($$);}");
                    break;
                }
                case "getProxyPreparedStatement": {
                    method.setBody("{return new " + packageName + ".HikariProxyPreparedStatement($$);}");
                    break;
                }
                case "getProxyCallableStatement": {
                    method.setBody("{return new " + packageName + ".HikariProxyCallableStatement($$);}");
                    break;
                }
                case "getProxyResultSet": {
                    method.setBody("{return new " + packageName + ".HikariProxyResultSet($$);}");
                    break;
                }
                case "getProxyDatabaseMetaData": {
                    method.setBody("{return new " + packageName + ".HikariProxyDatabaseMetaData($$);}");
                    break;
                }
            }
        }
        proxyCt.writeFile(JavassistProxyFactory.genDirectory);
    }
    
    private static <T> void generateProxyClass(final Class<T> primaryInterface, final String superClassName, final String methodBody) throws Exception {
        final String newClassName = superClassName.replaceAll("(.+)\\.(\\w+)", "$1.Hikari$2");
        final CtClass superCt = JavassistProxyFactory.classPool.getCtClass(superClassName);
        final CtClass targetCt = JavassistProxyFactory.classPool.makeClass(newClassName, superCt);
        targetCt.setModifiers(Modifier.setPublic(16));
        System.out.println("Generating " + newClassName);
        final HashSet<String> superSigs = new HashSet<String>();
        final CtMethod[] methods2 = superCt.getMethods();
        for (int length = methods2.length, i = 0; i < length; ++i) {
            final CtMethod method = methods2[i];
            if ((method.getModifiers() & 0x10) == 0x10) {
                superSigs.add(method.getName() + method.getSignature());
            }
        }
        final HashSet<String> methods = new HashSet<String>();
        for (Class<?> intf : getAllInterfaces(primaryInterface)) {
            final CtClass intfCt = JavassistProxyFactory.classPool.getCtClass(intf.getName());
            targetCt.addInterface(intfCt);
            final CtMethod[] declaredMethods = intfCt.getDeclaredMethods();
            for (int length2 = declaredMethods.length, j = 0; j < length2; ++j) {
                final CtMethod intfMethod = declaredMethods[j];
                final String signature = intfMethod.getName() + intfMethod.getSignature();
                if (!superSigs.contains(signature)) {
                    if (!methods.contains(signature)) {
                        methods.add(signature);
                        final CtMethod method2 = CtNewMethod.copy(intfMethod, targetCt, null);
                        String modifiedBody = methodBody;
                        final CtMethod superMethod = superCt.getMethod(intfMethod.getName(), intfMethod.getSignature());
                        if ((superMethod.getModifiers() & 0x400) != 0x400 && !isDefaultMethod(intf, intfMethod)) {
                            modifiedBody = modifiedBody.replace("((cast) ", "");
                            modifiedBody = modifiedBody.replace("delegate", "super");
                            modifiedBody = modifiedBody.replace("super)", "super");
                        }
                        modifiedBody = modifiedBody.replace("cast", primaryInterface.getName());
                        if (isThrowsSqlException(intfMethod)) {
                            modifiedBody = modifiedBody.replace("method", method2.getName());
                        }
                        else {
                            modifiedBody = "{ return ((cast) delegate).method($$); }".replace("method", method2.getName()).replace("cast", primaryInterface.getName());
                        }
                        if (method2.getReturnType() == CtClass.voidType) {
                            modifiedBody = modifiedBody.replace("return", "");
                        }
                        method2.setBody(modifiedBody);
                        targetCt.addMethod(method2);
                    }
                }
            }
        }
        targetCt.getClassFile().setMajorVersion(52);
        targetCt.writeFile(JavassistProxyFactory.genDirectory);
    }
    
    private static boolean isThrowsSqlException(final CtMethod method) {
        try {
            for (final CtClass clazz : method.getExceptionTypes()) {
                if (clazz.getSimpleName().equals("SQLException")) {
                    return true;
                }
            }
        }
        catch (final NotFoundException ex) {}
        return false;
    }
    
    private static boolean isDefaultMethod(final Class<?> intf, final CtMethod intfMethod) throws Exception {
        final ArrayList<Class<?>> paramTypes = new ArrayList<Class<?>>();
        for (final CtClass pt : intfMethod.getParameterTypes()) {
            paramTypes.add(toJavaClass(pt));
        }
        return intf.getDeclaredMethod(intfMethod.getName(), (Class<?>[])paramTypes.toArray(new Class[0])).toString().contains("default ");
    }
    
    private static Set<Class<?>> getAllInterfaces(final Class<?> clazz) {
        final LinkedHashSet<Class<?>> interfaces = new LinkedHashSet<Class<?>>();
        for (final Class<?> intf : clazz.getInterfaces()) {
            if (intf.getInterfaces().length > 0) {
                interfaces.addAll((Collection<?>)getAllInterfaces(intf));
            }
            interfaces.add(intf);
        }
        if (clazz.getSuperclass() != null) {
            interfaces.addAll((Collection<?>)getAllInterfaces(clazz.getSuperclass()));
        }
        if (clazz.isInterface()) {
            interfaces.add(clazz);
        }
        return interfaces;
    }
    
    private static Class<?> toJavaClass(final CtClass cls) throws Exception {
        if (cls.getName().endsWith("[]")) {
            return Array.newInstance(toJavaClass(cls.getName().replace("[]", "")), 0).getClass();
        }
        return toJavaClass(cls.getName());
    }
    
    private static Class<?> toJavaClass(final String cn) throws Exception {
        switch (cn) {
            case "int": {
                return Integer.TYPE;
            }
            case "long": {
                return Long.TYPE;
            }
            case "short": {
                return Short.TYPE;
            }
            case "byte": {
                return Byte.TYPE;
            }
            case "float": {
                return Float.TYPE;
            }
            case "double": {
                return Double.TYPE;
            }
            case "boolean": {
                return Boolean.TYPE;
            }
            case "char": {
                return Character.TYPE;
            }
            case "void": {
                return Void.TYPE;
            }
            default: {
                return Class.forName(cn);
            }
        }
    }
    
    static {
        JavassistProxyFactory.genDirectory = "target" + File.separator + "classes";
    }
}
