// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation;

import java.io.Serializable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@JacksonAnnotation
public @interface JsonTypeInfo {
    Id use();
    
    As include() default As.PROPERTY;
    
    String property() default "";
    
    Class<?> defaultImpl() default JsonTypeInfo.class;
    
    boolean visible() default false;
    
    OptBoolean requireTypeIdForSubtypes() default OptBoolean.DEFAULT;
    
    public enum Id
    {
        NONE((String)null), 
        CLASS("@class"), 
        MINIMAL_CLASS("@c"), 
        NAME("@type"), 
        SIMPLE_NAME("@type"), 
        DEDUCTION((String)null), 
        CUSTOM((String)null);
        
        private final String _defaultPropertyName;
        
        private Id(final String defProp) {
            this._defaultPropertyName = defProp;
        }
        
        public String getDefaultPropertyName() {
            return this._defaultPropertyName;
        }
    }
    
    public enum As
    {
        PROPERTY, 
        WRAPPER_OBJECT, 
        WRAPPER_ARRAY, 
        EXTERNAL_PROPERTY, 
        EXISTING_PROPERTY;
    }
    
    @Deprecated
    public abstract static class None
    {
    }
    
    public static class Value implements JacksonAnnotationValue<JsonTypeInfo>, Serializable
    {
        private static final long serialVersionUID = 1L;
        protected static final Value EMPTY;
        protected final Id _idType;
        protected final As _inclusionType;
        protected final String _propertyName;
        protected final Class<?> _defaultImpl;
        protected final boolean _idVisible;
        protected final Boolean _requireTypeIdForSubtypes;
        
        protected Value(final Id idType, final As inclusionType, final String propertyName, final Class<?> defaultImpl, final boolean idVisible, final Boolean requireTypeIdForSubtypes) {
            this._defaultImpl = defaultImpl;
            this._idType = idType;
            this._inclusionType = inclusionType;
            this._propertyName = propertyName;
            this._idVisible = idVisible;
            this._requireTypeIdForSubtypes = requireTypeIdForSubtypes;
        }
        
        public static Value construct(final Id idType, final As inclusionType, String propertyName, Class<?> defaultImpl, final boolean idVisible, final Boolean requireTypeIdForSubtypes) {
            if (propertyName == null || propertyName.isEmpty()) {
                if (idType != null) {
                    propertyName = idType.getDefaultPropertyName();
                }
                else {
                    propertyName = "";
                }
            }
            if (defaultImpl == null || defaultImpl.isAnnotation()) {
                defaultImpl = null;
            }
            return new Value(idType, inclusionType, propertyName, defaultImpl, idVisible, requireTypeIdForSubtypes);
        }
        
        public static Value from(final JsonTypeInfo src) {
            if (src == null) {
                return null;
            }
            return construct(src.use(), src.include(), src.property(), src.defaultImpl(), src.visible(), src.requireTypeIdForSubtypes().asBoolean());
        }
        
        public Value withDefaultImpl(final Class<?> impl) {
            return (impl == this._defaultImpl) ? this : new Value(this._idType, this._inclusionType, this._propertyName, impl, this._idVisible, this._requireTypeIdForSubtypes);
        }
        
        public Value withIdType(final Id idType) {
            return (idType == this._idType) ? this : new Value(idType, this._inclusionType, this._propertyName, this._defaultImpl, this._idVisible, this._requireTypeIdForSubtypes);
        }
        
        public Value withInclusionType(final As inclusionType) {
            return (inclusionType == this._inclusionType) ? this : new Value(this._idType, inclusionType, this._propertyName, this._defaultImpl, this._idVisible, this._requireTypeIdForSubtypes);
        }
        
        public Value withPropertyName(final String propName) {
            return (propName == this._propertyName) ? this : new Value(this._idType, this._inclusionType, propName, this._defaultImpl, this._idVisible, this._requireTypeIdForSubtypes);
        }
        
        public Value withIdVisible(final boolean visible) {
            return (visible == this._idVisible) ? this : new Value(this._idType, this._inclusionType, this._propertyName, this._defaultImpl, visible, this._requireTypeIdForSubtypes);
        }
        
        public Value withRequireTypeIdForSubtypes(final Boolean requireTypeIdForSubtypes) {
            return (this._requireTypeIdForSubtypes == requireTypeIdForSubtypes) ? this : new Value(this._idType, this._inclusionType, this._propertyName, this._defaultImpl, this._idVisible, requireTypeIdForSubtypes);
        }
        
        @Override
        public Class<JsonTypeInfo> valueFor() {
            return JsonTypeInfo.class;
        }
        
        public Class<?> getDefaultImpl() {
            return this._defaultImpl;
        }
        
        public Id getIdType() {
            return this._idType;
        }
        
        public As getInclusionType() {
            return this._inclusionType;
        }
        
        public String getPropertyName() {
            return this._propertyName;
        }
        
        public boolean getIdVisible() {
            return this._idVisible;
        }
        
        public Boolean getRequireTypeIdForSubtypes() {
            return this._requireTypeIdForSubtypes;
        }
        
        public static boolean isEnabled(final Value v) {
            return v != null && v._idType != null && v._idType != Id.NONE;
        }
        
        @Override
        public String toString() {
            return String.format("JsonTypeInfo.Value(idType=%s,includeAs=%s,propertyName=%s,defaultImpl=%s,idVisible=%s,requireTypeIdForSubtypes=%s)", this._idType, this._inclusionType, this._propertyName, (this._defaultImpl == null) ? "NULL" : this._defaultImpl.getName(), this._idVisible, this._requireTypeIdForSubtypes);
        }
        
        @Override
        public int hashCode() {
            int hashCode = 1;
            hashCode = 31 * hashCode + ((this._idType != null) ? this._idType.hashCode() : 0);
            hashCode = 31 * hashCode + ((this._inclusionType != null) ? this._inclusionType.hashCode() : 0);
            hashCode = 31 * hashCode + ((this._propertyName != null) ? this._propertyName.hashCode() : 0);
            hashCode = 31 * hashCode + ((this._defaultImpl != null) ? this._defaultImpl.hashCode() : 0);
            hashCode = 31 * hashCode + (this._requireTypeIdForSubtypes ? 11 : -17);
            hashCode = 31 * hashCode + (this._idVisible ? 11 : -17);
            return hashCode;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this || (o != null && o.getClass() == this.getClass() && _equals(this, (Value)o));
        }
        
        private static boolean _equals(final Value a, final Value b) {
            return a._idType == b._idType && a._inclusionType == b._inclusionType && a._defaultImpl == b._defaultImpl && a._idVisible == b._idVisible && _equal(a._propertyName, b._propertyName) && _equal(a._requireTypeIdForSubtypes, b._requireTypeIdForSubtypes);
        }
        
        private static <T> boolean _equal(final T value1, final T value2) {
            if (value1 == null) {
                return value2 == null;
            }
            return value2 != null && value1.equals(value2);
        }
        
        static {
            EMPTY = new Value(Id.NONE, As.PROPERTY, null, null, false, null);
        }
    }
}
