// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.XmlQName;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.impl.xb.xsdschema.Wildcard;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupRef;
import org.apache.xmlbeans.impl.xb.xsdschema.Attribute;
import org.apache.xmlbeans.impl.xb.xsdschema.PatternDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.WhiteSpaceDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.NoFixedFacet;
import org.apache.xmlbeans.impl.xb.xsdschema.NumFacet;
import org.apache.xmlbeans.impl.xb.xsdschema.TotalDigitsDocument;
import java.util.AbstractList;
import org.apache.xmlbeans.impl.xb.xsdschema.Facet;
import java.util.List;
import org.apache.xmlbeans.impl.xb.xsdschema.LocalSimpleType;
import org.apache.xmlbeans.impl.xb.xsdschema.ExplicitGroup;
import org.apache.xmlbeans.impl.xb.xsdschema.All;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.xb.xsdschema.GroupRef;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.xsdschema.RestrictionType;

public class RestrictionTypeImpl extends AnnotatedImpl implements RestrictionType
{
    private static final long serialVersionUID = 1L;
    private static final QName GROUP$0;
    private static final QName ALL$2;
    private static final QName CHOICE$4;
    private static final QName SEQUENCE$6;
    private static final QName SIMPLETYPE$8;
    private static final QName MINEXCLUSIVE$10;
    private static final QName MININCLUSIVE$12;
    private static final QName MAXEXCLUSIVE$14;
    private static final QName MAXINCLUSIVE$16;
    private static final QName TOTALDIGITS$18;
    private static final QName FRACTIONDIGITS$20;
    private static final QName LENGTH$22;
    private static final QName MINLENGTH$24;
    private static final QName MAXLENGTH$26;
    private static final QName ENUMERATION$28;
    private static final QName WHITESPACE$30;
    private static final QName PATTERN$32;
    private static final QName ATTRIBUTE$34;
    private static final QName ATTRIBUTEGROUP$36;
    private static final QName ANYATTRIBUTE$38;
    private static final QName BASE$40;
    
    public RestrictionTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public GroupRef getGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            GroupRef target = null;
            target = (GroupRef)this.get_store().find_element_user(RestrictionTypeImpl.GROUP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.GROUP$0) != 0;
        }
    }
    
    @Override
    public void setGroup(final GroupRef group) {
        this.generatedSetterHelperImpl(group, RestrictionTypeImpl.GROUP$0, 0, (short)1);
    }
    
    @Override
    public GroupRef addNewGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            GroupRef target = null;
            target = (GroupRef)this.get_store().add_element_user(RestrictionTypeImpl.GROUP$0);
            return target;
        }
    }
    
    @Override
    public void unsetGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.GROUP$0, 0);
        }
    }
    
    @Override
    public All getAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            All target = null;
            target = (All)this.get_store().find_element_user(RestrictionTypeImpl.ALL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.ALL$2) != 0;
        }
    }
    
    @Override
    public void setAll(final All all) {
        this.generatedSetterHelperImpl(all, RestrictionTypeImpl.ALL$2, 0, (short)1);
    }
    
    @Override
    public All addNewAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            All target = null;
            target = (All)this.get_store().add_element_user(RestrictionTypeImpl.ALL$2);
            return target;
        }
    }
    
    @Override
    public void unsetAll() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.ALL$2, 0);
        }
    }
    
    @Override
    public ExplicitGroup getChoice() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ExplicitGroup target = null;
            target = (ExplicitGroup)this.get_store().find_element_user(RestrictionTypeImpl.CHOICE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChoice() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.CHOICE$4) != 0;
        }
    }
    
    @Override
    public void setChoice(final ExplicitGroup choice) {
        this.generatedSetterHelperImpl(choice, RestrictionTypeImpl.CHOICE$4, 0, (short)1);
    }
    
    @Override
    public ExplicitGroup addNewChoice() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ExplicitGroup target = null;
            target = (ExplicitGroup)this.get_store().add_element_user(RestrictionTypeImpl.CHOICE$4);
            return target;
        }
    }
    
    @Override
    public void unsetChoice() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.CHOICE$4, 0);
        }
    }
    
    @Override
    public ExplicitGroup getSequence() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ExplicitGroup target = null;
            target = (ExplicitGroup)this.get_store().find_element_user(RestrictionTypeImpl.SEQUENCE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSequence() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.SEQUENCE$6) != 0;
        }
    }
    
    @Override
    public void setSequence(final ExplicitGroup sequence) {
        this.generatedSetterHelperImpl(sequence, RestrictionTypeImpl.SEQUENCE$6, 0, (short)1);
    }
    
    @Override
    public ExplicitGroup addNewSequence() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            ExplicitGroup target = null;
            target = (ExplicitGroup)this.get_store().add_element_user(RestrictionTypeImpl.SEQUENCE$6);
            return target;
        }
    }
    
    @Override
    public void unsetSequence() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.SEQUENCE$6, 0);
        }
    }
    
    @Override
    public LocalSimpleType getSimpleType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            LocalSimpleType target = null;
            target = (LocalSimpleType)this.get_store().find_element_user(RestrictionTypeImpl.SIMPLETYPE$8, 0);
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
            return this.get_store().count_elements(RestrictionTypeImpl.SIMPLETYPE$8) != 0;
        }
    }
    
    @Override
    public void setSimpleType(final LocalSimpleType simpleType) {
        this.generatedSetterHelperImpl(simpleType, RestrictionTypeImpl.SIMPLETYPE$8, 0, (short)1);
    }
    
    @Override
    public LocalSimpleType addNewSimpleType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            LocalSimpleType target = null;
            target = (LocalSimpleType)this.get_store().add_element_user(RestrictionTypeImpl.SIMPLETYPE$8);
            return target;
        }
    }
    
    @Override
    public void unsetSimpleType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.SIMPLETYPE$8, 0);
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
                    return RestrictionTypeImpl.this.getMinExclusiveArray(i);
                }
                
                @Override
                public Facet set(final int i, final Facet o) {
                    final Facet old = RestrictionTypeImpl.this.getMinExclusiveArray(i);
                    RestrictionTypeImpl.this.setMinExclusiveArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Facet o) {
                    RestrictionTypeImpl.this.insertNewMinExclusive(i).set(o);
                }
                
                @Override
                public Facet remove(final int i) {
                    final Facet old = RestrictionTypeImpl.this.getMinExclusiveArray(i);
                    RestrictionTypeImpl.this.removeMinExclusive(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMinExclusiveArray();
                }
            }
            return new MinExclusiveList();
        }
    }
    
    @Override
    public Facet[] getMinExclusiveArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MINEXCLUSIVE$10, new Facet[0]);
    }
    
    @Override
    public Facet getMinExclusiveArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().find_element_user(RestrictionTypeImpl.MINEXCLUSIVE$10, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MINEXCLUSIVE$10);
        }
    }
    
    @Override
    public void setMinExclusiveArray(final Facet[] minExclusiveArray) {
        this.check_orphaned();
        this.arraySetterHelper(minExclusiveArray, RestrictionTypeImpl.MINEXCLUSIVE$10);
    }
    
    @Override
    public void setMinExclusiveArray(final int i, final Facet minExclusive) {
        this.generatedSetterHelperImpl(minExclusive, RestrictionTypeImpl.MINEXCLUSIVE$10, i, (short)2);
    }
    
    @Override
    public Facet insertNewMinExclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().insert_element_user(RestrictionTypeImpl.MINEXCLUSIVE$10, i);
            return target;
        }
    }
    
    @Override
    public Facet addNewMinExclusive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().add_element_user(RestrictionTypeImpl.MINEXCLUSIVE$10);
            return target;
        }
    }
    
    @Override
    public void removeMinExclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MINEXCLUSIVE$10, i);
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
                    return RestrictionTypeImpl.this.getMinInclusiveArray(i);
                }
                
                @Override
                public Facet set(final int i, final Facet o) {
                    final Facet old = RestrictionTypeImpl.this.getMinInclusiveArray(i);
                    RestrictionTypeImpl.this.setMinInclusiveArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Facet o) {
                    RestrictionTypeImpl.this.insertNewMinInclusive(i).set(o);
                }
                
                @Override
                public Facet remove(final int i) {
                    final Facet old = RestrictionTypeImpl.this.getMinInclusiveArray(i);
                    RestrictionTypeImpl.this.removeMinInclusive(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMinInclusiveArray();
                }
            }
            return new MinInclusiveList();
        }
    }
    
    @Override
    public Facet[] getMinInclusiveArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MININCLUSIVE$12, new Facet[0]);
    }
    
    @Override
    public Facet getMinInclusiveArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().find_element_user(RestrictionTypeImpl.MININCLUSIVE$12, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MININCLUSIVE$12);
        }
    }
    
    @Override
    public void setMinInclusiveArray(final Facet[] minInclusiveArray) {
        this.check_orphaned();
        this.arraySetterHelper(minInclusiveArray, RestrictionTypeImpl.MININCLUSIVE$12);
    }
    
    @Override
    public void setMinInclusiveArray(final int i, final Facet minInclusive) {
        this.generatedSetterHelperImpl(minInclusive, RestrictionTypeImpl.MININCLUSIVE$12, i, (short)2);
    }
    
    @Override
    public Facet insertNewMinInclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().insert_element_user(RestrictionTypeImpl.MININCLUSIVE$12, i);
            return target;
        }
    }
    
    @Override
    public Facet addNewMinInclusive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().add_element_user(RestrictionTypeImpl.MININCLUSIVE$12);
            return target;
        }
    }
    
    @Override
    public void removeMinInclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MININCLUSIVE$12, i);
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
                    return RestrictionTypeImpl.this.getMaxExclusiveArray(i);
                }
                
                @Override
                public Facet set(final int i, final Facet o) {
                    final Facet old = RestrictionTypeImpl.this.getMaxExclusiveArray(i);
                    RestrictionTypeImpl.this.setMaxExclusiveArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Facet o) {
                    RestrictionTypeImpl.this.insertNewMaxExclusive(i).set(o);
                }
                
                @Override
                public Facet remove(final int i) {
                    final Facet old = RestrictionTypeImpl.this.getMaxExclusiveArray(i);
                    RestrictionTypeImpl.this.removeMaxExclusive(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMaxExclusiveArray();
                }
            }
            return new MaxExclusiveList();
        }
    }
    
    @Override
    public Facet[] getMaxExclusiveArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MAXEXCLUSIVE$14, new Facet[0]);
    }
    
    @Override
    public Facet getMaxExclusiveArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().find_element_user(RestrictionTypeImpl.MAXEXCLUSIVE$14, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MAXEXCLUSIVE$14);
        }
    }
    
    @Override
    public void setMaxExclusiveArray(final Facet[] maxExclusiveArray) {
        this.check_orphaned();
        this.arraySetterHelper(maxExclusiveArray, RestrictionTypeImpl.MAXEXCLUSIVE$14);
    }
    
    @Override
    public void setMaxExclusiveArray(final int i, final Facet maxExclusive) {
        this.generatedSetterHelperImpl(maxExclusive, RestrictionTypeImpl.MAXEXCLUSIVE$14, i, (short)2);
    }
    
    @Override
    public Facet insertNewMaxExclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().insert_element_user(RestrictionTypeImpl.MAXEXCLUSIVE$14, i);
            return target;
        }
    }
    
    @Override
    public Facet addNewMaxExclusive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().add_element_user(RestrictionTypeImpl.MAXEXCLUSIVE$14);
            return target;
        }
    }
    
    @Override
    public void removeMaxExclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MAXEXCLUSIVE$14, i);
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
                    return RestrictionTypeImpl.this.getMaxInclusiveArray(i);
                }
                
                @Override
                public Facet set(final int i, final Facet o) {
                    final Facet old = RestrictionTypeImpl.this.getMaxInclusiveArray(i);
                    RestrictionTypeImpl.this.setMaxInclusiveArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Facet o) {
                    RestrictionTypeImpl.this.insertNewMaxInclusive(i).set(o);
                }
                
                @Override
                public Facet remove(final int i) {
                    final Facet old = RestrictionTypeImpl.this.getMaxInclusiveArray(i);
                    RestrictionTypeImpl.this.removeMaxInclusive(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMaxInclusiveArray();
                }
            }
            return new MaxInclusiveList();
        }
    }
    
    @Override
    public Facet[] getMaxInclusiveArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MAXINCLUSIVE$16, new Facet[0]);
    }
    
    @Override
    public Facet getMaxInclusiveArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().find_element_user(RestrictionTypeImpl.MAXINCLUSIVE$16, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MAXINCLUSIVE$16);
        }
    }
    
    @Override
    public void setMaxInclusiveArray(final Facet[] maxInclusiveArray) {
        this.check_orphaned();
        this.arraySetterHelper(maxInclusiveArray, RestrictionTypeImpl.MAXINCLUSIVE$16);
    }
    
    @Override
    public void setMaxInclusiveArray(final int i, final Facet maxInclusive) {
        this.generatedSetterHelperImpl(maxInclusive, RestrictionTypeImpl.MAXINCLUSIVE$16, i, (short)2);
    }
    
    @Override
    public Facet insertNewMaxInclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().insert_element_user(RestrictionTypeImpl.MAXINCLUSIVE$16, i);
            return target;
        }
    }
    
    @Override
    public Facet addNewMaxInclusive() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Facet target = null;
            target = (Facet)this.get_store().add_element_user(RestrictionTypeImpl.MAXINCLUSIVE$16);
            return target;
        }
    }
    
    @Override
    public void removeMaxInclusive(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MAXINCLUSIVE$16, i);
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
                    return RestrictionTypeImpl.this.getTotalDigitsArray(i);
                }
                
                @Override
                public TotalDigitsDocument.TotalDigits set(final int i, final TotalDigitsDocument.TotalDigits o) {
                    final TotalDigitsDocument.TotalDigits old = RestrictionTypeImpl.this.getTotalDigitsArray(i);
                    RestrictionTypeImpl.this.setTotalDigitsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final TotalDigitsDocument.TotalDigits o) {
                    RestrictionTypeImpl.this.insertNewTotalDigits(i).set(o);
                }
                
                @Override
                public TotalDigitsDocument.TotalDigits remove(final int i) {
                    final TotalDigitsDocument.TotalDigits old = RestrictionTypeImpl.this.getTotalDigitsArray(i);
                    RestrictionTypeImpl.this.removeTotalDigits(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfTotalDigitsArray();
                }
            }
            return new TotalDigitsList();
        }
    }
    
    @Override
    public TotalDigitsDocument.TotalDigits[] getTotalDigitsArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.TOTALDIGITS$18, new TotalDigitsDocument.TotalDigits[0]);
    }
    
    @Override
    public TotalDigitsDocument.TotalDigits getTotalDigitsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TotalDigitsDocument.TotalDigits target = null;
            target = (TotalDigitsDocument.TotalDigits)this.get_store().find_element_user(RestrictionTypeImpl.TOTALDIGITS$18, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.TOTALDIGITS$18);
        }
    }
    
    @Override
    public void setTotalDigitsArray(final TotalDigitsDocument.TotalDigits[] totalDigitsArray) {
        this.check_orphaned();
        this.arraySetterHelper(totalDigitsArray, RestrictionTypeImpl.TOTALDIGITS$18);
    }
    
    @Override
    public void setTotalDigitsArray(final int i, final TotalDigitsDocument.TotalDigits totalDigits) {
        this.generatedSetterHelperImpl(totalDigits, RestrictionTypeImpl.TOTALDIGITS$18, i, (short)2);
    }
    
    @Override
    public TotalDigitsDocument.TotalDigits insertNewTotalDigits(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TotalDigitsDocument.TotalDigits target = null;
            target = (TotalDigitsDocument.TotalDigits)this.get_store().insert_element_user(RestrictionTypeImpl.TOTALDIGITS$18, i);
            return target;
        }
    }
    
    @Override
    public TotalDigitsDocument.TotalDigits addNewTotalDigits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TotalDigitsDocument.TotalDigits target = null;
            target = (TotalDigitsDocument.TotalDigits)this.get_store().add_element_user(RestrictionTypeImpl.TOTALDIGITS$18);
            return target;
        }
    }
    
    @Override
    public void removeTotalDigits(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.TOTALDIGITS$18, i);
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
                    return RestrictionTypeImpl.this.getFractionDigitsArray(i);
                }
                
                @Override
                public NumFacet set(final int i, final NumFacet o) {
                    final NumFacet old = RestrictionTypeImpl.this.getFractionDigitsArray(i);
                    RestrictionTypeImpl.this.setFractionDigitsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final NumFacet o) {
                    RestrictionTypeImpl.this.insertNewFractionDigits(i).set(o);
                }
                
                @Override
                public NumFacet remove(final int i) {
                    final NumFacet old = RestrictionTypeImpl.this.getFractionDigitsArray(i);
                    RestrictionTypeImpl.this.removeFractionDigits(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfFractionDigitsArray();
                }
            }
            return new FractionDigitsList();
        }
    }
    
    @Override
    public NumFacet[] getFractionDigitsArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.FRACTIONDIGITS$20, new NumFacet[0]);
    }
    
    @Override
    public NumFacet getFractionDigitsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().find_element_user(RestrictionTypeImpl.FRACTIONDIGITS$20, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.FRACTIONDIGITS$20);
        }
    }
    
    @Override
    public void setFractionDigitsArray(final NumFacet[] fractionDigitsArray) {
        this.check_orphaned();
        this.arraySetterHelper(fractionDigitsArray, RestrictionTypeImpl.FRACTIONDIGITS$20);
    }
    
    @Override
    public void setFractionDigitsArray(final int i, final NumFacet fractionDigits) {
        this.generatedSetterHelperImpl(fractionDigits, RestrictionTypeImpl.FRACTIONDIGITS$20, i, (short)2);
    }
    
    @Override
    public NumFacet insertNewFractionDigits(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().insert_element_user(RestrictionTypeImpl.FRACTIONDIGITS$20, i);
            return target;
        }
    }
    
    @Override
    public NumFacet addNewFractionDigits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().add_element_user(RestrictionTypeImpl.FRACTIONDIGITS$20);
            return target;
        }
    }
    
    @Override
    public void removeFractionDigits(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.FRACTIONDIGITS$20, i);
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
                    return RestrictionTypeImpl.this.getLengthArray(i);
                }
                
                @Override
                public NumFacet set(final int i, final NumFacet o) {
                    final NumFacet old = RestrictionTypeImpl.this.getLengthArray(i);
                    RestrictionTypeImpl.this.setLengthArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final NumFacet o) {
                    RestrictionTypeImpl.this.insertNewLength(i).set(o);
                }
                
                @Override
                public NumFacet remove(final int i) {
                    final NumFacet old = RestrictionTypeImpl.this.getLengthArray(i);
                    RestrictionTypeImpl.this.removeLength(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfLengthArray();
                }
            }
            return new LengthList();
        }
    }
    
    @Override
    public NumFacet[] getLengthArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.LENGTH$22, new NumFacet[0]);
    }
    
    @Override
    public NumFacet getLengthArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().find_element_user(RestrictionTypeImpl.LENGTH$22, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.LENGTH$22);
        }
    }
    
    @Override
    public void setLengthArray(final NumFacet[] lengthArray) {
        this.check_orphaned();
        this.arraySetterHelper(lengthArray, RestrictionTypeImpl.LENGTH$22);
    }
    
    @Override
    public void setLengthArray(final int i, final NumFacet length) {
        this.generatedSetterHelperImpl(length, RestrictionTypeImpl.LENGTH$22, i, (short)2);
    }
    
    @Override
    public NumFacet insertNewLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().insert_element_user(RestrictionTypeImpl.LENGTH$22, i);
            return target;
        }
    }
    
    @Override
    public NumFacet addNewLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().add_element_user(RestrictionTypeImpl.LENGTH$22);
            return target;
        }
    }
    
    @Override
    public void removeLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.LENGTH$22, i);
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
                    return RestrictionTypeImpl.this.getMinLengthArray(i);
                }
                
                @Override
                public NumFacet set(final int i, final NumFacet o) {
                    final NumFacet old = RestrictionTypeImpl.this.getMinLengthArray(i);
                    RestrictionTypeImpl.this.setMinLengthArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final NumFacet o) {
                    RestrictionTypeImpl.this.insertNewMinLength(i).set(o);
                }
                
                @Override
                public NumFacet remove(final int i) {
                    final NumFacet old = RestrictionTypeImpl.this.getMinLengthArray(i);
                    RestrictionTypeImpl.this.removeMinLength(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMinLengthArray();
                }
            }
            return new MinLengthList();
        }
    }
    
    @Override
    public NumFacet[] getMinLengthArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MINLENGTH$24, new NumFacet[0]);
    }
    
    @Override
    public NumFacet getMinLengthArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().find_element_user(RestrictionTypeImpl.MINLENGTH$24, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MINLENGTH$24);
        }
    }
    
    @Override
    public void setMinLengthArray(final NumFacet[] minLengthArray) {
        this.check_orphaned();
        this.arraySetterHelper(minLengthArray, RestrictionTypeImpl.MINLENGTH$24);
    }
    
    @Override
    public void setMinLengthArray(final int i, final NumFacet minLength) {
        this.generatedSetterHelperImpl(minLength, RestrictionTypeImpl.MINLENGTH$24, i, (short)2);
    }
    
    @Override
    public NumFacet insertNewMinLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().insert_element_user(RestrictionTypeImpl.MINLENGTH$24, i);
            return target;
        }
    }
    
    @Override
    public NumFacet addNewMinLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().add_element_user(RestrictionTypeImpl.MINLENGTH$24);
            return target;
        }
    }
    
    @Override
    public void removeMinLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MINLENGTH$24, i);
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
                    return RestrictionTypeImpl.this.getMaxLengthArray(i);
                }
                
                @Override
                public NumFacet set(final int i, final NumFacet o) {
                    final NumFacet old = RestrictionTypeImpl.this.getMaxLengthArray(i);
                    RestrictionTypeImpl.this.setMaxLengthArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final NumFacet o) {
                    RestrictionTypeImpl.this.insertNewMaxLength(i).set(o);
                }
                
                @Override
                public NumFacet remove(final int i) {
                    final NumFacet old = RestrictionTypeImpl.this.getMaxLengthArray(i);
                    RestrictionTypeImpl.this.removeMaxLength(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfMaxLengthArray();
                }
            }
            return new MaxLengthList();
        }
    }
    
    @Override
    public NumFacet[] getMaxLengthArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.MAXLENGTH$26, new NumFacet[0]);
    }
    
    @Override
    public NumFacet getMaxLengthArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().find_element_user(RestrictionTypeImpl.MAXLENGTH$26, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.MAXLENGTH$26);
        }
    }
    
    @Override
    public void setMaxLengthArray(final NumFacet[] maxLengthArray) {
        this.check_orphaned();
        this.arraySetterHelper(maxLengthArray, RestrictionTypeImpl.MAXLENGTH$26);
    }
    
    @Override
    public void setMaxLengthArray(final int i, final NumFacet maxLength) {
        this.generatedSetterHelperImpl(maxLength, RestrictionTypeImpl.MAXLENGTH$26, i, (short)2);
    }
    
    @Override
    public NumFacet insertNewMaxLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().insert_element_user(RestrictionTypeImpl.MAXLENGTH$26, i);
            return target;
        }
    }
    
    @Override
    public NumFacet addNewMaxLength() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NumFacet target = null;
            target = (NumFacet)this.get_store().add_element_user(RestrictionTypeImpl.MAXLENGTH$26);
            return target;
        }
    }
    
    @Override
    public void removeMaxLength(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.MAXLENGTH$26, i);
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
                    return RestrictionTypeImpl.this.getEnumerationArray(i);
                }
                
                @Override
                public NoFixedFacet set(final int i, final NoFixedFacet o) {
                    final NoFixedFacet old = RestrictionTypeImpl.this.getEnumerationArray(i);
                    RestrictionTypeImpl.this.setEnumerationArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final NoFixedFacet o) {
                    RestrictionTypeImpl.this.insertNewEnumeration(i).set(o);
                }
                
                @Override
                public NoFixedFacet remove(final int i) {
                    final NoFixedFacet old = RestrictionTypeImpl.this.getEnumerationArray(i);
                    RestrictionTypeImpl.this.removeEnumeration(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfEnumerationArray();
                }
            }
            return new EnumerationList();
        }
    }
    
    @Override
    public NoFixedFacet[] getEnumerationArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.ENUMERATION$28, new NoFixedFacet[0]);
    }
    
    @Override
    public NoFixedFacet getEnumerationArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NoFixedFacet target = null;
            target = (NoFixedFacet)this.get_store().find_element_user(RestrictionTypeImpl.ENUMERATION$28, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.ENUMERATION$28);
        }
    }
    
    @Override
    public void setEnumerationArray(final NoFixedFacet[] enumerationArray) {
        this.check_orphaned();
        this.arraySetterHelper(enumerationArray, RestrictionTypeImpl.ENUMERATION$28);
    }
    
    @Override
    public void setEnumerationArray(final int i, final NoFixedFacet enumeration) {
        this.generatedSetterHelperImpl(enumeration, RestrictionTypeImpl.ENUMERATION$28, i, (short)2);
    }
    
    @Override
    public NoFixedFacet insertNewEnumeration(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NoFixedFacet target = null;
            target = (NoFixedFacet)this.get_store().insert_element_user(RestrictionTypeImpl.ENUMERATION$28, i);
            return target;
        }
    }
    
    @Override
    public NoFixedFacet addNewEnumeration() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            NoFixedFacet target = null;
            target = (NoFixedFacet)this.get_store().add_element_user(RestrictionTypeImpl.ENUMERATION$28);
            return target;
        }
    }
    
    @Override
    public void removeEnumeration(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.ENUMERATION$28, i);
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
                    return RestrictionTypeImpl.this.getWhiteSpaceArray(i);
                }
                
                @Override
                public WhiteSpaceDocument.WhiteSpace set(final int i, final WhiteSpaceDocument.WhiteSpace o) {
                    final WhiteSpaceDocument.WhiteSpace old = RestrictionTypeImpl.this.getWhiteSpaceArray(i);
                    RestrictionTypeImpl.this.setWhiteSpaceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final WhiteSpaceDocument.WhiteSpace o) {
                    RestrictionTypeImpl.this.insertNewWhiteSpace(i).set(o);
                }
                
                @Override
                public WhiteSpaceDocument.WhiteSpace remove(final int i) {
                    final WhiteSpaceDocument.WhiteSpace old = RestrictionTypeImpl.this.getWhiteSpaceArray(i);
                    RestrictionTypeImpl.this.removeWhiteSpace(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfWhiteSpaceArray();
                }
            }
            return new WhiteSpaceList();
        }
    }
    
    @Override
    public WhiteSpaceDocument.WhiteSpace[] getWhiteSpaceArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.WHITESPACE$30, new WhiteSpaceDocument.WhiteSpace[0]);
    }
    
    @Override
    public WhiteSpaceDocument.WhiteSpace getWhiteSpaceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)this.get_store().find_element_user(RestrictionTypeImpl.WHITESPACE$30, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.WHITESPACE$30);
        }
    }
    
    @Override
    public void setWhiteSpaceArray(final WhiteSpaceDocument.WhiteSpace[] whiteSpaceArray) {
        this.check_orphaned();
        this.arraySetterHelper(whiteSpaceArray, RestrictionTypeImpl.WHITESPACE$30);
    }
    
    @Override
    public void setWhiteSpaceArray(final int i, final WhiteSpaceDocument.WhiteSpace whiteSpace) {
        this.generatedSetterHelperImpl(whiteSpace, RestrictionTypeImpl.WHITESPACE$30, i, (short)2);
    }
    
    @Override
    public WhiteSpaceDocument.WhiteSpace insertNewWhiteSpace(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)this.get_store().insert_element_user(RestrictionTypeImpl.WHITESPACE$30, i);
            return target;
        }
    }
    
    @Override
    public WhiteSpaceDocument.WhiteSpace addNewWhiteSpace() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            WhiteSpaceDocument.WhiteSpace target = null;
            target = (WhiteSpaceDocument.WhiteSpace)this.get_store().add_element_user(RestrictionTypeImpl.WHITESPACE$30);
            return target;
        }
    }
    
    @Override
    public void removeWhiteSpace(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.WHITESPACE$30, i);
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
                    return RestrictionTypeImpl.this.getPatternArray(i);
                }
                
                @Override
                public PatternDocument.Pattern set(final int i, final PatternDocument.Pattern o) {
                    final PatternDocument.Pattern old = RestrictionTypeImpl.this.getPatternArray(i);
                    RestrictionTypeImpl.this.setPatternArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final PatternDocument.Pattern o) {
                    RestrictionTypeImpl.this.insertNewPattern(i).set(o);
                }
                
                @Override
                public PatternDocument.Pattern remove(final int i) {
                    final PatternDocument.Pattern old = RestrictionTypeImpl.this.getPatternArray(i);
                    RestrictionTypeImpl.this.removePattern(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfPatternArray();
                }
            }
            return new PatternList();
        }
    }
    
    @Override
    public PatternDocument.Pattern[] getPatternArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.PATTERN$32, new PatternDocument.Pattern[0]);
    }
    
    @Override
    public PatternDocument.Pattern getPatternArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PatternDocument.Pattern target = null;
            target = (PatternDocument.Pattern)this.get_store().find_element_user(RestrictionTypeImpl.PATTERN$32, i);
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
            return this.get_store().count_elements(RestrictionTypeImpl.PATTERN$32);
        }
    }
    
    @Override
    public void setPatternArray(final PatternDocument.Pattern[] patternArray) {
        this.check_orphaned();
        this.arraySetterHelper(patternArray, RestrictionTypeImpl.PATTERN$32);
    }
    
    @Override
    public void setPatternArray(final int i, final PatternDocument.Pattern pattern) {
        this.generatedSetterHelperImpl(pattern, RestrictionTypeImpl.PATTERN$32, i, (short)2);
    }
    
    @Override
    public PatternDocument.Pattern insertNewPattern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PatternDocument.Pattern target = null;
            target = (PatternDocument.Pattern)this.get_store().insert_element_user(RestrictionTypeImpl.PATTERN$32, i);
            return target;
        }
    }
    
    @Override
    public PatternDocument.Pattern addNewPattern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PatternDocument.Pattern target = null;
            target = (PatternDocument.Pattern)this.get_store().add_element_user(RestrictionTypeImpl.PATTERN$32);
            return target;
        }
    }
    
    @Override
    public void removePattern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.PATTERN$32, i);
        }
    }
    
    @Override
    public List<Attribute> getAttributeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttributeList extends AbstractList<Attribute>
            {
                @Override
                public Attribute get(final int i) {
                    return RestrictionTypeImpl.this.getAttributeArray(i);
                }
                
                @Override
                public Attribute set(final int i, final Attribute o) {
                    final Attribute old = RestrictionTypeImpl.this.getAttributeArray(i);
                    RestrictionTypeImpl.this.setAttributeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final Attribute o) {
                    RestrictionTypeImpl.this.insertNewAttribute(i).set(o);
                }
                
                @Override
                public Attribute remove(final int i) {
                    final Attribute old = RestrictionTypeImpl.this.getAttributeArray(i);
                    RestrictionTypeImpl.this.removeAttribute(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfAttributeArray();
                }
            }
            return new AttributeList();
        }
    }
    
    @Override
    public Attribute[] getAttributeArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.ATTRIBUTE$34, new Attribute[0]);
    }
    
    @Override
    public Attribute getAttributeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Attribute target = null;
            target = (Attribute)this.get_store().find_element_user(RestrictionTypeImpl.ATTRIBUTE$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttributeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.ATTRIBUTE$34);
        }
    }
    
    @Override
    public void setAttributeArray(final Attribute[] attributeArray) {
        this.check_orphaned();
        this.arraySetterHelper(attributeArray, RestrictionTypeImpl.ATTRIBUTE$34);
    }
    
    @Override
    public void setAttributeArray(final int i, final Attribute attribute) {
        this.generatedSetterHelperImpl(attribute, RestrictionTypeImpl.ATTRIBUTE$34, i, (short)2);
    }
    
    @Override
    public Attribute insertNewAttribute(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Attribute target = null;
            target = (Attribute)this.get_store().insert_element_user(RestrictionTypeImpl.ATTRIBUTE$34, i);
            return target;
        }
    }
    
    @Override
    public Attribute addNewAttribute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Attribute target = null;
            target = (Attribute)this.get_store().add_element_user(RestrictionTypeImpl.ATTRIBUTE$34);
            return target;
        }
    }
    
    @Override
    public void removeAttribute(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.ATTRIBUTE$34, i);
        }
    }
    
    @Override
    public List<AttributeGroupRef> getAttributeGroupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AttributeGroupList extends AbstractList<AttributeGroupRef>
            {
                @Override
                public AttributeGroupRef get(final int i) {
                    return RestrictionTypeImpl.this.getAttributeGroupArray(i);
                }
                
                @Override
                public AttributeGroupRef set(final int i, final AttributeGroupRef o) {
                    final AttributeGroupRef old = RestrictionTypeImpl.this.getAttributeGroupArray(i);
                    RestrictionTypeImpl.this.setAttributeGroupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final AttributeGroupRef o) {
                    RestrictionTypeImpl.this.insertNewAttributeGroup(i).set(o);
                }
                
                @Override
                public AttributeGroupRef remove(final int i) {
                    final AttributeGroupRef old = RestrictionTypeImpl.this.getAttributeGroupArray(i);
                    RestrictionTypeImpl.this.removeAttributeGroup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return RestrictionTypeImpl.this.sizeOfAttributeGroupArray();
                }
            }
            return new AttributeGroupList();
        }
    }
    
    @Override
    public AttributeGroupRef[] getAttributeGroupArray() {
        return this.getXmlObjectArray(RestrictionTypeImpl.ATTRIBUTEGROUP$36, new AttributeGroupRef[0]);
    }
    
    @Override
    public AttributeGroupRef getAttributeGroupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AttributeGroupRef target = null;
            target = (AttributeGroupRef)this.get_store().find_element_user(RestrictionTypeImpl.ATTRIBUTEGROUP$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAttributeGroupArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.ATTRIBUTEGROUP$36);
        }
    }
    
    @Override
    public void setAttributeGroupArray(final AttributeGroupRef[] attributeGroupArray) {
        this.check_orphaned();
        this.arraySetterHelper(attributeGroupArray, RestrictionTypeImpl.ATTRIBUTEGROUP$36);
    }
    
    @Override
    public void setAttributeGroupArray(final int i, final AttributeGroupRef attributeGroup) {
        this.generatedSetterHelperImpl(attributeGroup, RestrictionTypeImpl.ATTRIBUTEGROUP$36, i, (short)2);
    }
    
    @Override
    public AttributeGroupRef insertNewAttributeGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AttributeGroupRef target = null;
            target = (AttributeGroupRef)this.get_store().insert_element_user(RestrictionTypeImpl.ATTRIBUTEGROUP$36, i);
            return target;
        }
    }
    
    @Override
    public AttributeGroupRef addNewAttributeGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AttributeGroupRef target = null;
            target = (AttributeGroupRef)this.get_store().add_element_user(RestrictionTypeImpl.ATTRIBUTEGROUP$36);
            return target;
        }
    }
    
    @Override
    public void removeAttributeGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.ATTRIBUTEGROUP$36, i);
        }
    }
    
    @Override
    public Wildcard getAnyAttribute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Wildcard target = null;
            target = (Wildcard)this.get_store().find_element_user(RestrictionTypeImpl.ANYATTRIBUTE$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAnyAttribute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(RestrictionTypeImpl.ANYATTRIBUTE$38) != 0;
        }
    }
    
    @Override
    public void setAnyAttribute(final Wildcard anyAttribute) {
        this.generatedSetterHelperImpl(anyAttribute, RestrictionTypeImpl.ANYATTRIBUTE$38, 0, (short)1);
    }
    
    @Override
    public Wildcard addNewAnyAttribute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Wildcard target = null;
            target = (Wildcard)this.get_store().add_element_user(RestrictionTypeImpl.ANYATTRIBUTE$38);
            return target;
        }
    }
    
    @Override
    public void unsetAnyAttribute() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(RestrictionTypeImpl.ANYATTRIBUTE$38, 0);
        }
    }
    
    @Override
    public QName getBase() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RestrictionTypeImpl.BASE$40);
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
            target = (XmlQName)this.get_store().find_attribute_user(RestrictionTypeImpl.BASE$40);
            return target;
        }
    }
    
    @Override
    public void setBase(final QName base) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RestrictionTypeImpl.BASE$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RestrictionTypeImpl.BASE$40);
            }
            target.setQNameValue(base);
        }
    }
    
    @Override
    public void xsetBase(final XmlQName base) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlQName target = null;
            target = (XmlQName)this.get_store().find_attribute_user(RestrictionTypeImpl.BASE$40);
            if (target == null) {
                target = (XmlQName)this.get_store().add_attribute_user(RestrictionTypeImpl.BASE$40);
            }
            target.set(base);
        }
    }
    
    static {
        GROUP$0 = new QName("http://www.w3.org/2001/XMLSchema", "group");
        ALL$2 = new QName("http://www.w3.org/2001/XMLSchema", "all");
        CHOICE$4 = new QName("http://www.w3.org/2001/XMLSchema", "choice");
        SEQUENCE$6 = new QName("http://www.w3.org/2001/XMLSchema", "sequence");
        SIMPLETYPE$8 = new QName("http://www.w3.org/2001/XMLSchema", "simpleType");
        MINEXCLUSIVE$10 = new QName("http://www.w3.org/2001/XMLSchema", "minExclusive");
        MININCLUSIVE$12 = new QName("http://www.w3.org/2001/XMLSchema", "minInclusive");
        MAXEXCLUSIVE$14 = new QName("http://www.w3.org/2001/XMLSchema", "maxExclusive");
        MAXINCLUSIVE$16 = new QName("http://www.w3.org/2001/XMLSchema", "maxInclusive");
        TOTALDIGITS$18 = new QName("http://www.w3.org/2001/XMLSchema", "totalDigits");
        FRACTIONDIGITS$20 = new QName("http://www.w3.org/2001/XMLSchema", "fractionDigits");
        LENGTH$22 = new QName("http://www.w3.org/2001/XMLSchema", "length");
        MINLENGTH$24 = new QName("http://www.w3.org/2001/XMLSchema", "minLength");
        MAXLENGTH$26 = new QName("http://www.w3.org/2001/XMLSchema", "maxLength");
        ENUMERATION$28 = new QName("http://www.w3.org/2001/XMLSchema", "enumeration");
        WHITESPACE$30 = new QName("http://www.w3.org/2001/XMLSchema", "whiteSpace");
        PATTERN$32 = new QName("http://www.w3.org/2001/XMLSchema", "pattern");
        ATTRIBUTE$34 = new QName("http://www.w3.org/2001/XMLSchema", "attribute");
        ATTRIBUTEGROUP$36 = new QName("http://www.w3.org/2001/XMLSchema", "attributeGroup");
        ANYATTRIBUTE$38 = new QName("http://www.w3.org/2001/XMLSchema", "anyAttribute");
        BASE$40 = new QName("", "base");
    }
}
