//Dummy third file

import java.io.*;
import java.lang.*;
import java.util.*;

// Parent class
class One {
    public void print_hello()
    {
        System.out.println("Hello");
    }
}

class Two extends One {
    public void print_world() 
     { 
	System.out.println("World"); 
     }
}

// Driver class
public class Main {
      // Main function
    public static void main(String[] args)
    {
        Two g = new Two();
        g.print_hello();
        g.print_world();
    }
}
