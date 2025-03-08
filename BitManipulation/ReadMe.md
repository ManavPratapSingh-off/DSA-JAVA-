Properties of BitWise Operators :


Q: Given an array where all the elements are appearing twice except 2 elem we have to return the 2 single elements.

.py:
#if we take a xor of all the elem we will be left with the xor of the required elems.
#we can segregate the array in two based off the distinct bits of the two elem simply by checking the xor of complete arr.
#to segregate we can use the and operation and the left-shift operation on 1.

xorArr = 0
for elem in arr :
    xorArr = xorArr^elem

flagBit = 1

while flagBit&xorArr!=flagBit :
    flagBit<<1

flagedTrue = 0
flagedFalse = 0
for elem in arr : 
    if flagBit&elem==flagBit :
        flagedTrue = flagedTrue^elem
    else :
        flagedFalse = flagedFalse^elem

return [flagedTrue, flagedFalse]


Q: given an arr where all elem appear thrice except the target elem return the target elem.

.py
#observing the complete arr as bit integers we can conclude that the bit position which has total no of similar bit, not divisible by 3 will contain the target elem and iterating over all the bit position we can construct our answer.

result=0
for i in range 32 :
    count=0
    for elem in arr :
        if (1<<i)&elem==(1<<i) :
            count++
    if count%3>0:
        result = result | (1<<i)

return result



Hamming Distance :
the Hamming distance b/w 2 num is the the no. of places the bits are different.
this can be calculated simply by taking xor of the two nums.


Q : provided an arr give the sum of hamming distances in every possible pair of the arr.

.py
#we can check the contribution of each bit position, i.e., if at the first position there are 4 bits of which 2 are set and 2 are unset, the total number of pairs with a HD will be 4 and hence the contribution of collective bits at the first place is 4.
#N*log(M) => TC

count = 0
for i in range (32) :
    setBits = 0
    unsetBits = 0
    for num in arr :
        if num&1<<i == 1 : setBits += 1
        else : unsetBits += 1
    count += setBits*unsetBits
return count


Q : given an arr find the min xor pair

.py
#proven in class(1:07:00) that the min xor will always come from the neighbouring pairs in a sorted arr.
#after sorting the arr we can check them linearly resulting in O(N) TC and a resultant TC => O(NlogN)

#we can also use a trie or a binary tree in this case.



Q : given an arr find the max and pair



