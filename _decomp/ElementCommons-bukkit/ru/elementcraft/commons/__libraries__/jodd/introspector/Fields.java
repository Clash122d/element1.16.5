// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import java.util.Iterator;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Collections;
import java.lang.reflect.Field;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import java.util.Map;

public class Fields
{
    protected final ClassDescriptor classDescriptor;
    protected final Map<String, FieldDescriptor> fieldsMap;
    private FieldDescriptor[] allFields;
    
    public Fields(final ClassDescriptor classDescriptor) {
        this.classDescriptor = classDescriptor;
        this.fieldsMap = this.inspectFields();
    }
    
    private Map<String, FieldDescriptor> inspectFields() {
        if (this.classDescriptor.isSystemClass()) {
            return this.emptyFields();
        }
        final boolean scanAccessible = this.classDescriptor.isScanAccessible();
        final Class type = this.classDescriptor.getType();
        final Field[] fields = scanAccessible ? ClassUtil.getAccessibleFields(type) : ClassUtil.getSupportedFields(type);
        final HashMap<String, FieldDescriptor> map = new HashMap<String, FieldDescriptor>(fields.length);
        for (final Field field : fields) {
            final String fieldName = field.getName();
            if (!fieldName.equals("serialVersionUID")) {
                map.put(fieldName, this.createFieldDescriptor(field));
            }
        }
        return map;
    }
    
    private Map<String, FieldDescriptor> emptyFields() {
        this.allFields = FieldDescriptor.EMPTY_ARRAY;
        return Collections.emptyMap();
    }
    
    protected FieldDescriptor createFieldDescriptor(final Field field) {
        return new FieldDescriptor(this.classDescriptor, field);
    }
    
    public FieldDescriptor getFieldDescriptor(final String name) {
        return this.fieldsMap.get(name);
    }
    
    public FieldDescriptor[] getAllFieldDescriptors() {
        if (this.allFields == null) {
            final FieldDescriptor[] allFields = new FieldDescriptor[this.fieldsMap.size()];
            int index = 0;
            for (final FieldDescriptor fieldDescriptor : this.fieldsMap.values()) {
                allFields[index] = fieldDescriptor;
                ++index;
            }
            Arrays.sort(allFields, Comparator.comparing(fd -> fd.getField().getName()));
            this.allFields = allFields;
        }
        return this.allFields;
    }
}
