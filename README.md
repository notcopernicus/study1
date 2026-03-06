# study1

### Recurrence Relations, T(n) and the Master theorem
 - T(n) running time of function with input size n
 - Recurrence is the equation describing recursive running time
 - Master theorem solves recurrence problems in the form:
    T(n) = a T (n/b) + f(n)
    where a>1 is the number of recursive calls
    b is the factor by which input size shrinks
    f(n) is the work done outside recursion
    
    we compare f(n) with n^logba which represents the total work from recursion structure per level

    we can compute the cost then recursion work 
- There exist three cases:
