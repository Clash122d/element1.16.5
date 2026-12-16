// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdfparser;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.apache.pdfbox.cos.COSName;
import java.util.Collections;
import java.util.ArrayList;
import org.apache.pdfbox.cos.COSObjectKey;
import java.util.SortedSet;
import java.util.Set;
import java.util.Collection;
import java.util.TreeSet;
import org.apache.pdfbox.cos.COSDictionary;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;
import java.util.Map;

public class XrefTrailerResolver
{
    private final Map<Long, XrefTrailerObj> bytePosToXrefMap;
    private XrefTrailerObj curXrefTrailerObj;
    private XrefTrailerObj resolvedXrefTrailer;
    private static final Log LOG;
    
    public XrefTrailerResolver() {
        this.bytePosToXrefMap = new HashMap<Long, XrefTrailerObj>();
        this.curXrefTrailerObj = null;
        this.resolvedXrefTrailer = null;
    }
    
    public final COSDictionary getFirstTrailer() {
        if (this.bytePosToXrefMap.isEmpty()) {
            return null;
        }
        final Set<Long> offsets = this.bytePosToXrefMap.keySet();
        final SortedSet<Long> sortedOffset = new TreeSet<Long>(offsets);
        return this.bytePosToXrefMap.get(sortedOffset.first()).trailer;
    }
    
    public final COSDictionary getLastTrailer() {
        if (this.bytePosToXrefMap.isEmpty()) {
            return null;
        }
        final Set<Long> offsets = this.bytePosToXrefMap.keySet();
        final SortedSet<Long> sortedOffset = new TreeSet<Long>(offsets);
        return this.bytePosToXrefMap.get(sortedOffset.last()).trailer;
    }
    
    public final int getTrailerCount() {
        return this.bytePosToXrefMap.size();
    }
    
    public void nextXrefObj(final long startBytePos, final XRefType type) {
        this.curXrefTrailerObj = new XrefTrailerObj();
        this.bytePosToXrefMap.put(startBytePos, this.curXrefTrailerObj);
        this.curXrefTrailerObj.xrefType = type;
    }
    
    public XRefType getXrefType() {
        return (this.resolvedXrefTrailer == null) ? null : this.resolvedXrefTrailer.xrefType;
    }
    
    public void setXRef(final COSObjectKey objKey, final long offset) {
        if (this.curXrefTrailerObj == null) {
            XrefTrailerResolver.LOG.warn("Cannot add XRef entry for '" + objKey.getNumber() + "' because XRef start was not signalled.");
            return;
        }
        if (!this.curXrefTrailerObj.xrefTable.containsKey(objKey)) {
            this.curXrefTrailerObj.xrefTable.put(objKey, offset);
        }
    }
    
    public void setTrailer(final COSDictionary trailer) {
        if (this.curXrefTrailerObj == null) {
            XrefTrailerResolver.LOG.warn("Cannot add trailer because XRef start was not signalled.");
            return;
        }
        this.curXrefTrailerObj.trailer = trailer;
    }
    
    public COSDictionary getCurrentTrailer() {
        return this.curXrefTrailerObj.trailer;
    }
    
    public void setStartxref(final long startxrefBytePosValue) {
        if (this.resolvedXrefTrailer != null) {
            XrefTrailerResolver.LOG.warn("Method must be called only ones with last startxref value.");
            return;
        }
        this.resolvedXrefTrailer = new XrefTrailerObj();
        this.resolvedXrefTrailer.trailer = new COSDictionary();
        XrefTrailerObj curObj = this.bytePosToXrefMap.get(startxrefBytePosValue);
        final List<Long> xrefSeqBytePos = new ArrayList<Long>();
        if (curObj == null) {
            XrefTrailerResolver.LOG.warn("Did not found XRef object at specified startxref position " + startxrefBytePosValue);
            xrefSeqBytePos.addAll(this.bytePosToXrefMap.keySet());
            Collections.sort(xrefSeqBytePos);
        }
        else {
            this.resolvedXrefTrailer.xrefType = curObj.xrefType;
            xrefSeqBytePos.add(startxrefBytePosValue);
            while (curObj.trailer != null) {
                final long prevBytePos = curObj.trailer.getLong(COSName.PREV, -1L);
                if (prevBytePos == -1L) {
                    break;
                }
                curObj = this.bytePosToXrefMap.get(prevBytePos);
                if (curObj == null) {
                    XrefTrailerResolver.LOG.warn("Did not found XRef object pointed to by 'Prev' key at position " + prevBytePos);
                    break;
                }
                xrefSeqBytePos.add(prevBytePos);
                if (xrefSeqBytePos.size() >= this.bytePosToXrefMap.size()) {
                    break;
                }
            }
            Collections.reverse(xrefSeqBytePos);
        }
        for (final Long bPos : xrefSeqBytePos) {
            curObj = this.bytePosToXrefMap.get(bPos);
            if (curObj.trailer != null) {
                this.resolvedXrefTrailer.trailer.addAll(curObj.trailer);
            }
            this.resolvedXrefTrailer.xrefTable.putAll(curObj.xrefTable);
        }
    }
    
    public COSDictionary getTrailer() {
        return (this.resolvedXrefTrailer == null) ? null : this.resolvedXrefTrailer.trailer;
    }
    
    public Map<COSObjectKey, Long> getXrefTable() {
        return (this.resolvedXrefTrailer == null) ? null : this.resolvedXrefTrailer.xrefTable;
    }
    
    public Set<Long> getContainedObjectNumbers(final int objstmObjNr) {
        if (this.resolvedXrefTrailer == null) {
            return null;
        }
        final Set<Long> refObjNrs = new HashSet<Long>();
        final long cmpVal = -objstmObjNr;
        for (final Map.Entry<COSObjectKey, Long> xrefEntry : this.resolvedXrefTrailer.xrefTable.entrySet()) {
            if (xrefEntry.getValue() == cmpVal) {
                refObjNrs.add(xrefEntry.getKey().getNumber());
            }
        }
        return refObjNrs;
    }
    
    protected void reset() {
        for (final XrefTrailerObj trailerObj : this.bytePosToXrefMap.values()) {
            trailerObj.reset();
        }
        this.curXrefTrailerObj = null;
        this.resolvedXrefTrailer = null;
    }
    
    static {
        LOG = LogFactory.getLog(XrefTrailerResolver.class);
    }
    
    private static class XrefTrailerObj
    {
        protected COSDictionary trailer;
        private XRefType xrefType;
        private final Map<COSObjectKey, Long> xrefTable;
        
        private XrefTrailerObj() {
            this.trailer = null;
            this.xrefTable = new HashMap<COSObjectKey, Long>();
            this.xrefType = XRefType.TABLE;
        }
        
        public void reset() {
            this.xrefTable.clear();
        }
    }
    
    public enum XRefType
    {
        TABLE, 
        STREAM;
    }
}
