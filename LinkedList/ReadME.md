Linked-List :

Q : given a LL with one extra property termed random make a deep copy of it

.java
//first make a deep copy of only next pointing to correct nodes and then for every node assign the correct random. TC => O(N.pow(2))

//we can make use of hashmap where we are storing both the original nodes and the copied node as key-value pair. then for each elem we can of copied NL we can check for the original random pointing node and assign its paired value from hashmap to the copiedNode.random. TC => O(N) SC => O(N)


NL copiedHead = makeCopy(head);
//we get the copy of NL in O(N) TC

HM<NL, NL> map = new HM<>();
NL pointer1 = head;
NL pointer2 = copiedHead;
while (pointer1!=null) {
    map.put(pointer1, pointer2);
    pointer1 = pointer1.next;
    pointer2 = pointer2.next;
}

for (Map.Entry<NL, NL> elem : map.entrySet()) {
    NL tmp = elem.getKey.random
    elem.getValue.random = map.get(tmp)
}

return copiedHead;


Q : given a LL you have to check whether there exists a cycle in the LL or not

.go
//we can use a set to check whether the node is present in the set or not. TC => O(N), SC => O(N)

//we can use two pointers with one having double the speed than the other, if there is no cycle in LL we are sure that they wont meet but if there exists one we can be sure that there exists a cycle.

if (head==null) return false
if (head.next==null) return false
pointer1 := head
pointer2 := head
while pointer1!=null && pointer1.next!=null {
    pointer1 = pointer1.next.next
    pointer2 = pointer2.next
    if pointer1==pointer2 {
        return true
    }
}


Q : find the start point of the cycle

.go
//proven in class at 1:50:00, we can store the first meeting point of fast and slow pointer and then we can have another pointer which will start from head and move ahead by one in simultaneous to that we are also going move the meeting point by one and once both of them meet each other that's the start of the cycle.



Some applications of Linked Lists in real life :

Cache eviction policy :
    
Q : create an array representing cache showing the most recent and the least recent used element.

.py
#as cache have confined memory space, as elements come up, there wil be two cases whether the element is present or not. there will be two subcases in both if the cache is already full or not. Or vice-versa.

 #input integer
 newElement = int(scan())
 if len(cache)==4 :
    #integer x is present or not
    if true :
        #place x on top of cache and reorder
    else :
        #place x on top of cache and deleting the last element of cache
 elif len(cache)<4 :
    #integer x is present or not
    if true :
        #place x on top of cache and reorder
    else :
        #place x on top of cache






