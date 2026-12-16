// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.formula.functions;

import org.apache.poi.ss.formula.eval.EvaluationException;
import org.apache.poi.ss.formula.eval.NumberEval;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.util.DateParser;
import org.apache.poi.ss.formula.eval.BlankEval;
import org.apache.poi.ss.formula.eval.OperandResolver;
import org.apache.poi.ss.formula.eval.ValueEval;

public class DateValue extends Fixed1ArgFunction
{
    @Override
    public ValueEval evaluate(final int srcRowIndex, final int srcColumnIndex, final ValueEval dateTextArg) {
        try {
            final String dateText = OperandResolver.coerceValueToString(OperandResolver.getSingleValue(dateTextArg, srcRowIndex, srcColumnIndex));
            if (dateText == null || dateText.isEmpty()) {
                return BlankEval.instance;
            }
            return new NumberEval(DateUtil.getExcelDate(DateParser.parseLocalDate(dateText)));
        }
        catch (final EvaluationException e) {
            return e.getErrorEval();
        }
    }
}
