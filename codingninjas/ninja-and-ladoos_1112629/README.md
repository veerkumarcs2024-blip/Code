<h2><a href="https://www.naukri.com/code360/problems/ninja-and-ladoos_1112629" target="_blank" rel="noopener noreferrer">Kth Element of Two Sorted Arrays</a></h2>

| | |
|---|---|
| **Difficulty** | Hard |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/ninja-and-ladoos_1112629) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="ninja-wants-to-serve-food-to-needy-people-so-he-bought-ladoos-from-a-sweet-shop-and-placed-them-on-plates-there-can-be-any-number-of-ladoos-present-in-a-plate">Ninja wants to serve food to needy people. So, he bought Ladoos from a sweet shop and placed them on plates. There can be any number of Ladoos present in a plate.</h4>

<h4 id="plates-containing-ladoos-are-placed-in-two-rows-each-row-is-sorted-in-increasing-order-by-the-number-of-ladoos-in-a-plate">Plates containing Ladoos are placed in two rows. Each row is sorted in increasing order by the number of Ladoos in a plate.</h4>

<h5 id="for-example">For example :</h5>

<pre><code>‘ROW1’ :  [2, 5, 8, 17] and  ‘ROW2’ :  [1, 4, 8, 13, 20]
</code></pre>

<h4 id="now-people-come-one-by-one-in-a-line-to-take-plates-of-ladoos-from-ninja-ninja-picks-the-two-plates-in-front-one-from-each-row-and-gives-that-plate-to-people-in-which-the-number-of-ladoos-is-the-smallest-if-both-plates-contain-equal-numbers-of-ladoos-then-he-serves-any-plate-from-the-two-plates-and-places-the-other-plate-back-to-its-position">Now people come one by one in a line to take plates of Ladoos from Ninja. Ninja picks the two plates in front, one from each row and gives that plate to people in which the number of ladoos is the smallest (if both plates contain equal numbers of ladoos then he serves any plate from the two plates) and places the other plate back to its position.</h4>

<h5 id="for-example">For Example :</h5>

<pre><code>If ‘ROW1’ is [2, 5, 8, 17] and ‘ROW2’ is [1, 4, 8, 13, 20], then Ninja picks the first plates from each rows, plate containing 2 ladoos from ‘ROW1’ and a plate containing 1 ladoo from ‘ROW2’. 
Then he gives the plate with 1 Ladoo to the first person in line and places the other plate back to its position.
</code></pre>

<h4 id="can-you-tell-how-many-ladoos-the-kth-person-will-get">Can you tell how many ladoos the ‘K&#39;th’ person will get?</h4>

<h5 id="input-format">Input Format :</h5>

<pre><code>The first line of input contains an integer &#39;T&#39; which denotes the number of test cases or queries to be run. Then the test cases follow.

The first line of each test case contains three single space-separated integers ‘N’,  ‘M’ and ‘K’ where ‘N’ and ‘M’ denote the number of plates containing ladoos in ‘ROW1’ and ‘ROW2’  respectively and ‘K’ denotes the ‘K’th’ person in line waiting to be served.

The second line of each test case contains ‘N’ single space-separated integers, denoting the number of ladoos in each plate of the first row i.e. ‘ROW1’.

The third line of each test case contains ‘M’ single space-separated integers, denoting the number of ladoos in each plate of the second row i.e. ‘ROW2’.
</code></pre>

<h5 id="output-format">Output Format :</h5>

<pre><code>For each test case, print an integer denoting the number of ladoos the K&#39;th person will get.

Print the output of each test case in a separate line.
</code></pre>

<h4 id="note">Note :</h4>

<pre><code>You do not need to print anything; it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints :</h5>

<pre><code>1 &lt;= T &lt;= 100
1 &lt;= N, M, K &lt;= 10^5
K &lt;= (N + M)
0 &lt;= ROW1[i], ROW2[i] &lt;= 10^5

where ROW1[i] and ROW2[i] denote the number of Ladoos in i’th plates of ROW1 and ROW2 respectively.

Time Limit: 1 second
</code></pre>


<h5 id="sample-input-1">Sample Input 1 :</h5>

<pre><code>2
5 4 3
3 11 23 45 52
4 12 14 18
1 1 2
1
2
</code></pre>

<h5 id="sample-output-1">Sample Output 1 :</h5>

<pre><code>11
 2
</code></pre>

<h5 id="explanation-for-sample-output-1">Explanation for Sample Output 1 :</h5>

<pre><code>For sample test case 1: 
1’st person will get 3 ladoos i.e a minimum of 3 and 4. Now  ‘ROW1’ :  [11, 23, 45, 52] and  ‘ROW2’ :  [4, 12, 14, 18].
2’nd person will get 4 ladoos i.e minimum of 11 and 4. Now  ‘ROW1’ :  [11, 23, 45, 52] and  ‘ROW2’ :  [12, 14, 18].
3’rd person will get 11 ladoos i.e minimum of 11 and 12. 

 For sample test case 2: 
1’st person will get 1 ladoos i.e a minimum of 1 and 2. Now  ‘ROW1’ :  [ ] and  ‘ROW2’ :  [2].
2’st person will get 2 ladoos because we have only one element left in ROW2 . Now  ‘ROW1’ :  [] and  ‘ROW2’ :  [].
</code></pre>

<h5 id="sample-input-2">Sample Input 2 :</h5>

<pre><code>2
5 3
1 3 6 7 10
3 5 5 7
3 3 2
10 20 20
1 2 3 
</code></pre>

<h5 id="sample-output-2">Sample Output 2 :</h5>

<pre><code>3 
2
</code></pre>

<h5 id="explanation-for-sample-output-2">Explanation for Sample Output 2 :</h5>

<pre><code>For sample test case 1: 
1’st person will get 1 ladoo i.e minimum of 1 and 3. Now  ‘ROW1’ :  [3, 7, 10] and  ‘ROW2’ :  [3, 5, 5, 7].
2’nd person will get 3 ladoos i.e now from both rows we will get a plate of 3 ladoos so Ninja can give any one plate containing ladoos from each row. Let us assume Ninja give a plate from ‘ROW2’. Now  ‘ROW1’ :  [3, 7, 10] and  ‘ROW2’ :  [5, 5, 7].
3’rd person will get 3 ladoos i.e minimum of 3 and 5. Now  ‘ROW1’ :  [7, 10] and  ‘ROW2’ :  [5, 5, 7].

For sample test case 2: 
1’st person will get 1 ladoo i.e minimum of 10 and 1. Now  ‘ROW1’ :  [10, 20, 30] and  ‘ROW2’ :  [ 2, 3].
2’nd person will get 2 ladoos i.e  minimum of 10 and 2. Now  ‘ROW1’ :  [10, 20, 30] and  ‘ROW2’ :  [3].
</code></pre>
