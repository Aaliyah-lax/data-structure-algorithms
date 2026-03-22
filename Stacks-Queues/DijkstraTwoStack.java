/********************************************************
 *
 *  Project :  Dijkstra's Two-Stack Algorithm for Expression Evaluation
 *  File    :  DijkstraTwoStack.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  09.28.25
 *
 *  Description :
 *
 *    1) Purpose of code is to evaluate the defined parenthesized expression 
 *       using the Dijkstra two-stack algorithm model. This code uses only * and + 
 *       in the expression, with the Integer stack vals as the operand stack, 
 *       and the Character stack ops as the operator stack.
 *    2) Data-structures used are 2 ResizingArrayStacks: 
 *          - One stack for integer values called val (operand stack)
 *          - One stack for characters (* and +) called ops (operators stack)
 *    3) Algorithms & techniques used:
 *          - Push numbers and operators to the respective stacks
 *          - Used for loop and character variable with .charAt(i) to iterate 
 *            through each characer of the string
 *          - when ) appears, pops operator and operands and pushes result into operand stack.
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) No methods are implemented other than main method (optional).
 *
 ********************************************************/
public class DijkstraTwoStack 
{
    public static void main(String[] args) 
    {
        // Uses ResizingArrayStack

        // Stack that holds integer values (Operand stack) 
        ResizingArrayStack<Integer> vals = new ResizingArrayStack<>(10);

        // Stack that holds character/operator values * and + (Operator stack)
        ResizingArrayStack<Character> ops = new ResizingArrayStack<>(10);

        // Defined string expression (given in the example)
        String str = "((7*3)+2)";

        // for loop iterates through each character in the string str
        for(int i=0; i<str.length(); i++)
        {
            // converts string to character to cycle through the string values
            char character = str.charAt(i);

            if(character == '(')
            {
                // ignores left parenthesis (
            }
            else if(character == '*')
            {
                // pushes * into operator stack ops
                ops.push(character);
            }
            else if(character == '+')
            {
                // pushes + into operator stack ops
                ops.push(character);
            }
            // right parenthesis is pop )
            else if(character == ')')
            {
                // pops operator and operands
                char operator = ops.pop();
                int value = vals.pop();

                // applies operationd depending on the operator
                if(operator == '+')
                {
                    value = vals.pop() + value;
                }
                else if(operator == '*')
                {
                    value = vals.pop() * value;
                }

                // pushes result into vals operand stack
                vals.push(value);
            }
            else
            {
                // Character is a number/integer, converts to integer and push
                // done by converting char to String, then parse into an int 
                vals.push(Integer.parseInt(String.valueOf(character)));
            }
        }

        // prints final result, which is the value lest in the vals (operand) stack
        System.out.println("Results of Dijkstra's Two-Stack algorithm for the expression " 
                            + str + " is " + vals.pop());
    }

}
