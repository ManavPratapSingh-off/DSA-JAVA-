Works on the principle of avg time complexity as the cases with the most unoptimal scenarios and the most optimal scenarios are highly unlikely, so we take the avg time complexity, which for quick sort is O(NlogN) and SC O().

.go
//pick a random variable and place all the elements smaller than it on the right half as per a sorted array. And so the element reaches its correct position.
//we repeat this process for all the relative first elements of the divided halves and eventually get the array sorted.
//this also will be done through recursion.

func sort (A []int, s int, e int) void {
    if s>=e {return}
    p := partition(A, s, e)
    sort(A, s, p-1)
    sort(A, p+1, e)
}

func partition (A []int, s int, e int) int {
    //in this func we have to place the current element to its correct position.
    //we take two pointers one starting from the start and the other from the end of the array then we check for both, if one of them is correctly placed we move the pointer ahead, but if not the pointer remains until both of them are pointing to misplaced elements and then we swap both of them and move the pointers ahead.
    //now the element off which the comparison is based can we swapped with the pointer that started from the start of array.

    pointer1 := s+1
    pointer2 := e
    while pointer1<=pointer2 {
        if A[pointer1]>=A[s] && A[pointer2]<=A[s] {
            tmp := A[pointer1]
            A[pointer1] = A[pointer2]
            A[pointer2] = tmp
        } else if A[pointer1]<A {
            pointer1 += 1
        } else if A[pointer2]>A {
            pointer2 -= 1
        } else {continue}
    }
    tmp := A[s]
    A[s] = A[pointer1]
    A[pointer1] = tmp
    return pointer1
}

