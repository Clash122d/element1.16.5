// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

public enum BinaryArithmeticOperator
{
    ADD {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '+';
        }
    }, 
    SUBTRACT {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '-';
        }
    }, 
    MULTIPLY {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '*';
        }
    }, 
    DIVIDE {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '/';
        }
    }, 
    QUOT {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '/';
        }
    }, 
    MODULO {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return "mod(" + lhs + "," + rhs;
        }
        
        @Override
        public char getOperatorSqlText() {
            return '%';
        }
    }, 
    DIVIDE_PORTABLE {
        @Override
        public String toLoggableText(final String lhs, final String rhs) {
            return BinaryArithmeticOperator.standardToLoggableText(lhs, this, rhs);
        }
        
        @Override
        public char getOperatorSqlText() {
            return '/';
        }
    };
    
    public abstract String toLoggableText(final String p0, final String p1);
    
    public abstract char getOperatorSqlText();
    
    public String getOperatorSqlTextString() {
        return Character.toString(this.getOperatorSqlText());
    }
    
    private static String standardToLoggableText(final String lhs, final BinaryArithmeticOperator operator, final String rhs) {
        return standardToLoggableText(lhs, operator.getOperatorSqlText(), rhs);
    }
    
    private static String standardToLoggableText(final String lhs, final char operator, final String rhs) {
        return "(" + lhs + operator + rhs;
    }
}
