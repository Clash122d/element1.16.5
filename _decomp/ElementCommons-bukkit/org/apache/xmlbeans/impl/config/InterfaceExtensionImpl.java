// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.config;

import com.github.javaparser.ast.type.Type;
import java.util.function.Function;
import com.github.javaparser.ast.nodeTypes.NodeWithType;
import java.util.Arrays;
import com.github.javaparser.ast.body.Parameter;
import com.github.javaparser.ast.NodeList;
import com.github.javaparser.ast.body.MethodDeclaration;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.stream.Stream;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import org.apache.xmlbeans.InterfaceExtension;

public class InterfaceExtensionImpl implements InterfaceExtension
{
    private NameSet _xbeanSet;
    private String _interfaceClassName;
    private String _delegateToClassName;
    private MethodSignatureImpl[] _methods;
    
    static InterfaceExtensionImpl newInstance(final Parser loader, final NameSet xbeanSet, final Extensionconfig.Interface intfXO) {
        final InterfaceExtensionImpl result = new InterfaceExtensionImpl();
        result._xbeanSet = xbeanSet;
        final ClassOrInterfaceDeclaration interfaceJClass = validateInterface(loader, intfXO.getName(), intfXO);
        if (interfaceJClass == null) {
            BindingConfigImpl.error("Interface '" + intfXO.getStaticHandler() + "' not found.", intfXO);
            return null;
        }
        result._interfaceClassName = interfaceJClass.getFullyQualifiedName().get();
        result._delegateToClassName = intfXO.getStaticHandler();
        final ClassOrInterfaceDeclaration delegateJClass = validateClass(loader, result._delegateToClassName, intfXO);
        if (delegateJClass == null) {
            BindingConfigImpl.warning("Handler class '" + intfXO.getStaticHandler() + "' not found on classpath, skip validation.", intfXO);
            return result;
        }
        if (!result.validateMethods(interfaceJClass, delegateJClass, intfXO)) {
            return null;
        }
        return result;
    }
    
    private static ClassOrInterfaceDeclaration validateInterface(final Parser loader, final String intfStr, final XmlObject loc) {
        return validateJava(loader, intfStr, true, loc);
    }
    
    static ClassOrInterfaceDeclaration validateClass(final Parser loader, final String clsStr, final XmlObject loc) {
        return validateJava(loader, clsStr, false, loc);
    }
    
    static ClassOrInterfaceDeclaration validateJava(final Parser loader, final String clsStr, final boolean isInterface, final XmlObject loc) {
        if (loader == null) {
            return null;
        }
        final String ent = isInterface ? "Interface" : "Class";
        final ClassOrInterfaceDeclaration cls = loader.loadSource(clsStr);
        if (cls == null) {
            BindingConfigImpl.error(ent + " '" + clsStr + "' not found.", loc);
            return null;
        }
        if (isInterface != cls.isInterface()) {
            BindingConfigImpl.error("'" + clsStr + "' must be " + (isInterface ? "an interface" : "a class") + ".", loc);
        }
        if (!cls.isPublic()) {
            BindingConfigImpl.error(ent + " '" + clsStr + "' is not public.", loc);
        }
        return cls;
    }
    
    private boolean validateMethods(final ClassOrInterfaceDeclaration interfaceJClass, final ClassOrInterfaceDeclaration delegateJClass, final XmlObject loc) {
        this._methods = (MethodSignatureImpl[])interfaceJClass.getMethods().stream().map(m -> this.validateMethod(interfaceJClass, delegateJClass, m, loc)).map(m -> {
            Object o3 = null;
            if (m == null) {
                o3 = null;
            }
            else {
                new(org.apache.xmlbeans.impl.config.InterfaceExtensionImpl.MethodSignatureImpl.class)();
                new MethodSignatureImpl(this.getStaticHandler(), m);
            }
            return o3;
        }).toArray(MethodSignatureImpl[]::new);
        return Stream.of(this._methods).allMatch(Objects::nonNull);
    }
    
    private MethodDeclaration validateMethod(final ClassOrInterfaceDeclaration interfaceJClass, final ClassOrInterfaceDeclaration delegateJClass, final MethodDeclaration method, final XmlObject loc) {
        final String methodName = method.getName().asString();
        final String[] delegateParams = Stream.concat((Stream<?>)Stream.of("org.apache.xmlbeans.XmlObject"), (Stream<?>)Stream.of((T[])paramStrings((NodeList<Parameter>)method.getParameters()))).toArray(String[]::new);
        final MethodDeclaration handlerMethod = getMethod(delegateJClass, methodName, delegateParams);
        final String delegateFQN = delegateJClass.getFullyQualifiedName().orElse("");
        final String methodFQN = methodName + "(" + method.getParameters().toString() + ")";
        final String interfaceFQN = interfaceJClass.getFullyQualifiedName().orElse("");
        if (handlerMethod == null) {
            BindingConfigImpl.error("Handler class '" + delegateFQN + "' does not contain method " + methodFQN, loc);
            return null;
        }
        if (!Arrays.equals(exceptionStrings(method), exceptionStrings(handlerMethod))) {
            BindingConfigImpl.error("Handler method '" + delegateFQN + "." + methodName + "' must declare the same exceptions as the interface method '" + interfaceFQN + "." + methodFQN, loc);
            return null;
        }
        if (!handlerMethod.isPublic() || !handlerMethod.isStatic()) {
            BindingConfigImpl.error("Method '" + delegateJClass.getFullyQualifiedName() + "." + methodFQN + "' must be declared public and static.", loc);
            return null;
        }
        final String returnType = method.getTypeAsString();
        if (!returnType.equals(handlerMethod.getTypeAsString())) {
            BindingConfigImpl.error("Return type for method '" + returnType + " " + delegateFQN + "." + methodName + "(...)' does not match the return type of the interface method :'" + returnType + "'.", loc);
            return null;
        }
        return method;
    }
    
    static MethodDeclaration getMethod(final ClassOrInterfaceDeclaration cls, final String name, final String[] paramTypes) {
        return (MethodDeclaration)cls.getMethodsByName(name).stream().filter(m -> parameterMatches(paramStrings((NodeList<Parameter>)m.getParameters()), paramTypes)).findFirst().orElse(null);
    }
    
    private static String[] paramStrings(final NodeList<Parameter> params) {
        return (String[])params.stream().map(NodeWithType::getTypeAsString).toArray(String[]::new);
    }
    
    private static String[] exceptionStrings(final MethodDeclaration method) {
        return (String[])method.getThrownExceptions().stream().map(Type::asString).toArray(String[]::new);
    }
    
    private static boolean parameterMatches(final String[] params1, final String[] params2) {
        if (params1.length != params2.length) {
            return false;
        }
        for (int i = 0; i < params1.length; ++i) {
            String p1 = params1[i];
            String p2 = params2[i];
            if (p1.contains(".")) {
                final String tmp = p1;
                p1 = p2;
                p2 = tmp;
            }
            if (!p2.endsWith(p1)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean contains(final String fullJavaName) {
        return this._xbeanSet.contains(fullJavaName);
    }
    
    @Override
    public String getStaticHandler() {
        return this._delegateToClassName;
    }
    
    @Override
    public String getInterface() {
        return this._interfaceClassName;
    }
    
    @Override
    public MethodSignature[] getMethods() {
        return this._methods;
    }
    
    @Override
    public String toString() {
        final StringBuilder buf = new StringBuilder();
        buf.append("  static handler: ").append(this._delegateToClassName).append("\n");
        buf.append("  interface: ").append(this._interfaceClassName).append("\n");
        buf.append("  name set: ").append(this._xbeanSet).append("\n");
        for (int i = 0; i < this._methods.length; ++i) {
            buf.append("  method[").append(i).append("]=").append(this._methods[i]).append("\n");
        }
        return buf.toString();
    }
    
    static class MethodSignatureImpl implements MethodSignature
    {
        private final String _intfName;
        private final int NOTINITIALIZED = -1;
        private int _hashCode;
        private String _signature;
        private final String _name;
        private final String _return;
        private final String[] _params;
        private final String[] _exceptions;
        
        MethodSignatureImpl(final String intfName, final MethodDeclaration method) {
            this._hashCode = -1;
            if (intfName == null || method == null) {
                throw new IllegalArgumentException("Interface: " + intfName + " method: " + method);
            }
            this._intfName = intfName;
            this._signature = null;
            this._name = method.getName().asString();
            this._return = replaceInner(method.getTypeAsString());
            this._params = (String[])method.getParameters().stream().map(NodeWithType::getTypeAsString).map(MethodSignatureImpl::replaceInner).toArray(String[]::new);
            this._exceptions = (String[])method.getThrownExceptions().stream().map(Type::asString).map(MethodSignatureImpl::replaceInner).toArray(String[]::new);
        }
        
        private static String replaceInner(final String classname) {
            return classname.replace('$', '.');
        }
        
        String getInterfaceName() {
            return this._intfName;
        }
        
        @Override
        public String getName() {
            return this._name;
        }
        
        @Override
        public String getReturnType() {
            return this._return;
        }
        
        @Override
        public String[] getParameterTypes() {
            return this._params;
        }
        
        @Override
        public String[] getExceptionTypes() {
            return this._exceptions;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof MethodSignatureImpl)) {
                return false;
            }
            final MethodSignatureImpl ms = (MethodSignatureImpl)o;
            return ms.getName().equals(this.getName()) && this._intfName.equals(ms._intfName) && Arrays.equals(this.getParameterTypes(), ms.getParameterTypes());
        }
        
        @Override
        public int hashCode() {
            return (this._hashCode != -1) ? this._hashCode : (this._hashCode = Objects.hash(this.getName(), Arrays.hashCode(this.getParameterTypes()), this._intfName));
        }
        
        String getSignature() {
            return (this._signature != null) ? this._signature : (this._signature = this._name + "(" + String.join(" ,", (CharSequence[])this._params) + ")");
        }
        
        @Override
        public String toString() {
            return this.getReturnType() + " " + this.getSignature();
        }
    }
}
