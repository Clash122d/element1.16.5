// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.NoFixedFacet;
import org.apache.xmlbeans.impl.xb.xsdschema.NumFacet;
import org.apache.xmlbeans.impl.xb.xsdschema.TotalDigitsDocument;
import java.util.AbstractList;
import org.apache.xmlbeans.impl.xb.xsdschema.Facet;
import java.util.List;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class RestrictionDocumentImpl extends XmlComplexContentImpl implements RestrictionDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName RESTRICTION$0;
    
    public RestrictionDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Restriction getRestriction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Restriction target = null;
            target = (Restriction)this.get_store().find_element_user(RestrictionDocumentImpl.RESTRICTION$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setRestriction(final Restriction restriction) {
        this.generatedSetterHelperImpl(restriction, RestrictionDocumentImpl.RESTRICTION$0, 0, (short)1);
    }
    
    @Override
    public Restriction addNewRestriction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Restriction target = null;
            target = (Restriction)this.get_store().add_element_user(RestrictionDocumentImpl.RESTRICTION$0);
            return target;
        }
    }
    
    static {
        RESTRICTION$0 = new QName("http://www.w3.org/2001/XMLSchema", "restriction");
    }
    
    public static class RestrictionImpl extends AnnotatedImpl implements Restriction
    {
        private static final long serialVersionUID = 1L;
        private static final QName SIMPLETYPE$0;
        private static final QName MINEXCLUSIVE$2;
        private static final QName MININCLUSIVE$4;
        private static final QName MAXEXCLUSIVE$6;
        private static final QName MAXINCLUSIVE$8;
        private static final QName TOTALDIGITS$10;
        private static final QName FRACTIONDIGITS$12;
        private static final QName LENGTH$14;
        private static final QName MINLENGTH$16;
        private static final QName MAXLENGTH$18;
        private static final QName ENUMERATION$20;
        private static final QName WHITESPACE$22;
        private static final QName PATTERN$24;
        private static final QName BASE$26;
        
        public RestrictionImpl(final SchemaType sType) {
            super(sType);
        }
        
        @Override
        public LocalSimpleType getSimpleType() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                LocalSimpleType target = null;
                target = (LocalSimpleType)this.get_store().find_element_user(RestrictionImpl.SIMPLETYPE$0, 0);
                if (target == null) {
                    return null;
                }
                return target;
            }
        }
        
        @Override
        public boolean isSetSimpleType() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.SIMPLETYPE$0) != 0;
            }
        }
        
        @Override
        public void setSimpleType(final LocalSimpleType simpleType) {
            this.generatedSetterHelperImpl(simpleType, RestrictionImpl.SIMPLETYPE$0, 0, (short)1);
        }
        
        @Override
        public LocalSimpleType addNewSimpleType() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                LocalSimpleType target = null;
                target = (LocalSimpleType)this.get_store().add_element_user(RestrictionImpl.SIMPLETYPE$0);
                return target;
            }
        }
        
        @Override
        public void unsetSimpleType() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.SIMPLETYPE$0, 0);
            }
        }
        
        @Override
        public List<Facet> getMinExclusiveList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MinExclusiveList extends AbstractList<Facet>
                {
                    @Override
                    public Facet get(final int i) {
                        return RestrictionImpl.this.getMinExclusiveArray(i);
                    }
                    
                    @Override
                    public Facet set(final int i, final Facet o) {
                        final Facet old = RestrictionImpl.this.getMinExclusiveArray(i);
                        RestrictionImpl.this.setMinExclusiveArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final Facet o) {
                        RestrictionImpl.this.insertNewMinExclusive(i).set(o);
                    }
                    
                    @Override
                    public Facet remove(final int i) {
                        final Facet old = RestrictionImpl.this.getMinExclusiveArray(i);
                        RestrictionImpl.this.removeMinExclusive(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMinExclusiveArray();
                    }
                }
                return new MinExclusiveList();
            }
        }
        
        @Override
        public Facet[] getMinExclusiveArray() {
            return this.getXmlObjectArray(RestrictionImpl.MINEXCLUSIVE$2, new Facet[0]);
        }
        
        @Override
        public Facet getMinExclusiveArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().find_element_user(RestrictionImpl.MINEXCLUSIVE$2, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMinExclusiveArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MINEXCLUSIVE$2);
            }
        }
        
        @Override
        public void setMinExclusiveArray(final Facet[] minExclusiveArray) {
            this.check_orphaned();
            this.arraySetterHelper(minExclusiveArray, RestrictionImpl.MINEXCLUSIVE$2);
        }
        
        @Override
        public void setMinExclusiveArray(final int i, final Facet minExclusive) {
            this.generatedSetterHelperImpl(minExclusive, RestrictionImpl.MINEXCLUSIVE$2, i, (short)2);
        }
        
        @Override
        public Facet insertNewMinExclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().insert_element_user(RestrictionImpl.MINEXCLUSIVE$2, i);
                return target;
            }
        }
        
        @Override
        public Facet addNewMinExclusive() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().add_element_user(RestrictionImpl.MINEXCLUSIVE$2);
                return target;
            }
        }
        
        @Override
        public void removeMinExclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MINEXCLUSIVE$2, i);
            }
        }
        
        @Override
        public List<Facet> getMinInclusiveList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MinInclusiveList extends AbstractList<Facet>
                {
                    @Override
                    public Facet get(final int i) {
                        return RestrictionImpl.this.getMinInclusiveArray(i);
                    }
                    
                    @Override
                    public Facet set(final int i, final Facet o) {
                        final Facet old = RestrictionImpl.this.getMinInclusiveArray(i);
                        RestrictionImpl.this.setMinInclusiveArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final Facet o) {
                        RestrictionImpl.this.insertNewMinInclusive(i).set(o);
                    }
                    
                    @Override
                    public Facet remove(final int i) {
                        final Facet old = RestrictionImpl.this.getMinInclusiveArray(i);
                        RestrictionImpl.this.removeMinInclusive(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMinInclusiveArray();
                    }
                }
                return new MinInclusiveList();
            }
        }
        
        @Override
        public Facet[] getMinInclusiveArray() {
            return this.getXmlObjectArray(RestrictionImpl.MININCLUSIVE$4, new Facet[0]);
        }
        
        @Override
        public Facet getMinInclusiveArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().find_element_user(RestrictionImpl.MININCLUSIVE$4, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMinInclusiveArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MININCLUSIVE$4);
            }
        }
        
        @Override
        public void setMinInclusiveArray(final Facet[] minInclusiveArray) {
            this.check_orphaned();
            this.arraySetterHelper(minInclusiveArray, RestrictionImpl.MININCLUSIVE$4);
        }
        
        @Override
        public void setMinInclusiveArray(final int i, final Facet minInclusive) {
            this.generatedSetterHelperImpl(minInclusive, RestrictionImpl.MININCLUSIVE$4, i, (short)2);
        }
        
        @Override
        public Facet insertNewMinInclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().insert_element_user(RestrictionImpl.MININCLUSIVE$4, i);
                return target;
            }
        }
        
        @Override
        public Facet addNewMinInclusive() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().add_element_user(RestrictionImpl.MININCLUSIVE$4);
                return target;
            }
        }
        
        @Override
        public void removeMinInclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MININCLUSIVE$4, i);
            }
        }
        
        @Override
        public List<Facet> getMaxExclusiveList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MaxExclusiveList extends AbstractList<Facet>
                {
                    @Override
                    public Facet get(final int i) {
                        return RestrictionImpl.this.getMaxExclusiveArray(i);
                    }
                    
                    @Override
                    public Facet set(final int i, final Facet o) {
                        final Facet old = RestrictionImpl.this.getMaxExclusiveArray(i);
                        RestrictionImpl.this.setMaxExclusiveArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final Facet o) {
                        RestrictionImpl.this.insertNewMaxExclusive(i).set(o);
                    }
                    
                    @Override
                    public Facet remove(final int i) {
                        final Facet old = RestrictionImpl.this.getMaxExclusiveArray(i);
                        RestrictionImpl.this.removeMaxExclusive(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMaxExclusiveArray();
                    }
                }
                return new MaxExclusiveList();
            }
        }
        
        @Override
        public Facet[] getMaxExclusiveArray() {
            return this.getXmlObjectArray(RestrictionImpl.MAXEXCLUSIVE$6, new Facet[0]);
        }
        
        @Override
        public Facet getMaxExclusiveArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().find_element_user(RestrictionImpl.MAXEXCLUSIVE$6, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMaxExclusiveArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MAXEXCLUSIVE$6);
            }
        }
        
        @Override
        public void setMaxExclusiveArray(final Facet[] maxExclusiveArray) {
            this.check_orphaned();
            this.arraySetterHelper(maxExclusiveArray, RestrictionImpl.MAXEXCLUSIVE$6);
        }
        
        @Override
        public void setMaxExclusiveArray(final int i, final Facet maxExclusive) {
            this.generatedSetterHelperImpl(maxExclusive, RestrictionImpl.MAXEXCLUSIVE$6, i, (short)2);
        }
        
        @Override
        public Facet insertNewMaxExclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().insert_element_user(RestrictionImpl.MAXEXCLUSIVE$6, i);
                return target;
            }
        }
        
        @Override
        public Facet addNewMaxExclusive() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().add_element_user(RestrictionImpl.MAXEXCLUSIVE$6);
                return target;
            }
        }
        
        @Override
        public void removeMaxExclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MAXEXCLUSIVE$6, i);
            }
        }
        
        @Override
        public List<Facet> getMaxInclusiveList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MaxInclusiveList extends AbstractList<Facet>
                {
                    @Override
                    public Facet get(final int i) {
                        return RestrictionImpl.this.getMaxInclusiveArray(i);
                    }
                    
                    @Override
                    public Facet set(final int i, final Facet o) {
                        final Facet old = RestrictionImpl.this.getMaxInclusiveArray(i);
                        RestrictionImpl.this.setMaxInclusiveArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final Facet o) {
                        RestrictionImpl.this.insertNewMaxInclusive(i).set(o);
                    }
                    
                    @Override
                    public Facet remove(final int i) {
                        final Facet old = RestrictionImpl.this.getMaxInclusiveArray(i);
                        RestrictionImpl.this.removeMaxInclusive(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMaxInclusiveArray();
                    }
                }
                return new MaxInclusiveList();
            }
        }
        
        @Override
        public Facet[] getMaxInclusiveArray() {
            return this.getXmlObjectArray(RestrictionImpl.MAXINCLUSIVE$8, new Facet[0]);
        }
        
        @Override
        public Facet getMaxInclusiveArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().find_element_user(RestrictionImpl.MAXINCLUSIVE$8, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMaxInclusiveArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MAXINCLUSIVE$8);
            }
        }
        
        @Override
        public void setMaxInclusiveArray(final Facet[] maxInclusiveArray) {
            this.check_orphaned();
            this.arraySetterHelper(maxInclusiveArray, RestrictionImpl.MAXINCLUSIVE$8);
        }
        
        @Override
        public void setMaxInclusiveArray(final int i, final Facet maxInclusive) {
            this.generatedSetterHelperImpl(maxInclusive, RestrictionImpl.MAXINCLUSIVE$8, i, (short)2);
        }
        
        @Override
        public Facet insertNewMaxInclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().insert_element_user(RestrictionImpl.MAXINCLUSIVE$8, i);
                return target;
            }
        }
        
        @Override
        public Facet addNewMaxInclusive() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Facet target = null;
                target = (Facet)this.get_store().add_element_user(RestrictionImpl.MAXINCLUSIVE$8);
                return target;
            }
        }
        
        @Override
        public void removeMaxInclusive(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MAXINCLUSIVE$8, i);
            }
        }
        
        @Override
        public List<TotalDigitsDocument.TotalDigits> getTotalDigitsList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class TotalDigitsList extends AbstractList<TotalDigitsDocument.TotalDigits>
                {
                    @Override
                    public TotalDigitsDocument.TotalDigits get(final int i) {
                        return RestrictionImpl.this.getTotalDigitsArray(i);
                    }
                    
                    @Override
                    public TotalDigitsDocument.TotalDigits set(final int i, final TotalDigitsDocument.TotalDigits o) {
                        final TotalDigitsDocument.TotalDigits old = RestrictionImpl.this.getTotalDigitsArray(i);
                        RestrictionImpl.this.setTotalDigitsArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final TotalDigitsDocument.TotalDigits o) {
                        RestrictionImpl.this.insertNewTotalDigits(i).set(o);
                    }
                    
                    @Override
                    public TotalDigitsDocument.TotalDigits remove(final int i) {
                        final TotalDigitsDocument.TotalDigits old = RestrictionImpl.this.getTotalDigitsArray(i);
                        RestrictionImpl.this.removeTotalDigits(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfTotalDigitsArray();
                    }
                }
                return new TotalDigitsList();
            }
        }
        
        @Override
        public TotalDigitsDocument.TotalDigits[] getTotalDigitsArray() {
            return this.getXmlObjectArray(RestrictionImpl.TOTALDIGITS$10, new TotalDigitsDocument.TotalDigits[0]);
        }
        
        @Override
        public TotalDigitsDocument.TotalDigits getTotalDigitsArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TotalDigitsDocument.TotalDigits target = null;
                target = (TotalDigitsDocument.TotalDigits)this.get_store().find_element_user(RestrictionImpl.TOTALDIGITS$10, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfTotalDigitsArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.TOTALDIGITS$10);
            }
        }
        
        @Override
        public void setTotalDigitsArray(final TotalDigitsDocument.TotalDigits[] totalDigitsArray) {
            this.check_orphaned();
            this.arraySetterHelper(totalDigitsArray, RestrictionImpl.TOTALDIGITS$10);
        }
        
        @Override
        public void setTotalDigitsArray(final int i, final TotalDigitsDocument.TotalDigits totalDigits) {
            this.generatedSetterHelperImpl(totalDigits, RestrictionImpl.TOTALDIGITS$10, i, (short)2);
        }
        
        @Override
        public TotalDigitsDocument.TotalDigits insertNewTotalDigits(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TotalDigitsDocument.TotalDigits target = null;
                target = (TotalDigitsDocument.TotalDigits)this.get_store().insert_element_user(RestrictionImpl.TOTALDIGITS$10, i);
                return target;
            }
        }
        
        @Override
        public TotalDigitsDocument.TotalDigits addNewTotalDigits() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TotalDigitsDocument.TotalDigits target = null;
                target = (TotalDigitsDocument.TotalDigits)this.get_store().add_element_user(RestrictionImpl.TOTALDIGITS$10);
                return target;
            }
        }
        
        @Override
        public void removeTotalDigits(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.TOTALDIGITS$10, i);
            }
        }
        
        @Override
        public List<NumFacet> getFractionDigitsList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class FractionDigitsList extends AbstractList<NumFacet>
                {
                    @Override
                    public NumFacet get(final int i) {
                        return RestrictionImpl.this.getFractionDigitsArray(i);
                    }
                    
                    @Override
                    public NumFacet set(final int i, final NumFacet o) {
                        final NumFacet old = RestrictionImpl.this.getFractionDigitsArray(i);
                        RestrictionImpl.this.setFractionDigitsArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final NumFacet o) {
                        RestrictionImpl.this.insertNewFractionDigits(i).set(o);
                    }
                    
                    @Override
                    public NumFacet remove(final int i) {
                        final NumFacet old = RestrictionImpl.this.getFractionDigitsArray(i);
                        RestrictionImpl.this.removeFractionDigits(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfFractionDigitsArray();
                    }
                }
                return new FractionDigitsList();
            }
        }
        
        @Override
        public NumFacet[] getFractionDigitsArray() {
            return this.getXmlObjectArray(RestrictionImpl.FRACTIONDIGITS$12, new NumFacet[0]);
        }
        
        @Override
        public NumFacet getFractionDigitsArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().find_element_user(RestrictionImpl.FRACTIONDIGITS$12, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfFractionDigitsArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.FRACTIONDIGITS$12);
            }
        }
        
        @Override
        public void setFractionDigitsArray(final NumFacet[] fractionDigitsArray) {
            this.check_orphaned();
            this.arraySetterHelper(fractionDigitsArray, RestrictionImpl.FRACTIONDIGITS$12);
        }
        
        @Override
        public void setFractionDigitsArray(final int i, final NumFacet fractionDigits) {
            this.generatedSetterHelperImpl(fractionDigits, RestrictionImpl.FRACTIONDIGITS$12, i, (short)2);
        }
        
        @Override
        public NumFacet insertNewFractionDigits(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().insert_element_user(RestrictionImpl.FRACTIONDIGITS$12, i);
                return target;
            }
        }
        
        @Override
        public NumFacet addNewFractionDigits() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().add_element_user(RestrictionImpl.FRACTIONDIGITS$12);
                return target;
            }
        }
        
        @Override
        public void removeFractionDigits(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.FRACTIONDIGITS$12, i);
            }
        }
        
        @Override
        public List<NumFacet> getLengthList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class LengthList extends AbstractList<NumFacet>
                {
                    @Override
                    public NumFacet get(final int i) {
                        return RestrictionImpl.this.getLengthArray(i);
                    }
                    
                    @Override
                    public NumFacet set(final int i, final NumFacet o) {
                        final NumFacet old = RestrictionImpl.this.getLengthArray(i);
                        RestrictionImpl.this.setLengthArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final NumFacet o) {
                        RestrictionImpl.this.insertNewLength(i).set(o);
                    }
                    
                    @Override
                    public NumFacet remove(final int i) {
                        final NumFacet old = RestrictionImpl.this.getLengthArray(i);
                        RestrictionImpl.this.removeLength(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfLengthArray();
                    }
                }
                return new LengthList();
            }
        }
        
        @Override
        public NumFacet[] getLengthArray() {
            return this.getXmlObjectArray(RestrictionImpl.LENGTH$14, new NumFacet[0]);
        }
        
        @Override
        public NumFacet getLengthArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().find_element_user(RestrictionImpl.LENGTH$14, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfLengthArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.LENGTH$14);
            }
        }
        
        @Override
        public void setLengthArray(final NumFacet[] lengthArray) {
            this.check_orphaned();
            this.arraySetterHelper(lengthArray, RestrictionImpl.LENGTH$14);
        }
        
        @Override
        public void setLengthArray(final int i, final NumFacet length) {
            this.generatedSetterHelperImpl(length, RestrictionImpl.LENGTH$14, i, (short)2);
        }
        
        @Override
        public NumFacet insertNewLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().insert_element_user(RestrictionImpl.LENGTH$14, i);
                return target;
            }
        }
        
        @Override
        public NumFacet addNewLength() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().add_element_user(RestrictionImpl.LENGTH$14);
                return target;
            }
        }
        
        @Override
        public void removeLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.LENGTH$14, i);
            }
        }
        
        @Override
        public List<NumFacet> getMinLengthList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MinLengthList extends AbstractList<NumFacet>
                {
                    @Override
                    public NumFacet get(final int i) {
                        return RestrictionImpl.this.getMinLengthArray(i);
                    }
                    
                    @Override
                    public NumFacet set(final int i, final NumFacet o) {
                        final NumFacet old = RestrictionImpl.this.getMinLengthArray(i);
                        RestrictionImpl.this.setMinLengthArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final NumFacet o) {
                        RestrictionImpl.this.insertNewMinLength(i).set(o);
                    }
                    
                    @Override
                    public NumFacet remove(final int i) {
                        final NumFacet old = RestrictionImpl.this.getMinLengthArray(i);
                        RestrictionImpl.this.removeMinLength(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMinLengthArray();
                    }
                }
                return new MinLengthList();
            }
        }
        
        @Override
        public NumFacet[] getMinLengthArray() {
            return this.getXmlObjectArray(RestrictionImpl.MINLENGTH$16, new NumFacet[0]);
        }
        
        @Override
        public NumFacet getMinLengthArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().find_element_user(RestrictionImpl.MINLENGTH$16, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMinLengthArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MINLENGTH$16);
            }
        }
        
        @Override
        public void setMinLengthArray(final NumFacet[] minLengthArray) {
            this.check_orphaned();
            this.arraySetterHelper(minLengthArray, RestrictionImpl.MINLENGTH$16);
        }
        
        @Override
        public void setMinLengthArray(final int i, final NumFacet minLength) {
            this.generatedSetterHelperImpl(minLength, RestrictionImpl.MINLENGTH$16, i, (short)2);
        }
        
        @Override
        public NumFacet insertNewMinLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().insert_element_user(RestrictionImpl.MINLENGTH$16, i);
                return target;
            }
        }
        
        @Override
        public NumFacet addNewMinLength() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().add_element_user(RestrictionImpl.MINLENGTH$16);
                return target;
            }
        }
        
        @Override
        public void removeMinLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MINLENGTH$16, i);
            }
        }
        
        @Override
        public List<NumFacet> getMaxLengthList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class MaxLengthList extends AbstractList<NumFacet>
                {
                    @Override
                    public NumFacet get(final int i) {
                        return RestrictionImpl.this.getMaxLengthArray(i);
                    }
                    
                    @Override
                    public NumFacet set(final int i, final NumFacet o) {
                        final NumFacet old = RestrictionImpl.this.getMaxLengthArray(i);
                        RestrictionImpl.this.setMaxLengthArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final NumFacet o) {
                        RestrictionImpl.this.insertNewMaxLength(i).set(o);
                    }
                    
                    @Override
                    public NumFacet remove(final int i) {
                        final NumFacet old = RestrictionImpl.this.getMaxLengthArray(i);
                        RestrictionImpl.this.removeMaxLength(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfMaxLengthArray();
                    }
                }
                return new MaxLengthList();
            }
        }
        
        @Override
        public NumFacet[] getMaxLengthArray() {
            return this.getXmlObjectArray(RestrictionImpl.MAXLENGTH$18, new NumFacet[0]);
        }
        
        @Override
        public NumFacet getMaxLengthArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().find_element_user(RestrictionImpl.MAXLENGTH$18, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfMaxLengthArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.MAXLENGTH$18);
            }
        }
        
        @Override
        public void setMaxLengthArray(final NumFacet[] maxLengthArray) {
            this.check_orphaned();
            this.arraySetterHelper(maxLengthArray, RestrictionImpl.MAXLENGTH$18);
        }
        
        @Override
        public void setMaxLengthArray(final int i, final NumFacet maxLength) {
            this.generatedSetterHelperImpl(maxLength, RestrictionImpl.MAXLENGTH$18, i, (short)2);
        }
        
        @Override
        public NumFacet insertNewMaxLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().insert_element_user(RestrictionImpl.MAXLENGTH$18, i);
                return target;
            }
        }
        
        @Override
        public NumFacet addNewMaxLength() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NumFacet target = null;
                target = (NumFacet)this.get_store().add_element_user(RestrictionImpl.MAXLENGTH$18);
                return target;
            }
        }
        
        @Override
        public void removeMaxLength(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.MAXLENGTH$18, i);
            }
        }
        
        @Override
        public List<NoFixedFacet> getEnumerationList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class EnumerationList extends AbstractList<NoFixedFacet>
                {
                    @Override
                    public NoFixedFacet get(final int i) {
                        return RestrictionImpl.this.getEnumerationArray(i);
                    }
                    
                    @Override
                    public NoFixedFacet set(final int i, final NoFixedFacet o) {
                        final NoFixedFacet old = RestrictionImpl.this.getEnumerationArray(i);
                        RestrictionImpl.this.setEnumerationArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final NoFixedFacet o) {
                        RestrictionImpl.this.insertNewEnumeration(i).set(o);
                    }
                    
                    @Override
                    public NoFixedFacet remove(final int i) {
                        final NoFixedFacet old = RestrictionImpl.this.getEnumerationArray(i);
                        RestrictionImpl.this.removeEnumeration(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfEnumerationArray();
                    }
                }
                return new EnumerationList();
            }
        }
        
        @Override
        public NoFixedFacet[] getEnumerationArray() {
            return this.getXmlObjectArray(RestrictionImpl.ENUMERATION$20, new NoFixedFacet[0]);
        }
        
        @Override
        public NoFixedFacet getEnumerationArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NoFixedFacet target = null;
                target = (NoFixedFacet)this.get_store().find_element_user(RestrictionImpl.ENUMERATION$20, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfEnumerationArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.ENUMERATION$20);
            }
        }
        
        @Override
        public void setEnumerationArray(final NoFixedFacet[] enumerationArray) {
            this.check_orphaned();
            this.arraySetterHelper(enumerationArray, RestrictionImpl.ENUMERATION$20);
        }
        
        @Override
        public void setEnumerationArray(final int i, final NoFixedFacet enumeration) {
            this.generatedSetterHelperImpl(enumeration, RestrictionImpl.ENUMERATION$20, i, (short)2);
        }
        
        @Override
        public NoFixedFacet insertNewEnumeration(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NoFixedFacet target = null;
                target = (NoFixedFacet)this.get_store().insert_element_user(RestrictionImpl.ENUMERATION$20, i);
                return target;
            }
        }
        
        @Override
        public NoFixedFacet addNewEnumeration() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                NoFixedFacet target = null;
                target = (NoFixedFacet)this.get_store().add_element_user(RestrictionImpl.ENUMERATION$20);
                return target;
            }
        }
        
        @Override
        public void removeEnumeration(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.ENUMERATION$20, i);
            }
        }
        
        @Override
        public List<WhiteSpaceDocument.WhiteSpace> getWhiteSpaceList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class WhiteSpaceList extends AbstractList<WhiteSpaceDocument.WhiteSpace>
                {
                    @Override
                    public WhiteSpaceDocument.WhiteSpace get(final int i) {
                        return RestrictionImpl.this.getWhiteSpaceArray(i);
                    }
                    
                    @Override
                    public WhiteSpaceDocument.WhiteSpace set(final int i, final WhiteSpaceDocument.WhiteSpace o) {
                        final WhiteSpaceDocument.WhiteSpace old = RestrictionImpl.this.getWhiteSpaceArray(i);
                        RestrictionImpl.this.setWhiteSpaceArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final WhiteSpaceDocument.WhiteSpace o) {
                        RestrictionImpl.this.insertNewWhiteSpace(i).set(o);
                    }
                    
                    @Override
                    public WhiteSpaceDocument.WhiteSpace remove(final int i) {
                        final WhiteSpaceDocument.WhiteSpace old = RestrictionImpl.this.getWhiteSpaceArray(i);
                        RestrictionImpl.this.removeWhiteSpace(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfWhiteSpaceArray();
                    }
                }
                return new WhiteSpaceList();
            }
        }
        
        @Override
        public WhiteSpaceDocument.WhiteSpace[] getWhiteSpaceArray() {
            return this.getXmlObjectArray(RestrictionImpl.WHITESPACE$22, new WhiteSpaceDocument.WhiteSpace[0]);
        }
        
        @Override
        public WhiteSpaceDocument.WhiteSpace getWhiteSpaceArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                WhiteSpaceDocument.WhiteSpace target = null;
                target = (WhiteSpaceDocument.WhiteSpace)this.get_store().find_element_user(RestrictionImpl.WHITESPACE$22, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfWhiteSpaceArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.WHITESPACE$22);
            }
        }
        
        @Override
        public void setWhiteSpaceArray(final WhiteSpaceDocument.WhiteSpace[] whiteSpaceArray) {
            this.check_orphaned();
            this.arraySetterHelper(whiteSpaceArray, RestrictionImpl.WHITESPACE$22);
        }
        
        @Override
        public void setWhiteSpaceArray(final int i, final WhiteSpaceDocument.WhiteSpace whiteSpace) {
            this.generatedSetterHelperImpl(whiteSpace, RestrictionImpl.WHITESPACE$22, i, (short)2);
        }
        
        @Override
        public WhiteSpaceDocument.WhiteSpace insertNewWhiteSpace(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                WhiteSpaceDocument.WhiteSpace target = null;
                target = (WhiteSpaceDocument.WhiteSpace)this.get_store().insert_element_user(RestrictionImpl.WHITESPACE$22, i);
                return target;
            }
        }
        
        @Override
        public WhiteSpaceDocument.WhiteSpace addNewWhiteSpace() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                WhiteSpaceDocument.WhiteSpace target = null;
                target = (WhiteSpaceDocument.WhiteSpace)this.get_store().add_element_user(RestrictionImpl.WHITESPACE$22);
                return target;
            }
        }
        
        @Override
        public void removeWhiteSpace(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.WHITESPACE$22, i);
            }
        }
        
        @Override
        public List<PatternDocument.Pattern> getPatternList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class PatternList extends AbstractList<PatternDocument.Pattern>
                {
                    @Override
                    public PatternDocument.Pattern get(final int i) {
                        return RestrictionImpl.this.getPatternArray(i);
                    }
                    
                    @Override
                    public PatternDocument.Pattern set(final int i, final PatternDocument.Pattern o) {
                        final PatternDocument.Pattern old = RestrictionImpl.this.getPatternArray(i);
                        RestrictionImpl.this.setPatternArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final PatternDocument.Pattern o) {
                        RestrictionImpl.this.insertNewPattern(i).set(o);
                    }
                    
                    @Override
                    public PatternDocument.Pattern remove(final int i) {
                        final PatternDocument.Pattern old = RestrictionImpl.this.getPatternArray(i);
                        RestrictionImpl.this.removePattern(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return RestrictionImpl.this.sizeOfPatternArray();
                    }
                }
                return new PatternList();
            }
        }
        
        @Override
        public PatternDocument.Pattern[] getPatternArray() {
            return this.getXmlObjectArray(RestrictionImpl.PATTERN$24, new PatternDocument.Pattern[0]);
        }
        
        @Override
        public PatternDocument.Pattern getPatternArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                PatternDocument.Pattern target = null;
                target = (PatternDocument.Pattern)this.get_store().find_element_user(RestrictionImpl.PATTERN$24, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfPatternArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(RestrictionImpl.PATTERN$24);
            }
        }
        
        @Override
        public void setPatternArray(final PatternDocument.Pattern[] patternArray) {
            this.check_orphaned();
            this.arraySetterHelper(patternArray, RestrictionImpl.PATTERN$24);
        }
        
        @Override
        public void setPatternArray(final int i, final PatternDocument.Pattern pattern) {
            this.generatedSetterHelperImpl(pattern, RestrictionImpl.PATTERN$24, i, (short)2);
        }
        
        @Override
        public PatternDocument.Pattern insertNewPattern(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                PatternDocument.Pattern target = null;
                target = (PatternDocument.Pattern)this.get_store().insert_element_user(RestrictionImpl.PATTERN$24, i);
                return target;
            }
        }
        
        @Override
        public PatternDocument.Pattern addNewPattern() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                PatternDocument.Pattern target = null;
                target = (PatternDocument.Pattern)this.get_store().add_element_user(RestrictionImpl.PATTERN$24);
                return target;
            }
        }
        
        @Override
        public void removePattern(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(RestrictionImpl.PATTERN$24, i);
            }
        }
        
        @Override
        public QName getBase() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(RestrictionImpl.BASE$26);
                if (target == null) {
                    return null;
                }
                return target.getQNameValue();
            }
        }
        
        @Override
        public XmlQName xgetBase() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlQName target = null;
                target = (XmlQName)this.get_store().find_attribute_user(RestrictionImpl.BASE$26);
                return target;
            }
        }
        
        @Override
        public boolean isSetBase() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(RestrictionImpl.BASE$26) != null;
            }
        }
        
        @Override
        public void setBase(final QName base) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(RestrictionImpl.BASE$26);
                if (target == null) {
                    target = (SimpleValue)this.get_store().add_attribute_user(RestrictionImpl.BASE$26);
                }
                target.setQNameValue(base);
            }
        }
        
        @Override
        public void xsetBase(final XmlQName base) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlQName target = null;
                target = (XmlQName)this.get_store().find_attribute_user(RestrictionImpl.BASE$26);
                if (target == null) {
                    target = (XmlQName)this.get_store().add_attribute_user(RestrictionImpl.BASE$26);
                }
                target.set(base);
            }
        }
        
        @Override
        public void unsetBase() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_attribute(RestrictionImpl.BASE$26);
            }
        }
        
        static {
            SIMPLETYPE$0 = new QName("http://www.w3.org/2001/XMLSchema", "simpleType");
            MINEXCLUSIVE$2 = new QName("http://www.w3.org/2001/XMLSchema", "minExclusive");
            MININCLUSIVE$4 = new QName("http://www.w3.org/2001/XMLSchema", "minInclusive");
            MAXEXCLUSIVE$6 = new QName("http://www.w3.org/2001/XMLSchema", "maxExclusive");
            MAXINCLUSIVE$8 = new QName("http://www.w3.org/2001/XMLSchema", "maxInclusive");
            TOTALDIGITS$10 = new QName("http://www.w3.org/2001/XMLSchema", "totalDigits");
            FRACTIONDIGITS$12 = new QName("http://www.w3.org/2001/XMLSchema", "fractionDigits");
            LENGTH$14 = new QName("http://www.w3.org/2001/XMLSchema", "length");
            MINLENGTH$16 = new QName("http://www.w3.org/2001/XMLSchema", "minLength");
            MAXLENGTH$18 = new QName("http://www.w3.org/2001/XMLSchema", "maxLength");
            ENUMERATION$20 = new QName("http://www.w3.org/2001/XMLSchema", "enumeration");
            WHITESPACE$22 = new QName("http://www.w3.org/2001/XMLSchema", "whiteSpace");
            PATTERN$24 = new QName("http://www.w3.org/2001/XMLSchema", "pattern");
            BASE$26 = new QName("", "base");
        }
    }
}
