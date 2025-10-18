Here are solutions to both problems using Java arrays:

## Problem 1: Sum of Distinct Elements

```java
public class DistinctElementsSum {
    
    public static void main(String[] args) {
        int[] set1 = {3, 1, 7, 9};
        int[] set2 = {2, 4, 1, 9, 3};
        
        int sum = findDistinctElementsSum(set1, set2);
        System.out.println("Sum of distinct elements: " + sum); // Output: 13
    }
    
    public static int findDistinctElementsSum(int[] set1, int[] set2) {
        int sum = 0;
        
        // Check elements in set1 that are not in set2
        for (int i = 0; i < set1.length; i++) {
            boolean found = false;
            for (int j = 0; j < set2.length; j++) {
                if (set1[i] == set2[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                sum += set1[i];
            }
        }
        
        // Check elements in set2 that are not in set1
        for (int i = 0; i < set2.length; i++) {
            boolean found = false;
            for (int j = 0; j < set1.length; j++) {
                if (set2[i] == set1[j]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                sum += set2[i];
            }
        }
        
        return sum;
    }
}
```

## Problem 2: Dot Product and Orthogonal Vectors

### Version 1: Using Procedure (void method)

```java
public class VectorOperations {
    
    // Procedure: calculates dot product and stores in parameter
    public static void dot_product(int[] v1, int[] v2, int[] ps) {
        ps[0] = 0; // Using array to simulate pass-by-reference
        for (int i = 0; i < v1.length; i++) {
            ps[0] += v1[i] * v2[i];
        }
    }
    
    // Algorithm to check orthogonal vectors using procedure
    public static void checkOrthogonalVectors(int[][][] vectorPairs) {
        int[] result = new int[1]; // Array to store dot product result
        
        for (int pair = 0; pair < vectorPairs.length; pair++) {
            int[] v1 = vectorPairs[pair][0];
            int[] v2 = vectorPairs[pair][1];
            
            dot_product(v1, v2, result); // Call procedure
            
            if (result[0] == 0) {
                System.out.println("Vectors pair " + (pair + 1) + " are ORTHOGONAL");
            } else {
                System.out.println("Vectors pair " + (pair + 1) + " are NOT orthogonal. Dot product: " + result[0]);
            }
        }
    }
    
    public static void main(String[] args) {
        // Example with 3 pairs of vectors
        int[][][] vectorPairs = {
            {{1, 0}, {0, 1}},           // Orthogonal
            {{1, 2, 3}, {4, 5, 6}},     // Not orthogonal
            {{2, -1}, {1, 2}}           // Orthogonal
        };
        
        System.out.println("Using Procedure:");
        checkOrthogonalVectors(vectorPairs);
    }
}
```

### Version 2: Using Function (return value)

```java
public class VectorOperationsFunction {
    
    // Function: returns dot product as value
    public static int dot_product(int[] v1, int[] v2) {
        int product = 0;
        for (int i = 0; i < v1.length; i++) {
            product += v1[i] * v2[i];
        }
        return product;
    }
    
    // Algorithm to check orthogonal vectors using function
    public static void checkOrthogonalVectors(int[][][] vectorPairs) {
        for (int pair = 0; pair < vectorPairs.length; pair++) {
            int[] v1 = vectorPairs[pair][0];
            int[] v2 = vectorPairs[pair][1];
            
            int dotProduct = dot_product(v1, v2); // Call function
            
            if (dotProduct == 0) {
                System.out.println("Vectors pair " + (pair + 1) + " are ORTHOGONAL");
            } else {
                System.out.println("Vectors pair " + (pair + 1) + " are NOT orthogonal. Dot product: " + dotProduct);
            }
        }
    }
    
    public static void main(String[] args) {
        // Example with 3 pairs of vectors
        int[][][] vectorPairs = {
            {{1, 0}, {0, 1}},           // Orthogonal (1*0 + 0*1 = 0)
            {{1, 2, 3}, {4, 5, 6}},     // Not orthogonal (1*4 + 2*5 + 3*6 = 32)
            {{2, -1}, {1, 2}}           // Orthogonal (2*1 + (-1)*2 = 0)
        };
        
        System.out.println("Using Function:");
        checkOrthogonalVectors(vectorPairs);
    }
}
```

### Complete Combined Solution:

```java
public class CompleteSolution {
    
    // ========== PROBLEM 1: Distinct Elements Sum ==========
    public static int findDistinctElementsSum(int[] set1, int[] set2) {
        int sum = 0;
        
        // Check elements in set1 that are not in set2
        for (int elem1 : set1) {
            boolean found = false;
            for (int elem2 : set2) {
                if (elem1 == elem2) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                sum += elem1;
            }
        }
        
        // Check elements in set2 that are not in set1
        for (int elem2 : set2) {
            boolean found = false;
            for (int elem1 : set1) {
                if (elem2 == elem1) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                sum += elem2;
            }
        }
        
        return sum;
    }
    
    // ========== PROBLEM 2: Vector Operations ==========
    
    // Procedure version (pass by reference simulation)
    public static void dotProductProcedure(int[] v1, int[] v2, int[] result) {
        result[0] = 0;
        for (int i = 0; i < v1.length; i++) {
            result[0] += v1[i] * v2[i];
        }
    }
    
    // Function version
    public static int dotProductFunction(int[] v1, int[] v2) {
        int product = 0;
        for (int i = 0; i < v1.length; i++) {
            product += v1[i] * v2[i];
        }
        return product;
    }
    
    // Check orthogonal vectors using procedure
    public static void checkOrthogonalWithProcedure(int[][][] vectorPairs) {
        int[] dotResult = new int[1];
        
        for (int i = 0; i < vectorPairs.length; i++) {
            dotProductProcedure(vectorPairs[i][0], vectorPairs[i][1], dotResult);
            System.out.println("Pair " + (i + 1) + ": " + 
                (dotResult[0] == 0 ? "ORTHOGONAL" : "Not orthogonal (dot = " + dotResult[0] + ")"));
        }
    }
    
    // Check orthogonal vectors using function
    public static void checkOrthogonalWithFunction(int[][][] vectorPairs) {
        for (int i = 0; i < vectorPairs.length; i++) {
            int dotProduct = dotProductFunction(vectorPairs[i][0], vectorPairs[i][1]);
            System.out.println("Pair " + (i + 1) + ": " + 
                (dotProduct == 0 ? "ORTHOGONAL" : "Not orthogonal (dot = " + dotProduct + ")"));
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== PROBLEM 1: Distinct Elements Sum ===");
        int[] set1 = {3, 1, 7, 9};
        int[] set2 = {2, 4, 1, 9, 3};
        System.out.println("Sum: " + findDistinctElementsSum(set1, set2));
        
        System.out.println("\n=== PROBLEM 2: Orthogonal Vectors ===");
        int[][][] vectors = {
            {{1, 0}, {0, 1}},
            {{1, 2}, {3, 4}},
            {{2, -1}, {1, 2}}
        };
        
        System.out.println("Using Procedure:");
        checkOrthogonalWithProcedure(vectors);
        
        System.out.println("\nUsing Function:");
        checkOrthogonalWithFunction(vectors);
    }
}
```

**Key Features Demonstrated:**

1. **Arrays**: Used for sets and vectors
2. **Nested loops**: For comparing elements and calculating dot products
3. **Different parameter types**:
   - Pass by value (function version)
   - Simulated pass by reference using arrays (procedure version)
4. **Procedure vs Function**: Two implementations of the same functionality
5. **Orthogonality check**: Using the mathematical property that orthogonal vectors have dot product = 0

The solutions are modular, easy to understand, and demonstrate all the required programming concepts.
