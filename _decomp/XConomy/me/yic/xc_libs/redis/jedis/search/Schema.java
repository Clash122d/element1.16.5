// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.search;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.CommandArguments;
import me.yic.xc_libs.redis.jedis.params.IParams;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

public class Schema
{
    @Deprecated
    public final List<Field> fields;
    
    public Schema() {
        this.fields = new ArrayList<Field>();
    }
    
    public static Schema from(final Field... fields) {
        final Schema schema = new Schema();
        for (final Field field : fields) {
            schema.addField(field);
        }
        return schema;
    }
    
    public Schema addTextField(final String name, final double weight) {
        this.fields.add(new TextField(name, weight));
        return this;
    }
    
    public Schema addSortableTextField(final String name, final double weight) {
        this.fields.add(new TextField(name, weight, true));
        return this;
    }
    
    public Schema addGeoField(final String name) {
        this.fields.add(new Field(name, FieldType.GEO, false));
        return this;
    }
    
    public Schema addNumericField(final String name) {
        this.fields.add(new Field(name, FieldType.NUMERIC, false));
        return this;
    }
    
    public Schema addSortableNumericField(final String name) {
        this.fields.add(new Field(name, FieldType.NUMERIC, true));
        return this;
    }
    
    public Schema addTagField(final String name) {
        this.fields.add(new TagField(name));
        return this;
    }
    
    public Schema addTagField(final String name, final String separator) {
        this.fields.add(new TagField(name, separator));
        return this;
    }
    
    public Schema addTagField(final String name, final boolean caseSensitive) {
        this.fields.add(new TagField(name, caseSensitive, false));
        return this;
    }
    
    public Schema addTagField(final String name, final String separator, final boolean caseSensitive) {
        this.fields.add(new TagField(name, separator, caseSensitive, false));
        return this;
    }
    
    public Schema addSortableTagField(final String name, final String separator) {
        this.fields.add(new TagField(name, separator, true));
        return this;
    }
    
    public Schema addSortableTagField(final String name, final boolean caseSensitive) {
        this.fields.add(new TagField(name, caseSensitive, true));
        return this;
    }
    
    public Schema addSortableTagField(final String name, final String separator, final boolean caseSensitive) {
        this.fields.add(new TagField(name, separator, caseSensitive, true));
        return this;
    }
    
    public Schema addVectorField(final String name, final VectorField.VectorAlgo algorithm, final Map<String, Object> attributes) {
        this.fields.add(new VectorField(name, algorithm, attributes));
        return this;
    }
    
    public Schema addFlatVectorField(final String name, final Map<String, Object> attributes) {
        this.fields.add(new VectorField(name, VectorField.VectorAlgo.FLAT, attributes));
        return this;
    }
    
    public Schema addHNSWVectorField(final String name, final Map<String, Object> attributes) {
        this.fields.add(new VectorField(name, VectorField.VectorAlgo.HNSW, attributes));
        return this;
    }
    
    public Schema addField(final Field field) {
        this.fields.add(field);
        return this;
    }
    
    public Schema as(final String attribute) {
        this.fields.get(this.fields.size() - 1).as(attribute);
        return this;
    }
    
    @Override
    public String toString() {
        return "Schema{fields=" + this.fields + "}";
    }
    
    public enum FieldType
    {
        TAG, 
        TEXT, 
        GEO, 
        NUMERIC, 
        VECTOR;
    }
    
    public static class Field implements IParams
    {
        protected final FieldName fieldName;
        @Deprecated
        public final String name;
        @Deprecated
        public final FieldType type;
        @Deprecated
        public final boolean sortable;
        @Deprecated
        public final boolean noIndex;
        
        public Field(final String name, final FieldType type) {
            this(name, type, false, false);
        }
        
        public Field(final String name, final FieldType type, final boolean sortable) {
            this(name, type, sortable, false);
        }
        
        public Field(final String name, final FieldType type, final boolean sortable, final boolean noindex) {
            this(FieldName.of(name), type, sortable, noindex);
        }
        
        public Field(final FieldName name, final FieldType type) {
            this(name, type, false, false);
        }
        
        public Field(final FieldName name, final FieldType type, final boolean sortable, final boolean noIndex) {
            this.fieldName = name;
            this.name = this.fieldName.getName();
            this.type = type;
            this.sortable = sortable;
            this.noIndex = noIndex;
        }
        
        public void as(final String attribute) {
            this.fieldName.as(attribute);
        }
        
        @Override
        public final void addParams(final CommandArguments args) {
            this.fieldName.addParams(args);
            args.add(this.type.name());
            this.addTypeArgs(args);
            if (this.sortable) {
                args.add("SORTABLE");
            }
            if (this.noIndex) {
                args.add("NOINDEX");
            }
        }
        
        protected void addTypeArgs(final CommandArguments args) {
        }
        
        @Override
        public String toString() {
            return "Field{name='" + this.fieldName + "', type=" + this.type + ", sortable=" + this.sortable + ", noindex=" + this.noIndex + "}";
        }
    }
    
    public static class TextField extends Field
    {
        private final double weight;
        private final boolean nostem;
        private final String phonetic;
        
        public TextField(final String name) {
            this(name, 1.0);
        }
        
        public TextField(final FieldName name) {
            this(name, 1.0, false, false, false, null);
        }
        
        public TextField(final String name, final double weight) {
            this(name, weight, false);
        }
        
        public TextField(final String name, final double weight, final boolean sortable) {
            this(name, weight, sortable, false);
        }
        
        public TextField(final String name, final double weight, final boolean sortable, final boolean nostem) {
            this(name, weight, sortable, nostem, false);
        }
        
        public TextField(final String name, final double weight, final boolean sortable, final boolean nostem, final boolean noindex) {
            this(name, weight, sortable, nostem, noindex, null);
        }
        
        public TextField(final String name, final double weight, final boolean sortable, final boolean nostem, final boolean noindex, final String phonetic) {
            super(name, FieldType.TEXT, sortable, noindex);
            this.weight = weight;
            this.nostem = nostem;
            this.phonetic = phonetic;
        }
        
        public TextField(final FieldName name, final double weight, final boolean sortable, final boolean nostem, final boolean noindex, final String phonetic) {
            super(name, FieldType.TEXT, sortable, noindex);
            this.weight = weight;
            this.nostem = nostem;
            this.phonetic = phonetic;
        }
        
        @Override
        protected void addTypeArgs(final CommandArguments args) {
            if (this.weight != 1.0) {
                args.add("WEIGHT");
                args.add(Double.toString(this.weight));
            }
            if (this.nostem) {
                args.add("NOSTEM");
            }
            if (this.phonetic != null) {
                args.add("PHONETIC");
                args.add(this.phonetic);
            }
        }
        
        @Override
        public String toString() {
            return "TextField{name='" + this.fieldName + "', type=" + this.type + ", sortable=" + this.sortable + ", noindex=" + this.noIndex + ", weight=" + this.weight + ", nostem=" + this.nostem + ", phonetic='" + this.phonetic + "'}";
        }
    }
    
    public static class TagField extends Field
    {
        private final String separator;
        private final boolean caseSensitive;
        
        public TagField(final String name) {
            this(name, (String)null);
        }
        
        public TagField(final String name, final String separator) {
            this(name, separator, false);
        }
        
        public TagField(final String name, final boolean sortable) {
            this(name, (String)null, sortable);
        }
        
        public TagField(final String name, final String separator, final boolean sortable) {
            this(name, separator, false, sortable);
        }
        
        public TagField(final String name, final boolean caseSensitive, final boolean sortable) {
            this(name, (String)null, caseSensitive, sortable);
        }
        
        public TagField(final String name, final String separator, final boolean caseSensitive, final boolean sortable) {
            super(name, FieldType.TAG, sortable);
            this.separator = separator;
            this.caseSensitive = caseSensitive;
        }
        
        public TagField(final FieldName name, final String separator, final boolean sortable) {
            this(name, separator, false, sortable);
        }
        
        public TagField(final FieldName name, final String separator, final boolean caseSensitive, final boolean sortable) {
            super(name, FieldType.TAG, sortable, false);
            this.separator = separator;
            this.caseSensitive = caseSensitive;
        }
        
        public void addTypeArgs(final CommandArguments args) {
            if (this.separator != null) {
                args.add("SEPARATOR");
                args.add(this.separator);
            }
            if (this.caseSensitive) {
                args.add("CASESENSITIVE");
            }
        }
        
        @Override
        public String toString() {
            return "TagField{name='" + this.fieldName + "', type=" + this.type + ", sortable=" + this.sortable + ", noindex=" + this.noIndex + ", separator='" + this.separator + ", caseSensitive='" + this.caseSensitive + "'}";
        }
    }
    
    public static class VectorField extends Field
    {
        private final VectorAlgo algorithm;
        private final Map<String, Object> attributes;
        
        public VectorField(final String name, final VectorAlgo algorithm, final Map<String, Object> attributes) {
            super(name, FieldType.VECTOR);
            this.algorithm = algorithm;
            this.attributes = attributes;
        }
        
        public void addTypeArgs(final CommandArguments args) {
            args.add(this.algorithm);
            args.add(this.attributes.size() * 2);
            for (final Map.Entry<String, Object> entry : this.attributes.entrySet()) {
                args.add(entry.getKey());
                args.add(entry.getValue());
            }
        }
        
        @Override
        public String toString() {
            return "VectorField{name='" + this.fieldName + "', type=" + this.type + ", algorithm=" + this.algorithm + ", attributes=" + this.attributes + "}";
        }
        
        public enum VectorAlgo
        {
            FLAT, 
            HNSW;
        }
    }
}
