/*
@Author: Jose Pedro Rodrigues de Freitas
@Date: 2026-02-04
@Description: This program analyzes an HTML document from a given URL and finds the deepest text node. It checks for well-formed HTML structure and prints the text at the maximum depth.
*/

//Imports
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Stack;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.io.IOException;
// End of Imports

// Main class
public class HtmlAnalyzer
{

    public static void main (String[] args) // Main function to execute the HTML analysis
    {
        if (args.length == 0) // Verify if URL is provided
        {
            return; // Exit if no URL is given
        }
        
        String line; // Variable to hold each line read from the HTML document
        int maxDepth = -1; // Variable to track the maximum depth of text nodes
        String maxDepthString = ""; // Variable to hold the text at maximum depth

        Stack<String> Stack = new Stack<>(); // Stack to manage HTML tags for depth tracking
        List<String> Tokens = new java.util.ArrayList<>(); // List to hold Tokens (tags and text)

        try 
        {
            URL url = new java.net.URI(args[0]).toURL(); // Create URL object from the provided argument
            URLConnection connection = url.openConnection(); // Open connection to the URL

            InputStream inputStream = connection.getInputStream(); // Get input stream from the connection
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream)); // BufferedReader to read the input stream line by line

            HtmlAnalyzer analyzer = new HtmlAnalyzer(); // Create an instance of HtmlAnalyzer to process lines

            while ((line = reader.readLine()) != null) // Read each line until the end of the document
            {
                analyzer.proceslines(line, Tokens); // Process each line to extract Tokens
            }

            reader.close(); // Close the reader after processing all lines

            for (String Token : Tokens) // Iterate through each Token to analyze HTML structure
            {
                    if(Token.startsWith("</")) // Check for closing tags
                    {
                        if (Stack.isEmpty()) // If stack is empty when a closing tag is found, HTML is malformed
                        {
                            System.out.println("malformed HTML"); // Print error message from
                            return; // Exit the program
                        }

                        String closeTag = Token.substring(2, Token.length() - 1); // Extract the tag name from the closing tag
                        String top = Stack.peek(); // Get the top element from the stack

                        if (!top.substring(1, top.length() - 1).equals(closeTag)) // Check if the closing tag matches the top of the stack
                        {
                            System.out.println("malformed HTML"); // Print error message for mismatched tags
                            return; // Exit the program
                        }

                        if (!Stack.isEmpty()) // Pop the stack if it's not empty
                        {
                            Stack.pop(); // Remove the top element from the stack
                        } 
                    }
                
                    else if(Token.startsWith("<") && !Token.endsWith("/>")) // Check for opening tags (excluding self-closing tags)
                    {
                        Stack.push(Token); // Push the opening tag onto the stack
                    }
                    
                    else if (!Token.isEmpty() && !Token.startsWith("<")) // Check for text nodes
                    {
                        int currentDepth = Stack.size(); // Current depth is the size of the stack
                        if (currentDepth > maxDepth) // Update maximum depth and corresponding text if current depth is greater
                        {
                            maxDepth = currentDepth; // Update maximum depth
                            maxDepthString = Token; // Update text at maximum depth
                        }
                    }
            }

            if(!Stack.isEmpty()) // After processing all Tokens, if the stack is not empty, HTML is malformed
            {
                System.out.println("malformed HTML"); // Print error message
                return; // Exit the program
            }

            inputStream.close(); // Close the input stream

            System.out.println(maxDepthString); // Print the text at maximum depth
        
        }       
   
        catch (IOException | java.net.URISyntaxException e) // Handle exceptions related to URL and IO operations
        {
        System.out.println("URL connection error"); // Print error message for URL connection issues
        }
    }

    /**
    ******************************************************************************
    * @brief   : Process a line of HTML to extract tags and text.
    ******************************************************************************
    * This function takes a line of HTML and extracts tags and text, adding them to the provided list of Tokens.
    * @param: line - The line of HTML to be processed.
    * @param: Tokens - The list to which extracted tags and text will be added.
    ******************************************************************************
    */
    public void proceslines(String line, List<String> Tokens) 
    {    
        int index_tag_start = line.indexOf("<"); // Find the start index of the first tag
        int index_tag_end = line.indexOf(">"); // Find the end index of the first tag

        if (index_tag_start != -1 && index_tag_end != -1 && index_tag_end > index_tag_start) // Check if a valid tag is found
        {
            String tag = line.substring(index_tag_start + 1, index_tag_end).trim(); // Extract the tag name
            tag =  "<" + tag + ">"; // Reconstruct the full tag
            Tokens.add(tag); // Add the tag to the Tokens list
        }

        int index_text_start = index_tag_end + 1; // Calculate the start index of the text after the tag
        int index_text_end = line.indexOf("<", index_text_start); // Find the start index of the next tag to determine the end of the text

        if(index_text_start < line.length()) // Check if there is text after the tag
        {
            String text; // Variable to hold the extracted text

            if (index_text_end != -1) // If there is another tag, extract text up to that tag
            {
                text = line.substring(index_text_start, index_text_end).trim(); // Extract text between tags
            } 
            
            else // If there are no more tags, extract text to the end of the line
            {
                text = line.substring(index_text_start).trim(); // Extract text to the end of the line
            }
            
            if (!text.isEmpty()) // Add non-empty text to the Tokens list
            {
                Tokens.add(text); // Add the text to the Tokens list
            }
        }
    }
}


