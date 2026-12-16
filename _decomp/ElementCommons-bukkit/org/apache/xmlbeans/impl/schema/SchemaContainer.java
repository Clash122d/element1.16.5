// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.schema;

import java.util.Collections;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import org.apache.xmlbeans.SchemaAnnotation;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaAttributeGroup;
import org.apache.xmlbeans.SchemaModelGroup;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import java.util.List;
import org.apache.xmlbeans.SchemaTypeSystem;

class SchemaContainer
{
    private final String _namespace;
    private SchemaTypeSystem _typeSystem;
    boolean _immutable;
    private final List<SchemaGlobalElement.Ref> _globalElements;
    private final List<SchemaGlobalAttribute.Ref> _globalAttributes;
    private final List<SchemaModelGroup.Ref> _modelGroups;
    private final List<SchemaModelGroup.Ref> _redefinedModelGroups;
    private final List<SchemaAttributeGroup.Ref> _attributeGroups;
    private final List<SchemaAttributeGroup.Ref> _redefinedAttributeGroups;
    private final List<SchemaType.Ref> _globalTypes;
    private final List<SchemaType.Ref> _redefinedGlobalTypes;
    private final List<SchemaType.Ref> _documentTypes;
    private final List<SchemaType.Ref> _attributeTypes;
    private final List<SchemaIdentityConstraint.Ref> _identityConstraints;
    private final List<SchemaAnnotation> _annotations;
    
    SchemaContainer(final String namespace) {
        this._globalElements = new ArrayList<SchemaGlobalElement.Ref>();
        this._globalAttributes = new ArrayList<SchemaGlobalAttribute.Ref>();
        this._modelGroups = new ArrayList<SchemaModelGroup.Ref>();
        this._redefinedModelGroups = new ArrayList<SchemaModelGroup.Ref>();
        this._attributeGroups = new ArrayList<SchemaAttributeGroup.Ref>();
        this._redefinedAttributeGroups = new ArrayList<SchemaAttributeGroup.Ref>();
        this._globalTypes = new ArrayList<SchemaType.Ref>();
        this._redefinedGlobalTypes = new ArrayList<SchemaType.Ref>();
        this._documentTypes = new ArrayList<SchemaType.Ref>();
        this._attributeTypes = new ArrayList<SchemaType.Ref>();
        this._identityConstraints = new ArrayList<SchemaIdentityConstraint.Ref>();
        this._annotations = new ArrayList<SchemaAnnotation>();
        this._namespace = namespace;
    }
    
    String getNamespace() {
        return this._namespace;
    }
    
    synchronized SchemaTypeSystem getTypeSystem() {
        return this._typeSystem;
    }
    
    synchronized void setTypeSystem(final SchemaTypeSystem typeSystem) {
        this._typeSystem = typeSystem;
    }
    
    synchronized void setImmutable() {
        this._immutable = true;
    }
    
    synchronized void unsetImmutable() {
        this._immutable = false;
    }
    
    private void check_immutable() {
        if (this._immutable) {
            throw new IllegalStateException("Cannot add components to immutable SchemaContainer");
        }
    }
    
    void addGlobalElement(final SchemaGlobalElement.Ref e) {
        this.check_immutable();
        this._globalElements.add(e);
    }
    
    List<SchemaGlobalElement> globalElements() {
        return this._globalElements.stream().map((Function<? super Object, ?>)SchemaGlobalElement.Ref::get).collect((Collector<? super Object, ?, List<SchemaGlobalElement>>)Collectors.toList());
    }
    
    void addGlobalAttribute(final SchemaGlobalAttribute.Ref a) {
        this.check_immutable();
        this._globalAttributes.add(a);
    }
    
    List<SchemaGlobalAttribute> globalAttributes() {
        return this._globalAttributes.stream().map((Function<? super Object, ?>)SchemaGlobalAttribute.Ref::get).collect((Collector<? super Object, ?, List<SchemaGlobalAttribute>>)Collectors.toList());
    }
    
    void addModelGroup(final SchemaModelGroup.Ref g) {
        this.check_immutable();
        this._modelGroups.add(g);
    }
    
    List<SchemaModelGroup> modelGroups() {
        return this._modelGroups.stream().map((Function<? super Object, ?>)SchemaModelGroup.Ref::get).collect((Collector<? super Object, ?, List<SchemaModelGroup>>)Collectors.toList());
    }
    
    void addRedefinedModelGroup(final SchemaModelGroup.Ref g) {
        this.check_immutable();
        this._redefinedModelGroups.add(g);
    }
    
    List<SchemaModelGroup> redefinedModelGroups() {
        return this._redefinedModelGroups.stream().map((Function<? super Object, ?>)SchemaModelGroup.Ref::get).collect((Collector<? super Object, ?, List<SchemaModelGroup>>)Collectors.toList());
    }
    
    void addAttributeGroup(final SchemaAttributeGroup.Ref g) {
        this.check_immutable();
        this._attributeGroups.add(g);
    }
    
    List<SchemaAttributeGroup> attributeGroups() {
        return this._attributeGroups.stream().map((Function<? super Object, ?>)SchemaAttributeGroup.Ref::get).collect((Collector<? super Object, ?, List<SchemaAttributeGroup>>)Collectors.toList());
    }
    
    void addRedefinedAttributeGroup(final SchemaAttributeGroup.Ref g) {
        this.check_immutable();
        this._redefinedAttributeGroups.add(g);
    }
    
    List<SchemaAttributeGroup> redefinedAttributeGroups() {
        return this._redefinedAttributeGroups.stream().map((Function<? super Object, ?>)SchemaAttributeGroup.Ref::get).collect((Collector<? super Object, ?, List<SchemaAttributeGroup>>)Collectors.toList());
    }
    
    void addGlobalType(final SchemaType.Ref t) {
        this.check_immutable();
        this._globalTypes.add(t);
    }
    
    List<SchemaType> globalTypes() {
        return this._globalTypes.stream().map((Function<? super Object, ?>)SchemaType.Ref::get).collect((Collector<? super Object, ?, List<SchemaType>>)Collectors.toList());
    }
    
    void addRedefinedType(final SchemaType.Ref t) {
        this.check_immutable();
        this._redefinedGlobalTypes.add(t);
    }
    
    List<SchemaType> redefinedGlobalTypes() {
        return this._redefinedGlobalTypes.stream().map((Function<? super Object, ?>)SchemaType.Ref::get).collect((Collector<? super Object, ?, List<SchemaType>>)Collectors.toList());
    }
    
    void addDocumentType(final SchemaType.Ref t) {
        this.check_immutable();
        this._documentTypes.add(t);
    }
    
    List<SchemaType> documentTypes() {
        return this._documentTypes.stream().map((Function<? super Object, ?>)SchemaType.Ref::get).collect((Collector<? super Object, ?, List<SchemaType>>)Collectors.toList());
    }
    
    void addAttributeType(final SchemaType.Ref t) {
        this.check_immutable();
        this._attributeTypes.add(t);
    }
    
    List<SchemaType> attributeTypes() {
        return this._attributeTypes.stream().map((Function<? super Object, ?>)SchemaType.Ref::get).collect((Collector<? super Object, ?, List<SchemaType>>)Collectors.toList());
    }
    
    void addIdentityConstraint(final SchemaIdentityConstraint.Ref c) {
        this.check_immutable();
        this._identityConstraints.add(c);
    }
    
    List<SchemaIdentityConstraint> identityConstraints() {
        return this._identityConstraints.stream().map((Function<? super Object, ?>)SchemaIdentityConstraint.Ref::get).collect((Collector<? super Object, ?, List<SchemaIdentityConstraint>>)Collectors.toList());
    }
    
    void addAnnotation(final SchemaAnnotation a) {
        this.check_immutable();
        this._annotations.add(a);
    }
    
    List<SchemaAnnotation> annotations() {
        return Collections.unmodifiableList((List<? extends SchemaAnnotation>)this._annotations);
    }
}
