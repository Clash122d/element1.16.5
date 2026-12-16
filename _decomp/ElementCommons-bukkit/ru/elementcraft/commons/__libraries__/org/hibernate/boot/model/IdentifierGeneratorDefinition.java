// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import java.util.HashMap;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.SequenceGenerator;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Index;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.UniqueConstraint;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TableGenerator;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.internal.GenerationStrategyInterpreter;
import ru.elementcraft.commons.__libraries__.org.hibernate.AnnotationException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.Map;
import java.io.Serializable;

public class IdentifierGeneratorDefinition implements Serializable
{
    private final String name;
    private final String strategy;
    private final Map<String, String> parameters;
    
    public IdentifierGeneratorDefinition(final String name, final String strategy, final Map<String, String> parameters) {
        this.name = name;
        this.strategy = strategy;
        this.parameters = (CollectionHelper.isEmpty(parameters) ? Collections.emptyMap() : Collections.unmodifiableMap((Map<? extends String, ? extends String>)parameters));
    }
    
    public IdentifierGeneratorDefinition(final String name, final Map<String, String> parameters) {
        this(name, name, parameters);
    }
    
    public IdentifierGeneratorDefinition(final String name) {
        this(name, name);
    }
    
    public IdentifierGeneratorDefinition(final String name, final String strategy) {
        this.name = name;
        this.strategy = strategy;
        this.parameters = Collections.emptyMap();
    }
    
    public String getStrategy() {
        return this.strategy;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<String, String> getParameters() {
        return this.parameters;
    }
    
    @Internal
    public static IdentifierGeneratorDefinition createImplicit(final String name, final Class<?> idType, final String generatorName, GenerationType generationType) {
        if (generationType == null) {
            generationType = GenerationType.SEQUENCE;
        }
        switch (generationType) {
            case SEQUENCE: {
                return buildSequenceGeneratorDefinition(name);
            }
            case TABLE: {
                return buildTableGeneratorDefinition(name);
            }
            case IDENTITY: {
                throw new AnnotationException("@GeneratedValue annotation specified 'strategy=IDENTITY' and 'generator' but the generator name is unnecessary");
            }
            case UUID: {
                throw new AnnotationException("@GeneratedValue annotation specified 'strategy=UUID' and 'generator' but the generator name is unnecessary");
            }
            case AUTO: {
                final String strategyName = GenerationStrategyInterpreter.STRATEGY_INTERPRETER.determineGeneratorName(generationType, new GenerationStrategyInterpreter.GeneratorNameDeterminationContext() {
                    @Override
                    public Class<?> getIdType() {
                        return idType;
                    }
                    
                    @Override
                    public String getGeneratedValueGeneratorName() {
                        return generatorName;
                    }
                });
                return new IdentifierGeneratorDefinition(name, strategyName, Collections.singletonMap("GENERATOR_NAME", name));
            }
            default: {
                throw new AssertionFailure("unknown generator type: " + generationType);
            }
        }
    }
    
    private static IdentifierGeneratorDefinition buildTableGeneratorDefinition(final String name) {
        final Builder builder = new Builder();
        GenerationStrategyInterpreter.STRATEGY_INTERPRETER.interpretTableGenerator(new TableGenerator() {
            @Override
            public String name() {
                return name;
            }
            
            @Override
            public String table() {
                return "";
            }
            
            @Override
            public int initialValue() {
                return 0;
            }
            
            @Override
            public int allocationSize() {
                return 50;
            }
            
            @Override
            public String catalog() {
                return "";
            }
            
            @Override
            public String schema() {
                return "";
            }
            
            @Override
            public String pkColumnName() {
                return "";
            }
            
            @Override
            public String valueColumnName() {
                return "";
            }
            
            @Override
            public String pkColumnValue() {
                return "";
            }
            
            @Override
            public UniqueConstraint[] uniqueConstraints() {
                return new UniqueConstraint[0];
            }
            
            @Override
            public Index[] indexes() {
                return new Index[0];
            }
            
            @Override
            public Class<? extends Annotation> annotationType() {
                return TableGenerator.class;
            }
        }, builder);
        return builder.build();
    }
    
    private static IdentifierGeneratorDefinition buildSequenceGeneratorDefinition(final String name) {
        final Builder builder = new Builder();
        GenerationStrategyInterpreter.STRATEGY_INTERPRETER.interpretSequenceGenerator(new SequenceGenerator() {
            @Override
            public String name() {
                return name;
            }
            
            @Override
            public String sequenceName() {
                return "";
            }
            
            @Override
            public String catalog() {
                return "";
            }
            
            @Override
            public String schema() {
                return "";
            }
            
            @Override
            public int initialValue() {
                return 1;
            }
            
            @Override
            public int allocationSize() {
                return 50;
            }
            
            @Override
            public Class<? extends Annotation> annotationType() {
                return SequenceGenerator.class;
            }
        }, builder);
        return builder.build();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof IdentifierGeneratorDefinition)) {
            return false;
        }
        final IdentifierGeneratorDefinition that = (IdentifierGeneratorDefinition)o;
        return Objects.equals(this.name, that.name) && Objects.equals(this.strategy, that.strategy) && Objects.equals(this.parameters, that.parameters);
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + ((this.strategy != null) ? this.strategy.hashCode() : 0);
        result = 31 * result + ((this.parameters != null) ? this.parameters.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "IdentifierGeneratorDefinition{name='" + this.name + "', strategy='" + this.strategy + "', parameters=" + this.parameters;
    }
    
    public static class Builder
    {
        private String name;
        private String strategy;
        private Map<String, String> parameters;
        
        public String getName() {
            return this.name;
        }
        
        public void setName(final String name) {
            this.name = name;
        }
        
        public String getStrategy() {
            return this.strategy;
        }
        
        public void setStrategy(final String strategy) {
            this.strategy = strategy;
        }
        
        public void addParam(final String name, final String value) {
            this.parameters().put(name, value);
        }
        
        private Map<String, String> parameters() {
            if (this.parameters == null) {
                this.parameters = new HashMap<String, String>();
            }
            return this.parameters;
        }
        
        public void addParams(final Map<String, String> parameters) {
            this.parameters().putAll(parameters);
        }
        
        public IdentifierGeneratorDefinition build() {
            return new IdentifierGeneratorDefinition(this.name, this.strategy, this.parameters);
        }
    }
}
