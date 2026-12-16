// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.LoadingLogger;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.entity.EntityInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.EntityKey;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.JdbcValuesMappingResolution;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowTransformer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerData;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.spi.RowReader;

public class StandardRowReader<T> implements RowReader<T>
{
    private final DomainResultAssembler<?>[] resultAssemblers;
    private final Initializer<InitializerData>[] resultInitializers;
    private final InitializerData[] resultInitializersData;
    private final Initializer<InitializerData>[] initializers;
    private final InitializerData[] initializersData;
    private final Initializer<InitializerData>[] sortedForResolveInstance;
    private final InitializerData[] sortedForResolveInstanceData;
    private final boolean hasCollectionInitializers;
    private final RowTransformer<T> rowTransformer;
    private final Class<T> domainResultJavaType;
    private final ComponentType componentType;
    private final Class<?> resultElementClass;
    private static final Logger LOGGER;
    
    public StandardRowReader(final JdbcValuesMappingResolution jdbcValuesMappingResolution, final RowTransformer<T> rowTransformer, final Class<T> domainResultJavaType) {
        this(jdbcValuesMappingResolution.getDomainResultAssemblers(), jdbcValuesMappingResolution.getResultInitializers(), jdbcValuesMappingResolution.getInitializers(), jdbcValuesMappingResolution.getSortedForResolveInstance(), jdbcValuesMappingResolution.hasCollectionInitializers(), rowTransformer, domainResultJavaType);
    }
    
    public StandardRowReader(final DomainResultAssembler<?>[] resultAssemblers, final Initializer<?>[] resultInitializers, final Initializer<?>[] initializers, final Initializer<?>[] sortedForResolveInitializers, final boolean hasCollectionInitializers, final RowTransformer<T> rowTransformer, final Class<T> domainResultJavaType) {
        this.resultAssemblers = resultAssemblers;
        this.resultInitializers = (Initializer<InitializerData>[])resultInitializers;
        this.resultInitializersData = new InitializerData[resultInitializers.length];
        this.initializers = (Initializer<InitializerData>[])initializers;
        this.initializersData = new InitializerData[initializers.length];
        this.sortedForResolveInstance = (Initializer<InitializerData>[])sortedForResolveInitializers;
        this.sortedForResolveInstanceData = new InitializerData[this.sortedForResolveInstance.length];
        this.hasCollectionInitializers = hasCollectionInitializers;
        this.rowTransformer = (((rowTransformer == RowTransformerArrayImpl.INSTANCE && resultAssemblers.length != 1) || rowTransformer == RowTransformerStandardImpl.INSTANCE || (rowTransformer == RowTransformerSingularReturnImpl.INSTANCE && resultAssemblers.length == 1)) ? null : rowTransformer);
        this.domainResultJavaType = domainResultJavaType;
        if (domainResultJavaType == null || domainResultJavaType == Object[].class || domainResultJavaType == Object.class || !domainResultJavaType.isArray() || (resultAssemblers.length == 1 && domainResultJavaType == resultAssemblers[0].getAssembledJavaType().getJavaTypeClass())) {
            this.resultElementClass = Object.class;
            this.componentType = ComponentType.OBJECT;
        }
        else {
            this.resultElementClass = domainResultJavaType.getComponentType();
            this.componentType = ComponentType.determineComponentType(domainResultJavaType);
        }
    }
    
    @Override
    public Class<T> getDomainResultResultJavaType() {
        return this.domainResultJavaType;
    }
    
    @Override
    public List<JavaType<?>> getResultJavaTypes() {
        final List<JavaType<?>> javaTypes = new ArrayList<JavaType<?>>(this.resultAssemblers.length);
        for (final DomainResultAssembler resultAssembler : this.resultAssemblers) {
            javaTypes.add(resultAssembler.getAssembledJavaType());
        }
        return javaTypes;
    }
    
    @Override
    public int getInitializerCount() {
        return this.initializers.length;
    }
    
    @Override
    public EntityKey resolveSingleResultEntityKey(final RowProcessingState rowProcessingState) {
        final EntityInitializer<?> entityInitializer = (this.resultInitializers.length == 0) ? null : this.resultInitializers[0].asEntityInitializer();
        if (entityInitializer == null) {
            return null;
        }
        final EntityKey entityKey = entityInitializer.resolveEntityKeyOnly(rowProcessingState);
        this.finishUpRow();
        return entityKey;
    }
    
    @Override
    public boolean hasCollectionInitializers() {
        return this.hasCollectionInitializers;
    }
    
    @Override
    public T readRow(final RowProcessingState rowProcessingState) {
        this.coordinateInitializers(rowProcessingState);
        T result;
        if (this.componentType != ComponentType.OBJECT) {
            result = this.readPrimitiveRow(rowProcessingState);
        }
        else if (this.resultAssemblers.length == 1 && this.rowTransformer == null) {
            result = (T)this.resultAssemblers[0].assemble(rowProcessingState);
        }
        else {
            final Object[] resultRow = (Object[])Array.newInstance(this.resultElementClass, this.resultAssemblers.length);
            for (int i = 0; i < this.resultAssemblers.length; ++i) {
                resultRow[i] = this.resultAssemblers[i].assemble(rowProcessingState);
            }
            result = (T)((this.rowTransformer == null) ? resultRow : this.rowTransformer.transformRow(resultRow));
        }
        this.finishUpRow();
        return result;
    }
    
    private T readPrimitiveRow(final RowProcessingState rowProcessingState) {
        switch (this.componentType) {
            case BOOLEAN: {
                final boolean[] resultBooleanRow = new boolean[this.resultAssemblers.length];
                for (int i = 0; i < this.resultAssemblers.length; ++i) {
                    resultBooleanRow[i] = (boolean)this.resultAssemblers[i].assemble(rowProcessingState);
                }
                return (T)(Object)resultBooleanRow;
            }
            case BYTE: {
                final byte[] resultByteRow = new byte[this.resultAssemblers.length];
                for (int j = 0; j < this.resultAssemblers.length; ++j) {
                    resultByteRow[j] = (byte)this.resultAssemblers[j].assemble(rowProcessingState);
                }
                return (T)(Object)resultByteRow;
            }
            case CHAR: {
                final char[] resultCharRow = new char[this.resultAssemblers.length];
                for (int k = 0; k < this.resultAssemblers.length; ++k) {
                    resultCharRow[k] = (char)this.resultAssemblers[k].assemble(rowProcessingState);
                }
                return (T)(Object)resultCharRow;
            }
            case SHORT: {
                final short[] resultShortRow = new short[this.resultAssemblers.length];
                for (int l = 0; l < this.resultAssemblers.length; ++l) {
                    resultShortRow[l] = (short)this.resultAssemblers[l].assemble(rowProcessingState);
                }
                return (T)(Object)resultShortRow;
            }
            case INT: {
                final int[] resultIntRow = new int[this.resultAssemblers.length];
                for (int m = 0; m < this.resultAssemblers.length; ++m) {
                    resultIntRow[m] = (int)this.resultAssemblers[m].assemble(rowProcessingState);
                }
                return (T)(Object)resultIntRow;
            }
            case LONG: {
                final long[] resultLongRow = new long[this.resultAssemblers.length];
                for (int i2 = 0; i2 < this.resultAssemblers.length; ++i2) {
                    resultLongRow[i2] = (long)this.resultAssemblers[i2].assemble(rowProcessingState);
                }
                return (T)(Object)resultLongRow;
            }
            case FLOAT: {
                final float[] resultFloatRow = new float[this.resultAssemblers.length];
                for (int i3 = 0; i3 < this.resultAssemblers.length; ++i3) {
                    resultFloatRow[i3] = (float)this.resultAssemblers[i3].assemble(rowProcessingState);
                }
                return (T)(Object)resultFloatRow;
            }
            case DOUBLE: {
                final double[] resultDoubleRow = new double[this.resultAssemblers.length];
                for (int i4 = 0; i4 < this.resultAssemblers.length; ++i4) {
                    resultDoubleRow[i4] = (double)this.resultAssemblers[i4].assemble(rowProcessingState);
                }
                return (T)(Object)resultDoubleRow;
            }
            default: {
                throw new AssertionError((Object)"Object should be handled specially");
            }
        }
    }
    
    private void finishUpRow() {
        for (final InitializerData data : this.initializersData) {
            data.setState(Initializer.State.UNINITIALIZED);
        }
    }
    
    private void coordinateInitializers(final RowProcessingState rowProcessingState) {
        for (int i = 0; i < this.resultInitializers.length; ++i) {
            this.resultInitializers[i].resolveKey(this.resultInitializersData[i]);
        }
        for (int i = 0; i < this.sortedForResolveInstance.length; ++i) {
            if (this.sortedForResolveInstanceData[i].getState() == Initializer.State.KEY_RESOLVED) {
                this.sortedForResolveInstance[i].resolveInstance(this.sortedForResolveInstanceData[i]);
            }
        }
        for (int i = 0; i < this.initializers.length; ++i) {
            if (this.initializersData[i].getState() == Initializer.State.RESOLVED) {
                this.initializers[i].initializeInstance(this.initializersData[i]);
            }
        }
    }
    
    @Override
    public void startLoading(final RowProcessingState processingState) {
        for (int i = 0; i < this.resultInitializers.length; ++i) {
            final Initializer<?> initializer = this.resultInitializers[i];
            initializer.startLoading(processingState);
            this.resultInitializersData[i] = (InitializerData)initializer.getData(processingState);
        }
        for (int i = 0; i < this.sortedForResolveInstance.length; ++i) {
            this.sortedForResolveInstanceData[i] = this.sortedForResolveInstance[i].getData(processingState);
        }
        for (int i = 0; i < this.initializers.length; ++i) {
            this.initializersData[i] = this.initializers[i].getData(processingState);
        }
    }
    
    @Override
    public void finishUp(final RowProcessingState rowProcessingState) {
        for (int i = 0; i < this.initializers.length; ++i) {
            this.initializers[i].endLoading(this.initializersData[i]);
        }
    }
    
    static {
        LOGGER = LoadingLogger.LOGGER;
    }
    
    enum ComponentType
    {
        BOOLEAN((Class<?>)Boolean.TYPE), 
        BYTE((Class<?>)Byte.TYPE), 
        SHORT((Class<?>)Short.TYPE), 
        CHAR((Class<?>)Character.TYPE), 
        INT((Class<?>)Integer.TYPE), 
        LONG((Class<?>)Long.TYPE), 
        FLOAT((Class<?>)Float.TYPE), 
        DOUBLE((Class<?>)Double.TYPE), 
        OBJECT((Class<?>)Object.class);
        
        private final Class<?> componentType;
        
        private ComponentType(final Class<?> componentType) {
            this.componentType = componentType;
        }
        
        public static ComponentType determineComponentType(final Class<?> resultType) {
            if (resultType == boolean[].class) {
                return ComponentType.BOOLEAN;
            }
            if (resultType == byte[].class) {
                return ComponentType.BYTE;
            }
            if (resultType == short[].class) {
                return ComponentType.SHORT;
            }
            if (resultType == char[].class) {
                return ComponentType.CHAR;
            }
            if (resultType == int[].class) {
                return ComponentType.INT;
            }
            if (resultType == long[].class) {
                return ComponentType.LONG;
            }
            if (resultType == float[].class) {
                return ComponentType.FLOAT;
            }
            if (resultType == double[].class) {
                return ComponentType.DOUBLE;
            }
            return ComponentType.OBJECT;
        }
        
        public Class<?> getComponentType() {
            return this.componentType;
        }
    }
}
