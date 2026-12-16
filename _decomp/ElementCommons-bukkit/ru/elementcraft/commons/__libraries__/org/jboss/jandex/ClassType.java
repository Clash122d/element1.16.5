// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.jboss.jandex;

public final class ClassType extends Type
{
    public static final ClassType OBJECT_TYPE;
    public static final ClassType BYTE_CLASS;
    public static final ClassType CHARACTER_CLASS;
    public static final ClassType DOUBLE_CLASS;
    public static final ClassType FLOAT_CLASS;
    public static final ClassType INTEGER_CLASS;
    public static final ClassType LONG_CLASS;
    public static final ClassType SHORT_CLASS;
    public static final ClassType BOOLEAN_CLASS;
    
    public static ClassType create(final DotName name) {
        return new ClassType(name);
    }
    
    public static ClassType create(final String name) {
        return create(DotName.createSimple(name));
    }
    
    public static ClassType create(final Class<?> clazz) {
        return create(DotName.createSimple(clazz.getName()));
    }
    
    public static Builder builder(final DotName name) {
        return new Builder(name);
    }
    
    public static Builder builder(final Class<?> clazz) {
        return builder(DotName.createSimple(clazz.getName()));
    }
    
    ClassType(final DotName name) {
        this(name, null);
    }
    
    ClassType(final DotName name, final AnnotationInstance[] annotations) {
        super(name, annotations);
    }
    
    @Override
    public Kind kind() {
        return Kind.CLASS;
    }
    
    @Override
    public ClassType asClassType() {
        return this;
    }
    
    @Override
    Type copyType(final AnnotationInstance[] newAnnotations) {
        return new ClassType(this.name(), newAnnotations);
    }
    
    ParameterizedType toParameterizedType() {
        return new ParameterizedType(this.name(), null, null, this.annotationArray());
    }
    
    static {
        OBJECT_TYPE = new ClassType(DotName.OBJECT_NAME);
        BYTE_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Byte"));
        CHARACTER_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Character"));
        DOUBLE_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Double"));
        FLOAT_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Float"));
        INTEGER_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Integer"));
        LONG_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Long"));
        SHORT_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Short"));
        BOOLEAN_CLASS = new ClassType(DotName.createComponentized(DotName.JAVA_LANG_NAME, "Boolean"));
    }
    
    public static final class Builder extends Type.Builder<Builder>
    {
        Builder(final DotName name) {
            super(name);
        }
        
        public ClassType build() {
            return new ClassType(this.name, this.annotationsArray());
        }
    }
}
