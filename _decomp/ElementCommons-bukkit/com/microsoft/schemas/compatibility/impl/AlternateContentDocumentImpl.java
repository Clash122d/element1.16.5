// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.compatibility.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import java.util.AbstractList;
import com.microsoft.schemas.compatibility.AlternateContentDocument.AlternateContent;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.compatibility.AlternateContentDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class AlternateContentDocumentImpl extends XmlComplexContentImpl implements AlternateContentDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName ALTERNATECONTENT$0;
    
    public AlternateContentDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public AlternateContent getAlternateContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AlternateContent target = null;
            target = (AlternateContent)this.get_store().find_element_user(AlternateContentDocumentImpl.ALTERNATECONTENT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAlternateContent(final AlternateContent alternateContent) {
        this.generatedSetterHelperImpl(alternateContent, AlternateContentDocumentImpl.ALTERNATECONTENT$0, 0, (short)1);
    }
    
    @Override
    public AlternateContent addNewAlternateContent() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            AlternateContent target = null;
            target = (AlternateContent)this.get_store().add_element_user(AlternateContentDocumentImpl.ALTERNATECONTENT$0);
            return target;
        }
    }
    
    static {
        ALTERNATECONTENT$0 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "AlternateContent");
    }
    
    public static class AlternateContentImpl extends XmlComplexContentImpl implements AlternateContent
    {
        private static final long serialVersionUID = 1L;
        private static final QName CHOICE$0;
        private static final QName FALLBACK$2;
        private static final QName IGNORABLE$4;
        private static final QName MUSTUNDERSTAND$6;
        private static final QName PROCESSCONTENT$8;
        
        public AlternateContentImpl(final SchemaType sType) {
            super(sType);
        }
        
        @Override
        public List<Choice> getChoiceList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class ChoiceList extends AbstractList<Choice>
                {
                    @Override
                    public Choice get(final int i) {
                        return AlternateContentImpl.this.getChoiceArray(i);
                    }
                    
                    @Override
                    public Choice set(final int i, final Choice o) {
                        final Choice old = AlternateContentImpl.this.getChoiceArray(i);
                        AlternateContentImpl.this.setChoiceArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final Choice o) {
                        AlternateContentImpl.this.insertNewChoice(i).set(o);
                    }
                    
                    @Override
                    public Choice remove(final int i) {
                        final Choice old = AlternateContentImpl.this.getChoiceArray(i);
                        AlternateContentImpl.this.removeChoice(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return AlternateContentImpl.this.sizeOfChoiceArray();
                    }
                }
                return new ChoiceList();
            }
        }
        
        @Override
        public Choice[] getChoiceArray() {
            return this.getXmlObjectArray(AlternateContentImpl.CHOICE$0, new Choice[0]);
        }
        
        @Override
        public Choice getChoiceArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Choice target = null;
                target = (Choice)this.get_store().find_element_user(AlternateContentImpl.CHOICE$0, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfChoiceArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(AlternateContentImpl.CHOICE$0);
            }
        }
        
        @Override
        public void setChoiceArray(final Choice[] choiceArray) {
            this.check_orphaned();
            this.arraySetterHelper(choiceArray, AlternateContentImpl.CHOICE$0);
        }
        
        @Override
        public void setChoiceArray(final int i, final Choice choice) {
            this.generatedSetterHelperImpl(choice, AlternateContentImpl.CHOICE$0, i, (short)2);
        }
        
        @Override
        public Choice insertNewChoice(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Choice target = null;
                target = (Choice)this.get_store().insert_element_user(AlternateContentImpl.CHOICE$0, i);
                return target;
            }
        }
        
        @Override
        public Choice addNewChoice() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Choice target = null;
                target = (Choice)this.get_store().add_element_user(AlternateContentImpl.CHOICE$0);
                return target;
            }
        }
        
        @Override
        public void removeChoice(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(AlternateContentImpl.CHOICE$0, i);
            }
        }
        
        @Override
        public Fallback getFallback() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Fallback target = null;
                target = (Fallback)this.get_store().find_element_user(AlternateContentImpl.FALLBACK$2, 0);
                if (target == null) {
                    return null;
                }
                return target;
            }
        }
        
        @Override
        public boolean isSetFallback() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(AlternateContentImpl.FALLBACK$2) != 0;
            }
        }
        
        @Override
        public void setFallback(final Fallback fallback) {
            this.generatedSetterHelperImpl(fallback, AlternateContentImpl.FALLBACK$2, 0, (short)1);
        }
        
        @Override
        public Fallback addNewFallback() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                Fallback target = null;
                target = (Fallback)this.get_store().add_element_user(AlternateContentImpl.FALLBACK$2);
                return target;
            }
        }
        
        @Override
        public void unsetFallback() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(AlternateContentImpl.FALLBACK$2, 0);
            }
        }
        
        @Override
        public String getIgnorable() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.IGNORABLE$4);
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        @Override
        public XmlString xgetIgnorable() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.IGNORABLE$4);
                return target;
            }
        }
        
        @Override
        public boolean isSetIgnorable() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(AlternateContentImpl.IGNORABLE$4) != null;
            }
        }
        
        @Override
        public void setIgnorable(final String ignorable) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.IGNORABLE$4);
                if (target == null) {
                    target = (SimpleValue)this.get_store().add_attribute_user(AlternateContentImpl.IGNORABLE$4);
                }
                target.setStringValue(ignorable);
            }
        }
        
        @Override
        public void xsetIgnorable(final XmlString ignorable) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.IGNORABLE$4);
                if (target == null) {
                    target = (XmlString)this.get_store().add_attribute_user(AlternateContentImpl.IGNORABLE$4);
                }
                target.set(ignorable);
            }
        }
        
        @Override
        public void unsetIgnorable() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_attribute(AlternateContentImpl.IGNORABLE$4);
            }
        }
        
        @Override
        public String getMustUnderstand() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        @Override
        public XmlString xgetMustUnderstand() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                return target;
            }
        }
        
        @Override
        public boolean isSetMustUnderstand() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6) != null;
            }
        }
        
        @Override
        public void setMustUnderstand(final String mustUnderstand) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                if (target == null) {
                    target = (SimpleValue)this.get_store().add_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                }
                target.setStringValue(mustUnderstand);
            }
        }
        
        @Override
        public void xsetMustUnderstand(final XmlString mustUnderstand) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                if (target == null) {
                    target = (XmlString)this.get_store().add_attribute_user(AlternateContentImpl.MUSTUNDERSTAND$6);
                }
                target.set(mustUnderstand);
            }
        }
        
        @Override
        public void unsetMustUnderstand() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_attribute(AlternateContentImpl.MUSTUNDERSTAND$6);
            }
        }
        
        @Override
        public String getProcessContent() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                if (target == null) {
                    return null;
                }
                return target.getStringValue();
            }
        }
        
        @Override
        public XmlString xgetProcessContent() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                return target;
            }
        }
        
        @Override
        public boolean isSetProcessContent() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().find_attribute_user(AlternateContentImpl.PROCESSCONTENT$8) != null;
            }
        }
        
        @Override
        public void setProcessContent(final String processContent) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                SimpleValue target = null;
                target = (SimpleValue)this.get_store().find_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                if (target == null) {
                    target = (SimpleValue)this.get_store().add_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                }
                target.setStringValue(processContent);
            }
        }
        
        @Override
        public void xsetProcessContent(final XmlString processContent) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                XmlString target = null;
                target = (XmlString)this.get_store().find_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                if (target == null) {
                    target = (XmlString)this.get_store().add_attribute_user(AlternateContentImpl.PROCESSCONTENT$8);
                }
                target.set(processContent);
            }
        }
        
        @Override
        public void unsetProcessContent() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_attribute(AlternateContentImpl.PROCESSCONTENT$8);
            }
        }
        
        static {
            CHOICE$0 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "Choice");
            FALLBACK$2 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "Fallback");
            IGNORABLE$4 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "Ignorable");
            MUSTUNDERSTAND$6 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "MustUnderstand");
            PROCESSCONTENT$8 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "ProcessContent");
        }
        
        public static class ChoiceImpl extends XmlComplexContentImpl implements Choice
        {
            private static final long serialVersionUID = 1L;
            private static final QName REQUIRES$0;
            private static final QName IGNORABLE$2;
            private static final QName MUSTUNDERSTAND$4;
            private static final QName PROCESSCONTENT$6;
            
            public ChoiceImpl(final SchemaType sType) {
                super(sType);
            }
            
            @Override
            public String getRequires() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.REQUIRES$0);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetRequires() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.REQUIRES$0);
                    return target;
                }
            }
            
            @Override
            public void setRequires(final String requires) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.REQUIRES$0);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(ChoiceImpl.REQUIRES$0);
                    }
                    target.setStringValue(requires);
                }
            }
            
            @Override
            public void xsetRequires(final XmlString requires) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.REQUIRES$0);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(ChoiceImpl.REQUIRES$0);
                    }
                    target.set(requires);
                }
            }
            
            @Override
            public String getIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.IGNORABLE$2);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.IGNORABLE$2);
                    return target;
                }
            }
            
            @Override
            public boolean isSetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(ChoiceImpl.IGNORABLE$2) != null;
                }
            }
            
            @Override
            public void setIgnorable(final String ignorable) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.IGNORABLE$2);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(ChoiceImpl.IGNORABLE$2);
                    }
                    target.setStringValue(ignorable);
                }
            }
            
            @Override
            public void xsetIgnorable(final XmlString ignorable) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.IGNORABLE$2);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(ChoiceImpl.IGNORABLE$2);
                    }
                    target.set(ignorable);
                }
            }
            
            @Override
            public void unsetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(ChoiceImpl.IGNORABLE$2);
                }
            }
            
            @Override
            public String getMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    return target;
                }
            }
            
            @Override
            public boolean isSetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4) != null;
                }
            }
            
            @Override
            public void setMustUnderstand(final String mustUnderstand) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    }
                    target.setStringValue(mustUnderstand);
                }
            }
            
            @Override
            public void xsetMustUnderstand(final XmlString mustUnderstand) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(ChoiceImpl.MUSTUNDERSTAND$4);
                    }
                    target.set(mustUnderstand);
                }
            }
            
            @Override
            public void unsetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(ChoiceImpl.MUSTUNDERSTAND$4);
                }
            }
            
            @Override
            public String getProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    return target;
                }
            }
            
            @Override
            public boolean isSetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(ChoiceImpl.PROCESSCONTENT$6) != null;
                }
            }
            
            @Override
            public void setProcessContent(final String processContent) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    }
                    target.setStringValue(processContent);
                }
            }
            
            @Override
            public void xsetProcessContent(final XmlString processContent) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(ChoiceImpl.PROCESSCONTENT$6);
                    }
                    target.set(processContent);
                }
            }
            
            @Override
            public void unsetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(ChoiceImpl.PROCESSCONTENT$6);
                }
            }
            
            static {
                REQUIRES$0 = new QName("", "Requires");
                IGNORABLE$2 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "Ignorable");
                MUSTUNDERSTAND$4 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "MustUnderstand");
                PROCESSCONTENT$6 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "ProcessContent");
            }
        }
        
        public static class FallbackImpl extends XmlComplexContentImpl implements Fallback
        {
            private static final long serialVersionUID = 1L;
            private static final QName IGNORABLE$0;
            private static final QName MUSTUNDERSTAND$2;
            private static final QName PROCESSCONTENT$4;
            
            public FallbackImpl(final SchemaType sType) {
                super(sType);
            }
            
            @Override
            public String getIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.IGNORABLE$0);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.IGNORABLE$0);
                    return target;
                }
            }
            
            @Override
            public boolean isSetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(FallbackImpl.IGNORABLE$0) != null;
                }
            }
            
            @Override
            public void setIgnorable(final String ignorable) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.IGNORABLE$0);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(FallbackImpl.IGNORABLE$0);
                    }
                    target.setStringValue(ignorable);
                }
            }
            
            @Override
            public void xsetIgnorable(final XmlString ignorable) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.IGNORABLE$0);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(FallbackImpl.IGNORABLE$0);
                    }
                    target.set(ignorable);
                }
            }
            
            @Override
            public void unsetIgnorable() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(FallbackImpl.IGNORABLE$0);
                }
            }
            
            @Override
            public String getMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    return target;
                }
            }
            
            @Override
            public boolean isSetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(FallbackImpl.MUSTUNDERSTAND$2) != null;
                }
            }
            
            @Override
            public void setMustUnderstand(final String mustUnderstand) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    }
                    target.setStringValue(mustUnderstand);
                }
            }
            
            @Override
            public void xsetMustUnderstand(final XmlString mustUnderstand) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(FallbackImpl.MUSTUNDERSTAND$2);
                    }
                    target.set(mustUnderstand);
                }
            }
            
            @Override
            public void unsetMustUnderstand() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(FallbackImpl.MUSTUNDERSTAND$2);
                }
            }
            
            @Override
            public String getProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    if (target == null) {
                        return null;
                    }
                    return target.getStringValue();
                }
            }
            
            @Override
            public XmlString xgetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    return target;
                }
            }
            
            @Override
            public boolean isSetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    return this.get_store().find_attribute_user(FallbackImpl.PROCESSCONTENT$4) != null;
                }
            }
            
            @Override
            public void setProcessContent(final String processContent) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    SimpleValue target = null;
                    target = (SimpleValue)this.get_store().find_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    if (target == null) {
                        target = (SimpleValue)this.get_store().add_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    }
                    target.setStringValue(processContent);
                }
            }
            
            @Override
            public void xsetProcessContent(final XmlString processContent) {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    XmlString target = null;
                    target = (XmlString)this.get_store().find_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    if (target == null) {
                        target = (XmlString)this.get_store().add_attribute_user(FallbackImpl.PROCESSCONTENT$4);
                    }
                    target.set(processContent);
                }
            }
            
            @Override
            public void unsetProcessContent() {
                synchronized (this.monitor()) {
                    this.check_orphaned();
                    this.get_store().remove_attribute(FallbackImpl.PROCESSCONTENT$4);
                }
            }
            
            static {
                IGNORABLE$0 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "Ignorable");
                MUSTUNDERSTAND$2 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "MustUnderstand");
                PROCESSCONTENT$4 = new QName("http://schemas.openxmlformats.org/markup-compatibility/2006", "ProcessContent");
            }
        }
    }
}
