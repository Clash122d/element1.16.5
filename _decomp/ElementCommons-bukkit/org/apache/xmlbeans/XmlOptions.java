// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans;

import java.util.Collections;
import org.apache.xmlbeans.impl.store.Saaj;
import java.net.URI;
import org.xml.sax.EntityResolver;
import java.util.Set;
import org.xml.sax.XMLReader;
import javax.xml.namespace.QName;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.io.Serializable;

public class XmlOptions implements Serializable
{
    public static final int DEFAULT_ENTITY_EXPANSION_LIMIT = 2048;
    private static final XmlOptions EMPTY_OPTIONS;
    private static final long serialVersionUID = 1L;
    private Map<XmlOptionsKeys, Object> _map;
    
    public XmlOptions() {
        this._map = new HashMap<XmlOptionsKeys, Object>();
    }
    
    public XmlOptions(final XmlOptions other) {
        this._map = new HashMap<XmlOptionsKeys, Object>();
        if (other != null) {
            this._map.putAll(other._map);
        }
    }
    
    public XmlOptions setSaveNamespacesFirst() {
        return this.setSaveNamespacesFirst(true);
    }
    
    public XmlOptions setSaveNamespacesFirst(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_NAMESPACES_FIRST, b);
    }
    
    public boolean isSaveNamespacesFirst() {
        return this.hasOption(XmlOptionsKeys.SAVE_NAMESPACES_FIRST);
    }
    
    public XmlOptions setSavePrettyPrint() {
        return this.setSavePrettyPrint(true);
    }
    
    public XmlOptions setSavePrettyPrint(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_PRETTY_PRINT, b);
    }
    
    public boolean isSavePrettyPrint() {
        return this.hasOption(XmlOptionsKeys.SAVE_PRETTY_PRINT);
    }
    
    public XmlOptions setSavePrettyPrintIndent(final int indent) {
        return this.set(XmlOptionsKeys.SAVE_PRETTY_PRINT_INDENT, indent);
    }
    
    public Integer getSavePrettyPrintIndent() {
        return (Integer)this.get(XmlOptionsKeys.SAVE_PRETTY_PRINT_INDENT);
    }
    
    public XmlOptions setSavePrettyPrintOffset(final int offset) {
        return this.set(XmlOptionsKeys.SAVE_PRETTY_PRINT_OFFSET, offset);
    }
    
    public Integer getSavePrettyPrintOffset() {
        return (Integer)this.get(XmlOptionsKeys.SAVE_PRETTY_PRINT_OFFSET);
    }
    
    public XmlOptions setCharacterEncoding(final String encoding) {
        return this.set(XmlOptionsKeys.CHARACTER_ENCODING, encoding);
    }
    
    public String getCharacterEncoding() {
        return (String)this.get(XmlOptionsKeys.CHARACTER_ENCODING);
    }
    
    public XmlOptions setDocumentType(final SchemaType type) {
        return this.set(XmlOptionsKeys.DOCUMENT_TYPE, type);
    }
    
    public SchemaType getDocumentType() {
        return (SchemaType)this.get(XmlOptionsKeys.DOCUMENT_TYPE);
    }
    
    public XmlOptions setErrorListener(final Collection<XmlError> c) {
        return this.set(XmlOptionsKeys.ERROR_LISTENER, c);
    }
    
    public Collection<XmlError> getErrorListener() {
        return (Collection)this.get(XmlOptionsKeys.ERROR_LISTENER);
    }
    
    public XmlOptions setSaveAggressiveNamespaces() {
        return this.setSaveAggressiveNamespaces(true);
    }
    
    public XmlOptions setSaveAggressiveNamespaces(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_AGGRESSIVE_NAMESPACES, b);
    }
    
    public boolean isSaveAggressiveNamespaces() {
        return this.hasOption(XmlOptionsKeys.SAVE_AGGRESSIVE_NAMESPACES);
    }
    
    public XmlOptions setSaveSyntheticDocumentElement(final QName name) {
        return this.set(XmlOptionsKeys.SAVE_SYNTHETIC_DOCUMENT_ELEMENT, name);
    }
    
    public QName getSaveSyntheticDocumentElement() {
        return (QName)this.get(XmlOptionsKeys.SAVE_SYNTHETIC_DOCUMENT_ELEMENT);
    }
    
    public XmlOptions setUseDefaultNamespace() {
        return this.setUseDefaultNamespace(true);
    }
    
    public XmlOptions setUseDefaultNamespace(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_USE_DEFAULT_NAMESPACE, b);
    }
    
    public boolean isUseDefaultNamespace() {
        return this.hasOption(XmlOptionsKeys.SAVE_USE_DEFAULT_NAMESPACE);
    }
    
    public XmlOptions setSaveImplicitNamespaces(final Map<String, String> implicitNamespaces) {
        return this.set(XmlOptionsKeys.SAVE_IMPLICIT_NAMESPACES, implicitNamespaces);
    }
    
    public Map<String, String> getSaveImplicitNamespaces() {
        return (Map)this.get(XmlOptionsKeys.SAVE_IMPLICIT_NAMESPACES);
    }
    
    public XmlOptions setSaveSuggestedPrefixes(final Map<String, String> suggestedPrefixes) {
        return this.set(XmlOptionsKeys.SAVE_SUGGESTED_PREFIXES, suggestedPrefixes);
    }
    
    public Map<String, String> getSaveSuggestedPrefixes() {
        return (Map)this.get(XmlOptionsKeys.SAVE_SUGGESTED_PREFIXES);
    }
    
    public XmlOptions setSaveFilterProcinst(final String filterProcinst) {
        return this.set(XmlOptionsKeys.SAVE_FILTER_PROCINST, filterProcinst);
    }
    
    public String getSaveFilterProcinst() {
        return (String)this.get(XmlOptionsKeys.SAVE_FILTER_PROCINST);
    }
    
    public XmlOptions setSaveSubstituteCharacters(final XmlOptionCharEscapeMap characterReplacementMap) {
        return this.set(XmlOptionsKeys.SAVE_SUBSTITUTE_CHARACTERS, characterReplacementMap);
    }
    
    public XmlOptionCharEscapeMap getSaveSubstituteCharacters() {
        return (XmlOptionCharEscapeMap)this.get(XmlOptionsKeys.SAVE_SUBSTITUTE_CHARACTERS);
    }
    
    public XmlOptions setSaveUseOpenFrag() {
        return this.setSaveUseOpenFrag(true);
    }
    
    public XmlOptions setSaveUseOpenFrag(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_USE_OPEN_FRAGMENT, b);
    }
    
    public boolean isSaveUseOpenFrag() {
        return this.hasOption(XmlOptionsKeys.SAVE_USE_OPEN_FRAGMENT);
    }
    
    public XmlOptions setSaveOuter() {
        return this.setSaveOuter(true);
    }
    
    public XmlOptions setSaveOuter(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_OUTER, b);
    }
    
    public boolean isSaveOuter() {
        return this.hasOption(XmlOptionsKeys.SAVE_OUTER);
    }
    
    public XmlOptions setSaveInner() {
        return this.setSaveInner(true);
    }
    
    public XmlOptions setSaveInner(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_INNER, b);
    }
    
    public boolean isSaveInner() {
        return this.hasOption(XmlOptionsKeys.SAVE_INNER);
    }
    
    public XmlOptions setSaveNoXmlDecl() {
        return this.setSaveNoXmlDecl(true);
    }
    
    public XmlOptions setSaveNoXmlDecl(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_NO_XML_DECL, b);
    }
    
    public boolean isSaveNoXmlDecl() {
        return this.hasOption(XmlOptionsKeys.SAVE_NO_XML_DECL);
    }
    
    public XmlOptions setSaveCDataLengthThreshold(final int cdataLengthThreshold) {
        return this.set(XmlOptionsKeys.SAVE_CDATA_LENGTH_THRESHOLD, cdataLengthThreshold);
    }
    
    public Integer getSaveCDataLengthThreshold() {
        return (Integer)this.get(XmlOptionsKeys.SAVE_CDATA_LENGTH_THRESHOLD);
    }
    
    public XmlOptions setSaveCDataEntityCountThreshold(final int cdataEntityCountThreshold) {
        return this.set(XmlOptionsKeys.SAVE_CDATA_ENTITY_COUNT_THRESHOLD, cdataEntityCountThreshold);
    }
    
    public Integer getSaveCDataEntityCountThreshold() {
        return (Integer)this.get(XmlOptionsKeys.SAVE_CDATA_ENTITY_COUNT_THRESHOLD);
    }
    
    public XmlOptions setUseCDataBookmarks() {
        return this.set(XmlOptionsKeys.LOAD_SAVE_CDATA_BOOKMARKS);
    }
    
    public boolean isUseCDataBookmarks() {
        return this.hasOption(XmlOptionsKeys.LOAD_SAVE_CDATA_BOOKMARKS);
    }
    
    public XmlOptions setSaveSaxNoNSDeclsInAttributes() {
        return this.setSaveSaxNoNSDeclsInAttributes(true);
    }
    
    public XmlOptions setSaveSaxNoNSDeclsInAttributes(final boolean b) {
        return this.set(XmlOptionsKeys.SAVE_SAX_NO_NSDECLS_IN_ATTRIBUTES, b);
    }
    
    public boolean isSaveSaxNoNSDeclsInAttributes() {
        return this.hasOption(XmlOptionsKeys.SAVE_SAX_NO_NSDECLS_IN_ATTRIBUTES);
    }
    
    public XmlOptions setLoadReplaceDocumentElement(final QName replacement) {
        return this.set(XmlOptionsKeys.LOAD_REPLACE_DOCUMENT_ELEMENT, replacement);
    }
    
    public QName getLoadReplaceDocumentElement() {
        return (QName)this.get(XmlOptionsKeys.LOAD_REPLACE_DOCUMENT_ELEMENT);
    }
    
    public XmlOptions setLoadStripWhitespace() {
        return this.setLoadStripWhitespace(true);
    }
    
    public XmlOptions setLoadStripWhitespace(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_STRIP_WHITESPACE, b);
    }
    
    public boolean isSetLoadStripWhitespace() {
        return this.hasOption(XmlOptionsKeys.LOAD_STRIP_WHITESPACE);
    }
    
    public XmlOptions setLoadStripComments() {
        return this.setLoadStripComments(true);
    }
    
    public XmlOptions setLoadStripComments(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_STRIP_COMMENTS, b);
    }
    
    public boolean isLoadStripComments() {
        return this.hasOption(XmlOptionsKeys.LOAD_STRIP_COMMENTS);
    }
    
    public XmlOptions setLoadStripProcinsts() {
        return this.setLoadStripProcinsts(true);
    }
    
    public XmlOptions setLoadStripProcinsts(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_STRIP_PROCINSTS, b);
    }
    
    public boolean isLoadStripProcinsts() {
        return this.hasOption(XmlOptionsKeys.LOAD_STRIP_PROCINSTS);
    }
    
    public XmlOptions setLoadLineNumbers() {
        return this.setLoadLineNumbers(true);
    }
    
    public XmlOptions setLoadLineNumbers(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_LINE_NUMBERS, b);
    }
    
    public boolean isLoadLineNumbers() {
        return this.hasOption(XmlOptionsKeys.LOAD_LINE_NUMBERS);
    }
    
    public XmlOptions setLoadLineNumbersEndElement() {
        return this.setLoadLineNumbersEndElement(true);
    }
    
    public XmlOptions setLoadLineNumbersEndElement(final boolean b) {
        this.setLoadLineNumbers(true);
        return this.set(XmlOptionsKeys.LOAD_LINE_NUMBERS_END_ELEMENT, b);
    }
    
    public boolean isLoadLineNumbersEndElement() {
        return this.hasOption(XmlOptionsKeys.LOAD_LINE_NUMBERS_END_ELEMENT);
    }
    
    public XmlOptions setLoadSubstituteNamespaces(final Map<String, String> substNamespaces) {
        return this.set(XmlOptionsKeys.LOAD_SUBSTITUTE_NAMESPACES, substNamespaces);
    }
    
    public Map<String, String> getLoadSubstituteNamespaces() {
        return (Map)this.get(XmlOptionsKeys.LOAD_SUBSTITUTE_NAMESPACES);
    }
    
    public XmlOptions setLoadTrimTextBuffer() {
        return this.setLoadTrimTextBuffer(true);
    }
    
    public XmlOptions setLoadTrimTextBuffer(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_TRIM_TEXT_BUFFER, b);
    }
    
    public boolean isLoadTrimTextBuffer() {
        return this.hasOption(XmlOptionsKeys.LOAD_TRIM_TEXT_BUFFER);
    }
    
    public XmlOptions setLoadAdditionalNamespaces(final Map<String, String> nses) {
        return this.set(XmlOptionsKeys.LOAD_ADDITIONAL_NAMESPACES, nses);
    }
    
    public Map<String, String> getLoadAdditionalNamespaces() {
        return (Map)this.get(XmlOptionsKeys.LOAD_ADDITIONAL_NAMESPACES);
    }
    
    public XmlOptions setLoadMessageDigest() {
        return this.setLoadMessageDigest(true);
    }
    
    public XmlOptions setLoadMessageDigest(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_MESSAGE_DIGEST, b);
    }
    
    public boolean isLoadMessageDigest() {
        return this.hasOption(XmlOptionsKeys.LOAD_MESSAGE_DIGEST);
    }
    
    public XmlOptions setLoadUseDefaultResolver() {
        return this.setLoadUseDefaultResolver(true);
    }
    
    public XmlOptions setLoadUseDefaultResolver(final boolean b) {
        return this.set(XmlOptionsKeys.LOAD_USE_DEFAULT_RESOLVER, b);
    }
    
    public boolean isLoadUseDefaultResolver() {
        return this.hasOption(XmlOptionsKeys.LOAD_USE_DEFAULT_RESOLVER);
    }
    
    public XmlOptions setLoadUseXMLReader(final XMLReader xmlReader) {
        return this.set(XmlOptionsKeys.LOAD_USE_XMLREADER, xmlReader);
    }
    
    public XMLReader getLoadUseXMLReader() {
        return (XMLReader)this.get(XmlOptionsKeys.LOAD_USE_XMLREADER);
    }
    
    public XmlOptions setXqueryCurrentNodeVar(final String varName) {
        return this.set(XmlOptionsKeys.XQUERY_CURRENT_NODE_VAR, varName);
    }
    
    public String getXqueryCurrentNodeVar() {
        return (String)this.get(XmlOptionsKeys.XQUERY_CURRENT_NODE_VAR);
    }
    
    public XmlOptions setXqueryVariables(final Map<String, Object> varMap) {
        return this.set(XmlOptionsKeys.XQUERY_VARIABLE_MAP, varMap);
    }
    
    public Map<String, Object> getXqueryVariables() {
        return (Map)this.get(XmlOptionsKeys.XQUERY_VARIABLE_MAP);
    }
    
    public XmlOptions setDocumentSourceName(final String documentSourceName) {
        return this.set(XmlOptionsKeys.DOCUMENT_SOURCE_NAME, documentSourceName);
    }
    
    public String getDocumentSourceName() {
        return (String)this.get(XmlOptionsKeys.DOCUMENT_SOURCE_NAME);
    }
    
    public XmlOptions setCompileSubstituteNames(final Map<QName, QName> nameMap) {
        return this.set(XmlOptionsKeys.COMPILE_SUBSTITUTE_NAMES, nameMap);
    }
    
    public Map<QName, QName> getCompileSubstituteNames() {
        return (Map)this.get(XmlOptionsKeys.COMPILE_SUBSTITUTE_NAMES);
    }
    
    public XmlOptions setCompileNoValidation() {
        return this.set(XmlOptionsKeys.COMPILE_NO_VALIDATION);
    }
    
    public boolean isCompileNoValidation() {
        return this.hasOption(XmlOptionsKeys.COMPILE_NO_VALIDATION);
    }
    
    public XmlOptions setCompileNoUpaRule() {
        return this.setCompileNoUpaRule(true);
    }
    
    public XmlOptions setCompileNoUpaRule(final boolean b) {
        return this.set(XmlOptionsKeys.COMPILE_NO_UPA_RULE, b);
    }
    
    public boolean isCompileNoUpaRule() {
        return this.hasOption(XmlOptionsKeys.COMPILE_NO_UPA_RULE);
    }
    
    public XmlOptions setCompileNoPvrRule() {
        return this.setCompileNoPvrRule(true);
    }
    
    public XmlOptions setCompileNoPvrRule(final boolean b) {
        return this.set(XmlOptionsKeys.COMPILE_NO_PVR_RULE, b);
    }
    
    public boolean isCompileNoPvrRule() {
        return this.hasOption(XmlOptionsKeys.COMPILE_NO_PVR_RULE);
    }
    
    public XmlOptions setCompileNoAnnotations() {
        return this.setCompileNoAnnotations(true);
    }
    
    public XmlOptions setCompileNoAnnotations(final boolean b) {
        return this.set(XmlOptionsKeys.COMPILE_NO_ANNOTATIONS, b);
    }
    
    public boolean isCompileNoAnnotations() {
        return this.hasOption(XmlOptionsKeys.COMPILE_NO_ANNOTATIONS);
    }
    
    public XmlOptions setCompileDownloadUrls() {
        return this.setCompileDownloadUrls(true);
    }
    
    public XmlOptions setCompileDownloadUrls(final boolean b) {
        return this.set(XmlOptionsKeys.COMPILE_DOWNLOAD_URLS, b);
    }
    
    public boolean isCompileDownloadUrls() {
        return this.hasOption(XmlOptionsKeys.COMPILE_DOWNLOAD_URLS);
    }
    
    public XmlOptions setCompileMdefNamespaces(final Set<String> mdefNamespaces) {
        return this.set(XmlOptionsKeys.COMPILE_MDEF_NAMESPACES, mdefNamespaces);
    }
    
    public Set<String> getCompileMdefNamespaces() {
        return (Set)this.get(XmlOptionsKeys.COMPILE_MDEF_NAMESPACES);
    }
    
    public XmlOptions setCompilePartialTypesystem() {
        return this.setCompilePartialTypesystem(true);
    }
    
    public XmlOptions setCompilePartialTypesystem(final boolean compilePartialTypesystem) {
        return this.set(XmlOptionsKeys.COMPILE_PARTIAL_TYPESYSTEM, compilePartialTypesystem);
    }
    
    public boolean isCompilePartialTypesystem() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.COMPILE_PARTIAL_TYPESYSTEM);
        return flag != null && flag;
    }
    
    public XmlOptions setValidateOnSet() {
        return this.setValidateOnSet(true);
    }
    
    public XmlOptions setValidateOnSet(final boolean b) {
        return this.set(XmlOptionsKeys.VALIDATE_ON_SET, b);
    }
    
    public boolean isValidateOnSet() {
        return this.hasOption(XmlOptionsKeys.VALIDATE_ON_SET);
    }
    
    public XmlOptions setValidateTreatLaxAsSkip() {
        return this.setValidateTreatLaxAsSkip(true);
    }
    
    public XmlOptions setValidateTreatLaxAsSkip(final boolean b) {
        return this.set(XmlOptionsKeys.VALIDATE_TREAT_LAX_AS_SKIP, b);
    }
    
    public boolean isValidateTreatLaxAsSkip() {
        return this.hasOption(XmlOptionsKeys.VALIDATE_TREAT_LAX_AS_SKIP);
    }
    
    public XmlOptions setValidateStrict() {
        return this.setValidateStrict(true);
    }
    
    public XmlOptions setValidateStrict(final boolean b) {
        return this.set(XmlOptionsKeys.VALIDATE_STRICT, b);
    }
    
    public boolean isValidateStrict() {
        return this.hasOption(XmlOptionsKeys.VALIDATE_STRICT);
    }
    
    public XmlOptions setValidateTextOnly() {
        return this.setValidateTextOnly(true);
    }
    
    public XmlOptions setValidateTextOnly(final boolean b) {
        return this.set(XmlOptionsKeys.VALIDATE_TEXT_ONLY, b);
    }
    
    public boolean isValidateTextOnly() {
        return this.hasOption(XmlOptionsKeys.VALIDATE_TEXT_ONLY);
    }
    
    public XmlOptions setUnsynchronized() {
        return this.setUnsynchronized(true);
    }
    
    public XmlOptions setUnsynchronized(final boolean b) {
        return this.set(XmlOptionsKeys.UNSYNCHRONIZED, b);
    }
    
    public boolean isUnsynchronized() {
        return this.hasOption(XmlOptionsKeys.UNSYNCHRONIZED);
    }
    
    public XmlOptions setEntityResolver(final EntityResolver resolver) {
        return this.set(XmlOptionsKeys.ENTITY_RESOLVER, resolver);
    }
    
    public EntityResolver getEntityResolver() {
        return (EntityResolver)this.get(XmlOptionsKeys.ENTITY_RESOLVER);
    }
    
    public XmlOptions setBaseURI(final URI baseURI) {
        return this.set(XmlOptionsKeys.BASE_URI, baseURI);
    }
    
    public URI getBaseURI() {
        return (URI)this.get(XmlOptionsKeys.BASE_URI);
    }
    
    public XmlOptions setSchemaCodePrinter(final SchemaCodePrinter printer) {
        return this.set(XmlOptionsKeys.SCHEMA_CODE_PRINTER, printer);
    }
    
    public SchemaCodePrinter getSchemaCodePrinter() {
        return (SchemaCodePrinter)this.get(XmlOptionsKeys.SCHEMA_CODE_PRINTER);
    }
    
    public XmlOptions setCopyUseNewSynchronizationDomain(final boolean useNewSyncDomain) {
        return this.set(XmlOptionsKeys.COPY_USE_NEW_SYNC_DOMAIN, useNewSyncDomain);
    }
    
    public boolean isCopyUseNewSynchronizationDomain() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.COPY_USE_NEW_SYNC_DOMAIN);
        return flag != null && flag;
    }
    
    public XmlOptions setUseSameLocale(final Object localeOrXmlTokenSource) {
        return this.set(XmlOptionsKeys.USE_SAME_LOCALE, localeOrXmlTokenSource);
    }
    
    public Object getUseSameLocale() {
        return this.get(XmlOptionsKeys.USE_SAME_LOCALE);
    }
    
    public XmlOptions setLoadEntityBytesLimit(final int entityBytesLimit) {
        return this.set(XmlOptionsKeys.LOAD_ENTITY_BYTES_LIMIT, entityBytesLimit);
    }
    
    public Integer getLoadEntityBytesLimit() {
        return (Integer)this.get(XmlOptionsKeys.LOAD_ENTITY_BYTES_LIMIT);
    }
    
    public XmlOptions setEntityExpansionLimit(final int entityExpansionLimit) {
        return this.set(XmlOptionsKeys.ENTITY_EXPANSION_LIMIT, entityExpansionLimit);
    }
    
    public int getEntityExpansionLimit() {
        final Integer limit = (Integer)this.get(XmlOptionsKeys.ENTITY_EXPANSION_LIMIT);
        return (limit == null) ? 2048 : limit;
    }
    
    public XmlOptions setLoadDTDGrammar(final boolean loadDTDGrammar) {
        return this.set(XmlOptionsKeys.LOAD_DTD_GRAMMAR, loadDTDGrammar);
    }
    
    public boolean isLoadDTDGrammar() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.LOAD_DTD_GRAMMAR);
        return flag != null && flag;
    }
    
    public XmlOptions setLoadExternalDTD(final boolean loadExternalDTD) {
        return this.set(XmlOptionsKeys.LOAD_EXTERNAL_DTD, loadExternalDTD);
    }
    
    public boolean isLoadExternalDTD() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.LOAD_EXTERNAL_DTD);
        return flag != null && flag;
    }
    
    public XmlOptions setSaveOptimizeForSpeed(final boolean saveOptimizeForSpeed) {
        return this.set(XmlOptionsKeys.SAVE_OPTIMIZE_FOR_SPEED, saveOptimizeForSpeed);
    }
    
    public boolean isSaveOptimizeForSpeed() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.SAVE_OPTIMIZE_FOR_SPEED);
        return flag != null && flag;
    }
    
    public XmlOptions setSaaj(final Saaj saaj) {
        return this.set(XmlOptionsKeys.SAAJ_IMPL, saaj);
    }
    
    public Saaj getSaaj() {
        return (Saaj)this.get(XmlOptionsKeys.SAAJ_IMPL);
    }
    
    public XmlOptions setLoadUseLocaleCharUtil(final boolean useCharUtil) {
        return this.set(XmlOptionsKeys.LOAD_USE_LOCALE_CHAR_UTIL, useCharUtil);
    }
    
    public boolean isLoadUseLocaleCharUtil() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.LOAD_USE_LOCALE_CHAR_UTIL);
        return flag != null && flag;
    }
    
    public XmlOptions setXPathUseSaxon() {
        return this.setXPathUseSaxon(true);
    }
    
    public XmlOptions setXPathUseSaxon(final boolean xpathUseSaxon) {
        return this.set(XmlOptionsKeys.XPATH_USE_SAXON, xpathUseSaxon);
    }
    
    public boolean isXPathUseSaxon() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.XPATH_USE_SAXON);
        return flag != null && flag;
    }
    
    public XmlOptions setXPathUseXmlBeans() {
        return this.setXPathUseSaxon(true);
    }
    
    public XmlOptions setXPathUseXmlBeans(final boolean xpathUseXmlBeans) {
        return this.set(XmlOptionsKeys.XPATH_USE_XMLBEANS, xpathUseXmlBeans);
    }
    
    public boolean isXPathUseXmlBeans() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.XPATH_USE_XMLBEANS);
        return flag != null && flag;
    }
    
    public XmlOptions setAttributeValidationCompatMode(final boolean attributeValidationCompatMode) {
        return this.set(XmlOptionsKeys.ATTTRIBUTE_VALIDATION_COMPAT_MODE, attributeValidationCompatMode);
    }
    
    public boolean isAttributeValidationCompatMode() {
        final Boolean flag = (Boolean)this.get(XmlOptionsKeys.ATTTRIBUTE_VALIDATION_COMPAT_MODE);
        return flag != null && flag;
    }
    
    public static XmlOptions maskNull(final XmlOptions o) {
        return (o == null) ? XmlOptions.EMPTY_OPTIONS : o;
    }
    
    private XmlOptions set(final XmlOptionsKeys option) {
        return this.set(option, true);
    }
    
    private XmlOptions set(final XmlOptionsKeys option, final Object value) {
        this._map.put(option, value);
        return this;
    }
    
    private XmlOptions set(final XmlOptionsKeys option, final int value) {
        return this.set(option, (Object)value);
    }
    
    private XmlOptions set(final XmlOptionsKeys option, final boolean value) {
        if (value) {
            this.set(option, Boolean.TRUE);
        }
        else {
            this.remove(option);
        }
        return this;
    }
    
    public boolean hasOption(final XmlOptionsKeys option) {
        return this._map.containsKey(option);
    }
    
    public Object get(final XmlOptionsKeys option) {
        return this._map.get(option);
    }
    
    public void remove(final XmlOptionsKeys option) {
        this._map.remove(option);
    }
    
    static {
        EMPTY_OPTIONS = new XmlOptions();
        XmlOptions.EMPTY_OPTIONS._map = Collections.unmodifiableMap((Map<? extends XmlOptionsKeys, ?>)XmlOptions.EMPTY_OPTIONS._map);
    }
    
    public enum XmlOptionsKeys
    {
        SAVE_NAMESPACES_FIRST, 
        SAVE_SYNTHETIC_DOCUMENT_ELEMENT, 
        SAVE_PRETTY_PRINT, 
        SAVE_PRETTY_PRINT_INDENT, 
        SAVE_PRETTY_PRINT_OFFSET, 
        SAVE_AGGRESSIVE_NAMESPACES, 
        SAVE_USE_DEFAULT_NAMESPACE, 
        SAVE_IMPLICIT_NAMESPACES, 
        SAVE_SUGGESTED_PREFIXES, 
        SAVE_FILTER_PROCINST, 
        SAVE_USE_OPEN_FRAGMENT, 
        SAVE_OUTER, 
        SAVE_INNER, 
        SAVE_NO_XML_DECL, 
        SAVE_SUBSTITUTE_CHARACTERS, 
        SAVE_OPTIMIZE_FOR_SPEED, 
        SAVE_CDATA_LENGTH_THRESHOLD, 
        SAVE_CDATA_ENTITY_COUNT_THRESHOLD, 
        SAVE_SAX_NO_NSDECLS_IN_ATTRIBUTES, 
        LOAD_REPLACE_DOCUMENT_ELEMENT, 
        LOAD_STRIP_WHITESPACE, 
        LOAD_STRIP_COMMENTS, 
        LOAD_STRIP_PROCINSTS, 
        LOAD_LINE_NUMBERS, 
        LOAD_LINE_NUMBERS_END_ELEMENT, 
        LOAD_SAVE_CDATA_BOOKMARKS, 
        LOAD_SUBSTITUTE_NAMESPACES, 
        LOAD_TRIM_TEXT_BUFFER, 
        LOAD_ADDITIONAL_NAMESPACES, 
        LOAD_MESSAGE_DIGEST, 
        LOAD_USE_DEFAULT_RESOLVER, 
        LOAD_USE_XMLREADER, 
        XQUERY_CURRENT_NODE_VAR, 
        XQUERY_VARIABLE_MAP, 
        CHARACTER_ENCODING, 
        ERROR_LISTENER, 
        DOCUMENT_TYPE, 
        DOCUMENT_SOURCE_NAME, 
        COMPILE_SUBSTITUTE_NAMES, 
        COMPILE_NO_VALIDATION, 
        COMPILE_NO_UPA_RULE, 
        COMPILE_NO_PVR_RULE, 
        COMPILE_NO_ANNOTATIONS, 
        COMPILE_DOWNLOAD_URLS, 
        COMPILE_MDEF_NAMESPACES, 
        COMPILE_PARTIAL_TYPESYSTEM, 
        VALIDATE_ON_SET, 
        VALIDATE_TREAT_LAX_AS_SKIP, 
        VALIDATE_STRICT, 
        VALIDATE_TEXT_ONLY, 
        UNSYNCHRONIZED, 
        ENTITY_RESOLVER, 
        BASE_URI, 
        SCHEMA_CODE_PRINTER, 
        GENERATE_JAVA_VERSION, 
        USE_SAME_LOCALE, 
        COPY_USE_NEW_SYNC_DOMAIN, 
        LOAD_ENTITY_BYTES_LIMIT, 
        ENTITY_EXPANSION_LIMIT, 
        LOAD_DTD_GRAMMAR, 
        LOAD_EXTERNAL_DTD, 
        SAAJ_IMPL, 
        LOAD_USE_LOCALE_CHAR_UTIL, 
        XPATH_USE_SAXON, 
        XPATH_USE_XMLBEANS, 
        ATTTRIBUTE_VALIDATION_COMPAT_MODE;
    }
}
