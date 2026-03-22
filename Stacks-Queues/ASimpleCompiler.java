/********************************************************
 *
 *  Project :  A Simple Compiler
 *  File    :  ASimpleCompiler.java
 *  Name    :  Aaliyah Laxamana
 *  Date    :  09.21.25
 *
 *  Description :
 *
 *    1) This code checks whether the parentheses you used in your code are properly balanced. 
 *    2) Data-structures are used are generic ResizingArrayStack to store the open brackets
 *    3) Algotithms and techniques used were traversing through string, pushing open brackets to stack
 *      , popping and match with closed brackets, boolean balanced used to check if parantheses match up.
 *    4) No input files are used.
 *    5) No output files are generating (optional).
 *    6) Methods implemented (optional): mainmethod, ResizingArrayStack methods, push(), pop(), isEmpty()
 *
 *  Changes :  09.21.25
 *
 ********************************************************/

public class ASimpleCompiler 
{
    public static void main(String[] args) 
    {
        //define String initialized with the parentheses
        String inputStr = "[()]{}{[()()]()}";
        //boolean variable that is false when parentheses are not balanced
        boolean balanced = true;

        //define stack with type Character, also capacity will resize for the String
        ResizingArrayStack<Character> myStack = new ResizingArrayStack<>(5);

        // traversing/cycles through the String (inputStr) as long as balanced is true
        for(int i=0; i<inputStr.length() && balanced; i++)
        {
            char currentChar = inputStr.charAt(i);

            //If currentChar is any of '(' , '{' or '['  then push the currentChar to myStack.
            if(currentChar=='(' || currentChar=='{' || currentChar=='[')
            {
                myStack.push(currentChar);
            }
            // else if  currentChar is any of ')', '}' or ']',
            // then you need to match it with the character at the top of the stack
            else if(currentChar==')' || currentChar=='}' || currentChar==']')
            {
                //runs if myStack is not empty
                if(!myStack.isEmpty())
                {
                    char temp = myStack.pop(); // pops/removes top character from myStack.

                    //compares temp to currentChar to check if they match, and if not the balanced is set to false
                    /* note: temp is the last popped open bracket (,{ or [ from stack
                    *  & currentChar is closing bracket from inputStr
                    */
                    if (temp != '(' && currentChar == ')')
                    {
                        //An unbalanced character. Make the flag false to stop the loop.
                        balanced = false;
                    }
                    else if (temp != '[' && currentChar == ']')
                    {
                        // An unbalanced character. Make the flag false to stop the loop.
                        balanced = false;
                    }
                    else if (temp != '{' && currentChar == '}')
                    {
                        // An unbalanced character. Make the flag false to stop the loop.
                        balanced = false;
                    }
                    //if none of these apply then balanced = true
                }
                else
                {
                    //if the stack is empyty, report error and end loop
                    balanced = false;

                }
            }
        }

        //check if stack is not empty, then it means its nbot balanced
        if(!myStack.isEmpty())
        {
            balanced=false;
        }

        if(balanced)
        {
            System.out.println(inputStr + " is properly balanced.");
        }
        else
        {
            System.out.println(inputStr + " is not balanced.");
        }
        
    }

}
