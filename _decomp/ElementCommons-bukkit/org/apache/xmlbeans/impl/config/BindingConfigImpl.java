// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.config;

import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.UserType;
import org.apache.xmlbeans.impl.schema.StscState;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.InterfaceExtension;
import java.util.HashMap;
import org.apache.xmlbeans.impl.xb.xmlconfig.Usertypeconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import java.util.Iterator;
import org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Qnametargetenum;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.io.File;
import org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument;
import java.util.List;
import javax.xml.namespace.QName;
import java.util.Map;
import org.apache.xmlbeans.BindingConfig;

public class BindingConfigImpl extends BindingConfig
{
    private final Map _packageMap;
    private final Map _prefixMap;
    private final Map _suffixMap;
    private final Map<Object, String> _packageMapByUriPrefix;
    private final Map<Object, String> _prefixMapByUriPrefix;
    private final Map<Object, String> _suffixMapByUriPrefix;
    private final Map<QName, String> _qnameTypeMap;
    private final Map<QName, String> _qnameDocTypeMap;
    private final Map<QName, String> _qnameElemMap;
    private final Map<QName, String> _qnameAttMap;
    private final List<InterfaceExtensionImpl> _interfaceExtensions;
    private final List<PrePostExtensionImpl> _prePostExtensions;
    private final Map<QName, UserTypeImpl> _userTypes;
    
    public static BindingConfig forConfigDocuments(final ConfigDocument.Config[] configs, final File[] javaFiles, final File[] classpath) {
        return new BindingConfigImpl(configs, javaFiles, classpath);
    }
    
    private BindingConfigImpl(final ConfigDocument.Config[] configs, final File[] javaFiles, final File[] classpath) {
        this._packageMap = new LinkedHashMap();
        this._prefixMap = new LinkedHashMap();
        this._suffixMap = new LinkedHashMap();
        this._packageMapByUriPrefix = new LinkedHashMap<Object, String>();
        this._prefixMapByUriPrefix = new LinkedHashMap<Object, String>();
        this._suffixMapByUriPrefix = new LinkedHashMap<Object, String>();
        this._qnameTypeMap = new LinkedHashMap<QName, String>();
        this._qnameDocTypeMap = new LinkedHashMap<QName, String>();
        this._qnameElemMap = new LinkedHashMap<QName, String>();
        this._qnameAttMap = new LinkedHashMap<QName, String>();
        this._interfaceExtensions = new ArrayList<InterfaceExtensionImpl>();
        this._prePostExtensions = new ArrayList<PrePostExtensionImpl>();
        this._userTypes = new LinkedHashMap<QName, UserTypeImpl>();
        for (final ConfigDocument.Config config : configs) {
            final Nsconfig[] namespaceArray;
            final Nsconfig[] nsa = namespaceArray = config.getNamespaceArray();
            for (final Nsconfig nsconfig : namespaceArray) {
                recordNamespaceSetting(nsconfig.getUri(), nsconfig.getPackage(), this._packageMap);
                recordNamespaceSetting(nsconfig.getUri(), nsconfig.getPrefix(), this._prefixMap);
                recordNamespaceSetting(nsconfig.getUri(), nsconfig.getSuffix(), this._suffixMap);
                recordNamespacePrefixSetting(nsconfig.getUriprefix(), nsconfig.getPackage(), this._packageMapByUriPrefix);
                recordNamespacePrefixSetting(nsconfig.getUriprefix(), nsconfig.getPrefix(), this._prefixMapByUriPrefix);
                recordNamespacePrefixSetting(nsconfig.getUriprefix(), nsconfig.getSuffix(), this._suffixMapByUriPrefix);
            }
            final Qnameconfig[] qnameArray;
            final Qnameconfig[] qnc = qnameArray = config.getQnameArray();
            for (final Qnameconfig qnameconfig : qnameArray) {
                final List applyto = qnameconfig.xgetTarget().xgetListValue();
                final QName name = qnameconfig.getName();
                final String javaname = qnameconfig.getJavaname();
                for (final Object o : applyto) {
                    final Qnametargetenum a = (Qnametargetenum)o;
                    switch (a.getEnumValue().intValue()) {
                        case 1: {
                            this._qnameTypeMap.put(name, javaname);
                            continue;
                        }
                        case 2: {
                            this._qnameDocTypeMap.put(name, javaname);
                            continue;
                        }
                        case 3: {
                            this._qnameElemMap.put(name, javaname);
                            continue;
                        }
                        case 4: {
                            this._qnameAttMap.put(name, javaname);
                            continue;
                        }
                    }
                }
            }
            final Extensionconfig[] extensionArray;
            final Extensionconfig[] ext = extensionArray = config.getExtensionArray();
            for (final Extensionconfig extensionconfig : extensionArray) {
                this.recordExtensionSetting(javaFiles, classpath, extensionconfig);
            }
            final Usertypeconfig[] usertypeArray;
            final Usertypeconfig[] utypes = usertypeArray = config.getUsertypeArray();
            for (final Usertypeconfig utype : usertypeArray) {
                this.recordUserTypeSetting(javaFiles, classpath, utype);
            }
        }
        this.secondPhaseValidation();
    }
    
    void addInterfaceExtension(final InterfaceExtensionImpl ext) {
        if (ext == null) {
            return;
        }
        this._interfaceExtensions.add(ext);
    }
    
    void addPrePostExtension(final PrePostExtensionImpl ext) {
        if (ext == null) {
            return;
        }
        this._prePostExtensions.add(ext);
    }
    
    void secondPhaseValidation() {
        final Map<InterfaceExtension.MethodSignature, InterfaceExtension.MethodSignature> methodSignatures = new HashMap<InterfaceExtension.MethodSignature, InterfaceExtension.MethodSignature>();
        for (final InterfaceExtensionImpl extension : this._interfaceExtensions) {
            final InterfaceExtensionImpl.MethodSignatureImpl[] array;
            final InterfaceExtensionImpl.MethodSignatureImpl[] methods = array = (InterfaceExtensionImpl.MethodSignatureImpl[])extension.getMethods();
            for (final InterfaceExtensionImpl.MethodSignatureImpl ms : array) {
                if (methodSignatures.containsKey(ms)) {
                    final InterfaceExtensionImpl.MethodSignatureImpl ms2 = methodSignatures.get(ms);
                    if (!ms.getReturnType().equals(ms2.getReturnType())) {
                        error("Colliding methods '" + ms.getSignature() + "' in interfaces " + ms.getInterfaceName() + " and " + ms2.getInterfaceName() + ".", null);
                    }
                    return;
                }
                methodSignatures.put(ms, ms);
            }
        }
        for (int i = 0; i < this._prePostExtensions.size() - 1; ++i) {
            final PrePostExtensionImpl a = this._prePostExtensions.get(i);
            for (int j = 1; j < this._prePostExtensions.size(); ++j) {
                final PrePostExtensionImpl b = this._prePostExtensions.get(j);
                if (a.hasNameSetIntersection(b)) {
                    error("The applicable domain for handler '" + a.getHandlerNameForJavaSource() + "' intersects with the one for '" + b.getHandlerNameForJavaSource() + "'.", null);
                }
            }
        }
    }
    
    private static void recordNamespaceSetting(final Object key, final String value, final Map<Object, String> result) {
        if (value == null) {
            return;
        }
        if (key == null) {
            result.put("", value);
        }
        else if (key instanceof String && "##any".equals(key)) {
            result.put(key, value);
        }
        else if (key instanceof List) {
            ((List)key).forEach(o -> {
                final String s = result.put("##local".equals(o) ? "" : o, value);
            });
        }
    }
    
    private static void recordNamespacePrefixSetting(final List list, final String value, final Map<Object, String> result) {
        if (value == null) {
            return;
        }
        if (list == null) {
            return;
        }
        list.forEach(o -> {
            final String s = result.put(o, value);
        });
    }
    
    private void recordExtensionSetting(final File[] javaFiles, final File[] classpath, final Extensionconfig ext) {
        NameSet xbeanSet = null;
        final Object key = ext.getFor();
        if (key instanceof String && "*".equals(key)) {
            xbeanSet = NameSet.EVERYTHING;
        }
        else if (key instanceof List) {
            final NameSetBuilder xbeanSetBuilder = new NameSetBuilder();
            for (final Object o : (List)key) {
                final String xbeanName = (String)o;
                xbeanSetBuilder.add(xbeanName);
            }
            xbeanSet = xbeanSetBuilder.toNameSet();
        }
        if (xbeanSet == null) {
            error("Invalid value of attribute 'for' : '" + key + "'.", ext);
        }
        final Extensionconfig.Interface[] intfXO = ext.getInterfaceArray();
        final Extensionconfig.PrePostSet ppXO = ext.getPrePostSet();
        final Parser loader = new Parser(javaFiles, classpath);
        if (intfXO.length > 0 || ppXO != null) {
            for (final Extensionconfig.Interface anInterface : intfXO) {
                this.addInterfaceExtension(InterfaceExtensionImpl.newInstance(loader, xbeanSet, anInterface));
            }
            this.addPrePostExtension(PrePostExtensionImpl.newInstance(loader, xbeanSet, ppXO));
        }
    }
    
    private void recordUserTypeSetting(final File[] javaFiles, final File[] classpath, final Usertypeconfig usertypeconfig) {
        final Parser loader = new Parser(javaFiles, classpath);
        final UserTypeImpl userType = UserTypeImpl.newInstance(loader, usertypeconfig);
        this._userTypes.put(userType.getName(), userType);
    }
    
    private String lookup(final Map map, final Map mapByUriPrefix, String uri) {
        if (uri == null) {
            uri = "";
        }
        String result = map.get(uri);
        if (result != null) {
            return result;
        }
        if (mapByUriPrefix != null) {
            result = this.lookupByUriPrefix(mapByUriPrefix, uri);
            if (result != null) {
                return result;
            }
        }
        return map.get("##any");
    }
    
    private String lookupByUriPrefix(final Map mapByUriPrefix, final String uri) {
        if (uri == null) {
            return null;
        }
        if (!mapByUriPrefix.isEmpty()) {
            String uriprefix = null;
            for (final Object o : mapByUriPrefix.keySet()) {
                final String nextprefix = (String)o;
                if (uriprefix != null && nextprefix.length() < uriprefix.length()) {
                    continue;
                }
                if (!uri.startsWith(nextprefix)) {
                    continue;
                }
                uriprefix = nextprefix;
            }
            if (uriprefix != null) {
                return mapByUriPrefix.get(uriprefix);
            }
        }
        return null;
    }
    
    static void warning(final String s, final XmlObject xo) {
        StscState.get().error(s, 1, xo);
    }
    
    static void error(final String s, final XmlObject xo) {
        StscState.get().error(s, 0, xo);
    }
    
    @Override
    public String lookupPackageForNamespace(final String uri) {
        return this.lookup(this._packageMap, this._packageMapByUriPrefix, uri);
    }
    
    @Override
    public String lookupPrefixForNamespace(final String uri) {
        return this.lookup(this._prefixMap, this._prefixMapByUriPrefix, uri);
    }
    
    @Override
    public String lookupSuffixForNamespace(final String uri) {
        return this.lookup(this._suffixMap, this._suffixMapByUriPrefix, uri);
    }
    
    @Deprecated
    public String lookupJavanameForQName(final QName qname) {
        final String result = this._qnameTypeMap.get(qname);
        return (result != null) ? result : this._qnameDocTypeMap.get(qname);
    }
    
    @Override
    public String lookupJavanameForQName(final QName qname, final int kind) {
        switch (kind) {
            case 1: {
                return this._qnameTypeMap.get(qname);
            }
            case 2: {
                return this._qnameDocTypeMap.get(qname);
            }
            case 3: {
                return this._qnameElemMap.get(qname);
            }
            case 4: {
                return this._qnameAttMap.get(qname);
            }
            default: {
                return null;
            }
        }
    }
    
    @Override
    public UserType lookupUserTypeForQName(final QName qname) {
        return (qname == null) ? null : ((UserType)this._userTypes.get(qname));
    }
    
    @Override
    public InterfaceExtension[] getInterfaceExtensions() {
        return this._interfaceExtensions.toArray(new InterfaceExtension[0]);
    }
    
    @Override
    public InterfaceExtension[] getInterfaceExtensions(final String fullJavaName) {
        return this._interfaceExtensions.stream().filter(i -> i.contains(fullJavaName)).toArray(InterfaceExtension[]::new);
    }
    
    @Override
    public PrePostExtension[] getPrePostExtensions() {
        return this._prePostExtensions.toArray(new PrePostExtension[0]);
    }
    
    @Override
    public PrePostExtension getPrePostExtension(final String fullJavaName) {
        return this._prePostExtensions.stream().filter(p -> p.contains(fullJavaName)).findFirst().orElse(null);
    }
}
