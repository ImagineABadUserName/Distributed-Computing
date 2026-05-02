import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class CalculatorImpl extends UnicastRemoteObject implements CalculatorInterface {

    protected CalculatorImpl() throws RemoteException {
        super();
    }

    @Override
    public String compute(String expression) throws RemoteException {
        try {
            String[] parts = expression.trim().split("\\s+");
            if (parts.length != 3) {
                return "Error: Invalid format. Use 'num1 num2 op'";
            }

            double num1 = Double.parseDouble(parts[0]);
            double num2 = Double.parseDouble(parts[1]);
            String operator = parts[2];
            double result = 0;

            switch (operator) {
                case "+": result = num1 + num2; break;
                case "-": result = num1 - num2; break;
                case "*": result = num1 * num2; break;
                case "/": 
                    if (num2 == 0) return "Error: Division by zero";
                    result = num1 / num2; 
                    break;
                default: return "Error: Invalid operator. Use + - * /";
            }

            return "Result: " + result;

        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}