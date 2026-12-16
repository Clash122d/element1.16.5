// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.codec;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonParseException;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonProcessingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JsonMappingException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonGenerationException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.FormatSchema;
import java.io.OutputStream;
import com.fasterxml.jackson.dataformat.avro.AvroMapper;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.dataformat.avro.AvroFactory;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.avro.AvroSchema;

public class AvroJacksonCodec extends JsonJacksonCodec
{
    public AvroJacksonCodec(final Class<?> type, final AvroSchema schema) {
        super((ObjectMapper)new AvroExtendedMapper(type, schema));
    }
    
    public AvroJacksonCodec(final ClassLoader classLoader) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, new ObjectMapper((JsonFactory)new AvroFactory())));
    }
    
    public AvroJacksonCodec(final ClassLoader classLoader, final AvroJacksonCodec codec) {
        super(JsonJacksonCodec.createObjectMapper(classLoader, codec.mapObjectMapper.copy()));
    }
    
    @Override
    protected void initTypeInclusion(final ObjectMapper mapObjectMapper) {
    }
    
    public static class AvroExtendedMapper extends AvroMapper
    {
        private static final long serialVersionUID = -560070554221164163L;
        private final AvroSchema schema;
        private final Class<?> type;
        
        public AvroExtendedMapper(final Class<?> type, final AvroSchema schema) {
            this.type = type;
            this.schema = schema;
        }
        
        public AvroMapper copy() {
            this._checkInvalidCopy((Class)AvroExtendedMapper.class);
            return new AvroExtendedMapper(this.type, this.schema);
        }
        
        public void writeValue(final OutputStream out, final Object value) throws IOException, JsonGenerationException, JsonMappingException {
            this.writerFor((Class)this.type).with((FormatSchema)this.schema).writeValue(out, value);
        }
        
        public byte[] writeValueAsBytes(final Object value) throws JsonProcessingException {
            return this.writerFor((Class)this.type).with((FormatSchema)this.schema).writeValueAsBytes(value);
        }
        
        public <T> T readValue(final InputStream src, final Class<T> valueType) throws IOException, JsonParseException, JsonMappingException {
            return this.readerFor((Class)this.type).with((FormatSchema)this.schema).readValue(src);
        }
    }
}
