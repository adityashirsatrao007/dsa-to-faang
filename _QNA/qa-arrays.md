<details>
<summary><b>The interviewer will ask about Arrays — your most-used structure</b></summary>

**Q: "Arrays vs ArrayList in Java — when would you pick each?"**
A: "Array: fixed size, primitive types, O(1) random access, no overhead. ArrayList: auto-resizing (amortized O(1) append), generic objects, useful when size is unknown. For a known cap and primitives, prefer arrays; for dynamic growth in problems, ArrayList."

**Q: "Why is array access O(1)?"**
A: "An array is a contiguous block of memory. Element i lives at `base + i · elementSize` — one multiplication and one add, no traversal. That's the whole reason arrays are the canvas for fast problems."

**Q: "What's the cost of inserting at the beginning of an array vs a linked list?"**
A: "Array: O(n) — everything shifts right (and the array may resize). Linked list: O(1) with a head pointer. Arrays trade cheap random access for expensive head insertion."

**Q: "How do you remove duplicates from a sorted array in place without extra space?"**
A: "Two pointers: a 'writer' index and a 'reader'. Reader scans; when a value differs from the last written, write it forward and advance both. O(n) time, O(1) space. This is the classic 'in-place compaction' pattern."

**Q: "Two sum but the array is sorted — do better than a HashMap?"**
A: "Two pointers: left = 0, right = n-1. If sum < target move left up; if sum > target move right down. O(n) time, O(1) space — better than the hash map's O(n) space. The interviewer is testing whether you notice sortedness changes the tool."

**Q: "How do you find the majority element (appears > n/2 times) in O(n) time and O(1) space?"**
A: "The Boyer–Moore voting algorithm: keep a candidate and a counter. When the counter hits 0, adopt the current element. Since the majority survives net, the leftover candidate is the majority — a second pass confirms. This is a pure-array insight question."

</details>