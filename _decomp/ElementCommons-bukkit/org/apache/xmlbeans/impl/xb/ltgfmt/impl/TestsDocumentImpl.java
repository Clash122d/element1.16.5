// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.ltgfmt.impl;

import java.util.AbstractList;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestCase;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class TestsDocumentImpl extends XmlComplexContentImpl implements TestsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName TESTS$0;
    
    public TestsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Tests getTests() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Tests target = null;
            target = (Tests)this.get_store().find_element_user(TestsDocumentImpl.TESTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTests(final Tests tests) {
        this.generatedSetterHelperImpl(tests, TestsDocumentImpl.TESTS$0, 0, (short)1);
    }
    
    @Override
    public Tests addNewTests() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            Tests target = null;
            target = (Tests)this.get_store().add_element_user(TestsDocumentImpl.TESTS$0);
            return target;
        }
    }
    
    static {
        TESTS$0 = new QName("http://www.bea.com/2003/05/xmlbean/ltgfmt", "tests");
    }
    
    public static class TestsImpl extends XmlComplexContentImpl implements Tests
    {
        private static final long serialVersionUID = 1L;
        private static final QName TEST$0;
        
        public TestsImpl(final SchemaType sType) {
            super(sType);
        }
        
        @Override
        public List<TestCase> getTestList() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                final class TestList extends AbstractList<TestCase>
                {
                    @Override
                    public TestCase get(final int i) {
                        return TestsImpl.this.getTestArray(i);
                    }
                    
                    @Override
                    public TestCase set(final int i, final TestCase o) {
                        final TestCase old = TestsImpl.this.getTestArray(i);
                        TestsImpl.this.setTestArray(i, o);
                        return old;
                    }
                    
                    @Override
                    public void add(final int i, final TestCase o) {
                        TestsImpl.this.insertNewTest(i).set(o);
                    }
                    
                    @Override
                    public TestCase remove(final int i) {
                        final TestCase old = TestsImpl.this.getTestArray(i);
                        TestsImpl.this.removeTest(i);
                        return old;
                    }
                    
                    @Override
                    public int size() {
                        return TestsImpl.this.sizeOfTestArray();
                    }
                }
                return new TestList();
            }
        }
        
        @Override
        public TestCase[] getTestArray() {
            return this.getXmlObjectArray(TestsImpl.TEST$0, new TestCase[0]);
        }
        
        @Override
        public TestCase getTestArray(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TestCase target = null;
                target = (TestCase)this.get_store().find_element_user(TestsImpl.TEST$0, i);
                if (target == null) {
                    throw new IndexOutOfBoundsException();
                }
                return target;
            }
        }
        
        @Override
        public int sizeOfTestArray() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                return this.get_store().count_elements(TestsImpl.TEST$0);
            }
        }
        
        @Override
        public void setTestArray(final TestCase[] testArray) {
            this.check_orphaned();
            this.arraySetterHelper(testArray, TestsImpl.TEST$0);
        }
        
        @Override
        public void setTestArray(final int i, final TestCase test) {
            this.generatedSetterHelperImpl(test, TestsImpl.TEST$0, i, (short)2);
        }
        
        @Override
        public TestCase insertNewTest(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TestCase target = null;
                target = (TestCase)this.get_store().insert_element_user(TestsImpl.TEST$0, i);
                return target;
            }
        }
        
        @Override
        public TestCase addNewTest() {
            synchronized (this.monitor()) {
                this.check_orphaned();
                TestCase target = null;
                target = (TestCase)this.get_store().add_element_user(TestsImpl.TEST$0);
                return target;
            }
        }
        
        @Override
        public void removeTest(final int i) {
            synchronized (this.monitor()) {
                this.check_orphaned();
                this.get_store().remove_element(TestsImpl.TEST$0, i);
            }
        }
        
        static {
            TEST$0 = new QName("http://www.bea.com/2003/05/xmlbean/ltgfmt", "test");
        }
    }
}
