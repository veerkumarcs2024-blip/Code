<h2><a href="https://www.naukri.com/code360/problems/find-four-elements-that-sums-to-a-given-value_983605" target="_blank" rel="noopener noreferrer">Find Four Elements That Sums To  A Given Value </a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/find-four-elements-that-sums-to-a-given-value_983605) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-an-array-list-arr-of-n-integers-and-an-integer-value-target-you-need-to-check-whether-there-exist-four-numbers-arr-i-arr-j-arr-k-arr-l-such-that-0-i-j-k-l-n-and-arr-i-arr-j-arr-k-arr-l-target">You are given an array/list &#39;ARR&#39; of ‘N’ integers  and an integer value ‘TARGET’. You need to check whether there exist four numbers (ARR[i], ARR[j], ARR[k], ARR[l]) such that (0 &lt;= i &lt; j &lt; k &lt; l &lt; N) and ARR[i] + ARR[j] + ARR[k] + ARR[l] = &#39;TARGET&#39;.</h4>

<h5 id="note">Note:</h5>

<pre><code>1. All four numbers should exist at different indices in the given array.
2. The answer is case-sensitive.
</code></pre>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line of the input contains an integer ‘T’ denoting the number of test cases.

The first line of each test case contains two space-separated integers ‘N’ and ‘TARGET’ denoting the number of the elements present in the sequence and the target sum respectively.

The second line of each test case contains ‘N’ space-separated integers denoting the elements of the array &#39;ARR&#39;.
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>The only line of output of each test case should contain  “Yes” (without quotes) if there exist 4 numbers (having different indices) that give sum ‘TARGET’ else “No” (without quotes).
</code></pre>

<h5 id="note">Note:</h5>

<pre><code>You don&#39;t need to print anything, it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= T &lt;= 10^2
4 &lt;= N &lt;= 2*10^2   
-10^9 &lt;= ARR[i] &lt;= 10^9
-10^9 &lt;= TARGET&lt;= 10^9 

Time Limit: 1 sec
</code></pre>

<h4 id="follow-up">Follow Up:</h4>

<pre><code>Can you try solving the problem with less than O(N^2 * log(N)) time complexity?
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>2
5 9
1 3 3 10 2
6 20
2 4 6 3 1 1
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>Yes
No
</code></pre>

<h5 id="explanation-for-sample-input-1">Explanation For Sample Input 1:</h5>

<pre><code>Test case 1:
The elements at indices (0, 1, 2, 4) gives sum 9 i.e, ARR[0] + ARR[1] + ARR[2] + ARR[4] = 9. Hence the answer is Yes.

Test case 2:
None of the combinations of 4 numbers gives 20 as &#39;TARGET&#39;. Hence the answer is No.  
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>2
5 15
0 10 1 2 2
6 20
-2 12 -1 1 20 1 
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>Yes
Yes
</code></pre>
