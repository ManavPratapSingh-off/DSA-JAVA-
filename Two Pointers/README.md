Q : given a sorted arr check whether there exists a pair in the arr whose sum is k.

.go
//we set to pointers sp(startPointer) and ep(endPointer) we check the sum of the element if sum>k we move ep to the prev one if sum<k we move sp to the next.

sp := 0
ep := len(A)-1
flag := false
for {
    if sp<=ep {
        if A[sp]+A[ep]>k {
            ep -= 1
        } else if A[sp]+A[ep]<k {
            sp += 1
        } else {
            flag = true
        }
    } else {
        break
    }
}
return flag


Q : given a sorted arr check if there exists a pair of i and j such that their difference is k.

.go
//unlike the prev one, we will keep the two pointers on the first and second place and if we want to increase the difference we will increase the p2 otherwise to decrease sum increase p1

p1 := 0
p2 := 1
flag := false
for {
    if p2<len(A) && p1<=p2 {
        if (A[p2]-A[p1]>k) {
            p1 += 1
        } else if (A[p2]-A[p1]<k) {
            p2 += 1
        } else {
            flag = true
            break
        }
    } else {
        break
    }
}
return flag


Q : given 3 arrs we have to find a triplet (i,j,k) such that max(A[i],B[j],C[k])-min(A[i],B[j],C[k]) is minimized. A,B,C are sorted.

.go
//first we start with smallest possible max of triplet we can get and the smallest min which would be at (0,0,0) if conditions do not meet we move ahead the min pointer and again check
//1:15:00 for more clarity

triplet = [0,0,0]
ans = max(A,B,C,triplet) - min(A,B,C,triplet)
for {
    if (p1<len(A) && p2<len(B) && p3<len(C)) {
        if (result(p1,p2,p3)<ans) {
            

        }
    } else {
        break
    }
}


Q : given an arr representing the height of columns in which water is going to be filled you have to maximise the water storage.

.go
//we will first maximise the width by placing the two pointers on the extremes of the arr and that will be the max capacity for the smaller one of the two extremes, we store the value and increment the pointer on the smaller one, again for the smaller of the two current columns the water level will be maximum because the after that the width is only going to decrease and the height is already at the max for the water column.

pointer1 := 0
pointer2 := len(A)-1
max = min(A[p1], A[p2])*(p2-p1)
for {
    if (p1<p2) {
        waterLevel = min(A[p1], A[p2])*(p2-p1)
        if (waterLevel>max) {
            max = waterLevel
        }
        if (A[p1]<=A[p2]) {
            p1+=1
        } else if (A[p1]>A[p2]) {
            p2-=1
        }
    } else {
        break
    }
}
return max