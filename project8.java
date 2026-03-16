import java.util.ArrayList;
import java.util.List;

class Context {
    public String inputDate;
    public int currentIndex = 0; 
    
    public int day;
    public int month;
    public int year;

    public Context(String inputDate) {
        this.inputDate = inputDate;
    }
}

// Abstract Expression
interface Expression {
    void interpret(Context context);
}

// Terminal Expressions
class DayExpression implements Expression {
    @Override
    public void interpret(Context context) {
        String dayStr = context.inputDate.substring(context.currentIndex, context.currentIndex + 2);
        context.day = Integer.parseInt(dayStr);
        context.currentIndex += 2; 
    }
}

class MonthExpression implements Expression {
    @Override
    public void interpret(Context context) {
        String monthStr = context.inputDate.substring(context.currentIndex, context.currentIndex + 2);
        context.month = Integer.parseInt(monthStr);
        context.currentIndex += 2;
    }
}

class YearExpression implements Expression {
    @Override
    public void interpret(Context context) {
        String yearStr = context.inputDate.substring(context.currentIndex, context.currentIndex + 4);
        context.year = Integer.parseInt(yearStr);
        context.currentIndex += 4;
    }
}

class SeparatorExpression implements Expression {
    @Override
    public void interpret(Context context) {
        context.currentIndex += 1;
    }
}

// Parser
class DateParser {
    
    private List<Expression> buildExpressionTree(String format) {
        List<Expression> tree = new ArrayList<>();
        String[] tokens = format.split("-");
        
        for (int i = 0; i < tokens.length; i++) {
            switch (tokens[i]) {
                case "DD":
                    tree.add(new DayExpression());
                    break;
                case "MM":
                    tree.add(new MonthExpression());
                    break;
                case "YYYY":
                    tree.add(new YearExpression());
                    break;
            }
            if (i < tokens.length - 1) {
                tree.add(new SeparatorExpression());
            }
        }
        return tree;
    }

    public void parseDate(String dateString, String format) {
        Context context = new Context(dateString);
        List<Expression> expressionTree = buildExpressionTree(format);

        for (Expression expression : expressionTree) {
            expression.interpret(context);
        }

        System.out.printf("Формат [%-10s] | Вхід: %-10s -> Результат: День: %02d, Місяць: %02d, Рік: %d\n", 
                          format, dateString, context.day, context.month, context.year);
    }
}

public class project8 {
    public static void main(String[] args) {
        DateParser parser = new DateParser();

        System.out.println("=== Робота патерну Interpreter ===");
        
        parser.parseDate("31-12-2023", "DD-MM-YYYY");

        parser.parseDate("08-24-1991", "MM-DD-YYYY");

        parser.parseDate("2024-03-15", "YYYY-MM-DD");
    }
}