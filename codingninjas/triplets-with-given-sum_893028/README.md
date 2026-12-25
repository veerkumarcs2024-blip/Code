<h2><a href="https://www.naukri.com/code360/problems/triplets-with-given-sum_893028" target="_blank" rel="noopener noreferrer">3Sum</a></h2>

| | |
|---|---|
| **Difficulty** | Medium |
| **Language** | Java |
| **Verdict** | Accepted |
| **Problem Link** | [Code360](https://www.naukri.com/code360/problems/triplets-with-given-sum_893028) |

## Topics
_No topics available_

---

## Problem Statement

<h4 id="you-are-given-an-array-list-arr-consisting-of-n-integers-your-task-is-to-find-all-the-distinct-triplets-present-in-the-array-which-adds-up-to-a-given-number-k">You are given an array/list ARR consisting of N integers. Your task is to find all the distinct triplets present in the array which adds up to a given number K.</h4>

<h4 id="an-array-is-said-to-have-a-triplet-arr-i-arr-j-arr-k-with-sum-k-if-there-exists-three-indices-i-j-and-k-such-that-i-j-j-k-and-i-j-and-arr-i-arr-j-arr-k-k">An array is said to have a triplet {ARR[i], ARR[j], ARR[k]} with sum = &#39;K&#39; if there exists three indices i, j and k such that i!=j, j!=k and i!=j and ARR[i] + ARR[j] + ARR[k] = &#39;K&#39;.</h4>

<h5 id="note">Note:</h5>

<pre><code>1. You can return the list of values in any order. For example, if a valid triplet is {1, 2, -3}, then {2, -3, 1}, {-3, 2, 1} etc is also valid triplet. Also, the ordering of different triplets can be random i.e if there are more than one valid triplets, you can return them in any order.
2. The elements in the array need not be distinct.
3. If no such triplet is present in the array, then return an empty list, and the output printed for such a test case will be &quot;-1&quot;.
</code></pre>

<h5 id="input-format">Input Format:</h5>

<pre><code>The first line of the input contains an integer T, denoting the number of test cases.

The first line of each test case contains the integer N, denoting the size of the array.

The second line of each test case contains N space-separated integers denoting the array elements.

The third line of each test case contains the integer K, denoting the required sum for each triplet.
</code></pre>

<h5 id="output-format">Output Format:</h5>

<pre><code>For each test case, every line of output contains three spaced integers denoting a valid triplet as described in the statement. Refer to sample input 2 for more clarification.
</code></pre>

<h5 id="note">Note :</h5>

<pre><code>You do not need to print anything, it has already been taken care of. Just implement the given function.
</code></pre>

<h5 id="constraints">Constraints:</h5>

<pre><code>1 &lt;= T &lt;=  50
1 &lt;= N &lt;= 10^3  
-10^6 &lt;= ARR[i] &lt;= 10^6
-10^9 &lt;= K &lt;= 10^9

Time Limit: 1 sec
</code></pre>


<h5 id="sample-input-1">Sample Input 1:</h5>

<pre><code>1
5
10 5 5 5 2
12
</code></pre>

<h5 id="sample-output-1">Sample Output 1:</h5>

<pre><code>5 5 2
</code></pre>

<h5 id="explanation-for-sample-input-1">Explanation for Sample Input 1:</h5>

<pre><code>5 5 2 is the only triplet that adds up to 12. Note that the order of the output doesn’t matter, so 5 2 5 or 2 5 5 is also acceptable.
</code></pre>

<h5 id="sample-input-2">Sample Input 2:</h5>

<pre><code>3
6
1 2 3 1 2 3
6
4
1 2 3 4 
11
6
1 1 2 2 1 1
4
</code></pre>

<h5 id="sample-output-2">Sample Output 2:</h5>

<pre><code>1 2 3
-1
1 1 2
</code></pre>

<h5 id="explanation-for-sample-input-2">Explanation for Sample Input 2:</h5>

<pre><code>In the first input, (1, 2, 3) is the only unique triplet that adds up to six.

In the second input, since there are no such triplets, we print -1.

For the third input, the only distinct triplet is (1, 1, 2), so just print 1 1 2.
</code></pre>
