// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.type;

public final class PrimitiveWrapperHelper
{
    private PrimitiveWrapperHelper() {
    }
    
    public static <X> PrimitiveWrapperDescriptor<X> getDescriptorByPrimitiveType(final Class<X> primitiveClazz) {
        if (!primitiveClazz.isPrimitive()) {
            throw new IllegalArgumentException("Given class is not a primitive type : " + primitiveClazz.getName());
        }
        if (Boolean.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)BooleanDescriptor.INSTANCE;
        }
        if (Character.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)CharacterDescriptor.INSTANCE;
        }
        if (Byte.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)ByteDescriptor.INSTANCE;
        }
        if (Short.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)ShortDescriptor.INSTANCE;
        }
        if (Integer.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)IntegerDescriptor.INSTANCE;
        }
        if (Long.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)LongDescriptor.INSTANCE;
        }
        if (Float.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)FloatDescriptor.INSTANCE;
        }
        if (Double.TYPE == primitiveClazz) {
            return (PrimitiveWrapperDescriptor<X>)DoubleDescriptor.INSTANCE;
        }
        if (Void.TYPE == primitiveClazz) {
            throw new IllegalArgumentException("void, as primitive type, has no wrapper equivalent");
        }
        throw new IllegalArgumentException("Unrecognized primitive type class : " + primitiveClazz.getName());
    }
    
    public static <X> PrimitiveWrapperDescriptor<X> getDescriptorByWrapperType(final Class<X> wrapperClass) {
        if (wrapperClass.isPrimitive()) {
            throw new IllegalArgumentException("Given class is a primitive type : " + wrapperClass.getName());
        }
        if (Boolean.class.equals(wrapperClass)) {
            return (PrimitiveWrapperDescriptor<X>)BooleanDescriptor.INSTANCE;
        }
        if (Character.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)CharacterDescriptor.INSTANCE;
        }
        if (Byte.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)ByteDescriptor.INSTANCE;
        }
        if (Short.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)ShortDescriptor.INSTANCE;
        }
        if (Integer.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)IntegerDescriptor.INSTANCE;
        }
        if (Long.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)LongDescriptor.INSTANCE;
        }
        if (Float.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)FloatDescriptor.INSTANCE;
        }
        if (Double.class == wrapperClass) {
            return (PrimitiveWrapperDescriptor<X>)DoubleDescriptor.INSTANCE;
        }
        throw new IllegalArgumentException("Unrecognized wrapper type class : " + wrapperClass.getName());
    }
    
    public static boolean isWrapper(final Class<?> clazz) {
        try {
            getDescriptorByWrapperType(clazz);
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public static boolean arePrimitiveWrapperEquivalents(final Class converterDefinedType, final Class propertyType) {
        if (converterDefinedType.isPrimitive()) {
            return getDescriptorByPrimitiveType((Class<Object>)converterDefinedType).getWrapperClass().equals(propertyType);
        }
        return propertyType.isPrimitive() && getDescriptorByPrimitiveType((Class<Object>)propertyType).getWrapperClass().equals(converterDefinedType);
    }
    
    public static class BooleanDescriptor implements PrimitiveWrapperDescriptor<Boolean>
    {
        public static final BooleanDescriptor INSTANCE;
        
        private BooleanDescriptor() {
        }
        
        @Override
        public Class<Boolean> getPrimitiveClass() {
            return Boolean.TYPE;
        }
        
        @Override
        public Class<Boolean> getWrapperClass() {
            return Boolean.class;
        }
        
        static {
            INSTANCE = new BooleanDescriptor();
        }
    }
    
    public static class CharacterDescriptor implements PrimitiveWrapperDescriptor<Character>
    {
        public static final CharacterDescriptor INSTANCE;
        
        private CharacterDescriptor() {
        }
        
        @Override
        public Class<Character> getPrimitiveClass() {
            return Character.TYPE;
        }
        
        @Override
        public Class<Character> getWrapperClass() {
            return Character.class;
        }
        
        static {
            INSTANCE = new CharacterDescriptor();
        }
    }
    
    public static class ByteDescriptor implements PrimitiveWrapperDescriptor<Byte>
    {
        public static final ByteDescriptor INSTANCE;
        
        private ByteDescriptor() {
        }
        
        @Override
        public Class<Byte> getPrimitiveClass() {
            return Byte.TYPE;
        }
        
        @Override
        public Class<Byte> getWrapperClass() {
            return Byte.class;
        }
        
        static {
            INSTANCE = new ByteDescriptor();
        }
    }
    
    public static class ShortDescriptor implements PrimitiveWrapperDescriptor<Short>
    {
        public static final ShortDescriptor INSTANCE;
        
        private ShortDescriptor() {
        }
        
        @Override
        public Class<Short> getPrimitiveClass() {
            return Short.TYPE;
        }
        
        @Override
        public Class<Short> getWrapperClass() {
            return Short.class;
        }
        
        static {
            INSTANCE = new ShortDescriptor();
        }
    }
    
    public static class IntegerDescriptor implements PrimitiveWrapperDescriptor<Integer>
    {
        public static final IntegerDescriptor INSTANCE;
        
        private IntegerDescriptor() {
        }
        
        @Override
        public Class<Integer> getPrimitiveClass() {
            return Integer.TYPE;
        }
        
        @Override
        public Class<Integer> getWrapperClass() {
            return Integer.class;
        }
        
        static {
            INSTANCE = new IntegerDescriptor();
        }
    }
    
    public static class LongDescriptor implements PrimitiveWrapperDescriptor<Long>
    {
        public static final LongDescriptor INSTANCE;
        
        private LongDescriptor() {
        }
        
        @Override
        public Class<Long> getPrimitiveClass() {
            return Long.TYPE;
        }
        
        @Override
        public Class<Long> getWrapperClass() {
            return Long.class;
        }
        
        static {
            INSTANCE = new LongDescriptor();
        }
    }
    
    public static class FloatDescriptor implements PrimitiveWrapperDescriptor<Float>
    {
        public static final FloatDescriptor INSTANCE;
        
        private FloatDescriptor() {
        }
        
        @Override
        public Class<Float> getPrimitiveClass() {
            return Float.TYPE;
        }
        
        @Override
        public Class<Float> getWrapperClass() {
            return Float.class;
        }
        
        static {
            INSTANCE = new FloatDescriptor();
        }
    }
    
    public static class DoubleDescriptor implements PrimitiveWrapperDescriptor<Double>
    {
        public static final DoubleDescriptor INSTANCE;
        
        private DoubleDescriptor() {
        }
        
        @Override
        public Class<Double> getPrimitiveClass() {
            return Double.TYPE;
        }
        
        @Override
        public Class<Double> getWrapperClass() {
            return Double.class;
        }
        
        static {
            INSTANCE = new DoubleDescriptor();
        }
    }
    
    public interface PrimitiveWrapperDescriptor<T>
    {
        Class<T> getPrimitiveClass();
        
        Class<T> getWrapperClass();
    }
}
