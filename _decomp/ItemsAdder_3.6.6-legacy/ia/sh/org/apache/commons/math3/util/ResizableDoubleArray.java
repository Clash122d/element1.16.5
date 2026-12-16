// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.util;

import java.util.Arrays;
import ia.sh.org.apache.commons.math3.exception.MathInternalError;
import ia.sh.org.apache.commons.math3.exception.MathIllegalArgumentException;
import ia.sh.org.apache.commons.math3.exception.NumberIsTooSmallException;
import ia.sh.org.apache.commons.math3.exception.MathIllegalStateException;
import ia.sh.org.apache.commons.math3.exception.util.Localizable;
import ia.sh.org.apache.commons.math3.exception.NotStrictlyPositiveException;
import ia.sh.org.apache.commons.math3.exception.util.LocalizedFormats;
import java.io.Serializable;

public class ResizableDoubleArray implements DoubleArray, Serializable
{
    @Deprecated
    public static final int ADDITIVE_MODE = 1;
    @Deprecated
    public static final int MULTIPLICATIVE_MODE = 0;
    private static final long serialVersionUID = -3485529955529426875L;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;
    private static final double DEFAULT_EXPANSION_FACTOR = 2.0;
    private static final double DEFAULT_CONTRACTION_DELTA = 0.5;
    private double contractionCriterion;
    private double expansionFactor;
    private ResizableDoubleArray$ExpansionMode expansionMode;
    private double[] internalArray;
    private int numElements;
    private int startIndex;
    
    public ResizableDoubleArray() {
        this(16);
    }
    
    public ResizableDoubleArray(final int n) {
        this(n, 2.0);
    }
    
    public ResizableDoubleArray(final double[] array) {
        this(16, 2.0, 2.5, ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE, array);
    }
    
    @Deprecated
    public ResizableDoubleArray(final int n, final float n2) {
        this(n, (double)n2);
    }
    
    public ResizableDoubleArray(final int n, final double n2) {
        this(n, n2, 0.5 + n2);
    }
    
    @Deprecated
    public ResizableDoubleArray(final int n, final float n2, final float n3) {
        this(n, n2, (double)n3);
    }
    
    public ResizableDoubleArray(final int n, final double n2, final double n3) {
        this(n, n2, n3, ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE, (double[])null);
    }
    
    @Deprecated
    public ResizableDoubleArray(final int n, final float n2, final float n3, final int expansionMode) {
        this(n, n2, n3, (expansionMode == 1) ? ResizableDoubleArray$ExpansionMode.ADDITIVE : ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE, (double[])null);
        this.setExpansionMode(expansionMode);
    }
    
    public ResizableDoubleArray(final int i, final double expansionFactor, final double contractionCriterion, final ResizableDoubleArray$ExpansionMode expansionMode, final double... array) {
        this.contractionCriterion = 2.5;
        this.expansionFactor = 2.0;
        this.expansionMode = ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE;
        this.numElements = 0;
        this.startIndex = 0;
        if (i <= 0) {
            throw new NotStrictlyPositiveException(LocalizedFormats.INITIAL_CAPACITY_NOT_POSITIVE, i);
        }
        this.checkContractExpand(contractionCriterion, expansionFactor);
        this.expansionFactor = expansionFactor;
        this.contractionCriterion = contractionCriterion;
        this.expansionMode = expansionMode;
        this.internalArray = new double[i];
        this.numElements = 0;
        this.startIndex = 0;
        if (array != null && array.length > 0) {
            this.addElements(array);
        }
    }
    
    public ResizableDoubleArray(final ResizableDoubleArray resizableDoubleArray) {
        this.contractionCriterion = 2.5;
        this.expansionFactor = 2.0;
        this.expansionMode = ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE;
        this.numElements = 0;
        this.startIndex = 0;
        MathUtils.checkNotNull(resizableDoubleArray);
        copy(resizableDoubleArray, this);
    }
    
    public synchronized void addElement(final double n) {
        if (this.internalArray.length <= this.startIndex + this.numElements) {
            this.expand();
        }
        this.internalArray[this.startIndex + this.numElements++] = n;
    }
    
    public synchronized void addElements(final double[] array) {
        final double[] internalArray = new double[this.numElements + array.length + 1];
        System.arraycopy(this.internalArray, this.startIndex, internalArray, 0, this.numElements);
        System.arraycopy(array, 0, internalArray, this.numElements, array.length);
        this.internalArray = internalArray;
        this.startIndex = 0;
        this.numElements += array.length;
    }
    
    public synchronized double addElementRolling(final double n) {
        final double n2 = this.internalArray[this.startIndex];
        if (this.startIndex + (this.numElements + 1) > this.internalArray.length) {
            this.expand();
        }
        ++this.startIndex;
        this.internalArray[this.startIndex + (this.numElements - 1)] = n;
        if (this.shouldContract()) {
            this.contract();
        }
        return n2;
    }
    
    public synchronized double substituteMostRecentElement(final double n) {
        if (this.numElements < 1) {
            throw new MathIllegalStateException(LocalizedFormats.CANNOT_SUBSTITUTE_ELEMENT_FROM_EMPTY_ARRAY, new Object[0]);
        }
        final int n2 = this.startIndex + (this.numElements - 1);
        final double n3 = this.internalArray[n2];
        this.internalArray[n2] = n;
        return n3;
    }
    
    @Deprecated
    protected void checkContractExpand(final float n, final float n2) {
        this.checkContractExpand(n, (double)n2);
    }
    
    protected void checkContractExpand(final double d, final double n) {
        if (d < n) {
            final NumberIsTooSmallException ex = new NumberIsTooSmallException(d, 1, true);
            ex.getContext().addMessage(LocalizedFormats.CONTRACTION_CRITERIA_SMALLER_THAN_EXPANSION_FACTOR, d, n);
            throw ex;
        }
        if (d <= 1.0) {
            final NumberIsTooSmallException ex2 = new NumberIsTooSmallException(d, 1, false);
            ex2.getContext().addMessage(LocalizedFormats.CONTRACTION_CRITERIA_SMALLER_THAN_ONE, d);
            throw ex2;
        }
        if (n <= 1.0) {
            final NumberIsTooSmallException ex3 = new NumberIsTooSmallException(d, 1, false);
            ex3.getContext().addMessage(LocalizedFormats.EXPANSION_FACTOR_SMALLER_THAN_ONE, n);
            throw ex3;
        }
    }
    
    public synchronized void clear() {
        this.numElements = 0;
        this.startIndex = 0;
    }
    
    public synchronized void contract() {
        final double[] internalArray = new double[this.numElements + 1];
        System.arraycopy(this.internalArray, this.startIndex, internalArray, 0, this.numElements);
        this.internalArray = internalArray;
        this.startIndex = 0;
    }
    
    public synchronized void discardFrontElements(final int n) {
        this.discardExtremeElements(n, true);
    }
    
    public synchronized void discardMostRecentElements(final int n) {
        this.discardExtremeElements(n, false);
    }
    
    private synchronized void discardExtremeElements(final int n, final boolean b) {
        if (n > this.numElements) {
            throw new MathIllegalArgumentException(LocalizedFormats.TOO_MANY_ELEMENTS_TO_DISCARD_FROM_ARRAY, new Object[] { n, this.numElements });
        }
        if (n < 0) {
            throw new MathIllegalArgumentException(LocalizedFormats.CANNOT_DISCARD_NEGATIVE_NUMBER_OF_ELEMENTS, new Object[] { n });
        }
        this.numElements -= n;
        if (b) {
            this.startIndex += n;
        }
        if (this.shouldContract()) {
            this.contract();
        }
    }
    
    protected synchronized void expand() {
        int n;
        if (this.expansionMode == ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE) {
            n = (int)FastMath.ceil(this.internalArray.length * this.expansionFactor);
        }
        else {
            n = (int)(this.internalArray.length + FastMath.round(this.expansionFactor));
        }
        final double[] internalArray = new double[n];
        System.arraycopy(this.internalArray, 0, internalArray, 0, this.internalArray.length);
        this.internalArray = internalArray;
    }
    
    private synchronized void expandTo(final int n) {
        final double[] internalArray = new double[n];
        System.arraycopy(this.internalArray, 0, internalArray, 0, this.internalArray.length);
        this.internalArray = internalArray;
    }
    
    @Deprecated
    public float getContractionCriteria() {
        return (float)this.getContractionCriterion();
    }
    
    public double getContractionCriterion() {
        return this.contractionCriterion;
    }
    
    public synchronized double getElement(final int n) {
        if (n >= this.numElements) {
            throw new ArrayIndexOutOfBoundsException(n);
        }
        if (n >= 0) {
            return this.internalArray[this.startIndex + n];
        }
        throw new ArrayIndexOutOfBoundsException(n);
    }
    
    public synchronized double[] getElements() {
        final double[] array = new double[this.numElements];
        System.arraycopy(this.internalArray, this.startIndex, array, 0, this.numElements);
        return array;
    }
    
    @Deprecated
    public float getExpansionFactor() {
        return (float)this.expansionFactor;
    }
    
    @Deprecated
    public int getExpansionMode() {
        synchronized (this) {
            switch (ResizableDoubleArray$1.$SwitchMap$org$apache$commons$math3$util$ResizableDoubleArray$ExpansionMode[this.expansionMode.ordinal()]) {
                case 1: {
                    return 0;
                }
                case 2: {
                    return 1;
                }
                default: {
                    throw new MathInternalError();
                }
            }
        }
    }
    
    @Deprecated
    synchronized int getInternalLength() {
        return this.internalArray.length;
    }
    
    public int getCapacity() {
        return this.internalArray.length;
    }
    
    public synchronized int getNumElements() {
        return this.numElements;
    }
    
    @Deprecated
    public synchronized double[] getInternalValues() {
        return this.internalArray;
    }
    
    protected double[] getArrayRef() {
        return this.internalArray;
    }
    
    protected int getStartIndex() {
        return this.startIndex;
    }
    
    @Deprecated
    public void setContractionCriteria(final float n) {
        this.checkContractExpand(n, this.getExpansionFactor());
        synchronized (this) {
            this.contractionCriterion = n;
        }
    }
    
    public double compute(final MathArrays$Function mathArrays$Function) {
        final double[] internalArray;
        final int startIndex;
        final int numElements;
        synchronized (this) {
            internalArray = this.internalArray;
            startIndex = this.startIndex;
            numElements = this.numElements;
        }
        return mathArrays$Function.evaluate(internalArray, startIndex, numElements);
    }
    
    public synchronized void setElement(final int index, final double n) {
        if (index < 0) {
            throw new ArrayIndexOutOfBoundsException(index);
        }
        if (index + 1 > this.numElements) {
            this.numElements = index + 1;
        }
        if (this.startIndex + index >= this.internalArray.length) {
            this.expandTo(this.startIndex + (index + 1));
        }
        this.internalArray[this.startIndex + index] = n;
    }
    
    @Deprecated
    public void setExpansionFactor(final float n) {
        this.checkContractExpand(this.getContractionCriterion(), n);
        synchronized (this) {
            this.expansionFactor = n;
        }
    }
    
    @Deprecated
    public void setExpansionMode(final int i) {
        if (i != 0 && i != 1) {
            throw new MathIllegalArgumentException(LocalizedFormats.UNSUPPORTED_EXPANSION_MODE, new Object[] { i, 0, "MULTIPLICATIVE_MODE", 1, "ADDITIVE_MODE" });
        }
        synchronized (this) {
            if (i == 0) {
                this.setExpansionMode(ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE);
            }
            else if (i == 1) {
                this.setExpansionMode(ResizableDoubleArray$ExpansionMode.ADDITIVE);
            }
        }
    }
    
    @Deprecated
    public void setExpansionMode(final ResizableDoubleArray$ExpansionMode expansionMode) {
        synchronized (this) {
            this.expansionMode = expansionMode;
        }
    }
    
    @Deprecated
    protected void setInitialCapacity(final int n) {
    }
    
    public synchronized void setNumElements(final int n) {
        if (n < 0) {
            throw new MathIllegalArgumentException(LocalizedFormats.INDEX_NOT_POSITIVE, new Object[] { n });
        }
        final int n2 = this.startIndex + n;
        if (n2 > this.internalArray.length) {
            this.expandTo(n2);
        }
        this.numElements = n;
    }
    
    private synchronized boolean shouldContract() {
        if (this.expansionMode == ResizableDoubleArray$ExpansionMode.MULTIPLICATIVE) {
            return this.internalArray.length / (float)this.numElements > this.contractionCriterion;
        }
        return this.internalArray.length - this.numElements > this.contractionCriterion;
    }
    
    @Deprecated
    public synchronized int start() {
        return this.startIndex;
    }
    
    public static void copy(final ResizableDoubleArray resizableDoubleArray, final ResizableDoubleArray resizableDoubleArray2) {
        MathUtils.checkNotNull(resizableDoubleArray);
        MathUtils.checkNotNull(resizableDoubleArray2);
        synchronized (resizableDoubleArray) {
            synchronized (resizableDoubleArray2) {
                resizableDoubleArray2.contractionCriterion = resizableDoubleArray.contractionCriterion;
                resizableDoubleArray2.expansionFactor = resizableDoubleArray.expansionFactor;
                resizableDoubleArray2.expansionMode = resizableDoubleArray.expansionMode;
                resizableDoubleArray2.internalArray = new double[resizableDoubleArray.internalArray.length];
                System.arraycopy(resizableDoubleArray.internalArray, 0, resizableDoubleArray2.internalArray, 0, resizableDoubleArray2.internalArray.length);
                resizableDoubleArray2.numElements = resizableDoubleArray.numElements;
                resizableDoubleArray2.startIndex = resizableDoubleArray.startIndex;
            }
        }
    }
    
    public synchronized ResizableDoubleArray copy() {
        final ResizableDoubleArray resizableDoubleArray = new ResizableDoubleArray();
        copy(this, resizableDoubleArray);
        return resizableDoubleArray;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ResizableDoubleArray)) {
            return false;
        }
        synchronized (this) {
            synchronized (o) {
                final boolean b = true;
                final ResizableDoubleArray resizableDoubleArray = (ResizableDoubleArray)o;
                return b && resizableDoubleArray.contractionCriterion == this.contractionCriterion && resizableDoubleArray.expansionFactor == this.expansionFactor && resizableDoubleArray.expansionMode == this.expansionMode && resizableDoubleArray.numElements == this.numElements && resizableDoubleArray.startIndex == this.startIndex && Arrays.equals(this.internalArray, resizableDoubleArray.internalArray);
            }
        }
    }
    
    @Override
    public synchronized int hashCode() {
        return Arrays.hashCode(new int[] { Double.valueOf(this.expansionFactor).hashCode(), Double.valueOf(this.contractionCriterion).hashCode(), this.expansionMode.hashCode(), Arrays.hashCode(this.internalArray), this.numElements, this.startIndex });
    }
}
