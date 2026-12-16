// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

import org.apache.xmlbeans.impl.values.XmlObjectBase;
import org.apache.xmlbeans.SimpleValue;
import java.util.LinkedHashSet;
import org.apache.xmlbeans.soap.SchemaWSDLArrayType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaStringEnumEntry;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.GroupDocument;
import org.apache.xmlbeans.QNameSet;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.soap.SOAPArrayType;
import org.apache.xmlbeans.impl.common.NameUtil;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.function.IntFunction;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaParticle;
import java.nio.charset.StandardCharsets;
import org.apache.xmlbeans.impl.util.HexBin;
import org.apache.xmlbeans.SystemProperties;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.stream.Collector;
import java.util.function.Supplier;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.LinkedHashMap;
import org.apache.xmlbeans.impl.common.DefaultClassLoaderResourceLoader;
import org.apache.xmlbeans.impl.repackage.Repackager;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.DataOutputStream;
import java.io.DataInputStream;
import org.apache.xmlbeans.impl.util.FilerImpl;
import java.util.Iterator;
import org.apache.xmlbeans.impl.common.QNameHelper;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.io.IOException;
import org.apache.xmlbeans.SchemaTypeLoaderException;
import java.util.zip.ZipFile;
import java.io.File;
import org.apache.xmlbeans.impl.common.XBeanDebug;
import java.util.Collections;
import java.util.HashMap;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaAttributeGroup;
import org.apache.xmlbeans.SchemaModelGroup;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaType;
import java.util.Set;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaComponent;
import java.util.Map;
import org.apache.xmlbeans.SchemaAnnotation;
import java.util.List;
import org.apache.xmlbeans.Filer;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.ResourceLoader;
import java.util.Random;
import java.util.regex.Pattern;
import org.apache.xmlbeans.SchemaTypeSystem;

public class SchemaTypeSystemImpl extends SchemaTypeLoaderBase implements SchemaTypeSystem
{
    public static final int DATA_BABE = -629491010;
    public static final int MAJOR_VERSION = 2;
    public static final int MINOR_VERSION = 24;
    public static final int RELEASE_NUMBER = 0;
    public static final int FILETYPE_SCHEMAINDEX = 1;
    public static final int FILETYPE_SCHEMATYPE = 2;
    public static final int FILETYPE_SCHEMAELEMENT = 3;
    public static final int FILETYPE_SCHEMAATTRIBUTE = 4;
    public static final int FILETYPE_SCHEMAPOINTER = 5;
    public static final int FILETYPE_SCHEMAMODELGROUP = 6;
    public static final int FILETYPE_SCHEMAATTRIBUTEGROUP = 7;
    public static final int FILETYPE_SCHEMAIDENTITYCONSTRAINT = 8;
    public static final int FLAG_PART_SKIPPABLE = 1;
    public static final int FLAG_PART_FIXED = 4;
    public static final int FLAG_PART_NILLABLE = 8;
    public static final int FLAG_PART_BLOCKEXT = 16;
    public static final int FLAG_PART_BLOCKREST = 32;
    public static final int FLAG_PART_BLOCKSUBST = 64;
    public static final int FLAG_PART_ABSTRACT = 128;
    public static final int FLAG_PART_FINALEXT = 256;
    public static final int FLAG_PART_FINALREST = 512;
    public static final int FLAG_PROP_ISATTR = 1;
    public static final int FLAG_PROP_JAVASINGLETON = 2;
    public static final int FLAG_PROP_JAVAOPTIONAL = 4;
    public static final int FLAG_PROP_JAVAARRAY = 8;
    public static final int FIELD_NONE = 0;
    public static final int FIELD_GLOBAL = 1;
    public static final int FIELD_LOCALATTR = 2;
    public static final int FIELD_LOCALELT = 3;
    static final int FLAG_SIMPLE_TYPE = 1;
    static final int FLAG_DOCUMENT_TYPE = 2;
    static final int FLAG_ORDERED = 4;
    static final int FLAG_BOUNDED = 8;
    static final int FLAG_FINITE = 16;
    static final int FLAG_NUMERIC = 32;
    static final int FLAG_STRINGENUM = 64;
    static final int FLAG_UNION_OF_LISTS = 128;
    static final int FLAG_HAS_PATTERN = 256;
    static final int FLAG_ORDER_SENSITIVE = 512;
    static final int FLAG_TOTAL_ORDER = 1024;
    static final int FLAG_COMPILED = 2048;
    static final int FLAG_BLOCK_EXT = 4096;
    static final int FLAG_BLOCK_REST = 8192;
    static final int FLAG_FINAL_EXT = 16384;
    static final int FLAG_FINAL_REST = 32768;
    static final int FLAG_FINAL_UNION = 65536;
    static final int FLAG_FINAL_LIST = 131072;
    static final int FLAG_ABSTRACT = 262144;
    static final int FLAG_ATTRIBUTE_TYPE = 524288;
    private static final Pattern packPat;
    public static String METADATA_PACKAGE_GEN;
    private static final String HOLDER_TEMPLATE_CLASS = "org.apache.xmlbeans.impl.schema.TypeSystemHolder";
    private static final String HOLDER_TEMPLATE_CLASSFILE = "TypeSystemHolder.template";
    private static final String[] HOLDER_TEMPLATE_NAMES;
    private static final int CONSTANT_UTF8 = 1;
    private static final int CONSTANT_INTEGER = 3;
    private static final int CONSTANT_FLOAT = 4;
    private static final int CONSTANT_LONG = 5;
    private static final int CONSTANT_DOUBLE = 6;
    private static final int CONSTANT_CLASS = 7;
    private static final int CONSTANT_STRING = 8;
    private static final int CONSTANT_FIELD = 9;
    private static final int CONSTANT_METHOD = 10;
    private static final int CONSTANT_INTERFACEMETHOD = 11;
    private static final int CONSTANT_NAMEANDTYPE = 12;
    private static final int MAX_UNSIGNED_SHORT = 65535;
    private static Random _random;
    private static final byte[] _mask;
    private final String _name;
    private final String _basePackage;
    private boolean _incomplete;
    private ClassLoader _classloader;
    private ResourceLoader _resourceLoader;
    SchemaTypeLoader _linker;
    private HandlePool _localHandles;
    private Filer _filer;
    private List<SchemaAnnotation> _annotations;
    private Map<String, SchemaContainer> _containers;
    private SchemaDependencies _deps;
    private List<SchemaComponent.Ref> _redefinedModelGroups;
    private List<SchemaComponent.Ref> _redefinedAttributeGroups;
    private List<SchemaComponent.Ref> _redefinedGlobalTypes;
    private Map<QName, SchemaComponent.Ref> _globalElements;
    private Map<QName, SchemaComponent.Ref> _globalAttributes;
    private Map<QName, SchemaComponent.Ref> _modelGroups;
    private Map<QName, SchemaComponent.Ref> _attributeGroups;
    private Map<QName, SchemaComponent.Ref> _globalTypes;
    private Map<QName, SchemaComponent.Ref> _documentTypes;
    private Map<QName, SchemaComponent.Ref> _attributeTypes;
    private Map<QName, SchemaComponent.Ref> _identityConstraints;
    private Map<String, SchemaComponent.Ref> _typeRefsByClassname;
    private Set<String> _namespaces;
    private static final SchemaType[] EMPTY_ST_ARRAY;
    private static final SchemaGlobalElement[] EMPTY_GE_ARRAY;
    private static final SchemaGlobalAttribute[] EMPTY_GA_ARRAY;
    private static final SchemaModelGroup[] EMPTY_MG_ARRAY;
    private static final SchemaAttributeGroup[] EMPTY_AG_ARRAY;
    private static final SchemaIdentityConstraint[] EMPTY_IC_ARRAY;
    private static final SchemaAnnotation[] EMPTY_ANN_ARRAY;
    static final byte[] SINGLE_ZERO_BYTE;
    private final Map<String, SchemaComponent> _resolvedHandles;
    private boolean _allNonGroupHandlesResolved;
    
    private static String nameToPathString(String nameForSystem) {
        nameForSystem = nameForSystem.replace('.', '/');
        if (!nameForSystem.endsWith("/") && nameForSystem.length() > 0) {
            nameForSystem += "/";
        }
        return nameForSystem;
    }
    
    protected SchemaTypeSystemImpl() {
        this._incomplete = false;
        this._containers = new HashMap<String, SchemaContainer>();
        this._identityConstraints = Collections.emptyMap();
        this._typeRefsByClassname = new HashMap<String, SchemaComponent.Ref>();
        this._resolvedHandles = new HashMap<String, SchemaComponent>();
        this._allNonGroupHandlesResolved = false;
        final String fullname = this.getClass().getName();
        this._name = fullname.substring(0, fullname.lastIndexOf(46));
        XBeanDebug.trace(1, "Loading type system " + this._name, 1);
        this._basePackage = nameToPathString(this._name);
        this._classloader = this.getClass().getClassLoader();
        this._linker = this;
        this._resourceLoader = new ClassLoaderResourceLoader(this._classloader);
        try {
            this.initFromHeader();
        }
        catch (final Error | RuntimeException e) {
            XBeanDebug.logException(e);
            throw e;
        }
        XBeanDebug.trace(1, "Finished loading type system " + this._name, -1);
    }
    
    public SchemaTypeSystemImpl(final Class<?> indexclass) {
        this._incomplete = false;
        this._containers = new HashMap<String, SchemaContainer>();
        this._identityConstraints = Collections.emptyMap();
        this._typeRefsByClassname = new HashMap<String, SchemaComponent.Ref>();
        this._resolvedHandles = new HashMap<String, SchemaComponent>();
        this._allNonGroupHandlesResolved = false;
        final String fullname = indexclass.getName();
        this._name = fullname.substring(0, fullname.lastIndexOf(46));
        XBeanDebug.trace(1, "Loading type system " + this._name, 1);
        this._basePackage = nameToPathString(this._name);
        this._classloader = indexclass.getClassLoader();
        this._linker = SchemaTypeLoaderImpl.build(null, null, this._classloader, this.getMetadataPath());
        this._resourceLoader = new ClassLoaderResourceLoader(this._classloader);
        try {
            this.initFromHeader();
        }
        catch (final RuntimeException | Error e) {
            XBeanDebug.logException(e);
            throw e;
        }
        XBeanDebug.trace(1, "Finished loading type system " + this._name, -1);
    }
    
    public static boolean fileContainsTypeSystem(final File file, final String name) {
        final String indexname = nameToPathString(name) + "index.xsb";
        if (file.isDirectory()) {
            return new File(file, indexname).isFile();
        }
        try (final ZipFile zipfile = new ZipFile(file)) {
            final ZipEntry entry = zipfile.getEntry(indexname);
            return entry != null && !entry.isDirectory();
        }
        catch (final IOException e) {
            XBeanDebug.log("Problem loading SchemaTypeSystem, zipfilename " + file);
            XBeanDebug.logException(e);
            throw new SchemaTypeLoaderException(e.getMessage(), name, "index", 9, e);
        }
    }
    
    public static SchemaTypeSystemImpl forName(final String name, final ClassLoader loader) {
        try {
            final Class<?> c = Class.forName(name + "." + "TypeSystemHolder", true, loader);
            return (SchemaTypeSystemImpl)c.getField("typeSystem").get(null);
        }
        catch (final Throwable e) {
            return null;
        }
    }
    
    public SchemaTypeSystemImpl(final ResourceLoader resourceLoader, final String name, final SchemaTypeLoader linker) {
        this._incomplete = false;
        this._containers = new HashMap<String, SchemaContainer>();
        this._identityConstraints = Collections.emptyMap();
        this._typeRefsByClassname = new HashMap<String, SchemaComponent.Ref>();
        this._resolvedHandles = new HashMap<String, SchemaComponent>();
        this._allNonGroupHandlesResolved = false;
        this._name = name;
        this._basePackage = nameToPathString(this._name);
        this._linker = linker;
        this._resourceLoader = resourceLoader;
        try {
            this.initFromHeader();
        }
        catch (final RuntimeException | Error e) {
            XBeanDebug.logException(e);
            throw e;
        }
    }
    
    private void initFromHeader() {
        XBeanDebug.trace(1, "Reading unresolved handles for type system " + this._name, 0);
        XsbReader reader = null;
        try {
            reader = new XsbReader("index", 1);
            reader.readHandlePool(this._localHandles = new HandlePool());
            this._globalElements = reader.readQNameRefMap();
            this._globalAttributes = reader.readQNameRefMap();
            this._modelGroups = reader.readQNameRefMap();
            this._attributeGroups = reader.readQNameRefMap();
            this._identityConstraints = reader.readQNameRefMap();
            this._globalTypes = reader.readQNameRefMap();
            this._documentTypes = reader.readQNameRefMap();
            this._attributeTypes = reader.readQNameRefMap();
            this._typeRefsByClassname = reader.readClassnameRefMap();
            this._namespaces = reader.readNamespaces();
            final List<QName> typeNames = new ArrayList<QName>();
            final List<QName> modelGroupNames = new ArrayList<QName>();
            final List<QName> attributeGroupNames = new ArrayList<QName>();
            if (reader.atLeast(2, 15, 0)) {
                this._redefinedGlobalTypes = reader.readQNameRefMapAsList(typeNames);
                this._redefinedModelGroups = reader.readQNameRefMapAsList(modelGroupNames);
                this._redefinedAttributeGroups = reader.readQNameRefMapAsList(attributeGroupNames);
            }
            if (reader.atLeast(2, 19, 0)) {
                this._annotations = reader.readAnnotations();
            }
            this.buildContainers(typeNames, modelGroupNames, attributeGroupNames);
        }
        finally {
            if (reader != null) {
                reader.readEnd();
            }
        }
    }
    
    void saveIndex() {
        final String handle = "index";
        final XsbReader saver = new XsbReader(handle);
        saver.writeIndexData();
        saver.writeRealHeader(handle, 1);
        saver.writeIndexData();
        saver.writeEnd();
    }
    
    void savePointers() {
        this.savePointersForComponents(this.globalElements(), this.getMetadataPath() + "/element/");
        this.savePointersForComponents(this.globalAttributes(), this.getMetadataPath() + "/attribute/");
        this.savePointersForComponents(this.modelGroups(), this.getMetadataPath() + "/modelgroup/");
        this.savePointersForComponents(this.attributeGroups(), this.getMetadataPath() + "/attributegroup/");
        this.savePointersForComponents(this.globalTypes(), this.getMetadataPath() + "/type/");
        this.savePointersForComponents(this.identityConstraints(), this.getMetadataPath() + "/identityconstraint/");
        this.savePointersForNamespaces(this._namespaces, this.getMetadataPath() + "/namespace/");
        this.savePointersForClassnames(this._typeRefsByClassname.keySet(), this.getMetadataPath() + "/javaname/");
        this.savePointersForComponents(this.redefinedModelGroups(), this.getMetadataPath() + "/redefinedmodelgroup/");
        this.savePointersForComponents(this.redefinedAttributeGroups(), this.getMetadataPath() + "/redefinedattributegroup/");
        this.savePointersForComponents(this.redefinedGlobalTypes(), this.getMetadataPath() + "/redefinedtype/");
    }
    
    void savePointersForComponents(final SchemaComponent[] components, final String dir) {
        for (final SchemaComponent component : components) {
            this.savePointerFile(dir + QNameHelper.hexsafedir(component.getName()), this._name);
        }
    }
    
    void savePointersForClassnames(final Set<String> classnames, final String dir) {
        for (final String classname : classnames) {
            this.savePointerFile(dir + classname.replace('.', '/'), this._name);
        }
    }
    
    void savePointersForNamespaces(final Set<String> namespaces, final String dir) {
        for (final String ns : namespaces) {
            this.savePointerFile(dir + QNameHelper.hexsafedir(new QName(ns, "xmlns")), this._name);
        }
    }
    
    void savePointerFile(final String filename, final String name) {
        final XsbReader saver = new XsbReader(filename);
        saver.writeString(name);
        saver.writeRealHeader(filename, 5);
        saver.writeString(name);
        saver.writeEnd();
    }
    
    void saveLoader() {
        final String indexClassName = SchemaTypeCodePrinter.indexClassForSystem(this);
        final String[] replace = makeClassStrings(indexClassName);
        assert replace.length == SchemaTypeSystemImpl.HOLDER_TEMPLATE_NAMES.length;
        Repackager repackager = null;
        if (this._filer instanceof FilerImpl) {
            repackager = ((FilerImpl)this._filer).getRepackager();
        }
        final String outName = indexClassName.replace('.', '/') + ".class";
        try (final DataInputStream in = new DataInputStream(this.getHolder());
             final DataOutputStream out = new DataOutputStream(this._filer.createBinaryFile(outName))) {
            out.writeInt(in.readInt());
            out.writeShort(in.readUnsignedShort());
            out.writeShort(in.readUnsignedShort());
            final int poolsize = in.readUnsignedShort();
            out.writeShort(poolsize);
            for (int i = 1; i < poolsize; ++i) {
                final int tag = in.readUnsignedByte();
                out.writeByte(tag);
                switch (tag) {
                    case 1: {
                        final String value = in.readUTF();
                        out.writeUTF(repackageConstant(value, replace, repackager));
                        break;
                    }
                    case 7:
                    case 8: {
                        out.writeShort(in.readUnsignedShort());
                        break;
                    }
                    case 9:
                    case 10:
                    case 11:
                    case 12: {
                        out.writeShort(in.readUnsignedShort());
                        out.writeShort(in.readUnsignedShort());
                        break;
                    }
                    case 3:
                    case 4: {
                        out.writeInt(in.readInt());
                        break;
                    }
                    case 5:
                    case 6: {
                        out.writeInt(in.readInt());
                        out.writeInt(in.readInt());
                        break;
                    }
                    default: {
                        throw new RuntimeException("Unexpected constant type: " + tag);
                    }
                }
            }
            copy(in, out);
        }
        catch (final IOException ex) {}
    }
    
    private InputStream getHolder() {
        InputStream is = SchemaTypeSystemImpl.class.getResourceAsStream("TypeSystemHolder.template");
        if (is != null) {
            return is;
        }
        final DefaultClassLoaderResourceLoader clLoader = new DefaultClassLoaderResourceLoader();
        is = clLoader.getResourceAsStream("TypeSystemHolder.template");
        if (is != null) {
            return is;
        }
        throw new SchemaTypeLoaderException("couldn't find resource: TypeSystemHolder.template", this._name, null, 9);
    }
    
    private static long copy(final InputStream inp, final OutputStream out) throws IOException {
        final byte[] buff = new byte[4096];
        long totalCount = 0L;
        int readBytes;
        do {
            final int todoBytes = buff.length;
            readBytes = inp.read(buff, 0, todoBytes);
            if (readBytes > 0) {
                out.write(buff, 0, readBytes);
                totalCount += readBytes;
            }
        } while (readBytes >= 0);
        return totalCount;
    }
    
    private static String repackageConstant(final String value, final String[] replace, final Repackager repackager) {
        for (int i = 0; i < SchemaTypeSystemImpl.HOLDER_TEMPLATE_NAMES.length; ++i) {
            if (SchemaTypeSystemImpl.HOLDER_TEMPLATE_NAMES[i].equals(value)) {
                return replace[i];
            }
        }
        if (repackager != null) {
            return repackager.repackage(new StringBuffer(value)).toString();
        }
        return value;
    }
    
    private static String[] makeClassStrings(final String classname) {
        final String[] result = { classname, classname.replace('.', '/'), null, null };
        result[2] = "L" + result[1] + ";";
        result[3] = "class$" + classname.replace('.', '$');
        return result;
    }
    
    private Map<String, SchemaComponent.Ref> buildTypeRefsByClassname(final Map<String, SchemaType> typesByClassname) {
        final Map<String, SchemaComponent.Ref> result = new LinkedHashMap<String, SchemaComponent.Ref>();
        for (final String className : typesByClassname.keySet()) {
            result.put(className, typesByClassname.get(className).getRef());
        }
        return result;
    }
    
    private static Map<QName, SchemaComponent.Ref> buildComponentRefMap(final SchemaComponent[] components) {
        return buildComponentRefMap(Arrays.asList(components));
    }
    
    private static Map<QName, SchemaComponent.Ref> buildComponentRefMap(final List<? extends SchemaComponent> components) {
        return components.stream().collect((Collector<? super Object, ?, Map<QName, SchemaComponent.Ref>>)Collectors.toMap((Function<? super Object, ?>)SchemaComponent::getName, (Function<? super Object, ?>)SchemaComponent::getComponentRef, (u, v) -> v, (Supplier<R>)LinkedHashMap::new));
    }
    
    private static List<SchemaComponent.Ref> buildComponentRefList(final SchemaComponent[] components) {
        return buildComponentRefList(Arrays.asList(components));
    }
    
    private static List<SchemaComponent.Ref> buildComponentRefList(final List<? extends SchemaComponent> components) {
        return components.stream().map((Function<? super Object, ?>)SchemaComponent::getComponentRef).collect((Collector<? super Object, ?, List<SchemaComponent.Ref>>)Collectors.toList());
    }
    
    private static Map<QName, SchemaComponent.Ref> buildDocumentMap(final SchemaType[] types) {
        return buildDocumentMap(Arrays.asList(types));
    }
    
    private static Map<QName, SchemaComponent.Ref> buildDocumentMap(final List<? extends SchemaComponent> types) {
        final Map<QName, SchemaComponent.Ref> result = new LinkedHashMap<QName, SchemaComponent.Ref>();
        for (final SchemaComponent comp : types) {
            final SchemaType type = (SchemaType)comp;
            result.put(type.getDocumentElementName(), type.getRef());
        }
        return result;
    }
    
    private static Map<QName, SchemaComponent.Ref> buildAttributeTypeMap(final SchemaType[] types) {
        final Map<QName, SchemaComponent.Ref> result = new LinkedHashMap<QName, SchemaComponent.Ref>();
        for (final SchemaType type : types) {
            result.put(type.getAttributeTypeAttributeName(), type.getRef());
        }
        return result;
    }
    
    private static Map<QName, SchemaComponent.Ref> buildAttributeTypeMap(final List<? extends SchemaComponent> types) {
        final Map<QName, SchemaComponent.Ref> result = new LinkedHashMap<QName, SchemaComponent.Ref>();
        for (final SchemaComponent comp : types) {
            final SchemaType type = (SchemaType)comp;
            result.put(type.getAttributeTypeAttributeName(), type.getRef());
        }
        return result;
    }
    
    private SchemaContainer getContainer(final String namespace) {
        return this._containers.get(namespace);
    }
    
    private void addContainer(final String namespace) {
        final SchemaContainer c = new SchemaContainer(namespace);
        c.setTypeSystem(this);
        this._containers.put(namespace, c);
    }
    
    private SchemaContainer getContainerNonNull(final String namespace) {
        SchemaContainer result = this.getContainer(namespace);
        if (result == null) {
            this.addContainer(namespace);
            result = this.getContainer(namespace);
        }
        return result;
    }
    
    private <T extends SchemaComponent.Ref> void buildContainersHelper(final Map<QName, SchemaComponent.Ref> elements, final BiConsumer<SchemaContainer, T> adder) {
        elements.forEach((k, v) -> adder.accept(this.getContainerNonNull(k.getNamespaceURI()), v));
    }
    
    private <T extends SchemaComponent.Ref> void buildContainersHelper(final List<SchemaComponent.Ref> refs, final List<QName> names, final BiConsumer<SchemaContainer, T> adder) {
        final Iterator<SchemaComponent.Ref> it = refs.iterator();
        final Iterator<QName> itname = names.iterator();
        while (it.hasNext()) {
            final String ns = itname.next().getNamespaceURI();
            final SchemaContainer sc = this.getContainerNonNull(ns);
            adder.accept(sc, (T)it.next());
        }
    }
    
    private void buildContainers(final List<QName> redefTypeNames, final List<QName> redefModelGroupNames, final List<QName> redefAttributeGroupNames) {
        this.buildContainersHelper(this._globalElements, SchemaContainer::addGlobalElement);
        this.buildContainersHelper(this._globalAttributes, SchemaContainer::addGlobalAttribute);
        this.buildContainersHelper(this._modelGroups, SchemaContainer::addModelGroup);
        this.buildContainersHelper(this._attributeGroups, SchemaContainer::addAttributeGroup);
        this.buildContainersHelper(this._identityConstraints, SchemaContainer::addIdentityConstraint);
        this.buildContainersHelper(this._globalTypes, SchemaContainer::addGlobalType);
        this.buildContainersHelper(this._attributeTypes, SchemaContainer::addAttributeType);
        if (this._redefinedGlobalTypes != null && this._redefinedModelGroups != null && this._redefinedAttributeGroups != null) {
            assert this._redefinedGlobalTypes.size() == redefTypeNames.size();
            this.buildContainersHelper(this._redefinedGlobalTypes, redefTypeNames, SchemaContainer::addRedefinedType);
            this.buildContainersHelper(this._redefinedModelGroups, redefModelGroupNames, SchemaContainer::addRedefinedModelGroup);
            this.buildContainersHelper(this._redefinedAttributeGroups, redefAttributeGroupNames, SchemaContainer::addRedefinedAttributeGroup);
        }
        if (this._annotations != null && !this._annotations.isEmpty()) {
            this._annotations.forEach(this.getContainerNonNull("")::addAnnotation);
        }
        this._containers.values().forEach(SchemaContainer::setImmutable);
    }
    
    private void fixupContainers() {
        for (final SchemaContainer container : this._containers.values()) {
            container.setTypeSystem(this);
            container.setImmutable();
        }
    }
    
    private void assertContainersHelper(final Map<QName, SchemaComponent.Ref> comp, final Function<SchemaContainer, List<? extends SchemaComponent>> fun, final Function<List<? extends SchemaComponent>, ? extends Map<QName, SchemaComponent.Ref>> fun2) {
        final Map<QName, SchemaComponent.Ref> temp = this._containers.values().stream().map((Function<? super SchemaContainer, ?>)fun).map((Function<? super Object, ?>)((fun2 == null) ? SchemaTypeSystemImpl::buildComponentRefMap : fun2)).map((Function<? super Object, ?>)Map::entrySet).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect(Collectors.toMap((Function<? super Object, ? extends QName>)Map.Entry::getKey, (Function<? super Object, ? extends SchemaComponent.Ref>)Map.Entry::getValue));
        assert comp.equals(temp);
    }
    
    private void assertContainersHelper(final List<? extends SchemaComponent.Ref> comp, final Function<SchemaContainer, List<? extends SchemaComponent>> fun) {
        final Set<SchemaComponent.Ref> temp = this._containers.values().stream().map((Function<? super SchemaContainer, ?>)fun).map((Function<? super Object, ?>)SchemaTypeSystemImpl::buildComponentRefList).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, Set<SchemaComponent.Ref>>)Collectors.toSet());
        assert new HashSet(comp).equals(temp);
    }
    
    private void assertContainersSynchronized() {
        boolean assertEnabled = false;
        assert assertEnabled = true;
        if (!assertEnabled) {
            return;
        }
        this.assertContainersHelper(this._globalElements, SchemaContainer::globalElements, null);
        this.assertContainersHelper(this._globalAttributes, SchemaContainer::globalAttributes, null);
        this.assertContainersHelper(this._modelGroups, SchemaContainer::modelGroups, null);
        this.assertContainersHelper(this._modelGroups, SchemaContainer::modelGroups, null);
        this.assertContainersHelper(this._redefinedModelGroups, SchemaContainer::redefinedModelGroups);
        this.assertContainersHelper(this._attributeGroups, SchemaContainer::attributeGroups, null);
        this.assertContainersHelper(this._redefinedAttributeGroups, SchemaContainer::redefinedAttributeGroups);
        this.assertContainersHelper(this._globalTypes, SchemaContainer::globalTypes, null);
        this.assertContainersHelper(this._redefinedGlobalTypes, SchemaContainer::redefinedGlobalTypes);
        this.assertContainersHelper(this._documentTypes, SchemaContainer::documentTypes, SchemaTypeSystemImpl::buildDocumentMap);
        this.assertContainersHelper(this._attributeTypes, SchemaContainer::attributeTypes, SchemaTypeSystemImpl::buildAttributeTypeMap);
        this.assertContainersHelper(this._identityConstraints, SchemaContainer::identityConstraints, null);
        final Set<SchemaAnnotation> temp3 = this._containers.values().stream().map((Function<? super SchemaContainer, ?>)SchemaContainer::annotations).flatMap((Function<? super Object, ? extends Stream<?>>)Collection::stream).collect((Collector<? super Object, ?, Set<SchemaAnnotation>>)Collectors.toSet());
        assert new HashSet(this._annotations).equals(temp3);
        final Set<String> temp4 = this._containers.values().stream().map((Function<? super SchemaContainer, ?>)SchemaContainer::getNamespace).collect((Collector<? super Object, ?, Set<String>>)Collectors.toSet());
        assert this._namespaces.equals(temp4);
    }
    
    private static synchronized void nextBytes(final byte[] result) {
        if (SchemaTypeSystemImpl._random == null) {
            try {
                final ByteArrayOutputStream baos = new ByteArrayOutputStream();
                final DataOutputStream daos = new DataOutputStream(baos);
                daos.writeInt(System.identityHashCode(SchemaTypeSystemImpl.class));
                final String[] array;
                final String[] props = array = new String[] { "user.name", "user.dir", "user.timezone", "user.country", "java.class.path", "java.home", "java.vendor", "java.version", "os.version" };
                for (final String s : array) {
                    final String prop = SystemProperties.getProperty(s);
                    if (prop != null) {
                        daos.writeUTF(prop);
                        daos.writeInt(System.identityHashCode(prop));
                    }
                }
                daos.writeLong(Runtime.getRuntime().freeMemory());
                daos.close();
                final byte[] bytes = baos.toByteArray();
                for (int i = 0; i < bytes.length; ++i) {
                    final int j = i % SchemaTypeSystemImpl._mask.length;
                    final byte[] mask = SchemaTypeSystemImpl._mask;
                    final int n2 = j;
                    mask[n2] *= 21;
                    final byte[] mask2 = SchemaTypeSystemImpl._mask;
                    final int n3 = j;
                    mask2[n3] += (byte)i;
                }
            }
            catch (final IOException e) {
                XBeanDebug.logException(e);
            }
            SchemaTypeSystemImpl._random = new Random(System.currentTimeMillis());
        }
        SchemaTypeSystemImpl._random.nextBytes(result);
        for (int k = 0; k < result.length; ++k) {
            final int l = k & SchemaTypeSystemImpl._mask.length;
            final int n4 = k;
            result[n4] ^= SchemaTypeSystemImpl._mask[l];
        }
    }
    
    public SchemaTypeSystemImpl(String nameForSystem) {
        this._incomplete = false;
        this._containers = new HashMap<String, SchemaContainer>();
        this._identityConstraints = Collections.emptyMap();
        this._typeRefsByClassname = new HashMap<String, SchemaComponent.Ref>();
        this._resolvedHandles = new HashMap<String, SchemaComponent>();
        this._allNonGroupHandlesResolved = false;
        if (nameForSystem == null) {
            final byte[] bytes = new byte[16];
            nextBytes(bytes);
            nameForSystem = "s" + new String(HexBin.encode(bytes), StandardCharsets.ISO_8859_1);
        }
        this._name = SchemaTypeSystemImpl.METADATA_PACKAGE_GEN.replace('/', '.') + ".system." + nameForSystem;
        this._basePackage = nameToPathString(this._name);
        this._classloader = null;
    }
    
    public void loadFromStscState(final StscState state) {
        assert this._classloader == null;
        this._localHandles = new HandlePool();
        this._globalElements = buildComponentRefMap(state.globalElements());
        this._globalAttributes = buildComponentRefMap(state.globalAttributes());
        this._modelGroups = buildComponentRefMap(state.modelGroups());
        this._redefinedModelGroups = buildComponentRefList(state.redefinedModelGroups());
        this._attributeGroups = buildComponentRefMap(state.attributeGroups());
        this._redefinedAttributeGroups = buildComponentRefList(state.redefinedAttributeGroups());
        this._globalTypes = buildComponentRefMap(state.globalTypes());
        this._redefinedGlobalTypes = buildComponentRefList(state.redefinedGlobalTypes());
        this._documentTypes = buildDocumentMap(state.documentTypes());
        this._attributeTypes = buildAttributeTypeMap(state.attributeTypes());
        this._typeRefsByClassname = this.buildTypeRefsByClassname(state.typesByClassname());
        this._identityConstraints = buildComponentRefMap(state.idConstraints());
        this._annotations = state.annotations();
        this._namespaces = new HashSet<String>(Arrays.asList(state.getNamespaces()));
        this._containers = state.getContainerMap();
        this.fixupContainers();
        this.assertContainersSynchronized();
        this.setDependencies(state.getDependencies());
    }
    
    final SchemaTypeSystemImpl getTypeSystem() {
        return this;
    }
    
    void setDependencies(final SchemaDependencies deps) {
        this._deps = deps;
    }
    
    SchemaDependencies getDependencies() {
        return this._deps;
    }
    
    public boolean isIncomplete() {
        return this._incomplete;
    }
    
    void setIncomplete(final boolean incomplete) {
        this._incomplete = incomplete;
    }
    
    @Override
    public void saveToDirectory(final File classDir) {
        this.save(new FilerImpl(classDir, null, null, false, false));
    }
    
    @Override
    public void save(final Filer filer) {
        if (this._incomplete) {
            throw new IllegalStateException("Incomplete SchemaTypeSystems cannot be saved.");
        }
        if (filer == null) {
            throw new IllegalArgumentException("filer must not be null");
        }
        this._filer = filer;
        this._localHandles.startWriteMode();
        this.saveTypesRecursively(this.globalTypes());
        this.saveTypesRecursively(this.documentTypes());
        this.saveTypesRecursively(this.attributeTypes());
        this.saveGlobalElements(this.globalElements());
        this.saveGlobalAttributes(this.globalAttributes());
        this.saveModelGroups(this.modelGroups());
        this.saveAttributeGroups(this.attributeGroups());
        this.saveIdentityConstraints(this.identityConstraints());
        this.saveTypesRecursively(this.redefinedGlobalTypes());
        this.saveModelGroups(this.redefinedModelGroups());
        this.saveAttributeGroups(this.redefinedAttributeGroups());
        this.saveIndex();
        this.savePointers();
        this.saveLoader();
    }
    
    void saveTypesRecursively(final SchemaType[] types) {
        for (final SchemaType type : types) {
            if (type.getTypeSystem() == this.getTypeSystem()) {
                this.saveType(type);
                this.saveTypesRecursively(type.getAnonymousTypes());
            }
        }
    }
    
    public void saveGlobalElements(final SchemaGlobalElement[] elts) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (final SchemaGlobalElement elt : elts) {
            this.saveGlobalElement(elt);
        }
    }
    
    public void saveGlobalAttributes(final SchemaGlobalAttribute[] attrs) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (final SchemaGlobalAttribute attr : attrs) {
            this.saveGlobalAttribute(attr);
        }
    }
    
    public void saveModelGroups(final SchemaModelGroup[] groups) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (final SchemaModelGroup group : groups) {
            this.saveModelGroup(group);
        }
    }
    
    public void saveAttributeGroups(final SchemaAttributeGroup[] groups) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (final SchemaAttributeGroup group : groups) {
            this.saveAttributeGroup(group);
        }
    }
    
    public void saveIdentityConstraints(final SchemaIdentityConstraint[] idcs) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (final SchemaIdentityConstraint idc : idcs) {
            this.saveIdentityConstraint(idc);
        }
    }
    
    public void saveGlobalElement(final SchemaGlobalElement elt) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        final String handle = this._localHandles.handleForElement(elt);
        final XsbReader saver = new XsbReader(handle);
        saver.writeParticleData((SchemaParticle)elt);
        saver.writeString(elt.getSourceName());
        saver.writeRealHeader(handle, 3);
        saver.writeParticleData((SchemaParticle)elt);
        saver.writeString(elt.getSourceName());
        saver.writeEnd();
    }
    
    public void saveGlobalAttribute(final SchemaGlobalAttribute attr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        final String handle = this._localHandles.handleForAttribute(attr);
        final XsbReader saver = new XsbReader(handle);
        saver.writeAttributeData(attr);
        saver.writeString(attr.getSourceName());
        saver.writeRealHeader(handle, 4);
        saver.writeAttributeData(attr);
        saver.writeString(attr.getSourceName());
        saver.writeEnd();
    }
    
    public void saveModelGroup(final SchemaModelGroup grp) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        final String handle = this._localHandles.handleForModelGroup(grp);
        final XsbReader saver = new XsbReader(handle);
        saver.writeModelGroupData(grp);
        saver.writeRealHeader(handle, 6);
        saver.writeModelGroupData(grp);
        saver.writeEnd();
    }
    
    public void saveAttributeGroup(final SchemaAttributeGroup grp) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        final String handle = this._localHandles.handleForAttributeGroup(grp);
        final XsbReader saver = new XsbReader(handle);
        saver.writeAttributeGroupData(grp);
        saver.writeRealHeader(handle, 7);
        saver.writeAttributeGroupData(grp);
        saver.writeEnd();
    }
    
    public void saveIdentityConstraint(final SchemaIdentityConstraint idc) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        final String handle = this._localHandles.handleForIdentityConstraint(idc);
        final XsbReader saver = new XsbReader(handle);
        saver.writeIdConstraintData(idc);
        saver.writeRealHeader(handle, 8);
        saver.writeIdConstraintData(idc);
        saver.writeEnd();
    }
    
    void saveType(final SchemaType type) {
        final String handle = this._localHandles.handleForType(type);
        final XsbReader saver = new XsbReader(handle);
        saver.writeTypeData(type);
        saver.writeRealHeader(handle, 2);
        saver.writeTypeData(type);
        saver.writeEnd();
    }
    
    public static String crackPointer(final InputStream stream) {
        try (final DataInputStream input = new DataInputStream(stream)) {
            final int magic = input.readInt();
            if (magic != -629491010) {
                return null;
            }
            final int majorver = input.readShort();
            final int minorver = input.readShort();
            if (majorver != 2) {
                return null;
            }
            if (minorver > 24) {
                return null;
            }
            if (minorver >= 18) {
                input.readShort();
            }
            final int actualfiletype = input.readShort();
            if (actualfiletype != 5) {
                return null;
            }
            final StringPool stringPool = new StringPool("pointer", "unk");
            stringPool.readFrom(input);
            return stringPool.stringForCode(input.readShort());
        }
        catch (final IOException e) {
            return null;
        }
    }
    
    @Override
    public SchemaType typeForHandle(final String handle) {
        synchronized (this._resolvedHandles) {
            return this._resolvedHandles.get(handle);
        }
    }
    
    @Override
    public SchemaType typeForClassname(final String classname) {
        final SchemaType.Ref ref = this._typeRefsByClassname.get(classname);
        return (ref != null) ? ref.get() : null;
    }
    
    @Override
    public SchemaComponent resolveHandle(final String handle) {
        SchemaComponent result;
        synchronized (this._resolvedHandles) {
            result = this._resolvedHandles.get(handle);
        }
        if (result == null) {
            final XsbReader reader = new XsbReader(handle, 65535);
            final int filetype = reader.getActualFiletype();
            switch (filetype) {
                case 2: {
                    XBeanDebug.trace(1, "Resolving type for handle " + handle, 0);
                    result = reader.finishLoadingType();
                    break;
                }
                case 3: {
                    XBeanDebug.trace(1, "Resolving element for handle " + handle, 0);
                    result = reader.finishLoadingElement();
                    break;
                }
                case 4: {
                    XBeanDebug.trace(1, "Resolving attribute for handle " + handle, 0);
                    result = reader.finishLoadingAttribute();
                    break;
                }
                case 6: {
                    XBeanDebug.trace(1, "Resolving model group for handle " + handle, 0);
                    result = reader.finishLoadingModelGroup();
                    break;
                }
                case 7: {
                    XBeanDebug.trace(1, "Resolving attribute group for handle " + handle, 0);
                    result = reader.finishLoadingAttributeGroup();
                    break;
                }
                case 8: {
                    XBeanDebug.trace(1, "Resolving id constraint for handle " + handle, 0);
                    result = reader.finishLoadingIdentityConstraint();
                    break;
                }
                default: {
                    throw new IllegalStateException("Illegal handle type");
                }
            }
            synchronized (this._resolvedHandles) {
                if (!this._resolvedHandles.containsKey(handle)) {
                    this._resolvedHandles.put(handle, result);
                }
                else {
                    result = this._resolvedHandles.get(handle);
                }
            }
        }
        return result;
    }
    
    @Override
    public void resolve() {
        XBeanDebug.trace(1, "Resolve called type system " + this._name, 0);
        if (this._allNonGroupHandlesResolved) {
            return;
        }
        XBeanDebug.trace(1, "Resolving all handles for type system " + this._name, 1);
        final List<SchemaComponent.Ref> refs = new ArrayList<SchemaComponent.Ref>();
        refs.addAll(this._globalElements.values());
        refs.addAll(this._globalAttributes.values());
        refs.addAll(this._globalTypes.values());
        refs.addAll(this._documentTypes.values());
        refs.addAll(this._attributeTypes.values());
        refs.addAll(this._identityConstraints.values());
        for (final SchemaComponent.Ref ref : refs) {
            ref.getComponent();
        }
        XBeanDebug.trace(1, "Finished resolving type system " + this._name, -1);
        this._allNonGroupHandlesResolved = true;
    }
    
    @Override
    public boolean isNamespaceDefined(final String namespace) {
        return this._namespaces.contains(namespace);
    }
    
    @Override
    public SchemaType.Ref findTypeRef(final QName name) {
        return this._globalTypes.get(name);
    }
    
    @Override
    public SchemaType.Ref findDocumentTypeRef(final QName name) {
        return this._documentTypes.get(name);
    }
    
    @Override
    public SchemaType.Ref findAttributeTypeRef(final QName name) {
        return this._attributeTypes.get(name);
    }
    
    @Override
    public SchemaGlobalElement.Ref findElementRef(final QName name) {
        return this._globalElements.get(name);
    }
    
    @Override
    public SchemaGlobalAttribute.Ref findAttributeRef(final QName name) {
        return this._globalAttributes.get(name);
    }
    
    @Override
    public SchemaModelGroup.Ref findModelGroupRef(final QName name) {
        return this._modelGroups.get(name);
    }
    
    @Override
    public SchemaAttributeGroup.Ref findAttributeGroupRef(final QName name) {
        return this._attributeGroups.get(name);
    }
    
    @Override
    public SchemaIdentityConstraint.Ref findIdentityConstraintRef(final QName name) {
        return this._identityConstraints.get(name);
    }
    
    private static <T, U> U[] refHelper(final Map<QName, SchemaComponent.Ref> map, final Function<T, U> fun, final IntFunction<U[]> target, final U[] emptyTarget) {
        return refHelper((map == null) ? null : map.values(), fun, target, emptyTarget);
    }
    
    private static <T, U> U[] refHelper(final Collection<SchemaComponent.Ref> list, final Function<T, U> fun, final IntFunction<U[]> target, final U[] emptyTarget) {
        return (list == null || list.isEmpty()) ? emptyTarget : list.stream().map(e -> e).map((Function<? super Object, ?>)fun).toArray(target);
    }
    
    @Override
    public SchemaType[] globalTypes() {
        return refHelper(this._globalTypes, SchemaType.Ref::get, SchemaType[]::new, SchemaTypeSystemImpl.EMPTY_ST_ARRAY);
    }
    
    public SchemaType[] redefinedGlobalTypes() {
        return refHelper(this._redefinedGlobalTypes, SchemaType.Ref::get, SchemaType[]::new, SchemaTypeSystemImpl.EMPTY_ST_ARRAY);
    }
    
    @Override
    public InputStream getSourceAsStream(String sourceName) {
        if (!sourceName.startsWith("/")) {
            sourceName = "/" + sourceName;
        }
        return this._resourceLoader.getResourceAsStream(this.getMetadataPath() + "/src" + sourceName);
    }
    
    SchemaContainer[] containers() {
        return this._containers.values().toArray(new SchemaContainer[0]);
    }
    
    @Override
    public SchemaType[] documentTypes() {
        return refHelper(this._documentTypes, SchemaType.Ref::get, SchemaType[]::new, SchemaTypeSystemImpl.EMPTY_ST_ARRAY);
    }
    
    @Override
    public SchemaType[] attributeTypes() {
        return refHelper(this._attributeTypes, SchemaType.Ref::get, SchemaType[]::new, SchemaTypeSystemImpl.EMPTY_ST_ARRAY);
    }
    
    @Override
    public SchemaGlobalElement[] globalElements() {
        return refHelper(this._globalElements, SchemaGlobalElement.Ref::get, SchemaGlobalElement[]::new, SchemaTypeSystemImpl.EMPTY_GE_ARRAY);
    }
    
    @Override
    public SchemaGlobalAttribute[] globalAttributes() {
        return refHelper(this._globalAttributes, SchemaGlobalAttribute.Ref::get, SchemaGlobalAttribute[]::new, SchemaTypeSystemImpl.EMPTY_GA_ARRAY);
    }
    
    @Override
    public SchemaModelGroup[] modelGroups() {
        return refHelper(this._modelGroups, SchemaModelGroup.Ref::get, SchemaModelGroup[]::new, SchemaTypeSystemImpl.EMPTY_MG_ARRAY);
    }
    
    public SchemaModelGroup[] redefinedModelGroups() {
        return refHelper(this._redefinedModelGroups, SchemaModelGroup.Ref::get, SchemaModelGroup[]::new, SchemaTypeSystemImpl.EMPTY_MG_ARRAY);
    }
    
    @Override
    public SchemaAttributeGroup[] attributeGroups() {
        return refHelper(this._attributeGroups, SchemaAttributeGroup.Ref::get, SchemaAttributeGroup[]::new, SchemaTypeSystemImpl.EMPTY_AG_ARRAY);
    }
    
    public SchemaAttributeGroup[] redefinedAttributeGroups() {
        return refHelper(this._redefinedAttributeGroups, SchemaAttributeGroup.Ref::get, SchemaAttributeGroup[]::new, SchemaTypeSystemImpl.EMPTY_AG_ARRAY);
    }
    
    @Override
    public SchemaAnnotation[] annotations() {
        return (this._annotations == null || this._annotations.isEmpty()) ? SchemaTypeSystemImpl.EMPTY_ANN_ARRAY : this._annotations.toArray(SchemaTypeSystemImpl.EMPTY_ANN_ARRAY);
    }
    
    public SchemaIdentityConstraint[] identityConstraints() {
        return refHelper(this._identityConstraints, SchemaIdentityConstraint.Ref::get, SchemaIdentityConstraint[]::new, SchemaTypeSystemImpl.EMPTY_IC_ARRAY);
    }
    
    @Override
    public ClassLoader getClassLoader() {
        return this._classloader;
    }
    
    public String handleForType(final SchemaType type) {
        return this._localHandles.handleForType(type);
    }
    
    @Override
    public String getName() {
        return this._name;
    }
    
    public SchemaTypeSystem typeSystemForName(final String name) {
        return (name != null && name.equals(this._name)) ? this : null;
    }
    
    public String getMetadataPath() {
        final Matcher m = SchemaTypeSystemImpl.packPat.matcher(this._name);
        m.find();
        return m.group(1).replace('.', '/');
    }
    
    static {
        packPat = Pattern.compile("^(.+)(\\.[^.]+){2}$");
        SchemaTypeSystemImpl.METADATA_PACKAGE_GEN = "org/apache/xmlbeans/metadata";
        HOLDER_TEMPLATE_NAMES = makeClassStrings("org.apache.xmlbeans.impl.schema.TypeSystemHolder");
        _mask = new byte[16];
        EMPTY_ST_ARRAY = new SchemaType[0];
        EMPTY_GE_ARRAY = new SchemaGlobalElement[0];
        EMPTY_GA_ARRAY = new SchemaGlobalAttribute[0];
        EMPTY_MG_ARRAY = new SchemaModelGroup[0];
        EMPTY_AG_ARRAY = new SchemaAttributeGroup[0];
        EMPTY_IC_ARRAY = new SchemaIdentityConstraint[0];
        EMPTY_ANN_ARRAY = new SchemaAnnotation[0];
        SINGLE_ZERO_BYTE = new byte[] { 0 };
    }
    
    static class StringPool
    {
        private final List<String> intsToStrings;
        private final Map<String, Integer> stringsToInts;
        private final String _handle;
        private final String _name;
        
        StringPool(final String handle, final String name) {
            this.intsToStrings = new ArrayList<String>();
            this.stringsToInts = new HashMap<String, Integer>();
            this._handle = handle;
            this._name = name;
            this.intsToStrings.add(null);
        }
        
        int codeForString(final String str) {
            if (str == null) {
                return 0;
            }
            Integer result = this.stringsToInts.get(str);
            if (result == null) {
                result = this.intsToStrings.size();
                this.intsToStrings.add(str);
                this.stringsToInts.put(str, result);
            }
            return result;
        }
        
        String stringForCode(final int code) {
            if (code == 0) {
                return null;
            }
            return this.intsToStrings.get(code);
        }
        
        void writeTo(final DataOutputStream output) {
            if (this.intsToStrings.size() >= 65535) {
                throw new SchemaTypeLoaderException("Too many strings (" + this.intsToStrings.size() + ")", this._name, this._handle, 10);
            }
            try {
                output.writeShort(this.intsToStrings.size());
                boolean isNext = false;
                for (final String str : this.intsToStrings) {
                    if (isNext) {
                        output.writeUTF(str);
                    }
                    isNext = true;
                }
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), this._name, this._handle, 9, e);
            }
        }
        
        void readFrom(final DataInputStream input) {
            if (this.intsToStrings.size() != 1 || this.stringsToInts.size() != 0) {
                throw new IllegalStateException();
            }
            try {
                for (int size = input.readUnsignedShort(), i = 1; i < size; ++i) {
                    final String str = input.readUTF().intern();
                    final int code = this.codeForString(str);
                    if (code != i) {
                        throw new IllegalStateException();
                    }
                }
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException((e.getMessage() == null) ? e.getMessage() : "IO Exception", this._name, this._handle, 9, e);
            }
        }
    }
    
    class HandlePool
    {
        private final Map<String, SchemaComponent.Ref> _handlesToRefs;
        private final Map<SchemaComponent, String> _componentsToHandles;
        private boolean _started;
        
        HandlePool() {
            this._handlesToRefs = new LinkedHashMap<String, SchemaComponent.Ref>();
            this._componentsToHandles = new LinkedHashMap<SchemaComponent, String>();
        }
        
        private String addUniqueHandle(final SchemaComponent obj, String base) {
            String handle;
            base = (handle = base.toLowerCase(Locale.ROOT));
            for (int index = 2; this._handlesToRefs.containsKey(handle); handle = base + index, ++index) {}
            this._handlesToRefs.put(handle, obj.getComponentRef());
            this._componentsToHandles.put(obj, handle);
            return handle;
        }
        
        String handleForComponent(final SchemaComponent comp) {
            if (comp == null) {
                return null;
            }
            if (comp.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            if (comp instanceof SchemaType) {
                return this.handleForType((SchemaType)comp);
            }
            if (comp instanceof SchemaGlobalElement) {
                return this.handleForElement((SchemaGlobalElement)comp);
            }
            if (comp instanceof SchemaGlobalAttribute) {
                return this.handleForAttribute((SchemaGlobalAttribute)comp);
            }
            if (comp instanceof SchemaModelGroup) {
                return this.handleForModelGroup((SchemaModelGroup)comp);
            }
            if (comp instanceof SchemaAttributeGroup) {
                return this.handleForAttributeGroup((SchemaAttributeGroup)comp);
            }
            if (comp instanceof SchemaIdentityConstraint) {
                return this.handleForIdentityConstraint((SchemaIdentityConstraint)comp);
            }
            throw new IllegalStateException("Component type cannot have a handle");
        }
        
        String handleForElement(final SchemaGlobalElement element) {
            if (element == null) {
                return null;
            }
            if (element.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(element);
            if (handle == null) {
                handle = this.addUniqueHandle(element, NameUtil.upperCamelCase(element.getName().getLocalPart()) + "Element");
            }
            return handle;
        }
        
        String handleForAttribute(final SchemaGlobalAttribute attribute) {
            if (attribute == null) {
                return null;
            }
            if (attribute.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(attribute);
            if (handle == null) {
                handle = this.addUniqueHandle(attribute, NameUtil.upperCamelCase(attribute.getName().getLocalPart()) + "Attribute");
            }
            return handle;
        }
        
        String handleForModelGroup(final SchemaModelGroup group) {
            if (group == null) {
                return null;
            }
            if (group.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(group);
            if (handle == null) {
                handle = this.addUniqueHandle(group, NameUtil.upperCamelCase(group.getName().getLocalPart()) + "ModelGroup");
            }
            return handle;
        }
        
        String handleForAttributeGroup(final SchemaAttributeGroup group) {
            if (group == null) {
                return null;
            }
            if (group.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(group);
            if (handle == null) {
                handle = this.addUniqueHandle(group, NameUtil.upperCamelCase(group.getName().getLocalPart()) + "AttributeGroup");
            }
            return handle;
        }
        
        String handleForIdentityConstraint(final SchemaIdentityConstraint idc) {
            if (idc == null) {
                return null;
            }
            if (idc.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(idc);
            if (handle == null) {
                handle = this.addUniqueHandle(idc, NameUtil.upperCamelCase(idc.getName().getLocalPart()) + "IdentityConstraint");
            }
            return handle;
        }
        
        String handleForType(final SchemaType type) {
            if (type == null) {
                return null;
            }
            if (type.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String handle = this._componentsToHandles.get(type);
            if (handle == null) {
                QName name = type.getName();
                String suffix = "";
                if (name == null) {
                    if (type.isDocumentType()) {
                        name = type.getDocumentElementName();
                        suffix = "Doc";
                    }
                    else if (type.isAttributeType()) {
                        name = type.getAttributeTypeAttributeName();
                        suffix = "AttrType";
                    }
                    else if (type.getContainerField() != null) {
                        name = type.getContainerField().getName();
                        suffix = (type.getContainerField().isAttribute() ? "Attr" : "Elem");
                    }
                }
                final String uniq = Integer.toHexString(type.toString().hashCode() | Integer.MIN_VALUE).substring(4).toUpperCase(Locale.ROOT);
                String baseName;
                if (name == null) {
                    baseName = "Anon" + uniq + "Type";
                }
                else {
                    baseName = NameUtil.upperCamelCase(name.getLocalPart()) + uniq + suffix + "Type";
                }
                handle = this.addUniqueHandle(type, baseName);
            }
            return handle;
        }
        
        SchemaComponent.Ref refForHandle(final String handle) {
            if (handle == null) {
                return null;
            }
            return this._handlesToRefs.get(handle);
        }
        
        void startWriteMode() {
            this._started = true;
            this._componentsToHandles.clear();
            for (final String handle : this._handlesToRefs.keySet()) {
                final SchemaComponent comp = this._handlesToRefs.get(handle).getComponent();
                this._componentsToHandles.put(comp, handle);
            }
        }
    }
    
    private class XsbReader
    {
        DataInputStream _input;
        DataOutputStream _output;
        StringPool _stringPool;
        String _handle;
        private int _majorver;
        private int _minorver;
        private int _releaseno;
        int _actualfiletype;
        
        public XsbReader(final String handle, final int filetype) {
            final String resourcename = SchemaTypeSystemImpl.this._basePackage + handle + ".xsb";
            final InputStream rawinput = this.getLoaderStream(resourcename);
            if (rawinput == null) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Could not locate compiled schema resource " + resourcename, SchemaTypeSystemImpl.this._name, handle, 0);
            }
            this._input = new DataInputStream(rawinput);
            this._handle = handle;
            final int magic = this.readInt();
            if (magic != -629491010) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Wrong magic cookie", SchemaTypeSystemImpl.this._name, handle, 1);
            }
            this._majorver = this.readShort();
            this._minorver = this.readShort();
            if (this._majorver != 2) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Wrong major version - expecting 2, got " + this._majorver, SchemaTypeSystemImpl.this._name, handle, 2);
            }
            if (this._minorver > 24) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Incompatible minor version - expecting up to 24, got " + this._minorver, SchemaTypeSystemImpl.this._name, handle, 3);
            }
            if (this._minorver < 14) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Incompatible minor version - expecting at least 14, got " + this._minorver, SchemaTypeSystemImpl.this._name, handle, 3);
            }
            if (this.atLeast(2, 18, 0)) {
                this._releaseno = this.readShort();
            }
            final int actualfiletype = this.readShort();
            if (actualfiletype != filetype && filetype != 65535) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: File has the wrong type - expecting type " + filetype + ", got type " + actualfiletype, SchemaTypeSystemImpl.this._name, handle, 4);
            }
            (this._stringPool = new StringPool(this._handle, SchemaTypeSystemImpl.this._name)).readFrom(this._input);
            this._actualfiletype = actualfiletype;
        }
        
        protected boolean atLeast(final int majorver, final int minorver, final int releaseno) {
            return this._majorver > majorver || (this._majorver >= majorver && (this._minorver > minorver || (this._minorver >= minorver && this._releaseno >= releaseno)));
        }
        
        protected boolean atMost(final int majorver, final int minorver, final int releaseno) {
            return this._majorver <= majorver && (this._majorver < majorver || (this._minorver <= minorver && (this._minorver < minorver || this._releaseno <= releaseno)));
        }
        
        int getActualFiletype() {
            return this._actualfiletype;
        }
        
        XsbReader(final String handle) {
            this._handle = handle;
            this._stringPool = new StringPool(this._handle, SchemaTypeSystemImpl.this._name);
        }
        
        void writeRealHeader(final String handle, final int filetype) {
            String resourcename;
            if (handle.indexOf(47) >= 0) {
                resourcename = handle + ".xsb";
            }
            else {
                resourcename = SchemaTypeSystemImpl.this._basePackage + handle + ".xsb";
            }
            final OutputStream rawoutput = this.getSaverStream(resourcename);
            if (rawoutput == null) {
                throw new SchemaTypeLoaderException("Could not write compiled schema resource " + resourcename, SchemaTypeSystemImpl.this._name, handle, 12);
            }
            this._output = new DataOutputStream(rawoutput);
            this._handle = handle;
            this.writeInt(-629491010);
            this.writeShort(2);
            this.writeShort(24);
            this.writeShort(0);
            this.writeShort(filetype);
            this._stringPool.writeTo(this._output);
        }
        
        void readEnd() {
            try {
                if (this._input != null) {
                    this._input.close();
                }
            }
            catch (final IOException ex) {}
            this._input = null;
            this._stringPool = null;
            this._handle = null;
        }
        
        void writeEnd() {
            try {
                if (this._output != null) {
                    this._output.flush();
                    this._output.close();
                }
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
            this._output = null;
            this._stringPool = null;
            this._handle = null;
        }
        
        int fileTypeFromComponentType(final int componentType) {
            switch (componentType) {
                case 0: {
                    return 2;
                }
                case 1: {
                    return 3;
                }
                case 3: {
                    return 4;
                }
                case 6: {
                    return 6;
                }
                case 4: {
                    return 7;
                }
                case 5: {
                    return 8;
                }
                default: {
                    throw new IllegalStateException("Unexpected component type");
                }
            }
        }
        
        void writeIndexData() {
            this.writeHandlePool(SchemaTypeSystemImpl.this._localHandles);
            this.writeQNameMap(SchemaTypeSystemImpl.this.globalElements());
            this.writeQNameMap(SchemaTypeSystemImpl.this.globalAttributes());
            this.writeQNameMap(SchemaTypeSystemImpl.this.modelGroups());
            this.writeQNameMap(SchemaTypeSystemImpl.this.attributeGroups());
            this.writeQNameMap(SchemaTypeSystemImpl.this.identityConstraints());
            this.writeQNameMap(SchemaTypeSystemImpl.this.globalTypes());
            this.writeDocumentTypeMap(SchemaTypeSystemImpl.this.documentTypes());
            this.writeAttributeTypeMap(SchemaTypeSystemImpl.this.attributeTypes());
            this.writeClassnameMap(SchemaTypeSystemImpl.this._typeRefsByClassname);
            this.writeNamespaces(SchemaTypeSystemImpl.this._namespaces);
            this.writeQNameMap(SchemaTypeSystemImpl.this.redefinedGlobalTypes());
            this.writeQNameMap(SchemaTypeSystemImpl.this.redefinedModelGroups());
            this.writeQNameMap(SchemaTypeSystemImpl.this.redefinedAttributeGroups());
            this.writeAnnotations(SchemaTypeSystemImpl.this.annotations());
        }
        
        void writeHandlePool(final HandlePool pool) {
            this.writeShort(pool._componentsToHandles.size());
            pool._componentsToHandles.forEach((comp, handle) -> {
                this.writeString(handle);
                this.writeShort(this.fileTypeFromComponentType(comp.getComponentType()));
            });
        }
        
        void readHandlePool(final HandlePool pool) {
            if (pool._handlesToRefs.size() != 0 || pool._started) {
                throw new IllegalStateException("Nonempty handle set before read");
            }
            for (int size = this.readShort(), i = 0; i < size; ++i) {
                final String handle = this.readString();
                final int code = this.readShort();
                SchemaComponent.Ref result = null;
                switch (code) {
                    case 2: {
                        result = new SchemaType.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    case 3: {
                        result = new SchemaGlobalElement.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    case 4: {
                        result = new SchemaGlobalAttribute.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    case 6: {
                        result = new SchemaModelGroup.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    case 7: {
                        result = new SchemaAttributeGroup.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    case 8: {
                        result = new SchemaIdentityConstraint.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), handle);
                        break;
                    }
                    default: {
                        throw new SchemaTypeLoaderException("Schema index has an unrecognized entry of type " + code, SchemaTypeSystemImpl.this._name, handle, 5);
                    }
                }
                pool._handlesToRefs.put(handle, result);
            }
        }
        
        int readShort() {
            try {
                return this._input.readUnsignedShort();
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        void writeShort(final int s) {
            if (s >= 65535 || s < -1) {
                throw new SchemaTypeLoaderException("Value " + s + " out of range: must fit in a 16-bit unsigned short.", SchemaTypeSystemImpl.this._name, this._handle, 10);
            }
            if (this._output != null) {
                try {
                    this._output.writeShort(s);
                }
                catch (final IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
                }
            }
        }
        
        int readInt() {
            try {
                return this._input.readInt();
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        void writeInt(final int i) {
            if (this._output != null) {
                try {
                    this._output.writeInt(i);
                }
                catch (final IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
                }
            }
        }
        
        String readString() {
            return this._stringPool.stringForCode(this.readShort());
        }
        
        void writeString(final String str) {
            final int code = this._stringPool.codeForString(str);
            this.writeShort(code);
        }
        
        QName readQName() {
            final String namespace = this.readString();
            final String localname = this.readString();
            if (localname == null) {
                return null;
            }
            return new QName(namespace, localname);
        }
        
        void writeQName(final QName qname) {
            if (qname == null) {
                this.writeString(null);
                this.writeString(null);
                return;
            }
            this.writeString(qname.getNamespaceURI());
            this.writeString(qname.getLocalPart());
        }
        
        SOAPArrayType readSOAPArrayType() {
            final QName qName = this.readQName();
            final String dimensions = this.readString();
            if (qName == null) {
                return null;
            }
            return new SOAPArrayType(qName, dimensions);
        }
        
        void writeSOAPArrayType(final SOAPArrayType arrayType) {
            if (arrayType == null) {
                this.writeQName(null);
                this.writeString(null);
            }
            else {
                this.writeQName(arrayType.getQName());
                this.writeString(arrayType.soap11DimensionString());
            }
        }
        
        void writeAnnotation(final SchemaAnnotation a) {
            if (a == null) {
                this.writeInt(-1);
                return;
            }
            final SchemaAnnotation.Attribute[] attributes = a.getAttributes();
            this.writeInt(attributes.length);
            for (final SchemaAnnotation.Attribute attribute : attributes) {
                final QName name = attribute.getName();
                final String value = attribute.getValue();
                final String valueURI = attribute.getValueUri();
                this.writeQName(name);
                this.writeString(value);
                this.writeString(valueURI);
            }
            final XmlObject[] documentationItems = a.getUserInformation();
            this.writeInt(documentationItems.length);
            final XmlOptions opt = new XmlOptions().setSaveOuter().setSaveAggressiveNamespaces();
            for (final XmlObject doc : documentationItems) {
                this.writeString(doc.xmlText(opt));
            }
            final XmlObject[] appInfoItems = a.getApplicationInformation();
            this.writeInt(appInfoItems.length);
            for (final XmlObject doc2 : appInfoItems) {
                this.writeString(doc2.xmlText(opt));
            }
        }
        
        SchemaAnnotation readAnnotation(final SchemaContainer c) {
            if (!this.atLeast(2, 19, 0)) {
                return null;
            }
            int n = this.readInt();
            if (n == -1) {
                return null;
            }
            final SchemaAnnotation.Attribute[] attributes = new SchemaAnnotation.Attribute[n];
            for (int i = 0; i < n; ++i) {
                final QName name = this.readQName();
                final String value = this.readString();
                String valueUri = null;
                if (this.atLeast(2, 24, 0)) {
                    valueUri = this.readString();
                }
                attributes[i] = new SchemaAnnotationImpl.AttributeImpl(name, value, valueUri);
            }
            n = this.readInt();
            final String[] docStrings = new String[n];
            for (int j = 0; j < n; ++j) {
                docStrings[j] = this.readString();
            }
            n = this.readInt();
            final String[] appInfoStrings = new String[n];
            for (int k = 0; k < n; ++k) {
                appInfoStrings[k] = this.readString();
            }
            return new SchemaAnnotationImpl(c, appInfoStrings, docStrings, attributes);
        }
        
        void writeAnnotations(final SchemaAnnotation[] anns) {
            this.writeInt(anns.length);
            for (final SchemaAnnotation ann : anns) {
                this.writeAnnotation(ann);
            }
        }
        
        List<SchemaAnnotation> readAnnotations() {
            final int n = this.readInt();
            final List<SchemaAnnotation> result = new ArrayList<SchemaAnnotation>(n);
            final SchemaContainer container = SchemaTypeSystemImpl.this.getContainerNonNull("");
            for (int i = 0; i < n; ++i) {
                result.add(this.readAnnotation(container));
            }
            return result;
        }
        
        SchemaComponent.Ref readHandle() {
            final String handle = this.readString();
            if (handle == null) {
                return null;
            }
            if (handle.charAt(0) != '_') {
                return SchemaTypeSystemImpl.this._localHandles.refForHandle(handle);
            }
            switch (handle.charAt(2)) {
                case 'I': {
                    SchemaType st = (SchemaType)BuiltinSchemaTypeSystem.get().resolveHandle(handle);
                    if (st != null) {
                        return st.getRef();
                    }
                    st = (SchemaType)XQuerySchemaTypeSystem.get().resolveHandle(handle);
                    return st.getRef();
                }
                case 'T': {
                    return SchemaTypeSystemImpl.this._linker.findTypeRef(QNameHelper.forPretty(handle, 4));
                }
                case 'E': {
                    return SchemaTypeSystemImpl.this._linker.findElementRef(QNameHelper.forPretty(handle, 4));
                }
                case 'A': {
                    return SchemaTypeSystemImpl.this._linker.findAttributeRef(QNameHelper.forPretty(handle, 4));
                }
                case 'M': {
                    return SchemaTypeSystemImpl.this._linker.findModelGroupRef(QNameHelper.forPretty(handle, 4));
                }
                case 'N': {
                    return SchemaTypeSystemImpl.this._linker.findAttributeGroupRef(QNameHelper.forPretty(handle, 4));
                }
                case 'D': {
                    return SchemaTypeSystemImpl.this._linker.findIdentityConstraintRef(QNameHelper.forPretty(handle, 4));
                }
                case 'R': {
                    final SchemaGlobalAttribute attr = SchemaTypeSystemImpl.this._linker.findAttribute(QNameHelper.forPretty(handle, 4));
                    if (attr == null) {
                        throw new SchemaTypeLoaderException("Cannot resolve attribute for handle " + handle, SchemaTypeSystemImpl.this._name, this._handle, 13);
                    }
                    return attr.getType().getRef();
                }
                case 'S': {
                    final SchemaGlobalElement elem = SchemaTypeSystemImpl.this._linker.findElement(QNameHelper.forPretty(handle, 4));
                    if (elem == null) {
                        throw new SchemaTypeLoaderException("Cannot resolve element for handle " + handle, SchemaTypeSystemImpl.this._name, this._handle, 13);
                    }
                    return elem.getType().getRef();
                }
                case 'O': {
                    return SchemaTypeSystemImpl.this._linker.findDocumentTypeRef(QNameHelper.forPretty(handle, 4));
                }
                case 'Y': {
                    final SchemaType type = SchemaTypeSystemImpl.this._linker.typeForSignature(handle.substring(4));
                    if (type == null) {
                        throw new SchemaTypeLoaderException("Cannot resolve type for handle " + handle, SchemaTypeSystemImpl.this._name, this._handle, 13);
                    }
                    return type.getRef();
                }
                default: {
                    throw new SchemaTypeLoaderException("Cannot resolve handle " + handle, SchemaTypeSystemImpl.this._name, this._handle, 13);
                }
            }
        }
        
        void writeHandle(final SchemaComponent comp) {
            if (comp == null || comp.getTypeSystem() == SchemaTypeSystemImpl.this.getTypeSystem()) {
                this.writeString(SchemaTypeSystemImpl.this._localHandles.handleForComponent(comp));
                return;
            }
            switch (comp.getComponentType()) {
                case 3: {
                    this.writeString("_XA_" + QNameHelper.pretty(comp.getName()));
                    return;
                }
                case 6: {
                    this.writeString("_XM_" + QNameHelper.pretty(comp.getName()));
                    return;
                }
                case 4: {
                    this.writeString("_XN_" + QNameHelper.pretty(comp.getName()));
                    return;
                }
                case 1: {
                    this.writeString("_XE_" + QNameHelper.pretty(comp.getName()));
                    return;
                }
                case 5: {
                    this.writeString("_XD_" + QNameHelper.pretty(comp.getName()));
                    return;
                }
                case 0: {
                    final SchemaType type = (SchemaType)comp;
                    if (type.isBuiltinType()) {
                        this.writeString("_BI_" + type.getName().getLocalPart());
                        return;
                    }
                    if (type.getName() != null) {
                        this.writeString("_XT_" + QNameHelper.pretty(type.getName()));
                    }
                    else if (type.isDocumentType()) {
                        this.writeString("_XO_" + QNameHelper.pretty(type.getDocumentElementName()));
                    }
                    else {
                        this.writeString("_XY_" + type.toString());
                    }
                    return;
                }
                default: {
                    assert false;
                    throw new SchemaTypeLoaderException("Cannot write handle for component " + comp, SchemaTypeSystemImpl.this._name, this._handle, 13);
                }
            }
        }
        
        SchemaType.Ref readTypeRef() {
            return (SchemaType.Ref)this.readHandle();
        }
        
        void writeType(final SchemaType type) {
            this.writeHandle(type);
        }
        
        Map<QName, SchemaComponent.Ref> readQNameRefMap() {
            final Map<QName, SchemaComponent.Ref> result = new HashMap<QName, SchemaComponent.Ref>();
            for (int size = this.readShort(), i = 0; i < size; ++i) {
                final QName name = this.readQName();
                final SchemaComponent.Ref obj = this.readHandle();
                result.put(name, obj);
            }
            return result;
        }
        
        List<SchemaComponent.Ref> readQNameRefMapAsList(final List<QName> names) {
            final int size = this.readShort();
            final List<SchemaComponent.Ref> result = new ArrayList<SchemaComponent.Ref>(size);
            for (int i = 0; i < size; ++i) {
                final QName name = this.readQName();
                final SchemaComponent.Ref obj = this.readHandle();
                result.add(obj);
                names.add(name);
            }
            return result;
        }
        
        void writeQNameMap(final SchemaComponent[] components) {
            this.writeShort(components.length);
            for (final SchemaComponent component : components) {
                this.writeQName(component.getName());
                this.writeHandle(component);
            }
        }
        
        void writeDocumentTypeMap(final SchemaType[] doctypes) {
            this.writeShort(doctypes.length);
            for (final SchemaType doctype : doctypes) {
                this.writeQName(doctype.getDocumentElementName());
                this.writeHandle(doctype);
            }
        }
        
        void writeAttributeTypeMap(final SchemaType[] attrtypes) {
            this.writeShort(attrtypes.length);
            for (final SchemaType attrtype : attrtypes) {
                this.writeQName(attrtype.getAttributeTypeAttributeName());
                this.writeHandle(attrtype);
            }
        }
        
        SchemaType.Ref[] readTypeRefArray() {
            final int size = this.readShort();
            final SchemaType.Ref[] result = new SchemaType.Ref[size];
            for (int i = 0; i < size; ++i) {
                result[i] = this.readTypeRef();
            }
            return result;
        }
        
        void writeTypeArray(final SchemaType[] array) {
            this.writeShort(array.length);
            for (final SchemaType schemaType : array) {
                this.writeHandle(schemaType);
            }
        }
        
        Map<String, SchemaComponent.Ref> readClassnameRefMap() {
            final Map<String, SchemaComponent.Ref> result = new HashMap<String, SchemaComponent.Ref>();
            for (int size = this.readShort(), i = 0; i < size; ++i) {
                final String name = this.readString();
                final SchemaComponent.Ref obj = this.readHandle();
                result.put(name, obj);
            }
            return result;
        }
        
        void writeClassnameMap(final Map<String, SchemaComponent.Ref> typesByClass) {
            this.writeShort(typesByClass.size());
            typesByClass.forEach((className, ref) -> {
                this.writeString(className);
                this.writeHandle(((SchemaType.Ref)ref).get());
            });
        }
        
        Set<String> readNamespaces() {
            final Set<String> result = new HashSet<String>();
            for (int size = this.readShort(), i = 0; i < size; ++i) {
                final String ns = this.readString();
                result.add(ns);
            }
            return result;
        }
        
        void writeNamespaces(final Set<String> namespaces) {
            this.writeShort(namespaces.size());
            namespaces.forEach(this::writeString);
        }
        
        OutputStream getSaverStream(final String name) {
            try {
                return SchemaTypeSystemImpl.this._filer.createBinaryFile(name);
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        InputStream getLoaderStream(final String resourcename) {
            return SchemaTypeSystemImpl.this._resourceLoader.getResourceAsStream(resourcename);
        }
        
        void checkContainerNotNull(final SchemaContainer container, final QName name) {
            if (container == null) {
                throw new LinkageError("Loading of resource " + name + '.' + this._handle + "failed, information from " + name + ".index.xsb is  out of sync (or conflicting index files found)");
            }
        }
        
        public SchemaGlobalElement finishLoadingElement() {
            final String handle = null;
            try {
                final int particleType = this.readShort();
                if (particleType != 4) {
                    throw new SchemaTypeLoaderException("Wrong particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                }
                final int particleFlags = this.readShort();
                final BigInteger minOccurs = this.readBigInteger();
                final BigInteger maxOccurs = this.readBigInteger();
                final QNameSet transitionRules = this.readQNameSet();
                final QName name = this.readQName();
                final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
                this.checkContainerNotNull(container, name);
                final SchemaGlobalElementImpl impl = new SchemaGlobalElementImpl(container);
                impl.setParticleType(particleType);
                impl.setMinOccurs(minOccurs);
                impl.setMaxOccurs(maxOccurs);
                impl.setTransitionRules(transitionRules, (particleFlags & 0x1) != 0x0);
                impl.setNameAndTypeRef(name, this.readTypeRef());
                impl.setDefault(this.readString(), (particleFlags & 0x4) != 0x0, null);
                if (this.atLeast(2, 16, 0)) {
                    impl.setDefaultValue(this.readXmlValueObject());
                }
                impl.setNillable((particleFlags & 0x8) != 0x0);
                impl.setBlock((particleFlags & 0x10) != 0x0, (particleFlags & 0x20) != 0x0, (particleFlags & 0x40) != 0x0);
                impl.setWsdlArrayType(this.readSOAPArrayType());
                impl.setAbstract((particleFlags & 0x80) != 0x0);
                impl.setAnnotation(this.readAnnotation(container));
                impl.setFinal((particleFlags & 0x100) != 0x0, (particleFlags & 0x200) != 0x0);
                if (this.atLeast(2, 17, 0)) {
                    impl.setSubstitutionGroup((SchemaGlobalElement.Ref)this.readHandle());
                }
                for (int substGroupCount = this.readShort(), i = 0; i < substGroupCount; ++i) {
                    impl.addSubstitutionGroupMember(this.readQName());
                }
                final SchemaIdentityConstraint.Ref[] idcs = new SchemaIdentityConstraint.Ref[this.readShort()];
                for (int j = 0; j < idcs.length; ++j) {
                    idcs[j] = (SchemaIdentityConstraint.Ref)this.readHandle();
                }
                impl.setIdentityConstraints(idcs);
                impl.setFilename(this.readString());
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        public SchemaGlobalAttribute finishLoadingAttribute() {
            try {
                final QName name = this.readQName();
                final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
                this.checkContainerNotNull(container, name);
                final SchemaGlobalAttributeImpl impl = new SchemaGlobalAttributeImpl(container);
                this.loadAttribute(impl, name, container);
                impl.setFilename(this.readString());
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        SchemaModelGroup finishLoadingModelGroup() {
            final QName name = this.readQName();
            final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
            this.checkContainerNotNull(container, name);
            final SchemaModelGroupImpl impl = new SchemaModelGroupImpl(container);
            try {
                impl.init(name, this.readString(), this.readShort() == 1, this.atLeast(2, 22, 0) ? this.readString() : null, this.atLeast(2, 22, 0) ? this.readString() : null, this.atLeast(2, 15, 0) && this.readShort() == 1, GroupDocument.Factory.parse(this.readString()).getGroup(), this.readAnnotation(container), null);
                if (this.atLeast(2, 21, 0)) {
                    impl.setFilename(this.readString());
                }
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        SchemaIdentityConstraint finishLoadingIdentityConstraint() {
            try {
                final QName name = this.readQName();
                final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
                this.checkContainerNotNull(container, name);
                final SchemaIdentityConstraintImpl impl = new SchemaIdentityConstraintImpl(container);
                impl.setName(name);
                impl.setConstraintCategory(this.readShort());
                impl.setSelector(this.readString());
                impl.setAnnotation(this.readAnnotation(container));
                final String[] fields = new String[this.readShort()];
                for (int i = 0; i < fields.length; ++i) {
                    fields[i] = this.readString();
                }
                impl.setFields(fields);
                if (impl.getConstraintCategory() == 2) {
                    impl.setReferencedKey((SchemaIdentityConstraint.Ref)this.readHandle());
                }
                final int mapCount = this.readShort();
                final Map<String, String> nsMappings = new HashMap<String, String>();
                for (int j = 0; j < mapCount; ++j) {
                    final String prefix = this.readString();
                    final String uri = this.readString();
                    nsMappings.put(prefix, uri);
                }
                impl.setNSMap(nsMappings);
                if (this.atLeast(2, 21, 0)) {
                    impl.setFilename(this.readString());
                }
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        SchemaAttributeGroup finishLoadingAttributeGroup() {
            final QName name = this.readQName();
            final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
            this.checkContainerNotNull(container, name);
            final SchemaAttributeGroupImpl impl = new SchemaAttributeGroupImpl(container);
            try {
                impl.init(name, this.readString(), this.readShort() == 1, this.atLeast(2, 22, 0) ? this.readString() : null, this.atLeast(2, 15, 0) && this.readShort() == 1, AttributeGroupDocument.Factory.parse(this.readString()).getAttributeGroup(), this.readAnnotation(container), null);
                if (this.atLeast(2, 21, 0)) {
                    impl.setFilename(this.readString());
                }
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        public SchemaType finishLoadingType() {
            try {
                final SchemaContainer cNonNull = SchemaTypeSystemImpl.this.getContainerNonNull("");
                final SchemaTypeImpl impl = new SchemaTypeImpl(cNonNull, true);
                impl.setName(this.readQName());
                impl.setOuterSchemaTypeRef(this.readTypeRef());
                impl.setBaseDepth(this.readShort());
                impl.setBaseTypeRef(this.readTypeRef());
                impl.setDerivationType(this.readShort());
                impl.setAnnotation(this.readAnnotation(null));
                switch (this.readShort()) {
                    case 1: {
                        impl.setContainerFieldRef(this.readHandle());
                        break;
                    }
                    case 2: {
                        impl.setContainerFieldIndex((short)1, this.readShort());
                        break;
                    }
                    case 3: {
                        impl.setContainerFieldIndex((short)2, this.readShort());
                        break;
                    }
                }
                String jn = this.readString();
                impl.setFullJavaName((jn == null) ? "" : jn);
                jn = this.readString();
                impl.setFullJavaImplName((jn == null) ? "" : jn);
                impl.setAnonymousTypeRefs(this.readTypeRefArray());
                impl.setAnonymousUnionMemberOrdinal(this.readShort());
                final int flags = this.readInt();
                final boolean isComplexType = (flags & 0x1) == 0x0;
                impl.setCompiled((flags & 0x800) != 0x0);
                impl.setDocumentType((flags & 0x2) != 0x0);
                impl.setAttributeType((flags & 0x80000) != 0x0);
                impl.setSimpleType(!isComplexType);
                int complexVariety = 0;
                if (isComplexType) {
                    impl.setAbstractFinal((flags & 0x40000) != 0x0, (flags & 0x4000) != 0x0, (flags & 0x8000) != 0x0, (flags & 0x20000) != 0x0, (flags & 0x10000) != 0x0);
                    impl.setBlock((flags & 0x1000) != 0x0, (flags & 0x2000) != 0x0);
                    impl.setOrderSensitive((flags & 0x200) != 0x0);
                    complexVariety = this.readShort();
                    impl.setComplexTypeVariety(complexVariety);
                    if (this.atLeast(2, 23, 0)) {
                        impl.setContentBasedOnTypeRef(this.readTypeRef());
                    }
                    final SchemaAttributeModelImpl attrModel = new SchemaAttributeModelImpl();
                    for (int attrCount = this.readShort(), i = 0; i < attrCount; ++i) {
                        attrModel.addAttribute(this.readAttributeData());
                    }
                    attrModel.setWildcardSet(this.readQNameSet());
                    attrModel.setWildcardProcess(this.readShort());
                    final Map<QName, SchemaProperty> attrProperties = new LinkedHashMap<QName, SchemaProperty>();
                    for (int attrPropCount = this.readShort(), j = 0; j < attrPropCount; ++j) {
                        final SchemaProperty prop = this.readPropertyData();
                        if (!prop.isAttribute()) {
                            throw new SchemaTypeLoaderException("Attribute property " + j + " is not an attribute", SchemaTypeSystemImpl.this._name, this._handle, 6);
                        }
                        attrProperties.put(prop.getName(), prop);
                    }
                    SchemaParticle contentModel = null;
                    Map<QName, SchemaProperty> elemProperties = null;
                    int isAll = 0;
                    if (complexVariety == 3 || complexVariety == 4) {
                        isAll = this.readShort();
                        final SchemaParticle[] parts = this.readParticleArray();
                        if (parts.length == 1) {
                            contentModel = parts[0];
                        }
                        else {
                            if (parts.length != 0) {
                                throw new SchemaTypeLoaderException("Content model not well-formed", SchemaTypeSystemImpl.this._name, this._handle, 7);
                            }
                            contentModel = null;
                        }
                        elemProperties = new LinkedHashMap<QName, SchemaProperty>();
                        for (int elemPropCount = this.readShort(), k = 0; k < elemPropCount; ++k) {
                            final SchemaProperty prop2 = this.readPropertyData();
                            if (prop2.isAttribute()) {
                                throw new SchemaTypeLoaderException("Element property " + k + " is not an element", SchemaTypeSystemImpl.this._name, this._handle, 6);
                            }
                            elemProperties.put(prop2.getName(), prop2);
                        }
                    }
                    impl.setContentModel(contentModel, attrModel, elemProperties, attrProperties, isAll == 1);
                    final StscComplexTypeResolver.WildcardResult wcElt = StscComplexTypeResolver.summarizeEltWildcards(contentModel);
                    final StscComplexTypeResolver.WildcardResult wcAttr = StscComplexTypeResolver.summarizeAttrWildcards(attrModel);
                    impl.setWildcardSummary(wcElt.typedWildcards, wcElt.hasWildcards, wcAttr.typedWildcards, wcAttr.hasWildcards);
                }
                if (!isComplexType || complexVariety == 2) {
                    final int simpleVariety = this.readShort();
                    impl.setSimpleTypeVariety(simpleVariety);
                    final boolean isStringEnum = (flags & 0x40) != 0x0;
                    impl.setOrdered(((flags & 0x4) != 0x0) ? 0 : (((flags & 0x400) != 0x0) ? 2 : 1));
                    impl.setBounded((flags & 0x8) != 0x0);
                    impl.setFinite((flags & 0x10) != 0x0);
                    impl.setNumeric((flags & 0x20) != 0x0);
                    impl.setUnionOfLists((flags & 0x80) != 0x0);
                    impl.setSimpleFinal((flags & 0x8000) != 0x0, (flags & 0x20000) != 0x0, (flags & 0x10000) != 0x0);
                    final XmlValueRef[] facets = new XmlValueRef[12];
                    final boolean[] fixedFacets = new boolean[12];
                    for (int facetCount = this.readShort(), l = 0; l < facetCount; ++l) {
                        final int facetCode = this.readShort();
                        facets[facetCode] = this.readXmlValueObject();
                        fixedFacets[facetCode] = (this.readShort() == 1);
                    }
                    impl.setBasicFacets(facets, fixedFacets);
                    impl.setWhiteSpaceRule(this.readShort());
                    impl.setPatternFacet((flags & 0x100) != 0x0);
                    final int patternCount = this.readShort();
                    final RegularExpression[] patterns = new RegularExpression[patternCount];
                    for (int m = 0; m < patternCount; ++m) {
                        patterns[m] = new RegularExpression(this.readString(), "X");
                    }
                    impl.setPatterns(patterns);
                    final int enumCount = this.readShort();
                    final XmlValueRef[] enumValues = new XmlValueRef[enumCount];
                    for (int k = 0; k < enumCount; ++k) {
                        enumValues[k] = this.readXmlValueObject();
                    }
                    impl.setEnumerationValues((XmlValueRef[])((enumCount == 0) ? null : enumValues));
                    impl.setBaseEnumTypeRef(this.readTypeRef());
                    if (isStringEnum) {
                        final int seCount = this.readShort();
                        final SchemaStringEnumEntry[] entries = new SchemaStringEnumEntry[seCount];
                        for (int i2 = 0; i2 < seCount; ++i2) {
                            entries[i2] = new SchemaStringEnumEntryImpl(this.readString(), this.readShort(), this.readString());
                        }
                        impl.setStringEnumEntries(entries);
                    }
                    switch (simpleVariety) {
                        case 1: {
                            impl.setPrimitiveTypeRef(this.readTypeRef());
                            impl.setDecimalSize(this.readInt());
                            break;
                        }
                        case 3: {
                            impl.setPrimitiveTypeRef(BuiltinSchemaTypeSystem.ST_ANY_SIMPLE.getRef());
                            impl.setListItemTypeRef(this.readTypeRef());
                            break;
                        }
                        case 2: {
                            impl.setPrimitiveTypeRef(BuiltinSchemaTypeSystem.ST_ANY_SIMPLE.getRef());
                            impl.setUnionMemberTypeRefs(this.readTypeRefArray());
                            break;
                        }
                        default: {
                            throw new SchemaTypeLoaderException("Simple type does not have a recognized variety", SchemaTypeSystemImpl.this._name, this._handle, 8);
                        }
                    }
                }
                impl.setFilename(this.readString());
                if (impl.getName() != null) {
                    final SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(impl.getName().getNamespaceURI());
                    this.checkContainerNotNull(container, impl.getName());
                    impl.setContainer(container);
                }
                else if (impl.isDocumentType()) {
                    final QName name = impl.getDocumentElementName();
                    if (name != null) {
                        final SchemaContainer container2 = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
                        this.checkContainerNotNull(container2, name);
                        impl.setContainer(container2);
                    }
                }
                else if (impl.isAttributeType()) {
                    final QName name = impl.getAttributeTypeAttributeName();
                    if (name != null) {
                        final SchemaContainer container2 = SchemaTypeSystemImpl.this.getContainer(name.getNamespaceURI());
                        this.checkContainerNotNull(container2, name);
                        impl.setContainer(container2);
                    }
                }
                return impl;
            }
            catch (final SchemaTypeLoaderException e) {
                throw e;
            }
            catch (final Exception e2) {
                throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
            }
            finally {
                this.readEnd();
            }
        }
        
        void writeTypeData(final SchemaType type) {
            this.writeQName(type.getName());
            this.writeType(type.getOuterType());
            this.writeShort(((SchemaTypeImpl)type).getBaseDepth());
            this.writeType(type.getBaseType());
            this.writeShort(type.getDerivationType());
            this.writeAnnotation(type.getAnnotation());
            if (type.getContainerField() == null) {
                this.writeShort(0);
            }
            else if (type.getOuterType().isAttributeType() || type.getOuterType().isDocumentType()) {
                this.writeShort(1);
                this.writeHandle((SchemaComponent)type.getContainerField());
            }
            else if (type.getContainerField().isAttribute()) {
                this.writeShort(2);
                this.writeShort(((SchemaTypeImpl)type.getOuterType()).getIndexForLocalAttribute((SchemaLocalAttribute)type.getContainerField()));
            }
            else {
                this.writeShort(3);
                this.writeShort(((SchemaTypeImpl)type.getOuterType()).getIndexForLocalElement((SchemaLocalElement)type.getContainerField()));
            }
            this.writeString(type.getFullJavaName());
            this.writeString(type.getFullJavaImplName());
            this.writeTypeArray(type.getAnonymousTypes());
            this.writeShort(type.getAnonymousUnionMemberOrdinal());
            int flags = 0;
            if (type.isSimpleType()) {
                flags |= 0x1;
            }
            if (type.isDocumentType()) {
                flags |= 0x2;
            }
            if (type.isAttributeType()) {
                flags |= 0x80000;
            }
            if (type.ordered() != 0) {
                flags |= 0x4;
            }
            if (type.ordered() == 2) {
                flags |= 0x400;
            }
            if (type.isBounded()) {
                flags |= 0x8;
            }
            if (type.isFinite()) {
                flags |= 0x10;
            }
            if (type.isNumeric()) {
                flags |= 0x20;
            }
            if (type.hasStringEnumValues()) {
                flags |= 0x40;
            }
            if (((SchemaTypeImpl)type).isUnionOfLists()) {
                flags |= 0x80;
            }
            if (type.hasPatternFacet()) {
                flags |= 0x100;
            }
            if (type.isOrderSensitive()) {
                flags |= 0x200;
            }
            if (type.blockExtension()) {
                flags |= 0x1000;
            }
            if (type.blockRestriction()) {
                flags |= 0x2000;
            }
            if (type.finalExtension()) {
                flags |= 0x4000;
            }
            if (type.finalRestriction()) {
                flags |= 0x4000;
            }
            if (type.finalList()) {
                flags |= 0x20000;
            }
            if (type.finalUnion()) {
                flags |= 0x10000;
            }
            if (type.isAbstract()) {
                flags |= 0x40000;
            }
            this.writeInt(flags);
            if (!type.isSimpleType()) {
                this.writeShort(type.getContentType());
                this.writeType(type.getContentBasedOnType());
                final SchemaAttributeModel attrModel = type.getAttributeModel();
                final SchemaLocalAttribute[] attrs = attrModel.getAttributes();
                this.writeShort(attrs.length);
                for (final SchemaLocalAttribute attr : attrs) {
                    this.writeAttributeData(attr);
                }
                this.writeQNameSet(attrModel.getWildcardSet());
                this.writeShort(attrModel.getWildcardProcess());
                final SchemaProperty[] attrProperties = type.getAttributeProperties();
                this.writeShort(attrProperties.length);
                for (final SchemaProperty attrProperty : attrProperties) {
                    this.writePropertyData(attrProperty);
                }
                if (type.getContentType() == 3 || type.getContentType() == 4) {
                    this.writeShort(type.hasAllContent() ? 1 : 0);
                    SchemaParticle[] parts;
                    if (type.getContentModel() != null) {
                        parts = new SchemaParticle[] { type.getContentModel() };
                    }
                    else {
                        parts = new SchemaParticle[0];
                    }
                    this.writeParticleArray(parts);
                    final SchemaProperty[] eltProperties = type.getElementProperties();
                    this.writeShort(eltProperties.length);
                    for (final SchemaProperty eltProperty : eltProperties) {
                        this.writePropertyData(eltProperty);
                    }
                }
            }
            if (type.isSimpleType() || type.getContentType() == 2) {
                this.writeShort(type.getSimpleVariety());
                int facetCount = 0;
                for (int i = 0; i <= 11; ++i) {
                    if (type.getFacet(i) != null) {
                        ++facetCount;
                    }
                }
                this.writeShort(facetCount);
                for (int i = 0; i <= 11; ++i) {
                    final XmlAnySimpleType facet = type.getFacet(i);
                    if (facet != null) {
                        this.writeShort(i);
                        this.writeXmlValueObject(facet);
                        this.writeShort(type.isFacetFixed(i) ? 1 : 0);
                    }
                }
                this.writeShort(type.getWhiteSpaceRule());
                final RegularExpression[] patterns = ((SchemaTypeImpl)type).getPatternExpressions();
                this.writeShort(patterns.length);
                for (final RegularExpression pattern : patterns) {
                    this.writeString(pattern.getPattern());
                }
                final XmlAnySimpleType[] enumValues = type.getEnumerationValues();
                if (enumValues == null) {
                    this.writeShort(0);
                }
                else {
                    this.writeShort(enumValues.length);
                    for (final XmlAnySimpleType enumValue : enumValues) {
                        this.writeXmlValueObject(enumValue);
                    }
                }
                this.writeType(type.getBaseEnumType());
                if (type.hasStringEnumValues()) {
                    final SchemaStringEnumEntry[] entries = type.getStringEnumEntries();
                    this.writeShort(entries.length);
                    for (final SchemaStringEnumEntry entry : entries) {
                        this.writeString(entry.getString());
                        this.writeShort(entry.getIntValue());
                        this.writeString(entry.getEnumName());
                    }
                }
                switch (type.getSimpleVariety()) {
                    case 1: {
                        this.writeType(type.getPrimitiveType());
                        this.writeInt(type.getDecimalSize());
                        break;
                    }
                    case 3: {
                        this.writeType(type.getListItemType());
                        break;
                    }
                    case 2: {
                        this.writeTypeArray(type.getUnionMemberTypes());
                        break;
                    }
                }
            }
            this.writeString(type.getSourceName());
        }
        
        SchemaLocalAttribute readAttributeData() {
            final SchemaLocalAttributeImpl result = new SchemaLocalAttributeImpl();
            this.loadAttribute(result, this.readQName(), null);
            return result;
        }
        
        void loadAttribute(final SchemaLocalAttributeImpl result, final QName name, final SchemaContainer container) {
            result.init(name, this.readTypeRef(), this.readShort(), this.readString(), null, this.atLeast(2, 16, 0) ? this.readXmlValueObject() : null, this.readShort() == 1, this.readSOAPArrayType(), this.readAnnotation(container), null);
        }
        
        void writeAttributeData(final SchemaLocalAttribute attr) {
            this.writeQName(attr.getName());
            this.writeType(attr.getType());
            this.writeShort(attr.getUse());
            this.writeString(attr.getDefaultText());
            this.writeXmlValueObject(attr.getDefaultValue());
            this.writeShort(attr.isFixed() ? 1 : 0);
            this.writeSOAPArrayType(((SchemaWSDLArrayType)attr).getWSDLArrayType());
            this.writeAnnotation(attr.getAnnotation());
        }
        
        void writeIdConstraintData(final SchemaIdentityConstraint idc) {
            this.writeQName(idc.getName());
            this.writeShort(idc.getConstraintCategory());
            this.writeString(idc.getSelector());
            this.writeAnnotation(idc.getAnnotation());
            final String[] fields = idc.getFields();
            this.writeShort(fields.length);
            for (final String field : fields) {
                this.writeString(field);
            }
            if (idc.getConstraintCategory() == 2) {
                this.writeHandle(idc.getReferencedKey());
            }
            final Map<String, String> mappings = idc.getNSMap();
            this.writeShort(mappings.size());
            mappings.forEach((prefix, uri) -> {
                this.writeString(prefix);
                this.writeString(uri);
                return;
            });
            this.writeString(idc.getSourceName());
        }
        
        SchemaParticle[] readParticleArray() {
            final SchemaParticle[] result = new SchemaParticle[this.readShort()];
            for (int i = 0; i < result.length; ++i) {
                result[i] = this.readParticleData();
            }
            return result;
        }
        
        void writeParticleArray(final SchemaParticle[] spa) {
            this.writeShort(spa.length);
            for (final SchemaParticle schemaParticle : spa) {
                this.writeParticleData(schemaParticle);
            }
        }
        
        SchemaParticle readParticleData() {
            final int particleType = this.readShort();
            SchemaParticleImpl result;
            if (particleType != 4) {
                result = new SchemaParticleImpl();
            }
            else {
                result = new SchemaLocalElementImpl();
            }
            this.loadParticle(result, particleType);
            return result;
        }
        
        void loadParticle(final SchemaParticleImpl result, final int particleType) {
            final int particleFlags = this.readShort();
            result.setParticleType(particleType);
            result.setMinOccurs(this.readBigInteger());
            result.setMaxOccurs(this.readBigInteger());
            result.setTransitionRules(this.readQNameSet(), (particleFlags & 0x1) != 0x0);
            switch (particleType) {
                case 5: {
                    result.setWildcardSet(this.readQNameSet());
                    result.setWildcardProcess(this.readShort());
                    break;
                }
                case 4: {
                    final SchemaLocalElementImpl lresult = (SchemaLocalElementImpl)result;
                    lresult.setNameAndTypeRef(this.readQName(), this.readTypeRef());
                    lresult.setDefault(this.readString(), (particleFlags & 0x4) != 0x0, null);
                    if (this.atLeast(2, 16, 0)) {
                        lresult.setDefaultValue(this.readXmlValueObject());
                    }
                    lresult.setNillable((particleFlags & 0x8) != 0x0);
                    lresult.setBlock((particleFlags & 0x10) != 0x0, (particleFlags & 0x20) != 0x0, (particleFlags & 0x40) != 0x0);
                    lresult.setWsdlArrayType(this.readSOAPArrayType());
                    lresult.setAbstract((particleFlags & 0x80) != 0x0);
                    lresult.setAnnotation(this.readAnnotation(null));
                    final SchemaIdentityConstraint.Ref[] idcs = new SchemaIdentityConstraint.Ref[this.readShort()];
                    for (int i = 0; i < idcs.length; ++i) {
                        idcs[i] = (SchemaIdentityConstraint.Ref)this.readHandle();
                    }
                    lresult.setIdentityConstraints(idcs);
                    break;
                }
                case 1:
                case 2:
                case 3: {
                    result.setParticleChildren(this.readParticleArray());
                    break;
                }
                default: {
                    throw new SchemaTypeLoaderException("Unrecognized particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                }
            }
        }
        
        void writeParticleData(final SchemaParticle part) {
            this.writeShort(part.getParticleType());
            short flags = 0;
            if (part.isSkippable()) {
                flags |= 0x1;
            }
            if (part.getParticleType() == 4) {
                final SchemaLocalElement lpart = (SchemaLocalElement)part;
                if (lpart.isFixed()) {
                    flags |= 0x4;
                }
                if (lpart.isNillable()) {
                    flags |= 0x8;
                }
                if (lpart.blockExtension()) {
                    flags |= 0x10;
                }
                if (lpart.blockRestriction()) {
                    flags |= 0x20;
                }
                if (lpart.blockSubstitution()) {
                    flags |= 0x40;
                }
                if (lpart.isAbstract()) {
                    flags |= 0x80;
                }
                if (lpart instanceof SchemaGlobalElement) {
                    final SchemaGlobalElement gpart = (SchemaGlobalElement)lpart;
                    if (gpart.finalExtension()) {
                        flags |= 0x100;
                    }
                    if (gpart.finalRestriction()) {
                        flags |= 0x200;
                    }
                }
            }
            this.writeShort(flags);
            this.writeBigInteger(part.getMinOccurs());
            this.writeBigInteger(part.getMaxOccurs());
            this.writeQNameSet(part.acceptedStartNames());
            switch (part.getParticleType()) {
                case 5: {
                    this.writeQNameSet(part.getWildcardSet());
                    this.writeShort(part.getWildcardProcess());
                    break;
                }
                case 4: {
                    final SchemaLocalElement lpart = (SchemaLocalElement)part;
                    this.writeQName(lpart.getName());
                    this.writeType(lpart.getType());
                    this.writeString(lpart.getDefaultText());
                    this.writeXmlValueObject(lpart.getDefaultValue());
                    this.writeSOAPArrayType(((SchemaWSDLArrayType)lpart).getWSDLArrayType());
                    this.writeAnnotation(lpart.getAnnotation());
                    if (lpart instanceof SchemaGlobalElement) {
                        final SchemaGlobalElement gpart = (SchemaGlobalElement)lpart;
                        this.writeHandle(gpart.substitutionGroup());
                        final QName[] substGroupMembers = gpart.substitutionGroupMembers();
                        this.writeShort(substGroupMembers.length);
                        for (final QName substGroupMember : substGroupMembers) {
                            this.writeQName(substGroupMember);
                        }
                    }
                    final SchemaIdentityConstraint[] idcs = lpart.getIdentityConstraints();
                    this.writeShort(idcs.length);
                    for (final SchemaIdentityConstraint idc : idcs) {
                        this.writeHandle(idc);
                    }
                    break;
                }
                case 1:
                case 2:
                case 3: {
                    this.writeParticleArray(part.getParticleChildren());
                    break;
                }
                default: {
                    throw new SchemaTypeLoaderException("Unrecognized particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                }
            }
        }
        
        SchemaProperty readPropertyData() {
            final SchemaPropertyImpl prop = new SchemaPropertyImpl();
            prop.setName(this.readQName());
            prop.setTypeRef(this.readTypeRef());
            final int propflags = this.readShort();
            prop.setAttribute((propflags & 0x1) != 0x0);
            prop.setContainerTypeRef(this.readTypeRef());
            prop.setMinOccurs(this.readBigInteger());
            prop.setMaxOccurs(this.readBigInteger());
            prop.setNillable(this.readShort());
            prop.setDefault(this.readShort());
            prop.setFixed(this.readShort());
            prop.setDefaultText(this.readString());
            prop.setJavaPropertyName(this.readString());
            prop.setJavaTypeCode(this.readShort());
            prop.setExtendsJava(this.readTypeRef(), (propflags & 0x2) != 0x0, (propflags & 0x4) != 0x0, (propflags & 0x8) != 0x0);
            if (this.atMost(2, 19, 0)) {
                prop.setJavaSetterDelimiter(this.readQNameSet());
            }
            if (this.atLeast(2, 16, 0)) {
                prop.setDefaultValue(this.readXmlValueObject());
            }
            if (!prop.isAttribute() && this.atLeast(2, 17, 0)) {
                final int size = this.readShort();
                final Set<QName> qnames = new LinkedHashSet<QName>(size);
                for (int i = 0; i < size; ++i) {
                    qnames.add(this.readQName());
                }
                prop.setAcceptedNames(qnames);
            }
            prop.setImmutable();
            return prop;
        }
        
        void writePropertyData(final SchemaProperty prop) {
            this.writeQName(prop.getName());
            this.writeType(prop.getType());
            this.writeShort((prop.isAttribute() ? 1 : 0) | (prop.extendsJavaSingleton() ? 2 : 0) | (prop.extendsJavaOption() ? 4 : 0) | (prop.extendsJavaArray() ? 8 : 0));
            this.writeType(prop.getContainerType());
            this.writeBigInteger(prop.getMinOccurs());
            this.writeBigInteger(prop.getMaxOccurs());
            this.writeShort(prop.hasNillable());
            this.writeShort(prop.hasDefault());
            this.writeShort(prop.hasFixed());
            this.writeString(prop.getDefaultText());
            this.writeString(prop.getJavaPropertyName());
            this.writeShort(prop.getJavaTypeCode());
            this.writeType(prop.javaBasedOnType());
            this.writeXmlValueObject(prop.getDefaultValue());
            if (!prop.isAttribute()) {
                final QName[] names = prop.acceptedNames();
                this.writeShort(names.length);
                for (final QName name : names) {
                    this.writeQName(name);
                }
            }
        }
        
        void writeModelGroupData(final SchemaModelGroup grp) {
            final SchemaModelGroupImpl impl = (SchemaModelGroupImpl)grp;
            this.writeQName(impl.getName());
            this.writeString(impl.getTargetNamespace());
            this.writeShort((impl.getChameleonNamespace() != null) ? 1 : 0);
            this.writeString(impl.getElemFormDefault());
            this.writeString(impl.getAttFormDefault());
            this.writeShort(impl.isRedefinition() ? 1 : 0);
            this.writeString(impl.getParseObject().xmlText(new XmlOptions().setSaveOuter()));
            this.writeAnnotation(impl.getAnnotation());
            this.writeString(impl.getSourceName());
        }
        
        void writeAttributeGroupData(final SchemaAttributeGroup grp) {
            final SchemaAttributeGroupImpl impl = (SchemaAttributeGroupImpl)grp;
            this.writeQName(impl.getName());
            this.writeString(impl.getTargetNamespace());
            this.writeShort((impl.getChameleonNamespace() != null) ? 1 : 0);
            this.writeString(impl.getFormDefault());
            this.writeShort(impl.isRedefinition() ? 1 : 0);
            this.writeString(impl.getParseObject().xmlText(new XmlOptions().setSaveOuter()));
            this.writeAnnotation(impl.getAnnotation());
            this.writeString(impl.getSourceName());
        }
        
        XmlValueRef readXmlValueObject() {
            final SchemaType.Ref typeref = this.readTypeRef();
            if (typeref == null) {
                return null;
            }
            final int btc = this.readShort();
            switch (btc) {
                default: {
                    assert false;
                    return new XmlValueRef(typeref, null);
                }
                case 0: {
                    return new XmlValueRef(typeref, null);
                }
                case 65535: {
                    final int size = this.readShort();
                    final List<XmlValueRef> values = new ArrayList<XmlValueRef>();
                    this.writeShort(size);
                    for (int i = 0; i < size; ++i) {
                        values.add(this.readXmlValueObject());
                    }
                    return new XmlValueRef(typeref, values);
                }
                case 2:
                case 3:
                case 6:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21: {
                    return new XmlValueRef(typeref, this.readString());
                }
                case 4:
                case 5: {
                    return new XmlValueRef(typeref, this.readByteArray());
                }
                case 7:
                case 8: {
                    return new XmlValueRef(typeref, this.readQName());
                }
                case 9:
                case 10: {
                    return new XmlValueRef(typeref, this.readDouble());
                }
            }
        }
        
        void writeXmlValueObject(final XmlAnySimpleType value) {
            final SchemaType type = (value == null) ? null : value.schemaType();
            this.writeType(type);
            if (type == null) {
                return;
            }
            final SchemaType iType = ((SimpleValue)value).instanceType();
            if (iType == null) {
                this.writeShort(0);
            }
            else if (iType.getSimpleVariety() == 3) {
                this.writeShort(-1);
                final List<? extends XmlAnySimpleType> values = ((XmlObjectBase)value).xgetListValue();
                this.writeShort(values.size());
                values.forEach(this::writeXmlValueObject);
            }
            else {
                final int btc = iType.getPrimitiveType().getBuiltinTypeCode();
                this.writeShort(btc);
                switch (btc) {
                    case 2:
                    case 3:
                    case 6:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21: {
                        this.writeString(value.getStringValue());
                        break;
                    }
                    case 4:
                    case 5: {
                        this.writeByteArray(((SimpleValue)value).getByteArrayValue());
                        break;
                    }
                    case 7:
                    case 8: {
                        this.writeQName(((SimpleValue)value).getQNameValue());
                        break;
                    }
                    case 9: {
                        this.writeDouble(((SimpleValue)value).getFloatValue());
                        break;
                    }
                    case 10: {
                        this.writeDouble(((SimpleValue)value).getDoubleValue());
                        break;
                    }
                }
            }
        }
        
        double readDouble() {
            try {
                return this._input.readDouble();
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        void writeDouble(final double d) {
            if (this._output != null) {
                try {
                    this._output.writeDouble(d);
                }
                catch (final IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
                }
            }
        }
        
        QNameSet readQNameSet() {
            final int flag = this.readShort();
            final Set<String> uriSet = new HashSet<String>();
            for (int uriCount = this.readShort(), i = 0; i < uriCount; ++i) {
                uriSet.add(this.readString());
            }
            final Set<QName> qnameSet1 = new HashSet<QName>();
            for (int qncount1 = this.readShort(), j = 0; j < qncount1; ++j) {
                qnameSet1.add(this.readQName());
            }
            final Set<QName> qnameSet2 = new HashSet<QName>();
            for (int qncount2 = this.readShort(), k = 0; k < qncount2; ++k) {
                qnameSet2.add(this.readQName());
            }
            if (flag == 1) {
                return QNameSet.forSets(uriSet, null, qnameSet1, qnameSet2);
            }
            return QNameSet.forSets(null, uriSet, qnameSet2, qnameSet1);
        }
        
        void writeQNameSet(final QNameSet set) {
            final boolean invert = set.excludedURIs() != null;
            this.writeShort(invert ? 1 : 0);
            final Set<String> uriSet = invert ? set.excludedURIs() : set.includedURIs();
            assert uriSet != null;
            this.writeShort(uriSet.size());
            uriSet.forEach(this::writeString);
            final Set<QName> qnameSet1 = invert ? set.excludedQNamesInIncludedURIs() : set.includedQNamesInExcludedURIs();
            this.writeShort(qnameSet1.size());
            qnameSet1.forEach(this::writeQName);
            final Set<QName> qnameSet2 = invert ? set.includedQNamesInExcludedURIs() : set.excludedQNamesInIncludedURIs();
            this.writeShort(qnameSet2.size());
            qnameSet2.forEach(this::writeQName);
        }
        
        byte[] readByteArray() {
            try {
                final int len = this._input.readShort();
                final byte[] result = new byte[len];
                this._input.readFully(result);
                return result;
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        void writeByteArray(final byte[] ba) {
            try {
                this.writeShort(ba.length);
                if (this._output != null) {
                    this._output.write(ba);
                }
            }
            catch (final IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9, e);
            }
        }
        
        BigInteger readBigInteger() {
            final byte[] result = this.readByteArray();
            if (result.length == 0) {
                return null;
            }
            if (result.length == 1 && result[0] == 0) {
                return BigInteger.ZERO;
            }
            if (result.length == 1 && result[0] == 1) {
                return BigInteger.ONE;
            }
            return new BigInteger(result);
        }
        
        void writeBigInteger(final BigInteger bi) {
            if (bi == null) {
                this.writeShort(0);
            }
            else if (bi.signum() == 0) {
                this.writeByteArray(SchemaTypeSystemImpl.SINGLE_ZERO_BYTE);
            }
            else {
                this.writeByteArray(bi.toByteArray());
            }
        }
    }
}
