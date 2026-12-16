// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

public class PropertyDescriptor extends Descriptor
{
    protected final String name;
    protected final MethodDescriptor readMethodDescriptor;
    protected final MethodDescriptor writeMethodDescriptor;
    protected final FieldDescriptor fieldDescriptor;
    protected Class type;
    protected Getter[] getters;
    protected Setter[] setters;
    
    public PropertyDescriptor(final ClassDescriptor classDescriptor, final String propertyName, final FieldDescriptor fieldDescriptor) {
        super(classDescriptor, false);
        this.name = propertyName;
        this.readMethodDescriptor = null;
        this.writeMethodDescriptor = null;
        this.fieldDescriptor = fieldDescriptor;
    }
    
    public PropertyDescriptor(final ClassDescriptor classDescriptor, final String propertyName, final MethodDescriptor readMethod, final MethodDescriptor writeMethod) {
        super(classDescriptor, (readMethod == null || readMethod.isPublic()) & (writeMethod == null || writeMethod.isPublic()));
        this.name = propertyName;
        this.readMethodDescriptor = readMethod;
        this.writeMethodDescriptor = writeMethod;
        if (classDescriptor.isExtendedProperties()) {
            final String[] prefix = classDescriptor.getPropertyFieldPrefix();
            FieldDescriptor fd = null;
            if (prefix != null) {
                for (final String p : prefix) {
                    fd = this.findField(p + propertyName);
                    if (fd != null) {
                        break;
                    }
                }
            }
            else {
                fd = this.findField(propertyName);
            }
            this.fieldDescriptor = fd;
        }
        else {
            this.fieldDescriptor = null;
        }
    }
    
    protected FieldDescriptor findField(final String fieldName) {
        FieldDescriptor fieldDescriptor = this.classDescriptor.getFieldDescriptor(fieldName, true);
        if (fieldDescriptor != null) {
            return fieldDescriptor;
        }
        final Class[] allSuperclasses;
        final Class[] superclasses = allSuperclasses = this.classDescriptor.getAllSuperclasses();
        for (final Class superclass : allSuperclasses) {
            final ClassDescriptor classDescriptor = ClassIntrospector.get().lookup(superclass);
            fieldDescriptor = classDescriptor.getFieldDescriptor(fieldName, true);
            if (fieldDescriptor != null) {
                return fieldDescriptor;
            }
        }
        return null;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    public MethodDescriptor getReadMethodDescriptor() {
        return this.readMethodDescriptor;
    }
    
    public MethodDescriptor getWriteMethodDescriptor() {
        return this.writeMethodDescriptor;
    }
    
    public FieldDescriptor getFieldDescriptor() {
        return this.fieldDescriptor;
    }
    
    public boolean isFieldOnly() {
        return this.readMethodDescriptor == null && this.writeMethodDescriptor == null;
    }
    
    public boolean isGetterOnly() {
        return this.fieldDescriptor == null && this.writeMethodDescriptor == null;
    }
    
    public boolean isSetterOnly() {
        return this.fieldDescriptor == null && this.readMethodDescriptor == null;
    }
    
    public Class getType() {
        if (this.type == null) {
            if (this.fieldDescriptor != null) {
                this.type = this.fieldDescriptor.getRawType();
            }
            else if (this.readMethodDescriptor != null) {
                this.type = this.getGetter(true).getGetterRawType();
            }
            else if (this.writeMethodDescriptor != null) {
                this.type = this.getSetter(true).getSetterRawType();
            }
        }
        return this.type;
    }
    
    public Getter getGetter(final boolean declared) {
        if (this.getters == null) {
            this.getters = new Getter[] { this.createGetter(false), this.createGetter(true) };
        }
        return this.getters[declared];
    }
    
    protected Getter createGetter(final boolean declared) {
        if (this.readMethodDescriptor != null && this.readMethodDescriptor.matchDeclared(declared)) {
            return Getter.of(this.readMethodDescriptor);
        }
        if (this.fieldDescriptor != null && this.fieldDescriptor.matchDeclared(declared)) {
            return Getter.of(this.fieldDescriptor);
        }
        return null;
    }
    
    public Setter getSetter(final boolean declared) {
        if (this.setters == null) {
            this.setters = new Setter[] { this.createSetter(false), this.createSetter(true) };
        }
        return this.setters[declared];
    }
    
    protected Setter createSetter(final boolean declared) {
        if (this.writeMethodDescriptor != null && this.writeMethodDescriptor.matchDeclared(declared)) {
            return Setter.of(this.writeMethodDescriptor);
        }
        if (this.fieldDescriptor != null && this.fieldDescriptor.matchDeclared(declared)) {
            return Setter.of(this.fieldDescriptor);
        }
        return null;
    }
    
    public Class resolveKeyType(final boolean declared) {
        Class keyType = null;
        final Getter getter = this.getGetter(declared);
        if (getter != null) {
            keyType = getter.getGetterRawKeyComponentType();
        }
        if (keyType == null) {
            final FieldDescriptor fieldDescriptor = this.getFieldDescriptor();
            if (fieldDescriptor != null) {
                keyType = fieldDescriptor.getRawKeyComponentType();
            }
        }
        return keyType;
    }
    
    public Class resolveComponentType(final boolean declared) {
        Class componentType = null;
        final Getter getter = this.getGetter(declared);
        if (getter != null) {
            componentType = getter.getGetterRawComponentType();
        }
        if (componentType == null) {
            final FieldDescriptor fieldDescriptor = this.getFieldDescriptor();
            if (fieldDescriptor != null) {
                componentType = fieldDescriptor.getRawComponentType();
            }
        }
        return componentType;
    }
}
