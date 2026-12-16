// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.convert;

class ConverterImpl extends Converter
{
    private PropertyConverter getConverterForType(final Class clazz) {
        Class superclass = clazz;
        PropertyConverter value;
        while ((value = Converter.getInstance().converters.get(superclass)) == null) {
            if ((superclass = superclass.getSuperclass()) == null) {
                return null;
            }
        }
        return value;
    }
    
    @Override
    public Object toObject(final String s, final Class clazz, final String s2) throws ConversionException {
        if (s == null) {
            return null;
        }
        if (clazz == null) {
            throw new MissingTypeException();
        }
        final PropertyConverter converterForType = this.getConverterForType(clazz);
        if (converterForType == null) {
            throw new NoAvailableConverterException("Cannot convert to object, no converter available for type \"" + clazz.getName() + "\"");
        }
        return converterForType.toObject(s, clazz, s2);
    }
    
    @Override
    public String toString(final Object o, final String s) throws ConversionException {
        if (o == null) {
            return null;
        }
        final PropertyConverter converterForType = this.getConverterForType(o.getClass());
        if (converterForType == null) {
            throw new NoAvailableConverterException("Cannot object to string, no converter available for type \"" + o.getClass().getName() + "\"");
        }
        return converterForType.toString(o, s);
    }
}
