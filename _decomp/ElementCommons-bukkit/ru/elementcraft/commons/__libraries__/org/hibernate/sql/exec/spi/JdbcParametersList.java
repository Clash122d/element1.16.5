// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi;

import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.tree.expression.JdbcParameter;

public interface JdbcParametersList
{
    public static final JdbcParametersList EMPTY = new JdbcParametersListMulti(new JdbcParameter[0]);
    
    JdbcParameter get(final int p0);
    
    int size();
    
    default Builder newBuilder() {
        return newBuilder(2);
    }
    
    default JdbcParametersList fromList(final List<JdbcParameter> originalList) {
        final Builder builder = newBuilder(originalList.size());
        for (final JdbcParameter element : originalList) {
            builder.add(element);
        }
        return builder.build();
    }
    
    default JdbcParametersList empty() {
        return JdbcParametersList.EMPTY;
    }
    
    default JdbcParametersList singleton(final JdbcParameter p) {
        return new JdbcParametersListSingleton(p);
    }
    
    default Builder newBuilder(final int i) {
        return new Builder(i);
    }
    
    public static class Builder
    {
        private JdbcParameter[] array;
        private int index;
        
        private Builder(final int sizeEstimate) {
            this.index = 0;
            this.array = new JdbcParameter[sizeEstimate];
        }
        
        public void add(final JdbcParameter jdbcParameter) {
            if (this.index >= this.array.length) {
                final int newSize = Math.max(this.index + 2, this.array.length >> 1);
                final JdbcParameter[] newArray = new JdbcParameter[newSize];
                System.arraycopy(this.array, 0, newArray, 0, this.array.length);
                this.array = newArray;
            }
            this.array[this.index++] = jdbcParameter;
        }
        
        public JdbcParametersList build() {
            if (this.index == 0) {
                return JdbcParametersList.EMPTY;
            }
            if (this.index == 1) {
                return JdbcParametersList.singleton(this.array[0]);
            }
            if (this.index == this.array.length) {
                return new JdbcParametersListMulti(this.array);
            }
            final JdbcParameter[] newArray = new JdbcParameter[this.index];
            System.arraycopy(this.array, 0, newArray, 0, this.index);
            return new JdbcParametersListMulti(newArray);
        }
    }
    
    public static final class JdbcParametersListMulti implements JdbcParametersList
    {
        private final JdbcParameter[] array;
        
        private JdbcParametersListMulti(final JdbcParameter[] inputArray) {
            this.array = inputArray;
        }
        
        @Override
        public JdbcParameter get(final int selectionIndex) {
            return this.array[selectionIndex];
        }
        
        @Override
        public int size() {
            return this.array.length;
        }
    }
    
    public static final class JdbcParametersListSingleton implements JdbcParametersList
    {
        private final JdbcParameter singleElement;
        
        private JdbcParametersListSingleton(final JdbcParameter singleElement) {
            this.singleElement = singleElement;
        }
        
        @Override
        public JdbcParameter get(final int selectionIndex) {
            if (selectionIndex != 0) {
                throw new ArrayIndexOutOfBoundsException(selectionIndex);
            }
            return this.singleElement;
        }
        
        @Override
        public int size() {
            return 1;
        }
    }
}
