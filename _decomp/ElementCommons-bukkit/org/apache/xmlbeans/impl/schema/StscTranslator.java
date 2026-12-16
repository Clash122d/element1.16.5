// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

import java.util.Collections;
import org.apache.xmlbeans.SchemaBookmark;
import org.apache.xmlbeans.impl.values.XmlPositiveIntegerImpl;
import org.apache.xmlbeans.XmlPositiveInteger;
import org.apache.xmlbeans.impl.values.XmlNonNegativeIntegerImpl;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import java.util.Map;
import org.apache.xmlbeans.impl.xb.xsdschema.FieldDocument;
import org.apache.xmlbeans.impl.xpath.XPath;
import java.util.HashMap;
import org.apache.xmlbeans.impl.xb.xsdschema.KeyrefDocument;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.impl.xb.xsdschema.Keybase;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.soap.SOAPArrayType;
import org.apache.xmlbeans.impl.values.NamespaceContext;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.QNameSetSpecification;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.QNameSetBuilder;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalElement;
import org.apache.xmlbeans.impl.xb.xsdschema.Element;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.impl.xb.xsdschema.FormChoice;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.xb.xsdschema.SimpleType;
import org.apache.xmlbeans.SchemaAnnotation;
import org.apache.xmlbeans.impl.common.XMLChar;
import org.apache.xmlbeans.impl.xb.xsdschema.AnnotationDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelAttribute;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelElement;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedAttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.NamedGroup;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelSimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.TopLevelComplexType;
import org.apache.xmlbeans.impl.xb.xsdschema.Annotated;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument;
import java.util.ArrayList;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import javax.xml.namespace.QName;

public class StscTranslator
{
    private static final QName WSDL_ARRAYTYPE_NAME;
    private static final String FORM_QUALIFIED = "qualified";
    public static final RegularExpression XPATH_REGEXP;
    
    public static void addAllDefinitions(final StscImporter.SchemaToProcess[] schemasAndChameleons) {
        final List<RedefinitionHolder> redefinitions = new ArrayList<RedefinitionHolder>();
        for (final StscImporter.SchemaToProcess schemasAndChameleon : schemasAndChameleons) {
            final List<StscImporter.SchemaToProcess> redefines = schemasAndChameleon.getRedefines();
            if (redefines != null) {
                final List<RedefineDocument.Redefine> redefineObjects = schemasAndChameleon.getRedefineObjects();
                final Iterator<StscImporter.SchemaToProcess> it = redefines.iterator();
                final Iterator<RedefineDocument.Redefine> ito = redefineObjects.iterator();
                while (it.hasNext()) {
                    assert ito.hasNext() : "The array of redefines and redefine objects have to have the same length";
                    redefinitions.add(new RedefinitionHolder(it.next(), ito.next()));
                }
            }
        }
        final RedefinitionMaster globalRedefinitions = new RedefinitionMaster(redefinitions.toArray(new RedefinitionHolder[0]));
        final StscState state = StscState.get();
        for (final StscImporter.SchemaToProcess schemasAndChameleon2 : schemasAndChameleons) {
            final SchemaDocument.Schema schema = schemasAndChameleon2.getSchema();
            final String givenTargetNamespace = schemasAndChameleon2.getChameleonNamespace();
            if (schema.sizeOfNotationArray() > 0) {
                state.warning("Schema <notation> is not yet supported for this release.", 51, schema.getNotationArray(0));
            }
            String targetNamespace = schema.getTargetNamespace();
            boolean chameleon = false;
            if (givenTargetNamespace != null && targetNamespace == null) {
                targetNamespace = givenTargetNamespace;
                chameleon = true;
            }
            if (targetNamespace == null) {
                targetNamespace = "";
            }
            if (targetNamespace.length() > 0 || !isEmptySchema(schema)) {
                state.registerContribution(targetNamespace, schema.documentProperties().getSourceName());
                state.addNewContainer(targetNamespace);
            }
            final List<Annotated> redefChain = new ArrayList<Annotated>();
            final TopLevelComplexType[] complexTypeArray;
            final TopLevelComplexType[] complexTypes = complexTypeArray = schema.getComplexTypeArray();
            for (TopLevelComplexType type : complexTypeArray) {
                final TopLevelComplexType complexType = type;
                final RedefinitionHolder[] complexTypeRedefinitions;
                final RedefinitionHolder[] rhArray = complexTypeRedefinitions = globalRedefinitions.getComplexTypeRedefinitions(type.getName(), schemasAndChameleon2);
                for (final RedefinitionHolder redefinitionHolder : complexTypeRedefinitions) {
                    if (redefinitionHolder != null) {
                        final TopLevelComplexType redef = redefinitionHolder.redefineComplexType(type.getName());
                        assert redef != null;
                        redefChain.add(type);
                        type = redef;
                    }
                }
                SchemaTypeImpl t = translateGlobalComplexType(type, targetNamespace, chameleon, redefChain.size() > 0);
                state.addGlobalType(t, null);
                for (int k = redefChain.size() - 1; k >= 0; --k) {
                    final TopLevelComplexType redef = redefChain.remove(k);
                    final SchemaTypeImpl r = translateGlobalComplexType(redef, targetNamespace, chameleon, k > 0);
                    state.addGlobalType(r, t);
                    t = r;
                }
            }
            final TopLevelSimpleType[] simpleTypeArray;
            final TopLevelSimpleType[] simpleTypes = simpleTypeArray = schema.getSimpleTypeArray();
            for (TopLevelSimpleType type2 : simpleTypeArray) {
                final TopLevelSimpleType simpleType = type2;
                final RedefinitionHolder[] simpleTypeRedefinitions;
                final RedefinitionHolder[] rhArray2 = simpleTypeRedefinitions = globalRedefinitions.getSimpleTypeRedefinitions(type2.getName(), schemasAndChameleon2);
                for (final RedefinitionHolder redefinitionHolder2 : simpleTypeRedefinitions) {
                    if (redefinitionHolder2 != null) {
                        final TopLevelSimpleType redef2 = redefinitionHolder2.redefineSimpleType(type2.getName());
                        assert redef2 != null;
                        redefChain.add(type2);
                        type2 = redef2;
                    }
                }
                SchemaTypeImpl t2 = translateGlobalSimpleType(type2, targetNamespace, chameleon, redefChain.size() > 0);
                state.addGlobalType(t2, null);
                for (int i = redefChain.size() - 1; i >= 0; --i) {
                    final TopLevelSimpleType redef2 = redefChain.remove(i);
                    final SchemaTypeImpl r2 = translateGlobalSimpleType(redef2, targetNamespace, chameleon, i > 0);
                    state.addGlobalType(r2, t2);
                    t2 = r2;
                }
            }
            final TopLevelElement[] elementArray;
            final TopLevelElement[] elements = elementArray = schema.getElementArray();
            for (final TopLevelElement element : elementArray) {
                state.addDocumentType(translateDocumentType(element, targetNamespace, chameleon), QNameHelper.forLNS(element.getName(), targetNamespace));
            }
            final TopLevelAttribute[] attributeArray;
            final TopLevelAttribute[] attributes = attributeArray = schema.getAttributeArray();
            for (final TopLevelAttribute attribute : attributeArray) {
                state.addAttributeType(translateAttributeType(attribute, targetNamespace, chameleon), QNameHelper.forLNS(attribute.getName(), targetNamespace));
            }
            final NamedGroup[] groupArray;
            final NamedGroup[] modelgroups = groupArray = schema.getGroupArray();
            for (NamedGroup group : groupArray) {
                final RedefinitionHolder[] modelGroupRedefinitions;
                final RedefinitionHolder[] rhArray3 = modelGroupRedefinitions = globalRedefinitions.getModelGroupRedefinitions(group.getName(), schemasAndChameleon2);
                for (final RedefinitionHolder redefinitionHolder3 : modelGroupRedefinitions) {
                    if (redefinitionHolder3 != null) {
                        final NamedGroup redef3 = redefinitionHolder3.redefineModelGroup(group.getName());
                        assert redef3 != null;
                        redefChain.add(group);
                        group = redef3;
                    }
                }
                SchemaModelGroupImpl g = translateModelGroup(group, targetNamespace, chameleon, redefChain.size() > 0);
                state.addModelGroup(g, null);
                for (int j = redefChain.size() - 1; j >= 0; --j) {
                    final NamedGroup redef3 = redefChain.remove(j);
                    final SchemaModelGroupImpl r3 = translateModelGroup(redef3, targetNamespace, chameleon, j > 0);
                    state.addModelGroup(r3, g);
                    g = r3;
                }
            }
            final NamedAttributeGroup[] attributeGroupArray;
            final NamedAttributeGroup[] attrgroups = attributeGroupArray = schema.getAttributeGroupArray();
            for (NamedAttributeGroup group2 : attributeGroupArray) {
                final RedefinitionHolder[] attributeGroupRedefinitions;
                final RedefinitionHolder[] rhArray4 = attributeGroupRedefinitions = globalRedefinitions.getAttributeGroupRedefinitions(group2.getName(), schemasAndChameleon2);
                for (final RedefinitionHolder redefinitionHolder4 : attributeGroupRedefinitions) {
                    if (redefinitionHolder4 != null) {
                        final NamedAttributeGroup redef4 = redefinitionHolder4.redefineAttributeGroup(group2.getName());
                        assert redef4 != null;
                        redefChain.add(group2);
                        group2 = redef4;
                    }
                }
                SchemaAttributeGroupImpl g2 = translateAttributeGroup(group2, targetNamespace, chameleon, redefChain.size() > 0);
                state.addAttributeGroup(g2, null);
                for (int l = redefChain.size() - 1; l >= 0; --l) {
                    final NamedAttributeGroup redef4 = redefChain.remove(l);
                    final SchemaAttributeGroupImpl r4 = translateAttributeGroup(redef4, targetNamespace, chameleon, l > 0);
                    state.addAttributeGroup(r4, g2);
                    g2 = r4;
                }
            }
            final AnnotationDocument.Annotation[] annotationArray;
            final AnnotationDocument.Annotation[] annotations = annotationArray = schema.getAnnotationArray();
            for (final AnnotationDocument.Annotation annotation : annotationArray) {
                state.addAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), schema, annotation), targetNamespace);
            }
        }
        for (final Object redefinition : redefinitions) {
            ((RedefinitionHolder)redefinition).complainAboutMissingDefinitions();
        }
    }
    
    private static String findFilename(final XmlObject xobj) {
        return StscState.get().sourceNameForUri(xobj.documentProperties().getSourceName());
    }
    
    private static SchemaTypeImpl translateDocumentType(final TopLevelElement xsdType, final String targetNamespace, final boolean chameleon) {
        final SchemaTypeImpl sType = new SchemaTypeImpl(StscState.get().getContainer(targetNamespace));
        sType.setDocumentType(true);
        sType.setParseContext(xsdType, targetNamespace, chameleon, null, null, false);
        sType.setFilename(findFilename(xsdType));
        return sType;
    }
    
    private static SchemaTypeImpl translateAttributeType(final TopLevelAttribute xsdType, final String targetNamespace, final boolean chameleon) {
        final SchemaTypeImpl sType = new SchemaTypeImpl(StscState.get().getContainer(targetNamespace));
        sType.setAttributeType(true);
        sType.setParseContext(xsdType, targetNamespace, chameleon, null, null, false);
        sType.setFilename(findFilename(xsdType));
        return sType;
    }
    
    private static SchemaTypeImpl translateGlobalComplexType(final TopLevelComplexType xsdType, final String targetNamespace, final boolean chameleon, final boolean redefinition) {
        final StscState state = StscState.get();
        final String localname = xsdType.getName();
        if (localname == null) {
            state.error("missing-name", new Object[] { "global type" }, xsdType);
            return null;
        }
        if (!XMLChar.isValidNCName(localname)) {
            state.error("invalid-value", new Object[] { localname, "name" }, xsdType.xgetName());
        }
        final QName name = QNameHelper.forLNS(localname, targetNamespace);
        if (isReservedTypeName(name)) {
            state.warning("reserved-type-name", new Object[] { QNameHelper.pretty(name) }, xsdType);
            return null;
        }
        final SchemaTypeImpl sType = new SchemaTypeImpl(state.getContainer(targetNamespace));
        sType.setParseContext(xsdType, targetNamespace, chameleon, null, null, redefinition);
        sType.setFilename(findFilename(xsdType));
        sType.setName(QNameHelper.forLNS(localname, targetNamespace));
        sType.setAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), xsdType));
        sType.setUserData(getUserData(xsdType));
        return sType;
    }
    
    private static SchemaTypeImpl translateGlobalSimpleType(final TopLevelSimpleType xsdType, final String targetNamespace, final boolean chameleon, final boolean redefinition) {
        final StscState state = StscState.get();
        final String localname = xsdType.getName();
        if (localname == null) {
            state.error("missing-name", new Object[] { "global type" }, xsdType);
            return null;
        }
        if (!XMLChar.isValidNCName(localname)) {
            state.error("invalid-value", new Object[] { localname, "name" }, xsdType.xgetName());
        }
        final QName name = QNameHelper.forLNS(localname, targetNamespace);
        if (isReservedTypeName(name)) {
            state.warning("reserved-type-name", new Object[] { QNameHelper.pretty(name) }, xsdType);
            return null;
        }
        final SchemaTypeImpl sType = new SchemaTypeImpl(state.getContainer(targetNamespace));
        sType.setSimpleType(true);
        sType.setParseContext(xsdType, targetNamespace, chameleon, null, null, redefinition);
        sType.setFilename(findFilename(xsdType));
        sType.setName(name);
        sType.setAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), xsdType));
        sType.setUserData(getUserData(xsdType));
        return sType;
    }
    
    static SchemaTypeImpl translateAnonymousSimpleType(final SimpleType typedef, final String targetNamespace, final boolean chameleon, final String elemFormDefault, final String attFormDefault, final List<SchemaType> anonymousTypes, final SchemaType outerType) {
        final StscState state = StscState.get();
        final SchemaTypeImpl sType = new SchemaTypeImpl(state.getContainer(targetNamespace));
        sType.setSimpleType(true);
        sType.setParseContext(typedef, targetNamespace, chameleon, elemFormDefault, attFormDefault, false);
        sType.setOuterSchemaTypeRef(outerType.getRef());
        sType.setAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), typedef));
        sType.setUserData(getUserData(typedef));
        anonymousTypes.add(sType);
        return sType;
    }
    
    static FormChoice findElementFormDefault(final XmlObject obj) {
        final XmlCursor cur = obj.newCursor();
        while (cur.getObject().schemaType() != SchemaDocument.Schema.type) {
            if (!cur.toParent()) {
                return null;
            }
        }
        return ((SchemaDocument.Schema)cur.getObject()).xgetElementFormDefault();
    }
    
    public static boolean uriMatch(final String s1, final String s2) {
        if (s1 == null) {
            return s2 == null || s2.equals("");
        }
        if (s2 == null) {
            return s1.equals("");
        }
        return s1.equals(s2);
    }
    
    public static void copyGlobalElementToLocalElement(final SchemaGlobalElement referenced, final SchemaLocalElementImpl target) {
        target.setNameAndTypeRef(referenced.getName(), referenced.getType().getRef());
        target.setNillable(referenced.isNillable());
        target.setDefault(referenced.getDefaultText(), referenced.isFixed(), ((SchemaGlobalElementImpl)referenced).getParseObject());
        target.setIdentityConstraints(((SchemaLocalElementImpl)referenced).getIdentityConstraintRefs());
        target.setBlock(referenced.blockExtension(), referenced.blockRestriction(), referenced.blockSubstitution());
        target.setAbstract(referenced.isAbstract());
        target.setTransitionRules(((SchemaParticle)referenced).acceptedStartNames(), ((SchemaParticle)referenced).isSkippable());
        target.setAnnotation(referenced.getAnnotation());
    }
    
    public static void copyGlobalAttributeToLocalAttribute(final SchemaGlobalAttributeImpl referenced, final SchemaLocalAttributeImpl target) {
        target.init(referenced.getName(), referenced.getTypeRef(), referenced.getUse(), referenced.getDefaultText(), referenced.getParseObject(), referenced._defaultValue, referenced.isFixed(), referenced.getWSDLArrayType(), referenced.getAnnotation(), null);
    }
    
    public static SchemaLocalElementImpl translateElement(final Element xsdElt, final String targetNamespace, final boolean chameleon, final String elemFormDefault, final String attFormDefault, final List<SchemaType> anonymousTypes, final SchemaType outerType) {
        final StscState state = StscState.get();
        SchemaTypeImpl sgHead = null;
        if (xsdElt.isSetSubstitutionGroup()) {
            sgHead = state.findDocumentType(xsdElt.getSubstitutionGroup(), ((SchemaTypeImpl)outerType).getChameleonNamespace(), targetNamespace);
            if (sgHead != null) {
                StscResolver.resolveType(sgHead);
            }
        }
        String name = xsdElt.getName();
        final QName ref = xsdElt.getRef();
        if (ref != null && name != null) {
            state.error("src-element.2.1a", new Object[] { name }, xsdElt.xgetRef());
            name = null;
        }
        if (ref == null && name == null) {
            state.error("src-element.2.1b", null, xsdElt);
            return null;
        }
        if (name != null && !XMLChar.isValidNCName(name)) {
            state.error("invalid-value", new Object[] { name, "name" }, xsdElt.xgetName());
        }
        if (ref == null) {
            SchemaType sType = null;
            SchemaLocalElementImpl impl;
            QName qname;
            if (xsdElt instanceof LocalElement) {
                impl = new SchemaLocalElementImpl();
                FormChoice form = xsdElt.xgetForm();
                boolean qualified;
                if (form != null) {
                    qualified = form.getStringValue().equals("qualified");
                }
                else if (elemFormDefault != null) {
                    qualified = elemFormDefault.equals("qualified");
                }
                else {
                    form = findElementFormDefault(xsdElt);
                    qualified = (form != null && form.getStringValue().equals("qualified"));
                }
                qname = (qualified ? QNameHelper.forLNS(name, targetNamespace) : QNameHelper.forLN(name));
            }
            else {
                final SchemaGlobalElementImpl gelt = (SchemaGlobalElementImpl)(impl = new SchemaGlobalElementImpl(state.getContainer(targetNamespace)));
                if (sgHead != null) {
                    final SchemaGlobalElementImpl head = state.findGlobalElement(xsdElt.getSubstitutionGroup(), chameleon ? targetNamespace : null, targetNamespace);
                    if (head != null) {
                        gelt.setSubstitutionGroup(head.getRef());
                    }
                }
                qname = QNameHelper.forLNS(name, targetNamespace);
                final SchemaTypeImpl docType = (SchemaTypeImpl)outerType;
                final QName[] sgMembers = docType.getSubstitutionGroupMembers();
                final QNameSetBuilder transitionRules = new QNameSetBuilder();
                transitionRules.add(qname);
                for (final QName sgMember : sgMembers) {
                    gelt.addSubstitutionGroupMember(sgMember);
                    transitionRules.add(sgMember);
                }
                impl.setTransitionRules(QNameSet.forSpecification(transitionRules), false);
                impl.setTransitionNotes(QNameSet.EMPTY, true);
                boolean finalExt = false;
                boolean finalRest = false;
                final Object ds = xsdElt.getFinal();
                if (ds != null) {
                    if (ds instanceof String && ds.equals("#all")) {
                        finalRest = (finalExt = true);
                    }
                    else if (ds instanceof List) {
                        final List<?> dsList = (List<?>)ds;
                        if (dsList.contains("extension")) {
                            finalExt = true;
                        }
                        if (dsList.contains("restriction")) {
                            finalRest = true;
                        }
                    }
                }
                gelt.setFinal(finalExt, finalRest);
                gelt.setAbstract(xsdElt.getAbstract());
                gelt.setFilename(findFilename(xsdElt));
                gelt.setParseContext(xsdElt, targetNamespace, chameleon);
            }
            final SchemaAnnotationImpl ann = SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), xsdElt);
            impl.setAnnotation(ann);
            impl.setUserData(getUserData(xsdElt));
            if (xsdElt.getType() != null) {
                sType = state.findGlobalType(xsdElt.getType(), chameleon ? targetNamespace : null, targetNamespace);
                if (sType == null) {
                    state.notFoundError(xsdElt.getType(), 0, xsdElt.xgetType(), true);
                }
            }
            boolean simpleTypedef = false;
            Annotated typedef = xsdElt.getComplexType();
            if (typedef == null) {
                typedef = xsdElt.getSimpleType();
                simpleTypedef = true;
            }
            if (sType != null && typedef != null) {
                state.error("src-element.3", null, typedef);
                typedef = null;
            }
            if (typedef != null) {
                final Object[] grps = state.getCurrentProcessing();
                final QName[] context = new QName[grps.length];
                for (int i = 0; i < context.length; ++i) {
                    if (grps[i] instanceof SchemaModelGroupImpl) {
                        context[i] = ((SchemaModelGroupImpl)grps[i]).getName();
                    }
                }
                final SchemaType repeat = checkRecursiveGroupReference(context, qname, (SchemaTypeImpl)outerType);
                if (repeat != null) {
                    sType = repeat;
                }
                else {
                    final SchemaTypeImpl sTypeImpl = (SchemaTypeImpl)(sType = new SchemaTypeImpl(state.getContainer(targetNamespace)));
                    sTypeImpl.setContainerField(impl);
                    sTypeImpl.setOuterSchemaTypeRef((outerType == null) ? null : outerType.getRef());
                    sTypeImpl.setGroupReferenceContext(context);
                    anonymousTypes.add(sType);
                    sTypeImpl.setSimpleType(simpleTypedef);
                    sTypeImpl.setParseContext(typedef, targetNamespace, chameleon, elemFormDefault, attFormDefault, false);
                    sTypeImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), typedef));
                    sTypeImpl.setUserData(getUserData(typedef));
                }
            }
            if (sType == null && sgHead != null) {
                final SchemaGlobalElement head2 = state.findGlobalElement(xsdElt.getSubstitutionGroup(), chameleon ? targetNamespace : null, targetNamespace);
                if (head2 != null) {
                    sType = head2.getType();
                }
            }
            if (sType == null) {
                sType = BuiltinSchemaTypeSystem.ST_ANY_TYPE;
            }
            SOAPArrayType wat = null;
            final XmlCursor c = xsdElt.newCursor();
            final String arrayType = c.getAttributeText(StscTranslator.WSDL_ARRAYTYPE_NAME);
            c.dispose();
            if (arrayType != null) {
                try {
                    wat = new SOAPArrayType(arrayType, new NamespaceContext(xsdElt));
                }
                catch (final XmlValueOutOfRangeException e) {
                    state.error("soaparray", new Object[] { arrayType }, xsdElt);
                }
            }
            impl.setWsdlArrayType(wat);
            boolean isFixed = xsdElt.isSetFixed();
            if (xsdElt.isSetDefault() && isFixed) {
                state.error("src-element.1", null, xsdElt.xgetFixed());
                isFixed = false;
            }
            impl.setParticleType(4);
            impl.setNameAndTypeRef(qname, sType.getRef());
            impl.setNillable(xsdElt.getNillable());
            impl.setDefault(isFixed ? xsdElt.getFixed() : xsdElt.getDefault(), isFixed, xsdElt);
            final Object block = xsdElt.getBlock();
            boolean blockExt = false;
            boolean blockRest = false;
            boolean blockSubst = false;
            if (block != null) {
                if (block instanceof String && block.equals("#all")) {
                    blockRest = (blockExt = (blockSubst = true));
                }
                else if (block instanceof List) {
                    final List<?> blockList = (List<?>)block;
                    if (blockList.contains("extension")) {
                        blockExt = true;
                    }
                    if (blockList.contains("restriction")) {
                        blockRest = true;
                    }
                    if (blockList.contains("substitution")) {
                        blockSubst = true;
                    }
                }
            }
            impl.setBlock(blockExt, blockRest, blockSubst);
            boolean constraintFailed = false;
            final int length = xsdElt.sizeOfKeyArray() + xsdElt.sizeOfKeyrefArray() + xsdElt.sizeOfUniqueArray();
            final SchemaIdentityConstraintImpl[] constraints = new SchemaIdentityConstraintImpl[length];
            int cur = 0;
            final Keybase[] keys = xsdElt.getKeyArray();
            for (int j = 0; j < keys.length; ++j, ++cur) {
                constraints[cur] = translateIdentityConstraint(keys[j], targetNamespace, chameleon);
                if (constraints[cur] != null) {
                    constraints[cur].setConstraintCategory(1);
                }
                else {
                    constraintFailed = true;
                }
            }
            final Keybase[] uc = xsdElt.getUniqueArray();
            for (int k = 0; k < uc.length; ++k, ++cur) {
                constraints[cur] = translateIdentityConstraint(uc[k], targetNamespace, chameleon);
                if (constraints[cur] != null) {
                    constraints[cur].setConstraintCategory(3);
                }
                else {
                    constraintFailed = true;
                }
            }
            final KeyrefDocument.Keyref[] krs = xsdElt.getKeyrefArray();
            for (int l = 0; l < krs.length; ++l, ++cur) {
                constraints[cur] = translateIdentityConstraint(krs[l], targetNamespace, chameleon);
                if (constraints[cur] != null) {
                    constraints[cur].setConstraintCategory(2);
                }
                else {
                    constraintFailed = true;
                }
            }
            if (!constraintFailed) {
                final SchemaIdentityConstraint.Ref[] refs = new SchemaIdentityConstraint.Ref[length];
                for (int m = 0; m < refs.length; ++m) {
                    refs[m] = constraints[m].getRef();
                }
                impl.setIdentityConstraints(refs);
            }
            return impl;
        }
        if (xsdElt.getType() != null) {
            state.error("src-element.2.2", new Object[] { "type" }, xsdElt.xgetType());
        }
        if (xsdElt.getSimpleType() != null) {
            state.error("src-element.2.2", new Object[] { "<simpleType>" }, xsdElt.getSimpleType());
        }
        if (xsdElt.getComplexType() != null) {
            state.error("src-element.2.2", new Object[] { "<complexType>" }, xsdElt.getComplexType());
        }
        if (xsdElt.getForm() != null) {
            state.error("src-element.2.2", new Object[] { "form" }, xsdElt.xgetForm());
        }
        if (xsdElt.sizeOfKeyArray() > 0) {
            state.warning("src-element.2.2", new Object[] { "<key>" }, xsdElt);
        }
        if (xsdElt.sizeOfKeyrefArray() > 0) {
            state.warning("src-element.2.2", new Object[] { "<keyref>" }, xsdElt);
        }
        if (xsdElt.sizeOfUniqueArray() > 0) {
            state.warning("src-element.2.2", new Object[] { "<unique>" }, xsdElt);
        }
        if (xsdElt.isSetDefault()) {
            state.warning("src-element.2.2", new Object[] { "default" }, xsdElt.xgetDefault());
        }
        if (xsdElt.isSetFixed()) {
            state.warning("src-element.2.2", new Object[] { "fixed" }, xsdElt.xgetFixed());
        }
        if (xsdElt.isSetBlock()) {
            state.warning("src-element.2.2", new Object[] { "block" }, xsdElt.xgetBlock());
        }
        if (xsdElt.isSetNillable()) {
            state.warning("src-element.2.2", new Object[] { "nillable" }, xsdElt.xgetNillable());
        }
        assert xsdElt instanceof LocalElement;
        final SchemaGlobalElement referenced = state.findGlobalElement(ref, chameleon ? targetNamespace : null, targetNamespace);
        if (referenced == null) {
            state.notFoundError(ref, 1, xsdElt.xgetRef(), true);
            return null;
        }
        final SchemaLocalElementImpl target = new SchemaLocalElementImpl();
        target.setParticleType(4);
        target.setUserData(getUserData(xsdElt));
        copyGlobalElementToLocalElement(referenced, target);
        return target;
    }
    
    private static SchemaType checkRecursiveGroupReference(final QName[] context, final QName containingElement, final SchemaTypeImpl outerType) {
        if (context.length < 1) {
            return null;
        }
        for (SchemaTypeImpl type = outerType; type != null; type = (SchemaTypeImpl)type.getOuterType()) {
            if (type.getName() != null || type.isDocumentType()) {
                return null;
            }
            if (containingElement.equals(type.getContainerField().getName())) {
                final QName[] outerContext = type.getGroupReferenceContext();
                if (outerContext != null && outerContext.length == context.length) {
                    boolean equal = true;
                    for (int i = 0; i < context.length; ++i) {
                        if ((context[i] != null || outerContext[i] != null) && (context[i] == null || !context[i].equals(outerContext[i]))) {
                            equal = false;
                            break;
                        }
                    }
                    if (equal) {
                        return type;
                    }
                }
            }
        }
        return null;
    }
    
    private static String removeWhitespace(final String xpath) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < xpath.length(); ++i) {
            final char ch = xpath.charAt(i);
            if (!XMLChar.isSpace(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    
    private static boolean checkXPathSyntax(String xpath) {
        if (xpath == null) {
            return false;
        }
        xpath = removeWhitespace(xpath);
        synchronized (StscTranslator.XPATH_REGEXP) {
            return StscTranslator.XPATH_REGEXP.matches(xpath);
        }
    }
    
    private static SchemaIdentityConstraintImpl translateIdentityConstraint(final Keybase parseIC, final String targetNamespace, final boolean chameleon) {
        final StscState state = StscState.get();
        final String selector = (parseIC.getSelector() == null) ? null : parseIC.getSelector().getXpath();
        if (!checkXPathSyntax(selector)) {
            state.error("c-selector-xpath", new Object[] { selector }, parseIC.getSelector().xgetXpath());
            return null;
        }
        final FieldDocument.Field[] fieldArray;
        final FieldDocument.Field[] fieldElts = fieldArray = parseIC.getFieldArray();
        for (final FieldDocument.Field fieldElt : fieldArray) {
            if (!checkXPathSyntax(fieldElt.getXpath())) {
                state.error("c-fields-xpaths", new Object[] { fieldElt.getXpath() }, fieldElt.xgetXpath());
                return null;
            }
        }
        final SchemaIdentityConstraintImpl ic = new SchemaIdentityConstraintImpl(state.getContainer(targetNamespace));
        ic.setName(QNameHelper.forLNS(parseIC.getName(), targetNamespace));
        ic.setSelector(parseIC.getSelector().getXpath());
        ic.setParseContext(parseIC, targetNamespace, chameleon);
        final SchemaAnnotationImpl ann = SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), parseIC);
        ic.setAnnotation(ann);
        ic.setUserData(getUserData(parseIC));
        final XmlCursor c = parseIC.newCursor();
        final Map<String, String> nsMap = new HashMap<String, String>();
        c.getAllNamespaces(nsMap);
        nsMap.remove("");
        ic.setNSMap(nsMap);
        c.dispose();
        final String[] fields = new String[fieldElts.length];
        for (int j = 0; j < fields.length; ++j) {
            fields[j] = fieldElts[j].getXpath();
        }
        ic.setFields(fields);
        try {
            ic.buildPaths();
        }
        catch (final XPath.XPathCompileException e) {
            state.error("invalid-xpath", new Object[] { e.getMessage() }, parseIC);
            return null;
        }
        state.addIdConstraint(ic);
        ic.setFilename(findFilename(parseIC));
        return state.findIdConstraint(ic.getName(), targetNamespace, null);
    }
    
    public static SchemaModelGroupImpl translateModelGroup(final NamedGroup namedGroup, final String targetNamespace, final boolean chameleon, final boolean redefinition) {
        final String name = namedGroup.getName();
        if (name == null) {
            StscState.get().error("missing-name", new Object[] { "model group" }, namedGroup);
            return null;
        }
        final SchemaContainer c = StscState.get().getContainer(targetNamespace);
        final SchemaModelGroupImpl result = new SchemaModelGroupImpl(c);
        final SchemaAnnotationImpl ann = SchemaAnnotationImpl.getAnnotation(c, namedGroup);
        final FormChoice elemFormDefault = findElementFormDefault(namedGroup);
        final FormChoice attFormDefault = findAttributeFormDefault(namedGroup);
        result.init(QNameHelper.forLNS(name, targetNamespace), targetNamespace, chameleon, (elemFormDefault == null) ? null : elemFormDefault.getStringValue(), (attFormDefault == null) ? null : attFormDefault.getStringValue(), redefinition, namedGroup, ann, getUserData(namedGroup));
        result.setFilename(findFilename(namedGroup));
        return result;
    }
    
    public static SchemaAttributeGroupImpl translateAttributeGroup(final AttributeGroup attrGroup, final String targetNamespace, final boolean chameleon, final boolean redefinition) {
        final String name = attrGroup.getName();
        if (name == null) {
            StscState.get().error("missing-name", new Object[] { "attribute group" }, attrGroup);
            return null;
        }
        final SchemaContainer c = StscState.get().getContainer(targetNamespace);
        final SchemaAttributeGroupImpl result = new SchemaAttributeGroupImpl(c);
        final SchemaAnnotationImpl ann = SchemaAnnotationImpl.getAnnotation(c, attrGroup);
        final FormChoice formDefault = findAttributeFormDefault(attrGroup);
        result.init(QNameHelper.forLNS(name, targetNamespace), targetNamespace, chameleon, (formDefault == null) ? null : formDefault.getStringValue(), redefinition, attrGroup, ann, getUserData(attrGroup));
        result.setFilename(findFilename(attrGroup));
        return result;
    }
    
    static FormChoice findAttributeFormDefault(final XmlObject obj) {
        final XmlCursor cur = obj.newCursor();
        while (cur.getObject().schemaType() != SchemaDocument.Schema.type) {
            if (!cur.toParent()) {
                return null;
            }
        }
        return ((SchemaDocument.Schema)cur.getObject()).xgetAttributeFormDefault();
    }
    
    static SchemaLocalAttributeImpl translateAttribute(final Attribute xsdAttr, final String targetNamespace, final String formDefault, final boolean chameleon, final List<SchemaType> anonymousTypes, final SchemaType outerType, final SchemaAttributeModel baseModel, final boolean local) {
        final StscState state = StscState.get();
        String name = xsdAttr.getName();
        final QName ref = xsdAttr.getRef();
        if (ref != null && name != null) {
            if (name.equals(ref.getLocalPart()) && uriMatch(targetNamespace, ref.getNamespaceURI())) {
                state.warning("src-attribute.3.1a", new Object[] { name }, xsdAttr.xgetRef());
            }
            else {
                state.error("src-attribute.3.1a", new Object[] { name }, xsdAttr.xgetRef());
            }
            name = null;
        }
        if (ref == null && name == null) {
            state.error("src-attribute.3.1b", null, xsdAttr);
            return null;
        }
        if (name != null && !XMLChar.isValidNCName(name)) {
            state.error("invalid-value", new Object[] { name, "name" }, xsdAttr.xgetName());
        }
        boolean isFixed = false;
        String deftext = null;
        String fmrfixedtext = null;
        SchemaType sType = null;
        int use = 2;
        SchemaLocalAttributeImpl sAttr;
        if (local) {
            sAttr = new SchemaLocalAttributeImpl();
        }
        else {
            sAttr = new SchemaGlobalAttributeImpl(StscState.get().getContainer(targetNamespace));
            ((SchemaGlobalAttributeImpl)sAttr).setParseContext(xsdAttr, targetNamespace, chameleon);
        }
        QName qname;
        if (ref != null) {
            if (xsdAttr.getType() != null) {
                state.error("src-attribute.3.2", new Object[] { "type" }, xsdAttr.xgetType());
            }
            if (xsdAttr.getSimpleType() != null) {
                state.error("src-attribute.3.2", new Object[] { "<simpleType>" }, xsdAttr.getSimpleType());
            }
            if (xsdAttr.getForm() != null) {
                state.error("src-attribute.3.2", new Object[] { "form" }, xsdAttr.xgetForm());
            }
            final SchemaGlobalAttribute referenced = state.findGlobalAttribute(ref, chameleon ? targetNamespace : null, targetNamespace);
            if (referenced == null) {
                state.notFoundError(ref, 3, xsdAttr.xgetRef(), true);
                return null;
            }
            qname = ref;
            use = referenced.getUse();
            sType = referenced.getType();
            deftext = referenced.getDefaultText();
            if (deftext != null) {
                isFixed = referenced.isFixed();
                if (isFixed) {
                    fmrfixedtext = deftext;
                }
            }
        }
        else {
            if (local) {
                FormChoice form = xsdAttr.xgetForm();
                boolean qualified;
                if (form != null) {
                    qualified = form.getStringValue().equals("qualified");
                }
                else if (formDefault != null) {
                    qualified = formDefault.equals("qualified");
                }
                else {
                    form = findAttributeFormDefault(xsdAttr);
                    qualified = (form != null && form.getStringValue().equals("qualified"));
                }
                qname = (qualified ? QNameHelper.forLNS(name, targetNamespace) : QNameHelper.forLN(name));
            }
            else {
                qname = QNameHelper.forLNS(name, targetNamespace);
            }
            if (xsdAttr.getType() != null) {
                sType = state.findGlobalType(xsdAttr.getType(), chameleon ? targetNamespace : null, targetNamespace);
                if (sType == null) {
                    state.notFoundError(xsdAttr.getType(), 0, xsdAttr.xgetType(), true);
                }
            }
            if (qname.getNamespaceURI().equals("http://www.w3.org/2001/XMLSchema-instance")) {
                state.error("no-xsi", new Object[] { "http://www.w3.org/2001/XMLSchema-instance" }, xsdAttr.xgetName());
            }
            if (qname.getNamespaceURI().length() == 0 && qname.getLocalPart().equals("xmlns")) {
                state.error("no-xmlns", null, xsdAttr.xgetName());
            }
            LocalSimpleType typedef = xsdAttr.getSimpleType();
            if (sType != null && typedef != null) {
                state.error("src-attribute.4", null, typedef);
                typedef = null;
            }
            if (typedef != null) {
                final SchemaTypeImpl sTypeImpl = (SchemaTypeImpl)(sType = new SchemaTypeImpl(state.getContainer(targetNamespace)));
                sTypeImpl.setContainerField(sAttr);
                sTypeImpl.setOuterSchemaTypeRef((outerType == null) ? null : outerType.getRef());
                anonymousTypes.add(sType);
                sTypeImpl.setSimpleType(true);
                sTypeImpl.setParseContext(typedef, targetNamespace, chameleon, null, null, false);
                sTypeImpl.setAnnotation(SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), typedef));
                sTypeImpl.setUserData(getUserData(typedef));
            }
            if (sType == null && baseModel != null && baseModel.getAttribute(qname) != null) {
                sType = baseModel.getAttribute(qname).getType();
            }
        }
        if (sType == null) {
            sType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        if (!sType.isSimpleType()) {
            state.error("Attributes must have a simple type (not complex).", 46, xsdAttr);
            sType = BuiltinSchemaTypeSystem.ST_ANY_SIMPLE;
        }
        if (xsdAttr.isSetUse()) {
            use = translateUseCode(xsdAttr.xgetUse());
            if (use != 2 && !isFixed) {
                deftext = null;
            }
        }
        if (xsdAttr.isSetDefault() || xsdAttr.isSetFixed()) {
            if (isFixed && !xsdAttr.isSetFixed()) {
                state.error("A use of a fixed attribute definition must also be fixed", 9, xsdAttr.xgetFixed());
            }
            isFixed = xsdAttr.isSetFixed();
            if (xsdAttr.isSetDefault() && isFixed) {
                state.error("src-attribute.1", null, xsdAttr.xgetFixed());
                isFixed = false;
            }
            deftext = (isFixed ? xsdAttr.getFixed() : xsdAttr.getDefault());
            if (fmrfixedtext != null && !fmrfixedtext.equals(deftext)) {
                state.error("au-value_constraint", null, xsdAttr.xgetFixed());
                deftext = fmrfixedtext;
            }
        }
        if (!local) {
            ((SchemaGlobalAttributeImpl)sAttr).setFilename(findFilename(xsdAttr));
        }
        SOAPArrayType wat = null;
        final XmlCursor c = xsdAttr.newCursor();
        final String arrayType = c.getAttributeText(StscTranslator.WSDL_ARRAYTYPE_NAME);
        c.dispose();
        if (arrayType != null) {
            try {
                wat = new SOAPArrayType(arrayType, new NamespaceContext(xsdAttr));
            }
            catch (final XmlValueOutOfRangeException e) {
                state.error("soaparray", new Object[] { arrayType }, xsdAttr);
            }
        }
        final SchemaAnnotationImpl ann = SchemaAnnotationImpl.getAnnotation(state.getContainer(targetNamespace), xsdAttr);
        sAttr.init(qname, sType.getRef(), use, deftext, xsdAttr, null, isFixed, wat, ann, getUserData(xsdAttr));
        return sAttr;
    }
    
    static int translateUseCode(final Attribute.Use attruse) {
        if (attruse == null) {
            return 2;
        }
        final String val = attruse.getStringValue();
        if (val.equals("optional")) {
            return 2;
        }
        if (val.equals("required")) {
            return 3;
        }
        if (val.equals("prohibited")) {
            return 1;
        }
        return 2;
    }
    
    static BigInteger buildBigInt(final XmlAnySimpleType value) {
        if (value == null) {
            return null;
        }
        final String text = value.getStringValue();
        BigInteger bigInt;
        try {
            bigInt = new BigInteger(text);
        }
        catch (final NumberFormatException e) {
            StscState.get().error("invalid-value-detail", new Object[] { text, "nonNegativeInteger", e.getMessage() }, value);
            return null;
        }
        if (bigInt.signum() < 0) {
            StscState.get().error("invalid-value", new Object[] { text, "nonNegativeInteger" }, value);
            return null;
        }
        return bigInt;
    }
    
    static XmlNonNegativeInteger buildNnInteger(final XmlAnySimpleType value) {
        final BigInteger bigInt = buildBigInt(value);
        try {
            final XmlNonNegativeIntegerImpl i = new XmlNonNegativeIntegerImpl();
            i.setBigIntegerValue(bigInt);
            i.setImmutable();
            return i;
        }
        catch (final XmlValueOutOfRangeException e) {
            StscState.get().error("Internal error processing number", 21, value);
            return null;
        }
    }
    
    static XmlPositiveInteger buildPosInteger(final XmlAnySimpleType value) {
        final BigInteger bigInt = buildBigInt(value);
        try {
            final XmlPositiveIntegerImpl i = new XmlPositiveIntegerImpl();
            i.setBigIntegerValue(bigInt);
            i.setImmutable();
            return i;
        }
        catch (final XmlValueOutOfRangeException e) {
            StscState.get().error("Internal error processing number", 21, value);
            return null;
        }
    }
    
    private static Object getUserData(final XmlObject pos) {
        final XmlCursor.XmlBookmark b = pos.newCursor().getBookmark(SchemaBookmark.class);
        if (b instanceof SchemaBookmark) {
            return ((SchemaBookmark)b).getValue();
        }
        return null;
    }
    
    private static boolean isEmptySchema(final SchemaDocument.Schema schema) {
        final XmlCursor cursor = schema.newCursor();
        final boolean result = !cursor.toFirstChild();
        cursor.dispose();
        return result;
    }
    
    private static boolean isReservedTypeName(final QName name) {
        return BuiltinSchemaTypeSystem.get().findType(name) != null;
    }
    
    static {
        WSDL_ARRAYTYPE_NAME = QNameHelper.forLNS("arrayType", "http://schemas.xmlsoap.org/wsdl/");
        XPATH_REGEXP = new RegularExpression("(\\.//)?((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)/)*((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)|((attribute::|@)((\\i\\c*:)?(\\i\\c*|\\*))))(\\|(\\.//)?((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)/)*((((child::)?((\\i\\c*:)?(\\i\\c*|\\*)))|\\.)|((attribute::|@)((\\i\\c*:)?(\\i\\c*|\\*)))))*", "X");
    }
    
    private static class RedefinitionHolder
    {
        private Map<String, TopLevelSimpleType> stRedefinitions;
        private Map<String, TopLevelComplexType> ctRedefinitions;
        private Map<String, NamedAttributeGroup> agRedefinitions;
        private Map<String, NamedGroup> mgRedefinitions;
        private String schemaLocation;
        private final StscImporter.SchemaToProcess schemaRedefined;
        
        RedefinitionHolder(final StscImporter.SchemaToProcess schemaToProcess, final RedefineDocument.Redefine redefine) {
            this.stRedefinitions = Collections.emptyMap();
            this.ctRedefinitions = Collections.emptyMap();
            this.agRedefinitions = Collections.emptyMap();
            this.mgRedefinitions = Collections.emptyMap();
            this.schemaLocation = "";
            this.schemaRedefined = schemaToProcess;
            if (redefine != null) {
                final StscState state = StscState.get();
                this.stRedefinitions = new HashMap<String, TopLevelSimpleType>();
                this.ctRedefinitions = new HashMap<String, TopLevelComplexType>();
                this.agRedefinitions = new HashMap<String, NamedAttributeGroup>();
                this.mgRedefinitions = new HashMap<String, NamedGroup>();
                if (redefine.getSchemaLocation() != null) {
                    this.schemaLocation = redefine.getSchemaLocation();
                }
                final TopLevelComplexType[] complexTypeArray;
                final TopLevelComplexType[] complexTypes = complexTypeArray = redefine.getComplexTypeArray();
                for (final TopLevelComplexType complexType : complexTypeArray) {
                    if (complexType.getName() != null) {
                        if (this.ctRedefinitions.containsKey(complexType.getName())) {
                            state.error("Duplicate type redefinition: " + complexType.getName(), 49, null);
                        }
                        else {
                            this.ctRedefinitions.put(complexType.getName(), complexType);
                        }
                    }
                }
                final TopLevelSimpleType[] simpleTypeArray;
                final TopLevelSimpleType[] simpleTypes = simpleTypeArray = redefine.getSimpleTypeArray();
                for (final TopLevelSimpleType simpleType : simpleTypeArray) {
                    if (simpleType.getName() != null) {
                        if (this.stRedefinitions.containsKey(simpleType.getName())) {
                            state.error("Duplicate type redefinition: " + simpleType.getName(), 49, null);
                        }
                        else {
                            this.stRedefinitions.put(simpleType.getName(), simpleType);
                        }
                    }
                }
                final NamedGroup[] groupArray;
                final NamedGroup[] modelgroups = groupArray = redefine.getGroupArray();
                for (final NamedGroup modelgroup : groupArray) {
                    if (modelgroup.getName() != null) {
                        if (this.mgRedefinitions.containsKey(modelgroup.getName())) {
                            state.error("Duplicate type redefinition: " + modelgroup.getName(), 49, null);
                        }
                        else {
                            this.mgRedefinitions.put(modelgroup.getName(), modelgroup);
                        }
                    }
                }
                final NamedAttributeGroup[] attributeGroupArray;
                final NamedAttributeGroup[] attrgroups = attributeGroupArray = redefine.getAttributeGroupArray();
                for (final NamedAttributeGroup attrgroup : attributeGroupArray) {
                    if (attrgroup.getName() != null) {
                        if (this.agRedefinitions.containsKey(attrgroup.getName())) {
                            state.error("Duplicate type redefinition: " + attrgroup.getName(), 49, null);
                        }
                        else {
                            this.agRedefinitions.put(attrgroup.getName(), attrgroup);
                        }
                    }
                }
            }
        }
        
        public TopLevelSimpleType redefineSimpleType(final String name) {
            return (name == null || !this.stRedefinitions.containsKey(name)) ? null : this.stRedefinitions.remove(name);
        }
        
        public TopLevelComplexType redefineComplexType(final String name) {
            return (name == null || !this.ctRedefinitions.containsKey(name)) ? null : this.ctRedefinitions.remove(name);
        }
        
        public NamedGroup redefineModelGroup(final String name) {
            return (name == null || !this.mgRedefinitions.containsKey(name)) ? null : this.mgRedefinitions.remove(name);
        }
        
        public NamedAttributeGroup redefineAttributeGroup(final String name) {
            return (name == null || !this.agRedefinitions.containsKey(name)) ? null : this.agRedefinitions.remove(name);
        }
        
        public void complainAboutMissingDefinitions() {
            if (this.stRedefinitions.isEmpty() && this.ctRedefinitions.isEmpty() && this.agRedefinitions.isEmpty() && this.mgRedefinitions.isEmpty()) {
                return;
            }
            final StscState state = StscState.get();
            for (final String name : this.stRedefinitions.keySet()) {
                state.error("Redefined simple type " + name + " not found in " + this.schemaLocation, 60, this.stRedefinitions.get(name));
            }
            for (final String name : this.ctRedefinitions.keySet()) {
                state.error("Redefined complex type " + name + " not found in " + this.schemaLocation, 60, this.ctRedefinitions.get(name));
            }
            for (final String name : this.agRedefinitions.keySet()) {
                state.error("Redefined attribute group " + name + " not found in " + this.schemaLocation, 60, this.agRedefinitions.get(name));
            }
            for (final String name : this.mgRedefinitions.keySet()) {
                state.error("Redefined model group " + name + " not found in " + this.schemaLocation, 60, this.mgRedefinitions.get(name));
            }
        }
    }
    
    private static class RedefinitionMaster
    {
        private static final short SIMPLE_TYPE = 1;
        private static final short COMPLEX_TYPE = 2;
        private static final short MODEL_GROUP = 3;
        private static final short ATTRIBUTE_GROUP = 4;
        private Map<String, List<RedefinitionHolder>> stRedefinitions;
        private Map<String, List<RedefinitionHolder>> ctRedefinitions;
        private Map<String, List<RedefinitionHolder>> agRedefinitions;
        private Map<String, List<RedefinitionHolder>> mgRedefinitions;
        private static final RedefinitionHolder[] EMPTY_REDEFINTION_HOLDER_ARRAY;
        
        RedefinitionMaster(final RedefinitionHolder[] redefHolders) {
            this.stRedefinitions = Collections.emptyMap();
            this.ctRedefinitions = Collections.emptyMap();
            this.agRedefinitions = Collections.emptyMap();
            this.mgRedefinitions = Collections.emptyMap();
            if (redefHolders.length > 0) {
                this.stRedefinitions = new HashMap<String, List<RedefinitionHolder>>();
                this.ctRedefinitions = new HashMap<String, List<RedefinitionHolder>>();
                this.agRedefinitions = new HashMap<String, List<RedefinitionHolder>>();
                this.mgRedefinitions = new HashMap<String, List<RedefinitionHolder>>();
                for (final RedefinitionHolder redefHolder : redefHolders) {
                    for (final String key : redefHolder.stRedefinitions.keySet()) {
                        this.stRedefinitions.computeIfAbsent(key, k -> new ArrayList()).add(redefHolder);
                    }
                    for (final String key : redefHolder.ctRedefinitions.keySet()) {
                        this.ctRedefinitions.computeIfAbsent(key, k -> new ArrayList()).add(redefHolder);
                    }
                    for (final String key : redefHolder.agRedefinitions.keySet()) {
                        this.agRedefinitions.computeIfAbsent(key, k -> new ArrayList()).add(redefHolder);
                    }
                    for (final String key : redefHolder.mgRedefinitions.keySet()) {
                        this.mgRedefinitions.computeIfAbsent(key, k -> new ArrayList()).add(redefHolder);
                    }
                }
            }
        }
        
        RedefinitionHolder[] getSimpleTypeRedefinitions(final String name, final StscImporter.SchemaToProcess schema) {
            final List<RedefinitionHolder> redefines = this.stRedefinitions.get(name);
            if (redefines == null) {
                return RedefinitionMaster.EMPTY_REDEFINTION_HOLDER_ARRAY;
            }
            return this.doTopologicalSort(redefines, schema, name, (short)1);
        }
        
        RedefinitionHolder[] getComplexTypeRedefinitions(final String name, final StscImporter.SchemaToProcess schema) {
            final List<RedefinitionHolder> redefines = this.ctRedefinitions.get(name);
            if (redefines == null) {
                return RedefinitionMaster.EMPTY_REDEFINTION_HOLDER_ARRAY;
            }
            return this.doTopologicalSort(redefines, schema, name, (short)2);
        }
        
        RedefinitionHolder[] getAttributeGroupRedefinitions(final String name, final StscImporter.SchemaToProcess schema) {
            final List<RedefinitionHolder> redefines = this.agRedefinitions.get(name);
            if (redefines == null) {
                return RedefinitionMaster.EMPTY_REDEFINTION_HOLDER_ARRAY;
            }
            return this.doTopologicalSort(redefines, schema, name, (short)4);
        }
        
        RedefinitionHolder[] getModelGroupRedefinitions(final String name, final StscImporter.SchemaToProcess schema) {
            final List<RedefinitionHolder> redefines = this.mgRedefinitions.get(name);
            if (redefines == null) {
                return RedefinitionMaster.EMPTY_REDEFINTION_HOLDER_ARRAY;
            }
            return this.doTopologicalSort(redefines, schema, name, (short)3);
        }
        
        private RedefinitionHolder[] doTopologicalSort(final List<RedefinitionHolder> genericRedefines, final StscImporter.SchemaToProcess schema, final String name, final short componentType) {
            final RedefinitionHolder[] specificRedefines = new RedefinitionHolder[genericRedefines.size()];
            int n = 0;
            for (final RedefinitionHolder h : genericRedefines) {
                if (h.schemaRedefined == schema || h.schemaRedefined.indirectIncludes(schema)) {
                    specificRedefines[n++] = h;
                }
            }
            final RedefinitionHolder[] sortedRedefines = new RedefinitionHolder[n];
            final int[] numberOfIncludes = new int[n];
            for (int i = 0; i < n - 1; ++i) {
                final RedefinitionHolder current = specificRedefines[i];
                for (int j = i + 1; j < n; ++j) {
                    if (current.schemaRedefined.indirectIncludes(specificRedefines[j].schemaRedefined)) {
                        final int[] array = numberOfIncludes;
                        final int n2 = i;
                        ++array[n2];
                    }
                    if (specificRedefines[j].schemaRedefined.indirectIncludes(current.schemaRedefined)) {
                        final int[] array2 = numberOfIncludes;
                        final int n3 = j;
                        ++array2[n3];
                    }
                }
            }
            int position = 0;
            boolean errorReported = false;
            while (position < n) {
                int index = -1;
                for (int k = 0; k < numberOfIncludes.length; ++k) {
                    if (numberOfIncludes[k] == 0 && index < 0) {
                        index = k;
                    }
                }
                if (index < 0) {
                    if (!errorReported) {
                        final StringBuilder fileNameList = new StringBuilder();
                        XmlObject location = null;
                        for (int l = 0; l < n; ++l) {
                            if (specificRedefines[l] != null) {
                                fileNameList.append(specificRedefines[l].schemaLocation).append(',').append(' ');
                                if (location == null) {
                                    location = this.locationFromRedefinitionAndCode(specificRedefines[l], name, componentType);
                                }
                            }
                        }
                        StscState.get().error("Detected circular redefinition of " + this.componentNameFromCode(componentType) + " \"" + name + "\"; Files involved: " + fileNameList.toString(), 60, location);
                        errorReported = true;
                    }
                    int min = n;
                    for (int m = 0; m < n; ++m) {
                        if (numberOfIncludes[m] > 0 && numberOfIncludes[m] < min) {
                            min = numberOfIncludes[m];
                            index = m;
                        }
                    }
                    final int[] array3 = numberOfIncludes;
                    final int n4 = index;
                    --array3[n4];
                }
                else {
                    assert specificRedefines[index] != null;
                    sortedRedefines[position++] = specificRedefines[index];
                    for (int k = 0; k < n; ++k) {
                        if (specificRedefines[k] != null && specificRedefines[k].schemaRedefined.indirectIncludes(specificRedefines[index].schemaRedefined)) {
                            final int[] array4 = numberOfIncludes;
                            final int n5 = k;
                            --array4[n5];
                        }
                    }
                    specificRedefines[index] = null;
                    final int[] array5 = numberOfIncludes;
                    final int n6 = index;
                    --array5[n6];
                }
            }
            for (int i2 = 1; i2 < n; ++i2) {
                int j2;
                for (j2 = i2 - 1; j2 >= 0 && sortedRedefines[j2] == null; --j2) {}
                if (!sortedRedefines[i2].schemaRedefined.indirectIncludes(sortedRedefines[j2].schemaRedefined)) {
                    StscState.get().error("Detected multiple redefinitions of " + this.componentNameFromCode(componentType) + " \"" + name + "\"; Files involved: " + sortedRedefines[j2].schemaRedefined.getSourceName() + ", " + sortedRedefines[i2].schemaRedefined.getSourceName(), 49, this.locationFromRedefinitionAndCode(sortedRedefines[i2], name, componentType));
                    switch (componentType) {
                        case 1: {
                            sortedRedefines[i2].redefineSimpleType(name);
                            break;
                        }
                        case 2: {
                            sortedRedefines[i2].redefineComplexType(name);
                            break;
                        }
                        case 4: {
                            sortedRedefines[i2].redefineAttributeGroup(name);
                            break;
                        }
                        case 3: {
                            sortedRedefines[i2].redefineModelGroup(name);
                            break;
                        }
                    }
                    sortedRedefines[i2] = null;
                }
            }
            return sortedRedefines;
        }
        
        private String componentNameFromCode(final short code) {
            String componentName = null;
            switch (code) {
                case 1: {
                    componentName = "simple type";
                    break;
                }
                case 2: {
                    componentName = "complex type";
                    break;
                }
                case 3: {
                    componentName = "model group";
                    break;
                }
                case 4: {
                    componentName = "attribute group";
                    break;
                }
                default: {
                    componentName = "";
                    break;
                }
            }
            return componentName;
        }
        
        private XmlObject locationFromRedefinitionAndCode(final RedefinitionHolder redefinition, final String name, final short code) {
            XmlObject location = null;
            switch (code) {
                case 1: {
                    location = redefinition.stRedefinitions.get(name);
                    break;
                }
                case 2: {
                    location = redefinition.ctRedefinitions.get(name);
                    break;
                }
                case 3: {
                    location = redefinition.mgRedefinitions.get(name);
                    break;
                }
                case 4: {
                    location = redefinition.agRedefinitions.get(name);
                    break;
                }
                default: {
                    location = null;
                    break;
                }
            }
            return location;
        }
        
        static {
            EMPTY_REDEFINTION_HOLDER_ARRAY = new RedefinitionHolder[0];
        }
    }
}
