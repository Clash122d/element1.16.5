// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import org.apache.poi.util.IOUtils;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.Map;
import org.apache.poi.util.LittleEndianOutput;
import java.io.OutputStream;
import org.apache.poi.util.LittleEndianOutputStream;
import java.io.ByteArrayOutputStream;
import org.apache.poi.util.GenericRecordJsonWriter;
import org.apache.poi.util.LittleEndianInput;
import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;

public abstract class SubRecord implements Duplicatable, GenericRecord
{
    private static final int MAX_RECORD_LENGTH = 1000000;
    
    protected SubRecord() {
    }
    
    protected SubRecord(final SubRecord other) {
    }
    
    public static SubRecord createSubRecord(final LittleEndianInput in, final int cmoOt) {
        final int sid = in.readUShort();
        final int size = in.readUShort();
        final SubRecordTypes srt = SubRecordTypes.forSID(sid);
        return (SubRecord)srt.recordConstructor.apply(in, size, (srt == SubRecordTypes.UNKNOWN) ? sid : cmoOt);
    }
    
    @Override
    public final String toString() {
        return GenericRecordJsonWriter.marshal(this);
    }
    
    protected abstract int getDataSize();
    
    public byte[] serialize() {
        final int size = this.getDataSize() + 4;
        final ByteArrayOutputStream baos = new ByteArrayOutputStream(size);
        this.serialize(new LittleEndianOutputStream(baos));
        if (baos.size() != size) {
            throw new RuntimeException("write size mismatch");
        }
        return baos.toByteArray();
    }
    
    public abstract void serialize(final LittleEndianOutput p0);
    
    public boolean isTerminating() {
        return false;
    }
    
    @Override
    public abstract SubRecord copy();
    
    @Override
    public abstract SubRecordTypes getGenericRecordType();
    
    public enum SubRecordTypes
    {
        UNKNOWN(-1, (RecordConstructor<?>)UnknownSubRecord::new), 
        END(0, (RecordConstructor<?>)EndSubRecord::new), 
        GROUP_MARKER(6, (RecordConstructor<?>)GroupMarkerSubRecord::new), 
        FT_CF(7, (RecordConstructor<?>)FtCfSubRecord::new), 
        FT_PIO_GRBIT(8, (RecordConstructor<?>)FtPioGrbitSubRecord::new), 
        EMBEDDED_OBJECT_REF(9, (RecordConstructor<?>)EmbeddedObjectRefSubRecord::new), 
        FT_CBLS(12, (RecordConstructor<?>)FtCblsSubRecord::new), 
        NOTE_STRUCTURE(13, (RecordConstructor<?>)NoteStructureSubRecord::new), 
        LBS_DATA(19, (RecordConstructor<?>)LbsDataSubRecord::new), 
        COMMON_OBJECT_DATA(21, (RecordConstructor<?>)CommonObjectDataSubRecord::new);
        
        private static final Map<Short, SubRecordTypes> LOOKUP;
        public final short sid;
        public final RecordConstructor<?> recordConstructor;
        
        private SubRecordTypes(final int sid, final RecordConstructor<?> recordConstructor) {
            this.sid = (short)sid;
            this.recordConstructor = recordConstructor;
        }
        
        public static SubRecordTypes forSID(final int sid) {
            return SubRecordTypes.LOOKUP.getOrDefault((short)sid, SubRecordTypes.UNKNOWN);
        }
        
        public short getSid() {
            return this.sid;
        }
        
        static {
            LOOKUP = Arrays.stream(values()).collect(Collectors.toMap((Function<? super SubRecordTypes, ? extends Short>)SubRecordTypes::getSid, (Function<? super SubRecordTypes, ? extends SubRecordTypes>)Function.identity()));
        }
        
        @FunctionalInterface
        public interface RecordConstructor<T extends SubRecord>
        {
            T apply(final LittleEndianInput p0, final int p1, final int p2);
        }
    }
    
    private static final class UnknownSubRecord extends SubRecord
    {
        private final int _sid;
        private final byte[] _data;
        
        public UnknownSubRecord(final LittleEndianInput in, final int size, final int sid) {
            this._sid = sid;
            final byte[] buf = IOUtils.safelyAllocate(size, 1000000);
            in.readFully(buf);
            this._data = buf;
        }
        
        @Override
        protected int getDataSize() {
            return this._data.length;
        }
        
        @Override
        public void serialize(final LittleEndianOutput out) {
            out.writeShort(this._sid);
            out.writeShort(this._data.length);
            out.write(this._data);
        }
        
        @Override
        public UnknownSubRecord copy() {
            return this;
        }
        
        @Override
        public SubRecordTypes getGenericRecordType() {
            return SubRecordTypes.UNKNOWN;
        }
        
        @Override
        public Map<String, Supplier<?>> getGenericProperties() {
            return GenericRecordUtil.getGenericProperties("sid", () -> this._sid, "data", () -> this._data);
        }
    }
}
