// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.util.RecordFormatException;
import java.util.ArrayList;
import java.util.List;
import java.io.InputStream;
import java.util.Arrays;

public final class RecordFactory
{
    private static final int NUM_RECORDS = 512;
    
    private RecordFactory() {
    }
    
    public static Class<? extends Record> getRecordClass(final int sid) {
        return HSSFRecordTypes.forSID(sid).clazz;
    }
    
    public static Record[] createRecord(final RecordInputStream in) {
        final Record record = createSingleRecord(in);
        if (record instanceof DBCellRecord) {
            return new Record[] { null };
        }
        if (record instanceof RKRecord) {
            return new Record[] { convertToNumberRecord((RKRecord)record) };
        }
        if (record instanceof MulRKRecord) {
            return convertRKRecords((MulRKRecord)record);
        }
        return new Record[] { record };
    }
    
    public static Record createSingleRecord(final RecordInputStream in) {
        HSSFRecordTypes rec = HSSFRecordTypes.forSID(in.getSid());
        if (!rec.isParseable()) {
            rec = HSSFRecordTypes.UNKNOWN;
        }
        return (Record)rec.recordConstructor.apply(in);
    }
    
    public static NumberRecord convertToNumberRecord(final RKRecord rk) {
        final NumberRecord num = new NumberRecord();
        num.setColumn(rk.getColumn());
        num.setRow(rk.getRow());
        num.setXFIndex(rk.getXFIndex());
        num.setValue(rk.getRKNumber());
        return num;
    }
    
    public static NumberRecord[] convertRKRecords(final MulRKRecord mrk) {
        final NumberRecord[] mulRecs = new NumberRecord[mrk.getNumColumns()];
        for (int k = 0; k < mrk.getNumColumns(); ++k) {
            final NumberRecord nr = new NumberRecord();
            nr.setColumn((short)(k + mrk.getFirstColumn()));
            nr.setRow(mrk.getRow());
            nr.setXFIndex(mrk.getXFAt(k));
            nr.setValue(mrk.getRKNumberAt(k));
            mulRecs[k] = nr;
        }
        return mulRecs;
    }
    
    public static BlankRecord[] convertBlankRecords(final MulBlankRecord mbk) {
        final BlankRecord[] mulRecs = new BlankRecord[mbk.getNumColumns()];
        for (int k = 0; k < mbk.getNumColumns(); ++k) {
            final BlankRecord br = new BlankRecord();
            br.setColumn((short)(k + mbk.getFirstColumn()));
            br.setRow(mbk.getRow());
            br.setXFIndex(mbk.getXFAt(k));
            mulRecs[k] = br;
        }
        return mulRecs;
    }
    
    public static short[] getAllKnownRecordSIDs() {
        final int[] intSid = Arrays.stream(HSSFRecordTypes.values()).mapToInt(HSSFRecordTypes::getSid).toArray();
        final short[] shortSid = new short[intSid.length];
        for (int i = 0; i < intSid.length; ++i) {
            shortSid[i] = (short)intSid[i];
        }
        return shortSid;
    }
    
    public static List<Record> createRecords(final InputStream in) throws RecordFormatException {
        final List<Record> records = new ArrayList<Record>(512);
        final RecordFactoryInputStream recStream = new RecordFactoryInputStream(in, true);
        Record record;
        while ((record = recStream.nextRecord()) != null) {
            records.add(record);
        }
        return records;
    }
}
